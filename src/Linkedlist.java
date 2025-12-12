/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pragyadhital
 */
import java.util.LinkedList;
public class Linkedlist 
{
   public static void main(String[]args)
   {
     LinkedList<String> brands = new LinkedList<String>();
     brands.add("Caliber");
     brands.add("Goldstar");
     brands.add("Faithworks");
     brands.add("Dulla");
     System.out.println("Brands: "+brands);
     brands.set(0,"Caliber");
     System.out.println("First brand in linkedlist: " + brands.get(0));
     brands.remove(2);
     System.out.println("Brands: "+brands);
     System.out.println("Total Brands: "+brands.size());
     brands.addFirst("LV");
     System.out.println("Brands: "+brands);
     brands.removeLast();
     System.out.println("Brands: "+brands);
   }
}
