/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pragyadhital
 */
public class StudentModel
{
   private String lmuId;
   private String fullName;
   private String program;
   private String contact;
   private int age;
   
   public StudentModel(String lmuId, String fullName, String program, String contact, int age)
   {
       this.lmuId = lmuId;
       this.fullName = fullName;
       this.program = program;
       this.contact = contact;
       this.age = age;
   }
   
   public String getlmuId()
   {
       return lmuId;
   }
   public String getfullName()
   {
       return fullName;
   }
   public String getprogram()
   {
       return program;
   }
   public String getcontact()
   {
       return contact;
   }
   public int getage()
   {
       return age;
   }
   
   public void setlmuId(String lmuId)
   {
       this.lmuId = lmuId;
   }
   public void setfullName(String fullName)
   {
       this.fullName = fullName;
   }
   public void setprogram(String program)
   {
       this.program = program;
   }
   public void setcontact(String contact)
   {
       this.contact = contact;
   }
   public void setage( int age)
   {
       this.age = age;
   }

}
