package com.tss.homework.assign1;

import java.util.Scanner;

public class SmartCityBiller {
    private static final Scanner inputTaker = new Scanner(System.in);

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";

    //Electricity Part
    private static int ElectricityUnitInputTaker(){
        int unitsConsumed;

        //taking positive input
        while(true){
            System.out.print("Enter Units Consumed: ");
            unitsConsumed = inputTaker.nextInt();
            if(unitsConsumed < 0){
                System.out.println(ANSI_RED + "Negative numbers are not allowed." + ANSI_RESET);
            }
            else{
                break;
            }
        }

        return unitsConsumed;
    }
    private static void ElectricityBillDisplayer(String ConnectionType, int unitsConsumed, int totalUnitCost, int fixedCharge, String extraOrRebate, float extraCharge, float totalBill){

        System.out.println(ANSI_GREEN + "Bill Generated.\n" +
                "Connection Type: " + ConnectionType + " Connection\n" +
                "Units: " + unitsConsumed + "\n" +
                "Energy Charge: " + totalUnitCost + "\n" +
                "Fixed Charge: " + fixedCharge + "\n" +
                extraOrRebate + ": " + extraCharge + "\n" +
                "Total Bill: " + totalBill + ANSI_RESET);
    }
    private static void ElectricityDomesticBillGenerator(){
        int unitsConsumed = ElectricityUnitInputTaker();

        int perUnitCost;

        if(unitsConsumed <= 100){
            perUnitCost = 2;
        }
        else if(unitsConsumed <= 300){
            perUnitCost = 3;
        }
        else{
            perUnitCost = 5;
        }

        int totalUnitCost = perUnitCost * unitsConsumed;
        int fixedCharge = 50;

        float totalBill = fixedCharge + totalUnitCost;
        int upperLimit = 2000;

        float surcharge = 0.1f;
        float extraCharge = 0f;
        if(totalBill > upperLimit){
            extraCharge = totalBill * (surcharge);
            totalBill *= (1f+surcharge);
        }

        ElectricityBillDisplayer("Domestic", unitsConsumed, totalUnitCost, fixedCharge, "Extra", extraCharge, totalBill);
    }
    private static void ElectricityCommercialBillGenerator() {
        int unitsConsumed = ElectricityUnitInputTaker();

        int perUnitCost;

        if(unitsConsumed <= 200){
            perUnitCost = 5;
        }
        else if(unitsConsumed <= 500){
            perUnitCost = 7;
        }
        else{
            perUnitCost = 10;
        }

        int totalUnitCost = perUnitCost * unitsConsumed;
        int fixedCharge = 150;

        float totalBill = fixedCharge + totalUnitCost;

        float extraCharge = 0f;

        ElectricityBillDisplayer("Commercial", unitsConsumed, totalUnitCost, fixedCharge, "Extra", extraCharge, totalBill);
    }
    private static void ElectricityIndustrialBillGenerator(){
        int unitsConsumed = ElectricityUnitInputTaker();

        int perUnitCost = 12;

        int totalUnitCost = perUnitCost * unitsConsumed;
        int fixedCharge = 500;

        float totalBill = fixedCharge + totalUnitCost;
        int upperLimit = 1000;

        float rebatePercent = 0.15f;
        float rebateAmount = 0f;

        if(unitsConsumed > upperLimit){
            rebateAmount = totalBill * (rebatePercent);
            totalBill *= (1f-rebatePercent);
        }
        ElectricityBillDisplayer("Industrial", unitsConsumed, totalUnitCost, fixedCharge, "Rebate", rebateAmount, totalBill);
    }
    private static void ElectricityBillHandling(){
        while(true) {
            System.out.print("""
                    \nElectricity Service:
                    Sub Menu:
                    1. Domestic Connection
                    2. Commercial Connection
                    3. Industrial Connection
                    4. Back
                    Enter Your Choice:""");

            int desiredOption = inputTaker.nextInt();

            switch (desiredOption) {
                case 1:
                    ElectricityDomesticBillGenerator();
                    break;

                case 2:
                    ElectricityCommercialBillGenerator();
                    break;

                case 3:
                    ElectricityIndustrialBillGenerator();
                    break;

                case 4:
                    return;

                default:
                    System.out.println(ANSI_RED + "Invalid Choice !\n" + ANSI_RESET);
            }
        }
    }

