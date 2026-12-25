package com.conditionalstatements;

import java.util.Scanner;

// Online Shopping Billing System
public class Conditional8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double totalPrice = 0;
        String continueShopping;

        do {
            System.out.println("\n========== SHOPPING CATEGORIES ==========");
            System.out.println("1. Electronics");
            System.out.println("2. Clothing");
            System.out.println("3. Footwear");
            System.out.print("Select a category (1-3): ");

            String category = sc.nextLine().trim();

            switch (category) {

                case "1" -> {
                    double electronicsTotal = 0;
                    String addMore;

                    do {
                        System.out.println("\n========== ELECTRONICS ==========");
                        System.out.println("Mobile, Laptop, Headphones, Mouse, Keyboard");
                        System.out.println("Monitor, Charger, USB Cable, Smart Watch");
                        System.out.println("Power Bank, Tablet, WebCam, Television");
                        System.out.print("Enter product name: ");

                        String item = sc.nextLine().trim().toLowerCase();

                        switch (item) {
                            case "mobile" -> electronicsTotal += showPrice("Mobile", 25000);
                            case "laptop", "laptops" -> electronicsTotal += showPrice("Laptop", 50000);
                            case "headphones" -> electronicsTotal += showPrice("Headphones", 500);
                            case "mouse" -> electronicsTotal += showPrice("Mouse", 400);
                            case "keyboard" -> electronicsTotal += showPrice("Keyboard", 800);
                            case "monitor" -> electronicsTotal += showPrice("Monitor", 8000);
                            case "charger" -> electronicsTotal += showPrice("Charger", 1200);
                            case "usb cable" -> electronicsTotal += showPrice("USB Cable", 250);
                            case "smart watch" -> electronicsTotal += showPrice("Smart Watch", 4500);
                            case "power bank" -> electronicsTotal += showPrice("Power Bank", 2000);
                            case "tablet" -> electronicsTotal += showPrice("Tablet", 18000);
                            case "webcam" -> electronicsTotal += showPrice("WebCam", 1500);
                            case "television" -> electronicsTotal += showPrice("Television", 25000);
                            default -> System.out.println("Electronics item not available.");
                        }

                        System.out.print("Do you want to add more Electronics items? (Y/N): ");
                        addMore = sc.nextLine().trim();

                    } while (addMore.equalsIgnoreCase("y"));

                    System.out.println("Electronics Total: Rs. " + electronicsTotal);
                    totalPrice += electronicsTotal;
                }

                case "2" -> {
                    double clothingTotal = 0;
                    String addMore;

                    do {
                        System.out.println("\n========== CLOTHING ==========");
                        System.out.println("Shirts, T-Shirts, Jeans, Trousers, Shorts");
                        System.out.println("Jackets, Hoodies, Sweatshirts, Kurtas, Dresses");
                        System.out.println("Sarees, Skirts, Leggings, Sweaters, Blazers");
                        System.out.print("Enter product name: ");

                        String item = sc.nextLine().trim().toLowerCase();

                        switch (item) {
                            case "shirts", "shirt" -> clothingTotal += showPrice("Shirts", 600);
                            case "t-shirts", "t-shirt", "t shirts" -> clothingTotal += showPrice("T-Shirts", 400);
                            case "jeans" -> clothingTotal += showPrice("Jeans", 1200);
                            case "trousers" -> clothingTotal += showPrice("Trousers", 900);
                            case "shorts" -> clothingTotal += showPrice("Shorts", 500);
                            case "jackets" -> clothingTotal += showPrice("Jackets", 1800);
                            case "hoodies" -> clothingTotal += showPrice("Hoodies", 1000);
                            case "sweatshirts" -> clothingTotal += showPrice("Sweatshirts", 850);
                            case "kurtas" -> clothingTotal += showPrice("Kurtas", 750);
                            case "dresses" -> clothingTotal += showPrice("Dresses", 1500);
                            case "sarees" -> clothingTotal += showPrice("Sarees", 2000);
                            case "skirts" -> clothingTotal += showPrice("Skirts", 700);
                            case "leggings" -> clothingTotal += showPrice("Leggings", 350);
                            case "sweaters" -> clothingTotal += showPrice("Sweaters", 1100);
                            case "blazers" -> clothingTotal += showPrice("Blazers", 2500);
                            default -> System.out.println("Clothing item not available.");
                        }

                        System.out.print("Do you want to add more Clothing items? (Y/N): ");
                        addMore = sc.nextLine().trim();

                    } while (addMore.equalsIgnoreCase("y"));

                    System.out.println("Clothing Total: Rs. " + clothingTotal);
                    totalPrice += clothingTotal;
                }

                case "3" -> {
                    double footwearTotal = 0;
                    String addMore;

                    do {
                        System.out.println("\n========== FOOTWEAR ==========");
                        System.out.println("Shoes, Sneakers, Sandals, Slippers, Flip Flops");
                        System.out.println("Boots, Sports Shoes, Formal Shoes, Loafers, Heels");
                        System.out.println("Flats, Running Shoes, Walking Shoes, Crocs, School Shoes");
                        System.out.print("Enter product name: ");

                        String item = sc.nextLine().trim().toLowerCase();

                        switch (item) {
                            case "shoes" -> footwearTotal += showPrice("Shoes", 950);
                            case "sneakers" -> footwearTotal += showPrice("Sneakers", 1500);
                            case "sandals" -> footwearTotal += showPrice("Sandals", 600);
                            case "slippers" -> footwearTotal += showPrice("Slippers", 250);
                            case "flip flops", "flip-flops" -> footwearTotal += showPrice("Flip Flops", 200);
                            case "boots" -> footwearTotal += showPrice("Boots", 2200);
                            case "sports shoes" -> footwearTotal += showPrice("Sports Shoes", 1800);
                            case "formal shoes" -> footwearTotal += showPrice("Formal Shoes", 1200);
                            case "loafers" -> footwearTotal += showPrice("Loafers", 1300);
                            case "heels" -> footwearTotal += showPrice("Heels", 1100);
                            case "flats" -> footwearTotal += showPrice("Flats", 700);
                            case "running shoes" -> footwearTotal += showPrice("Running Shoes", 1600);
                            case "walking shoes" -> footwearTotal += showPrice("Walking Shoes", 1000);
                            case "crocs" -> footwearTotal += showPrice("Crocs", 900);
                            case "school shoes" -> footwearTotal += showPrice("School Shoes", 800);
                            default -> System.out.println("Footwear item not available.");
                        }

                        System.out.print("Do you want to add more Footwear items? (Y/N): ");
                        addMore = sc.nextLine().trim();

                    } while (addMore.equalsIgnoreCase("y"));

                    System.out.println("Footwear Total: Rs. " + footwearTotal);
                    totalPrice += footwearTotal;
                }

                default -> System.out.println("Invalid category. Please enter 1, 2, or 3.");
            }

            System.out.print("\nDo you want to continue shopping? (Y/N): ");
            continueShopping = sc.nextLine().trim();

        } while (continueShopping.equalsIgnoreCase("y"));

        System.out.println("\n========== FINAL BILL ==========");
        System.out.println("Final Total Price: Rs. " + totalPrice);
        System.out.println("Thank you for shopping!");

        sc.close();
    }

    // Displays the selected product price and returns that price.
    public static double showPrice(String productName, double price) {
        System.out.println(productName + " Price: Rs. " + price);
        return price;
    }
}
