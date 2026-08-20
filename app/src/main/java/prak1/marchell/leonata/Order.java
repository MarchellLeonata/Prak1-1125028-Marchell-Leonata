package prak1.marchell.leonata;

import prak1.marchell.leonata.App.Menu;

public class Order {
    String orderId;
    String customerName;
    Menu menu;
    int quantity;

    public Order(String orderId, String customerName, Menu menu, int quantity){
        this.orderId = orderId;
        this.customerName = customerName;
        this.menu = menu;
        this.quantity = quantity;
    }

    public double calculateTotal(){
        return menu.price * quantity;
    }

    public void showOrder(){
        System.out.println("Order Detail");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Menu: " + menu.nama);
        System.out.println("Price : " + (int) menu.price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bayar: " + (int) calculateTotal());
    }
}