    //Water Service Part
    private static void GeneralWaterServiceBillGenerator(String entityName, int perEntityCost){
        int numberOfEntities;

        //taking positive input
        while(true){
            System.out.print("Enter Number of " + entityName + ": ");
            numberOfEntities = inputTaker.nextInt();
            if(numberOfEntities < 0){
                System.out.println(ANSI_RED + "Negative numbers are not allowed." + ANSI_RESET);
            }
            else{
                break;
            }
        }

        float totalBill= perEntityCost * numberOfEntities;

        int upperLimit = 3000;

        float taxPercent = 0.08f;
        float extraCharge = 0f;
        if(totalBill > upperLimit){
            extraCharge = totalBill * (taxPercent);
            totalBill *= (1f+taxPercent);
        }

        System.out.println(ANSI_GREEN + "Bill Generated.\n" +
                entityName+ "s: " + numberOfEntities + "\n" +
                "Per " + entityName + " Cost: " + perEntityCost + "\n" +
                "Tax: " + extraCharge + "\n" +
                "Total Bill: " + totalBill + ANSI_RESET);
    }
    private static void WaterServiceBillHandling(){
        while(true){

            System.out.print("""
                    \nWater Service:
                    Sub Menu:
                    1. Residential
                    2. Society
                    3. Factory
                    4. Back
                    Enter Your Choice:""");

            int desiredOption = inputTaker.nextInt();

            switch (desiredOption) {
                case 1:
                    GeneralWaterServiceBillGenerator("Person", 30);
                    break;

                case 2:
                    GeneralWaterServiceBillGenerator("Tap", 25);
                    break;

                case 3:
                    GeneralWaterServiceBillGenerator("Machine", 100);
                    break;

                case 4:
                    return;

                default:
                    System.out.println(ANSI_RED + "Invalid Choice !\n" + ANSI_RESET);
            }
        }
    }

    //Internet Service Part
    private static void GeneralInternetBillGenerator(String plan, int oneMonthAmount, int threeMonthAmount, int sixMonthAmount){
        int durationOfPlan;

        //taking positive input
        while(true){
            System.out.print("Enter Duration of Plan (1 / 3 / 6): ");
            durationOfPlan = inputTaker.nextInt();

            if(durationOfPlan == 1 || durationOfPlan == 3 || durationOfPlan == 6){
                break;
            }
            else{
                System.out.println(ANSI_RED + "Please Enter a Valid Duration." + ANSI_RESET);
            }
        }

        float planCost;

        if(durationOfPlan == 1){
            planCost = oneMonthAmount;
        }
        else if(durationOfPlan == 3){
            planCost = threeMonthAmount;
        }
        else{
            planCost = sixMonthAmount;
        }

        float totalBill = planCost;

        float discountPercent = 0.05f;
        float discountAmount = 0f;
        if(durationOfPlan == 6){
            discountAmount = totalBill * (discountPercent);
            totalBill *= (1f - discountPercent);
        }

        System.out.println(ANSI_GREEN + "Bill Generated.\n" +
                "Plan: " + plan + "\n" +
                "Plan Duration: " + durationOfPlan + "\n" +
                "Plan Cost: " + planCost + "\n" +
                "Discount: " + discountAmount + "\n" +
                "Total Bill: " + totalBill + ANSI_RESET);
    }
    private static void InternetServiceBillHandling(){
        while(true){

            System.out.print("""
                    \nInternet Service:
                    Sub Menu:
                    1. Student Plan
                    2. Home Plan
                    3. Business Plan
                    4. Back
                    Enter Your Choice:""");

            int desiredOption = inputTaker.nextInt();

            switch (desiredOption) {
                case 1:
                    GeneralInternetBillGenerator("Student", 299, 799, 1499);
                    break;

                case 2:
                    GeneralInternetBillGenerator("Home", 499, 1399, 2699);
                    break;

                case 3:
                    GeneralInternetBillGenerator("Business", 999, 2799, 5499);
                    break;

                case 4:
                    return;

                default:
                    System.out.println(ANSI_RED + "Invalid Choice !\n" + ANSI_RESET);
            }
        }
    }
    public static void main(String[] args) {
        int[] ans = {1,2};
        System.out.println(ans);
        while(true){
            System.out.print("""
                    \n----------------------
                    Main Menu:
                    1. Electricity Service
                    2. Water Service
                    3. Internet Service
                    4. Exit
                    Enter Your Choice:""");

            int desiredOption = inputTaker.nextInt();

            switch (desiredOption) {
                case 1:
                    ElectricityBillHandling();
                    break;

                case 2:
                    WaterServiceBillHandling();
                    break;

                case 3:
                    InternetServiceBillHandling();
                    break;

                case 4:
                    return;

                default:
                    System.out.println(ANSI_RED + "Invalid Choice !\n" + ANSI_RESET);
            }
        }
    }
}
