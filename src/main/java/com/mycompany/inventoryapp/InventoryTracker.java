/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventoryapp;

/**
 *
 * @author husam
 */
public class InventoryTracker {

    public static void main(String[] args) {
        System.out.println("Inventory Tracker System");
    }

    public void checkStockLevel(String itemName, int quantity) {
        System.out.println("Checking stock for: " + itemName);
        System.out.println("Available quantity: " + quantity);
    }
    
    public void alertLowStock(String itemName, int quantity) {
    if (quantity < 5) {
        System.out.println("Alert: Low stock for " + itemName);
    } else {
        System.out.println(itemName + " stock level is sufficient.");
    }
}
}