/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package methodseeeeeee;


import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class Methodseeeeeee {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String number1= JOptionPane.showInputDialog("Input no 1");
         String number2= JOptionPane.showInputDialog("Input no 2");
          String number3= JOptionPane.showInputDialog("Input no 3");
        int no1 = Integer.parseInt(number1);
         int no2 = Integer.parseInt(number2);
          int no3 = Integer.parseInt(number3);
         int numb = numbers(no1,no2,no3);
         int maxi = reee(no1,no2,no3);
        System.out.println("the smallest number is " + numb);
        System.out.println("The largest number is" + maxi);
 moo();
 multi(no1,no2,no3);
      
}
    public static int numbers (int x, int y , int z){
  
    return Math.min(Math.min(x, y), z);
    
    }
   
    
    public static void moo(){
        for (int i = 0; i < 10; i++) {
            System.out.println("**********");
        }
    }
        
   
public static int reee(int d, int c, int e){
      return Math.max( Math.max(d , c) ,e);
       
       
   }
    
    
    public static void multi (int a,int b, int c){
        System.out.println(a*b*c);   
}
    
    public static void randnum (){
    
    char a = ' ';    
    
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
    
    
/*int min = 1;
  int max = 10;
  int number = getRandomNumber(min, max);
  System.out.println(number);
 }
 public static int getRandomNumber(int min, int max)
 {
  int low = (int)(Math.random()*max/min);
          return low;
 }*/
 
 
 
 
 