package exercise3;

public class Exercise3
{
    public static void main(String[] args)
    {
        //Call Method 1
        System.out.println(hello("Kristopher"));

        //Call Method 2
        System.out.println(hello("Kristopher", "Prince"));

        //Call Method 3
        System.out.println(hello("Kristopher", "Joshua", "Prince"));
    }

    //Method 1
    public static String hello(String name)
    {
        return "Hello " + name;
    }

    //Method 2
    public static String hello(String firstName, String lastName)
    {
        return "Hello " + firstName + " " + lastName;
    }

    //Method 3
    public static String hello(String firstName, String middleName, String lastName)
    {
        return "Hello " + firstName + " " + middleName + " " + lastName;
    }
}
