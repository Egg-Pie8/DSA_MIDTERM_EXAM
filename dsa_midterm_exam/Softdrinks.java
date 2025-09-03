/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Softdrinks {
     public String name;
     public String flavor;
      public double size;
     public double price;

    public Softdrinks(String name, String flavor,double size, double price) {
        this.name = name;
        this.flavor = flavor;
        this.price = price;
        this.size = size;
        
        
    }
    
    public Softdrinks(){ 
        
    }
    
    @Override
    public String toString(){
        String info = String.format(
             "NAME: %-15s  SIZE: %-15s \t PRICE: %.2f",
                name, size, price
        );
        return info;
    }
    
}

