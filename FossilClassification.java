import java.util.Scanner;
public class FossilClassification {
    public static void main(String[] args) {
        // Write your code below!
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the age of the fossil in millions of years: ");
        int fossilAge = scanner.nextInt();
        if ( (202 < fossilAge) && (fossilAge < 252)) {
            System.out.println("The fossil is from the Triassic period.");
        }
        else if ((145 < fossilAge) && (fossilAge < 201)) {
            System.out.println("The fossil is from the Jurassic period.");
        }
        else if ((66 < fossilAge) && (fossilAge < 145)) {
            System.out.println("The fossil is from the Cretaceous period.");    
        }
        else {
            System.out.println("._.");
        }
      scanner.close();
    }
}

