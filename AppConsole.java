import java.util.ArrayList;
import java.util.Scanner;

public class AppConsole {
    private static ArrayList<Category> categories = new ArrayList<>();
    private static Order order = new Order();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        setupCategories();
        showMenu();
    }

    private static void setupCategories() {
        Category pizzas = new Category("PIZZAS ITALIENNES");
        pizzas.addItem("Pizza Margherita", 40);
        pizzas.addItem("Pizza 4 Fromages", 55);
        pizzas.addItem("Pizza Végétarienne", 45);
        pizzas.addItem("Pizza Viande hachée", 50);

        Category burgers = new Category("BURGERS AMÉRICAINS");
        burgers.addItem("Burger Classique", 35);
        burgers.addItem("Cheese Burger", 40);
        burgers.addItem("Chicken Burger", 38);

        Category boissons = new Category("BOISSONS");
        boissons.addItem("Coca-Cola", 10);
        boissons.addItem("Jus d’orange", 15);
        boissons.addItem("Café", 12);
        boissons.addItem("Thé", 8);

        Category maroc = new Category("PLATS MAROCAINS");
        maroc.addItem("Couscous", 60);
        maroc.addItem("Tajine poulet", 55);
        maroc.addItem("Tajine viande", 70);
        maroc.addItem("Harira", 15);

        Category france = new Category("PLATS FRANÇAIS");
        france.addItem("Quiche Lorraine", 50);
        france.addItem("Ratatouille", 45);
        france.addItem("Boeuf Bourguignon", 70);

        categories.add(pizzas);
        categories.add(burgers);
        categories.add(boissons);
        categories.add(maroc);
        categories.add(france);
    }

    private static void showMenu() {
        while (true) {
            System.out.println("\n===== MENU PRINCIPAL =====");
            for (int i = 0; i < categories.size(); i++) {
                System.out.println((i + 1) + ". " + categories.get(i).getName());
            }
            System.out.println("0. Afficher facture et quitter");

            System.out.print("Choisissez une catégorie: ");
            int catChoice = scanner.nextInt();
            scanner.nextLine();

            if (catChoice == 0) {
                showInvoice();
                System.out.println("Merci pour votre commande !");
                break;
            }

            if (catChoice < 1 || catChoice > categories.size()) {
                System.out.println("Choix invalide !");
                continue;
            }

            Category selectedCat = categories.get(catChoice - 1);
            showCategory(selectedCat);
        }
    }

    private static void showCategory(Category cat) {
        ArrayList<MenuItem> items = cat.getItems();

        while (true) {
            System.out.println("\n--- " + cat.getName() + " ---");
            for (int j = 0; j < items.size(); j++) {
                MenuItem item = items.get(j);
                System.out.println((j + 1) + ". " + item.getName() + " - " + item.getPrice() + " DH");
            }
            System.out.println("0. Retour au menu principal");

            System.out.print("Choisissez un plat: ");
            int itemChoice = scanner.nextInt();
            scanner.nextLine();

            if (itemChoice == 0) return;

            if (itemChoice < 1 || itemChoice > items.size()) {
                System.out.println("Choix invalide !");
                continue;
            }

            MenuItem selectedItem = items.get(itemChoice - 1);
            order.addItem(selectedItem);
            System.out.println(selectedItem.getName() + " ajouté à la commande !");

            showInvoicePartial();
        }
    }

    private static void showInvoicePartial() {
        if (order.getItems().isEmpty()) return;

        StringBuilder invoice = new StringBuilder();
        invoice.append("\n--- Votre commande actuelle ---\n");

        for (MenuItem item : order.getItems()) {
            invoice.append(String.format("%-25s %6.2f DH\n", item.getName(), item.getPrice()));
        }

        invoice.append("------------------------------\n");
        invoice.append(String.format("TOTAL ACTUEL: %20.2f DH\n", order.getTotal()));
        invoice.append("------------------------------\n");

        System.out.println(invoice.toString());
    }

    private static void showInvoice() {
        if (order.getItems().isEmpty()) {
            System.out.println("Aucune commande pour le moment !");
            return;
        }

        StringBuilder invoice = new StringBuilder();
        invoice.append("\n===== FACTURE FINALE =====\n");

        for (MenuItem item : order.getItems()) {
            invoice.append(String.format("%-25s %6.2f DH\n", item.getName(), item.getPrice()));
        }

        invoice.append("------------------------------\n");
        invoice.append(String.format("TOTAL FINAL: %22.2f DH\n", order.getTotal()));
        invoice.append("==============================\n");

        System.out.println(invoice.toString());
    }
}