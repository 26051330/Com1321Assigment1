/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com1321assigment1;
import java.util.ArrayList;
import java.util.Scanner;

public class Products {
    Scanner input = new Scanner(System.in);
    ArrayList<ReportData> product = new ArrayList<>();
   public void displayMenu(){
       System.out.println("EXTREME IT PRODUCTS");
       System.out.println("1. Capture a new product");
       System.out.println("2. Search for a product ");
       System.out.println("3. Update a product");
       System.out.println("4. Delete a product");
       System.out.println("5. Print report");
       System.out.println("6. Exit application");
   }
   public int getMenuChoice(){
       System.out.print("Enter your choice: ");
       return input.nextInt();
   }
    public void captureProduct(){
        input.nextLine();
        
        System.out.print("Enter product code: ");
        String code = input.nextLine();
        
        System.out.print("Enter product name: ");
        String name = input.nextLine();
         
        System.out.print("Enter Category: ");
        String category = input.nextLine();
        
        System.out.print("Warranty (1 = 6 Months, other = 2 years)");
        int warrantyChoice = input.nextInt();
        input.nextLine();
        
        String warranty;
        if (warrantyChoice == 1){
            warranty = "6 months";
        } else{
            warranty = "2 Years";
        }
        System.out.print("Enter price: ");
        double price = input.nextDouble();
        
        System.out.print("Enter stock Quantity: ");
        int stock = input.nextInt();
        
        ReportData newProduct = new ReportData(code, name, category,
        warranty, price, stock );
        product.add(newProduct);
        
        System.out.println("Product details saved succefully. ");
        }
        public void searchProduct(){
            input.nextLine();
            System.out.print("Enter Product Code: ");
            String code = input.nextLine();
            
            for (ReportData p : product) {
                if
           (p.getProductCode().equalsIgnoreCase(code)){
                    System.out.println("product Found");
                    System.out.println("Code: "+ p.getProductCode());
                    System.out.println("Name: "+ p.getProductName());
                    System.out.println("Category: "+ p.getCategory());
                    System.out.println("Warranty: "+ p.getWarranty());
                    System.out.println("Price: "+ p.getPrice());
                    System.out.println("Stock: " + p.getStock());
                                  return;
                                  
                }
            }
        System.out.println("Product cannot be located.");
        }
        
        public void updateProduct(){
            input.nextLine();
            System.out.print("Enter the Product code to update: ");
            String code = input.nextLine();
           for (ReportData p : product){
               if
            (p.getProductCode().equalsIgnoreCase(code)){
                   System.out.print("New Warranty (1 = 6 Months, Othre = 2 Years):");
                   int w = input.nextInt();
                   input.nextLine();
                   if (w == 1){
                       p.setWarranty("6 Months");
                   }
                   System.out.print("New price: ");
                   p.setPrice(input.nextDouble());
                   System.out.print("New stock Quantity:");
                   System.out.println("Product update successfully");
                   return;
               }
           }
           System.out.println("Product cannot be located.");
        }
        
        public void deleteProduct(){
            input.nextLine();
            System.out.print("Enter Product code to delete:");
            String code = input.nextLine();
             for (int i = 0; i < product.size(); i++){
                 if
       (product.get(i).getProductCode().equalsIgnoreCase(code)){
                 System.out.print("Confirm delete? (Y/N");
                 String answer = input.nextLine();
                 if (answer.equalsIgnoreCase("Y")){
                     product.remove(i);
                     System.out.println("Product deleted successfully.");
                 }else{
                     System.out.println("Delete cancelled");
                 }
                 return;
             }
             }
            System.out.println("Product cannot e lacated.");
        }
        public void printReport(){
            if (product.isEmpty()){
                System.out.println("No products available.");
                return;
            }
            System.out.println("== PRODUCT Report==");
            for (ReportData p : product){
                System.out.println("Code: " + p.getProductCode());
                System.out.println("Name: " + p.getProductName());
                System.out.println("Category: " + p.getCategory());
                System.out.println("Warranty: " + p.getWarranty());
                System.out.println("Price: " + p.getPrice());
                System.out.println("Stock: " + p.getStock());
                System.out.println("-----------");
                
            }
        }
        public void exitApplication(){
            System.out.println("Thank you for using Extreme IT Products.");
    
                
        
        
        
        
        

                
    }
        }

    
    
    

