/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.unittestandgitdemo;
import javax.swing.JOptionPane;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class UnitTestAndGitDemo {
    
        
    public static void main(String[] args) {
    String [] Cities = {"Cape Town", "Johannesburg", "Port Elizabeth"};
    
    String[] Vehicle_Types = {"Car", "Motorbike"};
        
        Scanner sc = new Scanner(System.in);
        int [][] accidents = populateCity (Cities, Vehicle_Types, sc);
        //System.out.println("Please enter non-negative vehicle incident numbers");
        
        int [] cityTotals = calculateCityTotals(Cities, Vehicle_Types, accidents);
        
        String CityWithHighestInc = getHighCity(Cities, cityTotals);
        
        
        sc.close();
        
        printReport (accidents, cityTotals, CityWithHighestInc, Cities);
        
    }
    
    public static int[][] populateCity(String[] Cities, String[] Vehicle_Types, Scanner sc){
        int [][] accidents = new int [Cities.length] [Vehicle_Types.length];
        //populate 2D array
        for (int city = 0; city < Cities.length; city++){
            for (int v = 0; v < Vehicle_Types.length; v++){
                accidents[city][v] = readNonNegativeInt(sc, "Enter number of "
                        + Vehicle_Types[v]+ " accidents"+ Cities[city]);
            }
        } 
        return accidents;
    }
    
    public static int [] calculateCityTotals(String[] Cities, String[] Vehicle_Types, int [][] accidents){
        int [] cityTotals = new int [Cities.length];
        
        for (int city = 0; city < Cities.length; city++){
            int cityTotal = 0;
            for(int v = 0; v < Vehicle_Types.length; v++ ){
                cityTotal += accidents[city][v];
            }
            cityTotals[city] = cityTotal;
        }
        return cityTotals;
    }
    
    //The below is a helper method/function ==> Makes it easy to call from 
    //helper if you want to use in future
    public static int readNonNegativeInt(Scanner sc, String prompt){
        System.out.println(prompt);
        int val = 0;
        if (sc.hasNext()){
            val = sc.nextInt();
            return val;
        }else {
            System.out.println("Please enter a number");
            val = sc.nextInt();
        }
        return val = 0;
    }
    
    public static String getHighCity(String[] Cities, int[] cityTotals){
        int maxVal = 0;
        int maxValIndex = 0;
        for (int i = 0; i < cityTotals.length; i++){
            if (maxVal < cityTotals[i]){
                maxVal = cityTotals[i];
                
                maxValIndex = i;
            }
        }
        String CityWithHighestInc = Cities[maxValIndex];
        return CityWithHighestInc;        
    }
    
    public static int addEm(int a, int b){
        return a+b;
    }
    
    private static void printReport(int [][] accidents, int[] cityTotals, String highCity, String[] Cities){
        
        //System.out.println("%-15s, %10s, %12s"+ "City"+ "Car"+"Motorbike");//creatrion of header
        
        for (int city = 0; city < accidents.length; city++){
            
                System.out.print(Cities[city]+",");
                
            for (int v = 0; v < accidents[0].length; v++){
                
                int vehicleIncidents = accidents[city][v];
                
                System.out.print(accidents[city][v] + ",");
                
            }
            System.out.println("");
        }
        
        for (int city = 0; city < cityTotals.length;city++){
            System.out.println("The total for " + Cities[city] + ": " + cityTotals[city]);
        }
        System.out.println("The city with the heighest amount of incidents is: "+ highCity);
    }
}
