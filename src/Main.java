/**We are going to calculate the BMR(Basal Metabolic Rate).
 * Based on the user input AGE, GENDER, HEIGHT, WEIGHT.
 * We will be using if else statement to write the different formula for male and female.

 */



import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print(" ");
        System.out.print(" ");

        //========BMR Calculator=======

        System.out.println("+________________+      ");
        System.out.println(" | BMR CALCULATOR |      ");
        System.out.println(" +________________+     ");
        //Input from user
        System.out.print("Enter Your First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Your Last Name: ");
        String lastName = scanner.nextLine();

        // age in year

        System.out.print("Enter Your Age: ");
        int age = Integer.parseInt(scanner.nextLine());


        //Gender Male or Female
        System.out.print("Enter Your Gender: ");
        String gender = scanner.nextLine();
        //Height in centeimeter

        System.out.println("Enter your Height: ");
        double Height = Double.parseDouble(scanner.nextLine());

        // weight in kg

        System.out.println("Enter your Weight: ");
        double Weight = Double.parseDouble(scanner.nextLine());
        // Calculate BMR

        double BMR = 0;
        if(gender. equals("F")){
            BMR = (10 * Weight + 6.25 * Height - 5 * age - 161);
            System.out.print("⭐Your BMR is:" + BMR + " Calories/day ⭐ ");
        }else if (gender. equals("M")){
            BMR = (10 * Weight + 6.25 * Height - 5 * age - 5);
            System.out.print("⭐Your BMR is:" + BMR + " Calories/day ⭐ ");
        }
        else{
            System.out.println("Invalid Gender");
        }





        }
    }
