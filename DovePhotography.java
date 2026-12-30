import java.util.Scanner;
public class DovePhotography {
    public static void main(String[] args) {
        // Write your code below!
        Scanner scanner = new Scanner(System.in);
        System.out.print("Family of bird: ");
        String family = scanner.nextLine();
        System.out.print("Feather color of bird: ");
        String featherColor = scanner.nextLine();
        System.out.print("Eye color of bird: ");
        String eyeColor = scanner.nextLine();
         if (family.equals("columbidae")) {
            System.out.println("Dove! Take pictures!");
            if (featherColor.equals("orange") && eyeColor.equals("blue")) {
                System.out.println("Cooler dove!! Take many pictures!!");
            }
        } else {
            System.out.println("Meh bird... let's find a different one.");
        }
        scanner.close();
    }
}

   