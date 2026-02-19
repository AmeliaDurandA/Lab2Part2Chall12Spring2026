import java.util.Scanner;
/**
 * This is my second java app using Scanner methods. It will ask the user to enter a city
 * and display information about the city name.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 2/18/2026, (Amelia Durand, v1.0)
 * @version v1.0
 */
public class Lab2Part2Chall12
{
    public static void main(String[] args)
    {
        String city;
        char firstChar;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a city: ");
        city = keyboard.nextLine();

        firstChar = city.charAt(0);
        
        System.out.println("The city entered has: " 
                           + city.length() + " chars");
        System.out.println("In upper case: " 
                           + city.toUpperCase());
        System.out.println("In lower case: " 
                           + city.toLowerCase());
        System.out.println("First character: " 
                           + firstChar);
    }
}
