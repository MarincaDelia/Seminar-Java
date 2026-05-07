package org.example;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

// Demo annotation that can be read at runtime
@Retention(RetentionPolicy.RUNTIME)
@interface Info {
    String author();
    String version();
}

@Info(author = "Demo Author", version = "1.0")

//clasa student pentru task 1
class Student {

    private String name;
    private int grade;

    public Student() {
        this.name = "Unknown";
        this.grade = 10;
    }

    public Student(String name) {
        this.name = name;
        this.grade = 5; // o notă default
    }

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public void sayHello() {
        System.out.println("Hello, my name is " + name + ".");
    }

    public String greet(String otherStudent) {
        return "Hello " + otherStudent + ", I am " + name + ".";
    }

    private void secretMethod() {
        System.out.println("This is a private method.");
    }

    private void privateShowGrade()
    {
        System.out.println("Private grade: "+grade);
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', grade=" + grade + "}";
    }
}
public class ReflectionDemo {

    public static void main(String[] args) {
        try {
            // Demo 1: Get Class information at runtime
            Class<?> studentClass = Student.class;

            //task 1: print class information
            System.out.println("Task 1: Class Information");
            System.out.println("Name: " + studentClass.getName());
            System.out.println("Package: " + studentClass.getPackageName());
            System.out.println("Superclass: " + studentClass.getSuperclass().getSimpleName());

            Class<?>[] interfaces=studentClass.getInterfaces();
            System.out.print("Interfaces: ");
            for(Class<?> i:interfaces)
            {
                System.out.print(i.getSimpleName()+ " ");
            }
            System.out.println("\n");

            //task 2: List all fields
            System.out.println("Task 2: List all fields");;
            Field[] fields = studentClass.getDeclaredFields();

            for (Field field : fields) {
                System.out.println("Field: " + field.getName() +
                        " | Type: " + field.getType().getSimpleName() +
                        " | Modifiers: " + Modifier.toString(field.getModifiers()));
            }

            System.out.println();

            //task 3: list all methods
            System.out.println("Task 3: List all methods");
            Method[] methods = studentClass.getDeclaredMethods();

            for (Method method : methods) {
                System.out.println("Method: " + method.getName() +
                        " | Returns: " + method.getReturnType().getSimpleName() +
                        " | Modifiers: " + Modifier.toString(method.getModifiers()));
            }

            System.out.println();

            //task 4: create an object dynamically (no-arg constructor)
            System.out.println("Task 4: Create object dynamically");
            Constructor<?> constructor = studentClass.getConstructor();
            Object studentObject = constructor.newInstance();
            System.out.println("Created object:");
            System.out.println(studentObject);
            System.out.println();

            //task 5: call a public method
            System.out.println("Task 5: Call public method");
            Method sayHelloMethod = studentClass.getMethod("sayHello");
            sayHelloMethod.invoke(studentObject);
            System.out.println();


            //intermediate
            //task 6: access a private field
            System.out.println("Task 6: Access and modify private field");
            Field nameField = studentClass.getDeclaredField("name");
            nameField.setAccessible(true); // Permite accesul la camp privat
            System.out.println("Original name: " + nameField.get(studentObject));
            nameField.set(studentObject, "Delia");
            System.out.println("Modified instance: " + studentObject + "\n");


            //task 7: invoke a private method
            System.out.println("Task 7: Invoke private method");
            Method privateMethod = studentClass.getDeclaredMethod("privateShowGrade");
            privateMethod.setAccessible(true); // Permite accesul la metoda privata
            privateMethod.invoke(studentObject);

            //task 8: constructor selection
            System.out.println("\nTask 8: Constructor selection");
            //varianta 1 indirecta
            Constructor<?> c1 = studentClass.getConstructor();
            Object s1 = c1.newInstance();
            //varianta 2 directa
            Object s2 = studentClass.getConstructor(String.class).newInstance("Andrei");
            Object s3 = studentClass.getConstructor(String.class, int.class).newInstance("Ana", 9);
            System.out.println("Constructor 1: " + s1);
            System.out.println("Constructor 2: " + s2);
            System.out.println("Constructor 3: " + s3);


            // TASK 9: Build a simple object inspector
            System.out.println("\nTask 9: Build a simple object inspector");
            inspect(s2);

            //TASK 10: JSON serializer
            System.out.println("\nTask 10: JSON serializer");
            String json = toJson(s2);
            System.out.println("Example output:");
            System.out.println(json);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //Metoda pentru Task 9: Inspector
    public static void inspect(Object obj) {
        System.out.println("Inspecting object: " + obj.getClass().getSimpleName());
        Field[] fields = obj.getClass().getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true); // Ca sa putem citi name si grade chiar daca sunt private
            try {
                Object value = field.get(obj);
                System.out.println("  Field: " + field.getName() + " | Value: " + value);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    //Metoda pentru Task 10: JSON Serializer
    public static String toJson(Object obj) throws IllegalAccessException {
        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();
        StringBuilder jsonBuilder = new StringBuilder();

        jsonBuilder.append("{");

        for (int i = 0; i < fields.length; i++) {
            fields[i].setAccessible(true);
            String name = fields[i].getName();
            Object value = fields[i].get(obj);

            // Punem ghilimele daca este String
            jsonBuilder.append("\"").append(name).append("\":");
            if (value instanceof String) {
                jsonBuilder.append("\"").append(value).append("\"");
            } else {
                jsonBuilder.append(value);
            }

            // Punem virgula intre elemente, dar nu dupa ultimul
            if (i < fields.length - 1) {
                jsonBuilder.append(",");
            }
        }

        jsonBuilder.append("}");
        return jsonBuilder.toString();
    }
}
