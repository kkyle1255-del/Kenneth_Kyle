/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ThirdExamination;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


/**
 *
 * @author Admin
 */
public class subClass {

    
    class store {
        int productID;
        String productName;
        double price;
        int quantity;
        int sales;
        
        public store(int productID, String productName, double price, int quantity, int sales) {
            this.productID = productID;
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
            this.sales = sales;
        }
        
        public String toString() {
            return "\nProduct ID: " + productID + "\nProduct Name: " + productName + "\nPrice: " + price + "\nQuantity: " + quantity;
        }
    }
    
    
    ArrayList<store> products = new ArrayList<>();
    
    public void addProduct(int productID, String productName, double price, int quantity, int sales) {
        store pradak = new store(productID, productName, price, quantity, sales);
        if (products == null) {
            products.add(pradak);
        }
        else {
            products.addLast(pradak);
        }
        System.out.println("Product has been added.");
    }
    
    public boolean sellProduct(String productName, int quantity) {
        for (store product : products) {
            if (product.productName.equalsIgnoreCase(productName)) {
                if (product.quantity >= quantity) {
                    product.quantity -= quantity;
                    product.sales += quantity;
                    System.out.println("Product: " + productName + " Quantity: " + quantity);
                    return true;
                }
                else {
                    System.out.println("Out of stocks.");
                    return false;
                }
            }
        }
        System.out.println("Product " + productName + " not found.");
        return false;
    }
    
    public void display() {
        if (products.isEmpty()) {
            System.out.println("Product List is Empty.");
        }
        else {
            for (store item : products) {
                System.out.println(item);
            }
        }
    }
    
    public void sortSales() {
        if (products.isEmpty()) {
            System.out.println("Product List is empty.");
            return;
        }
        Collections.sort(products, new Comparator<store>() {
            public int compare (store p1, store p2) {
                return Integer.compare(p2.sales, p1.sales);
            }
        });
        
        int rank = 1;
        System.out.println("Top-Selling Products: ");
        System.out.println("Rank");
        for (store prod : products) {
            System.out.println(rank + (rank == 1 ? "." : (rank == 2 ? "." : (rank == 3 ? "." : "."))) + " " + prod.productName + " " + prod.sales); 
            rank++;
        }
    }
    
    public void deleteProduct(String productName) {
        for (store product : products) {
            if (products.isEmpty()) {
                System.out.println("Product List is empty.");
                return;
            }
            if (product.productName.equalsIgnoreCase(productName)) {
                products.remove(productName);
            }
            else {
                System.out.println("Product not found.");
                return;
            }
            System.out.println("Product has been removed successfully.");
        }
    }
}
