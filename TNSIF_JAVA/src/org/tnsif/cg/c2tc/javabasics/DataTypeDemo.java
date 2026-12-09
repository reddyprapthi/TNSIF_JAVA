
package org.tnsif.cg.c2tc.javabasics;

// Food delivery
public class DataTypeDemo {

    public static void main(String[] args) {

        // Primitive datatypes
        int orderId = 101;
        double price = 299.99;
        boolean isDelivered = false;
        char rating = 'A';
        float deliveryDistance = 5.3f;
        long deliveryBoyMobile = 9876534545L;
        byte deliverTime = 45;
        short restaurantID = 12;

        // Non-Primitive datatypes
        String customerName = "Anjali";
        String[] foodItems = {"Burger", "Fries", "Juice"};

        System.out.println("Order Summary");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Order ID: " + orderId);
        System.out.println("Restaurant ID: " + restaurantID);
        System.out.println("Delivery Boy Contact: " + deliveryBoyMobile);

        System.out.println("Food Items:");
        for (String item : foodItems) {
            System.out.println(" - " + item);
        }

        System.out.println("Total Price: " + price);
        System.out.println("Delivery Distance: " + deliveryDistance);
        System.out.println("Expected Time: " + deliverTime);
        System.out.println("Is Delivered: " + isDelivered);
        System.out.println("Rating: " + rating);
    }
}

