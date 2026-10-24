import java.lang.reflect.*;
import java.awt.geom.Point2D;
import java.util.*;
import com.change_vision.jude.api.inf.AstahAPI;
import com.change_vision.jude.api.inf.editor.*;
import com.change_vision.jude.api.inf.model.*;
import com.change_vision.jude.api.inf.presentation.*;
import com.change_vision.jude.api.inf.project.ProjectAccessor;
public class UpdateClassDiagram {
 static BasicModelEditor b;
 static String type(Class<?> t){return t.isArray()?type(t.getComponentType())+"[]":t.getSimpleName();}
 static String visibility(int m){return Modifier.isPublic(m)?"public":Modifier.isPrivate(m)?"private":Modifier.isProtected(m)?"protected":"package";}
 static void parameters(IOperation op,Executable e)throws Exception{
  Parameter[] ps=e.getParameters();for(int i=0;i<ps.length;i++){
   String t=type(ps[i].getType());if(e.isVarArgs()&&i==ps.length-1)t=t.replace("[]","...");
   b.createParameter(op,ps[i].getName(),t);
  }
 }
 public static void main(String[] args)throws Exception{
  try{run();}catch(Throwable e){TransactionManager.abortTransaction();try(java.io.PrintWriter o=new java.io.PrintWriter("E:/HW/tmp/astah/class-error.txt")){e.printStackTrace(o);}throw e;}
 }
 static void run()throws Exception{
  ProjectAccessor p=AstahAPI.getAstahAPI().getProjectAccessor();
  if(!p.getProjectPath().replace('\\','/').equalsIgnoreCase("E:/HW/Lab04/Design/ClassDiagram.asta"))throw new Exception("Wrong project");
  p.saveAs("E:/HW/tmp/astah/ClassDiagram-before-update.asta");
  b=p.getModelEditorFactory().getBasicModelEditor();
  ClassDiagramEditor d=p.getDiagramEditorFactory().getClassDiagramEditor();
  IClassDiagram diagram=(IClassDiagram)p.findElements(IClassDiagram.class)[0];
  d.setDiagram(diagram);
  Map<String,IClass> classes=new LinkedHashMap<>();Map<String,INodePresentation> nodes=new HashMap<>();
  String[] names={"Aims","Cart","DigitalVideoDisc","TestPassingParameter","CartTest"};
  for(String name:names){INamedElement[] found=p.findElements(IClass.class,name);if(found.length>0)classes.put(name,(IClass)found[0]);}
  TransactionManager.beginTransaction();diagram.setName("ClassDiagram");
  for(String name:names){
   IClass c=classes.get(name);if(c==null){c=b.createClass(p.getProject(),name);classes.put(name,c);}
   for(IAttribute a:c.getAttributes())if(a.getAssociation()==null)b.delete(a);
   for(IOperation o:c.getOperations())b.delete(o);
   Class<?> source=Class.forName(name);
   for(Field f:source.getDeclaredFields()){
    IAttribute a=b.createAttribute(c,f.getName(),type(f.getType()));a.setVisibility(visibility(f.getModifiers()));
    a.setStatic(Modifier.isStatic(f.getModifiers()));a.setChangeable(!Modifier.isFinal(f.getModifiers()));
    if(f.getName().equals("nbDigitalVideoDiscs")||f.getName().equals("qtyOrdered"))a.setInitialValue("0");
    if(f.getName().equals("MAX_NUMBERS_ORDERED"))a.setInitialValue("20");
   }
   // Utility classes have implicit constructors only; show explicit DVD constructors.
   if(name.equals("DigitalVideoDisc"))for(Constructor<?> ctor:source.getDeclaredConstructors()){
    IOperation op=b.createOperation(c,name,"");op.setVisibility("public");op.addStereotype("constructor");parameters(op,ctor);
   }
   Method[] methods=source.getDeclaredMethods();Arrays.sort(methods,Comparator.comparing(Method::getName).thenComparingInt(Method::getParameterCount));
   for(Method m:methods){if(m.isSynthetic())continue;IOperation op=b.createOperation(c,m.getName(),type(m.getReturnType()));op.setVisibility(visibility(m.getModifiers()));op.setStatic(Modifier.isStatic(m.getModifiers()));parameters(op,m);}
  }
  for(IPresentation pr:diagram.getPresentations())if(pr instanceof INodePresentation&&pr.getModel() instanceof IClass)nodes.put(((IClass)pr.getModel()).getName(),(INodePresentation)pr);
  double[][] positions={{60,100},{530,100},{1210,100},{60,480},{530,650}};
  double[] widths={350,600,880,660,560};
  for(int i=0;i<names.length;i++){
   INodePresentation n=nodes.get(names[i]);if(n==null){n=d.createNodePresentation(classes.get(names[i]),new Point2D.Double(positions[i][0],positions[i][1]));nodes.put(names[i],n);}
   n.setLocation(new Point2D.Double(positions[i][0],positions[i][1]));n.setWidth(widths[i]);
  }
  String[][] deps={{"Aims","Cart"},{"Aims","DigitalVideoDisc"},{"Cart","DigitalVideoDisc"},{"TestPassingParameter","DigitalVideoDisc"},{"CartTest","Cart"},{"CartTest","DigitalVideoDisc"},{"CartTest","TestPassingParameter"}};
  for(String[] edge:deps){IDependency rel=b.createDependency(classes.get(edge[0]),classes.get(edge[1]),"");d.createLinkPresentation(rel,nodes.get(edge[0]),nodes.get(edge[1]));}
  d.createNote("Cart stores up to 20 DVD references in itemsOrdered.\nDVDs exist independently of the cart.\nUnderlined members are static.\nVarargs accepts an array or individual DVD arguments.\nsetTitle is retained for the parameter-passing experiment.",new Point2D.Double(1230,760));
  TransactionManager.endTransaction();p.validateProject();p.saveAs("E:/HW/Lab04/Design/ClassDiagram.asta");
  p.getViewManager().getDiagramViewManager().open(diagram);
  diagram.exportImage("E:/HW/Lab04/Design","png",1.0);
  try(java.io.PrintWriter o=new java.io.PrintWriter("E:/HW/tmp/astah/class-verification.txt")){
   for(IClass c:classes.values()){o.println(c.getName()+": "+c.getAttributes().length+" fields, "+c.getOperations().length+" operations");for(IAttribute a:c.getAttributes())o.println(a.getName()+" static="+a.isStatic());}
  }
 }
}
