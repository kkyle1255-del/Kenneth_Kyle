/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ThirdExamination;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class mainClass {
    
    public static void main(String[] args) {
        subClass sub = new subClass();
        Scanner scn = new Scanner(System.in);
        boolean choice = false;
        
        while (!choice) {
            System.out.println("[         SARI-SARI STORE         ]\n");
            sub.display();
            System.out.println("\n");
            sub.sortSales();
            System.out.println("\n1. Add Product.");
            System.out.println("2. Sell Product.");
            System.out.println("3. Remove Product.");
            System.out.println("0. Exit.");
            System.out.println("\nAnswer: ");
            int ans = scn.nextInt();
            
            switch (ans) {
                case 1:
                    System.out.println("Input info of product add on the list.\n");
                    System.out.println("Input Product ID: ");
                    int id = scn.nextInt();
                    System.out.println("Input Product Name: ");
                    scn.nextLine();
                    String pangalan = scn.nextLine();
                    System.out.println("Input Price: ");
                    double presyo = scn.nextDouble();
                    System.out.println("Input Quantity: ");
                    int quant = scn.nextInt();
                    sub.addProduct(id, pangalan, presyo, quant, 0);
                    break;
                case 2:
                    System.out.println("Products: " + "\n" + sub.products + "\n");
                    System.out.println("Product Name: ");
                    scn.nextLine();
                    String namae = scn.nextLine();
                    System.out.println("Quantity: ");
                    int quanty = scn.nextInt();
                    sub.sellProduct(namae, quanty);
                    break;
                case 3:
                    System.out.println("Input Product Name to remove a product.\n");
                    System.out.println("Product Name: ");
                    scn.nextLine();
                    String nam = scn.nextLine();
                    sub.deleteProduct(nam);
                    break;
                case 0:
                    System.exit(ans);
                default:
                    System.out.println("ERROR. TRY AGAIN.");
                    break;
            }
        }
    }
}
