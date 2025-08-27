
package geocoprelimexam;
import java.util.Scanner;
public class GeocoPrelimExam {

    public static void main(String[] args) {
        Scanner scann = new Scanner(System.in);
        
        System.out.print("Enter fuel price per liter: ");
        double fuel = scann.nextFloat();
        System.out.print("Enter liters purchased: ");
        double liters = scann.nextFloat();
        
        double cost = fuel*liters;
        System.out.println("\nTotal duel cost: " + cost);
       
    }
    
}
