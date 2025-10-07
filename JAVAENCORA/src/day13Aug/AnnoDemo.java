package day13Aug;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Field;
public class AnnoDemo {
	public static void main(String[] args) throws Exception{
		//class obj for resource  CLASS , compile time , static reference.
		Class c=Resource.class;
		
//		System.out.println(c);
		Bean bean=(Bean)c.getDeclaredAnnotation(Bean.class);
		//
		
		System.out.println(bean.value());
		
		
		//dynamic class loading and object creation(its a choice not necessary), HOW = Class.forName("day13Aug.DBResource"), Dynamically loads the class -> getConstructor():Retrieves the default constructor (no-argument) of the class ---> newInstance():Creates a new instance of the class using that constructor.Cast to Resource:We expect the class to be a subclass of Resource, so we safely cast it
		Resource resource=(Resource)Class.forName(bean.value()).getConstructor().newInstance();
		System.out.println(resource);
		
		c=resource.getClass();//Class object for the actual object that resource refers to at runtime.
		Field f=c.getDeclaredField("name");//access the field name, which exists only in DBResource, not in the abstract Resource class. So you must use: c = resource.getClass();
		// reflection to access private or protected members of a class at runtime.
		
		
		f.setAccessible(true);//overide ,  control for private access
		
		Prop prop=(Prop)f.getAnnotation(Prop.class);//@Prop annotation applied to the name field
		System.out.println(prop.value());
	}
}
//--------------------------------------
////notes
////Creating a Custom Annotation
////import java.lang.annotation.*;
////
////@Retention(RetentionPolicy.RUNTIME)
////@Target(ElementType.METHOD)
////public @interface MyAnnotation {
// //  String value();
//   //int number() default 0;
////}
///
///
///
////Usage:

////public class Test {
////
////    @MyAnnotation(value = "Hello", number = 5)
////    public void sayHello() {
////        System.out.println("Hello");
////    }
////}
////
////
////using the value in program 
///Method method = Test.class.getMethod("sayHello");
////MyAnnotation annotation = method.getAnnotation(MyAnnotation.class);
////System.out.println(annotation.value());  // Output: Hello

////
////annotations are a form of metadata that provide data about a
////program but are not part of the program itself. They have no direct
// //effect on the operation of the code they annotate, but they can be used by the compiler and at runtime by tools and frameworks.

////----------------------------------------------------------
// annotation  creation by name bean and Prop
@Retention(RetentionPolicy.RUNTIME)//Makes the annotations available at runtime via reflection
@interface Bean{
	String value();
}
@Retention(RetentionPolicy.RUNTIME)
@interface Prop{
	String value();
}
////"@Bean holds a class name" and "@Prop holds field metadata", both declaration looks same but the difference comes from their use, meaning of  a annatation comes from where that is used "CONTEXT"  
//----------------------------------------
// here An abstract class Resource that is annotated with @Bean. which tells that real implementation of Resource is DBResource
@Bean(value="day13Aug.DBResource")
abstract class Resource{
	
}
class DBResource extends Resource{
	//@Prop to store some metadata about the field , tells extra info about the fields..
	@Prop(value="hello world")
	String name;
	public DBResource() {
		// TODO Auto-generated constructor stub
	}
}
class NetworkResource extends Resource{
	public NetworkResource() {
		// TODO Auto-generated constructor stub
	}
}

// NOtes , what annotation will do comes from where they are declared , we apply them in miningfull context like class, method , fields
// and how i read it or act on it doen via reflections.. , Annotations don't have inherent behavior — your code or a framework defines what they mean and how they're used.

// overiew , making a annotation 
//| Concept                   | Syntax                                               | Explanation                                                |
//| ------------------------- | ---------------------------------------------------- | ---------------------------------------------------------- |
//| Annotation                | `@Bean(value = "someClass")`                         | Metadata for a class/field/method.                         |
//| Reflection                | `Class.forName`, `getDeclaredField`, `getAnnotation` | Lets you inspect and manipulate classes/fields at runtime. |
//| Dynamic Instantiation     | `newInstance()`                                      | Creates objects without knowing the class at compile-time. |
//| Field Access              | `Field`, `setAccessible(true)`                       | Reads or modifies fields using reflection.                 |
//| Casting                   | `(Bean)` or `(Prop)`                                 | Required because annotation methods return generic types.  |
