public class Hello{
    public static void main(String [] args){
        /*
        Primitive data types in java
        numbers -> int , double, float
        characters -> char
        boolean -> true or false
        words/ sentences -> String

        how to declare variables
        syntax -> data_type variable_name = value;
        */

        int age = 20;
        String name = " Maganda";
        char grade = 'A';
        boolean isPretty = true;
        float gpa = 4.0f;
        System.out.println("Name: " + name + " Age: " + age + " Grade: " + grade + " GPA: " + gpa);
        
        if(isPretty){
            System.out.println("Maganda is a baddie");
        }else{
            System.out.println("Maganda is not a baddie");
        }

    }
}