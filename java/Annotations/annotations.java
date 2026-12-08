package Annotations;

import java.lang.annotation.*;
import java.util.ArrayList;
import java.util.List;

@FunctionalInterface
interface functional{
    public void unusedMethod();
}

public class annotations implements functional{
    @Deprecated // Metdata information added to the method
    public void deprecatedMethod(){
        System.out.println("This method is deprecated.");
    }

    @Override
    public void unusedMethod() {
        System.out.println("This method is not used.");
    }
}
//@SuppressWarnings("deprecation") // It will suppress the warning of deprecated method, fields.
@SuppressWarnings("unused") // It will suppress the warning of unused method, fields.
//@SuppressWarnings("all") // It will suppress all the warnings.
class mainClass
{
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        annotations an = new annotations();
        an.deprecatedMethod();
    }


    @SafeVarargs
    public static void safeArgMethod(List<Integer>... list){
        Object[] objectList = list; // Here we are assigning List<Integer> to Object[]. Which means objectList is also pointing to the list object in heap memory
        List<String> stringList = new ArrayList<>();
        stringList.add("Hello");
        objectList[0] = stringList; // Here we are assigning List<String> to Object[]. Which means now, List of integer is now changed to String. Which is called heap pollution. To suppress this warning, we can use @SafeVarargs annotation.
    }
}

// Annotations: Provide certain information to compiler at run time. compiler using annotation to add certain logic to the code.
// Access these annotations at run time using reflection.
// @Override: It is used to ensure that a method is overridden in the subclass. And it should be same as in the parent class or interface.
// @Deprecated: It is used to mark a method as deprecated. It is used to inform the compiler to generate a warning whenever that method is used.
//@FunctionalInterface: It is used to ensure that the interface has only one abstract method. It is used to ensure that the interface is functional interface.
// @SuppressWarnings: It is used to suppress the warnings. It is used to suppress the warnings of the specified type. It can be used at class level, method level, field level.
// It can be used to suppress the warnings of deprecated method, unused method, unused fields, etc.
// It can be used to suppress all the warnings.
// It can be used to suppress the warnings of unchecked operations, raw types, unused parameters, unused variables, etc.
//@SafeVarargs: It is used to ensure that the varargs method is safe to use. It is used to suppress the warnings of varargs method.


/*********************************************************************************************************************************************************************************************************/
// Meta Annotations:
// They are used to define the behavior of other annotations. It is used to define the scope of the annotation.

// There are 5 types of meta annotations:
// 1. @Target: It is used to define the scope of the annotation. It is used to specify where the annotation can be applied.
// To decide where to use java based annotation in the code.
/*
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.SOURCE)
public @interface Override {
}
so here, override annotation is created and restricted to use on method only by adding @Target annotation with Element Type as Method.

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.CONSTRUCTOR, ElementType.METHOD})
public @interface SafeVarargs {}
*/
// ElementType: It is an enum. It is used to specify the type of the element. It is used to specify where the annotation can be applied.
// ElementType could be METHOD, FIELD, TYPE, PARAMETER, CONSTRUCTOR, LOCAL_VARIABLE, ANNOTATION_TYPE(means you can apply over annotation also), PACKAGE, TYPE_PARAMETER(generic type: <T>), TYPE_USE.
// ANNOTATION_TYPE : It is used to specify that the annotation can be applied to other annotations. Means to create meta annotations
// TYPE_USE: It is used to specify that the annotation can be applied to any type. Java8 feature, allow you to use annotation at all places where you can declare type. EX: List<@NotNull String> list = new ArrayList<>();
// TYPE: It is used to specify that the annotation can be applied to class, interface, enum, annotation, record.

/*************************************************************************************************************************************************************************************************************************************/
// 2. @Retention: It is used to define the retention policy of the annotation. It is used to specify how the annotation is stored.
// This meta annotation tells, how annotation will be stored in java.
// RetentionPolicy: It is an enum. It is used to specify the retention policy of the annotation. It is used to specify how the annotation is stored.
// RetentionPolicy could be SOURCE, CLASS, RUNTIME.
// SOURCE: It is used to specify that the annotation is available only in the source code(Java File only). It is not available in the compiled class file(.class file - byte code file).
// CLASS: It is used to specify that the annotation is available in the compiled class file. It is not available at runtime.
// RUNTIME: It is used to specify that the annotation is available at runtime. It is available at runtime using reflection.

@CustomAnnotation
class mainClass1{
}
class mainClass2{
    public static void main(String[] args) {
        System.out.println(new mainClass1().getClass().getAnnotation(CustomAnnotation.class));
    }
}
/*************************************************************************************************************************************************************************************************************************************/
// 3. @Documented: It is used to specify that the annotation is documented. It is used to specify that the annotation is included in the javadoc.
// It is used to specify that the annotation is included in the javadoc. It is used to specify that the annotation is documented.

/*************************************************************************************************************************************************************************************************************************************/
// 4. @Inherited: It is used to specify that the annotation is inherited to the subclass. It is used to specify that the annotation is inherited to the subclass.
class subClass extends mainClass1{
    public static void main(String[] args) {
        // It will return null if @Inherited is not used.
        System.out.println(new subClass().getClass().getAnnotation(CustomAnnotation.class)); // It will return @CustomAnnotation() if @Inherited is used.
    }
}

/*************************************************************************************************************************************************************************************************************************************/
// 5. @Repeatable: It is used to specify that the annotation can be applied multiple times to the same element. It is used to specify that the annotation can be applied multiple times to the same element.
// It is used to specify that the annotation can be applied multiple times to the same element. It is used to specify that the annotation can be repeated.

@Category(name = "Drinking")
@Category(name = "Eating")
class food{
    public void eat() {
        System.out.println("Eating food.");
    }

    public static void main(String[] args) {
        Category[] cat = food.class.getAnnotationsByType(Category.class);
        for(Category c : cat){
            System.out.println(c.name()); // It will print Drinking and Eating
        }
    }
}

/*************************************************************************************************************************************************************************************************************************************/
// Custom Annotations:
// It is used to define the custom annotation.
// Can be define using @interface keyword.
// It can have default values.
