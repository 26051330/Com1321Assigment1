
package com1321assigment1;
public class Com1321Assigment1 {

    public static void main(String[] args) {
        Products product = new Products();
       int choice;
       
       do {
           product.displayMenu();
           choice = product.getMenuChoice();
           
           switch (choice){
               case 1:
                   product.captureProduct();
                break;
               case 2:
                   product.searchProduct();
                break;
               case 3:
                   product.updateProduct();
                 break;
               case 4:
                   product.deleteProduct();
                 break;
               case 5:
                   product.printReport();
               case 6:
                   product.exitApplication();
                break;
                
               default:
                   System.out.println("Invalid menu option.");
        }
    }while (choice !=6);
       
    
}
}