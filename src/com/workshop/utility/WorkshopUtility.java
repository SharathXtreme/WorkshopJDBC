package com.workshop.utility;

import java.util.Scanner;

import com.workshop.service.WorkshopService;
import com.workshop.service.WorkshopServiceImpl;

public class WorkshopUtility {

    private static WorkshopService workshopService = new WorkshopServiceImpl();

    
    public static void showWorkshopReport(int workshopId) {
        workshopService.getWorkshopReport(workshopId);
    }

    
    public static void main(String[] args) {
    	Scanner scanner= new Scanner(System.in);
        int workshopId  = scanner.nextInt();
        System.out.println("Fetching report for Workshop ID: " + workshopId + "\n");
        showWorkshopReport(workshopId);
    }
}
