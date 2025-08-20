/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifstatementlab;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class IfStatementLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
               
        Scanner input=new Scanner(System.in);
            System.out.println("Problem #1.");
            System.out.println("Please enter your age.");
                int Age=input.nextInt(); //integer ni since mao mana ang gipangayo
                    
                    if (Age<13) {
                        System.out.println("You are a child.");
                    }   else if (Age<=19) { //This states nga kung ang age is less than or equal to 19, mag print sya ug You are a teenager.
                        System.out.println("You are a teenager.");
                        }
                    else {
                        System.out.println("You are an adult.");
                    }
                    
            System.out.println("Problem #2.");
            System.out.println("What is today's temperature in Celsius?");
                double temp=input.nextDouble(); //double pud ni kay mao ang gipangayo
                
                    if (temp<0) {
                        System.out.println("Freezing point.");
                    }   else if (temp<=25) { //If temp is less than or equal to 25, mag print syag Normal Weather.
                        System.out.println("Normal weather.");
                        }
                    else {
                        System.out.println("Hot weather.");
                    }
            
            System.out.println("Problem #3.");
            System.out.println("Enter your test score.");
                int score=input.nextInt(); //same as prob 1
                
                    if (score<75) {
                        System.out.println("Needs improvement.");
                    }   else if (score<=89) { // Ang range ani is 75-89 since equal to or less than 89 man then satong if statement kay naay less than 75.
                        System.out.println("Good.");
                        }
                    else {
                        System.out.println("Excellent.");
                    }
                    
            System.out.println("Problem #4.");
            System.out.println("Enter the radius of a circle.");
                double radius=input.nextDouble(); //same as prob 2
                
                    double area=Math.PI * Math.pow(radius,2); //kani kay gigamit nako ang given sa worksheet which is pi times radius^2
                    double circumference=2*Math.PI*radius; //same pud diri 2 times pi times radius
                System.out.println("The area is " + area + ".");
                System.out.println("The circumference is " + circumference + ".");
                
                    if (radius<=0) {
                        System.out.println("Invalid radius.");
                    }
                  
            System.out.println("Problem #5.");
            System.out.println("Enter an integer.");
                int integer=input.nextInt();
                
                    if (integer%2==0) { //kani kay gigamitan nakog %, which is a modulus operator and ang output niya is ang remainder.
                        System.out.println(integer + " is an even number."); //This also states nga if walay remainder kay even sya.
                    }   else { // This states nga if naa puy remainder which is 1, odd sya kay dili man sya divisible by 2 kay naay mabilin 1.
                        System.out.println(integer + " is an odd number.");
                        }
                    
    }
    
}

