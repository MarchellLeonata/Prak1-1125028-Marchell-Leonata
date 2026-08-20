
package prak1.marchell.leonata;

public class App {
    public static class Menu{
        String nama;
        double price;
        String category;
        static int totalMenu = 0;
    

    public Menu(String nama, double price, String category){
        this.nama = nama;
        this.price = price;
        this.category = category;

        totalMenu++;
    }


    public void showMenu(){
        System.out.println("Nama: " + nama);
        System.out.println("Price: " + (int) price);
        System.out.println("Category: " + category);
        
        System.out.println();
    }

    public double discount(double percentage){
        return price - (price * percentage / 100);
    }

    public void changePrice(double newPrice){
        price = newPrice;
    }
}

public static void main(String[] args) {
    
    Menu espresso = new Menu("Espresso", 20000, "Beverage");
    Menu croissant = new Menu("Croissant", 25000, "Food");
    Menu matcha = new Menu("Matcha", 22000, "Beverage");
    Menu sandwich = new Menu("Sandwich", 30000, "Food");

    System.out.println("Cafe Menu");
    espresso.showMenu();
    croissant.showMenu();
    matcha.showMenu();
    sandwich.showMenu();

    System.out.println("After Update");

    System.out.println("Diskon 10%");
    System.out.println("Espresso");
    System.out.println();

    System.out.println("Original Price: " + (int) espresso.price);
    System.out.println("Diskon 10%: " + espresso.discount(10));
    System.out.println();
   
    croissant.changePrice(28000);
    System.out.println("Croissant");
    System.out.println("New Price: " + (int) croissant.price);
    System.out.println();

    System.out.println("Total Menu: " + Menu.totalMenu);
}
}