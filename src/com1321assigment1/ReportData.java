/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com1321assigment1;

/**
 *
 * @author User
 */
public class ReportData {
    
    private String productCode;
    private String productName;
    private String category;
    private String warranty;
    private double price;
    private int stock;
    
   public ReportData(String productCode, String
           productName, String category, String
             warranty, double price, int stock){
       
       this.productCode = productCode;
       this.productName = productName;
       this.category = category;
       this.warranty = warranty;
       this.price = price;
       this.stock = stock;
   }
     public String getProductCode(){
         return productCode;
     }
     public String getProductName(){
         return productName;
     }
     public String getCategory(){
         return category;
     }
     public String getWarranty(){
         return warranty;
     }
     public double getPrice(){
         return price;
     }
     public int getStock(){
         return stock;
     }
     public void setProductCode(String productCode){
         this.productCode = productCode;
     }
     public void setProductName(String productName){
         this.productName = productName;
     }
     public void setCategory(String category){
         this.category = category;
     }
    public void setWarranty(String warranty){
        this.warranty = warranty;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public void setStock(int stock){
        this.stock = stock;
    }
}
