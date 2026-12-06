public class Greeting
{
    public static void main(String[] args)
    {
        String name = "Neev";

        if (args.length > 0)
        {
            name = args[0];
        }

        System.out.println("Hello, " + name + "! Welcome to the bootcamp.");
    }
}
