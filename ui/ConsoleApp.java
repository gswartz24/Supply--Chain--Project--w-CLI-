package com.portfolio.scm.ui;

import com.portfolio.scm.model.*;
import com.portfolio.scm.service.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;




public class ConsoleApp {
    private final VendorService vendorService;
    private final SelectionServices selectionServices;
    private final Scanner sc;

    public ConsoleApp() {
        this.vendorService = new VendorService();
        this.selectionServices = new SelectionServices();
        this.sc = new Scanner(System.in);
    }



    public void run() {
        System.out.println("=== SupplyChainPro (CLI) ===");

        // 1) Create vendors from user input
        int vendorCount = readInt("How many vendors? ");
        List<Vendor> vendors = new ArrayList<>();

        for (int i = 0; i < vendorCount; i++) {
            System.out.println("\nVendor #" + (i + 1));
            String name = readLine("Name: ");
            double rating = readDouble("Rating (0-5): ");
            vendors.add(vendorService.createVendor(name, rating));
        }

        System.out.println("\nVendors created:");
        for (Vendor v : vendorService.listVendors()) {
            System.out.println(" - " + v.getId() + " " + v.getName() + " rating=" + v.getRating());
        }

        // 2) Order + Quotes
        String orderId = readLine("\nOrder ID (ex: PO-1001): ");

        for (Vendor v : vendors) {
            System.out.println("\n--- Quote for vendor: " + v.getName() + " (" + v.getId() + ") ---");
            int leadDays = readInt("Lead days: ");
            int itemCount = readInt("How many items in this quote? ");

            List<QuotedItem> items = new ArrayList<>();
            for (int j = 0; j < itemCount; j++) {
                System.out.println("Item #" + (j + 1));
                String component = readLine("  Component name: ");
                String spec = readLine("  Spec (ex: A36): ");
                int qty = readInt("  Quantity: ");
                long unitCents = readMoneyCents("  Unit price (in dollars, ex 12.50): ");
                boolean matches = readYesNo("  Matches spec? (y/n): ");

                items.add(new QuotedItem(component, spec, qty, unitCents, matches));
            }

            vendorService.submitQuote(orderId, v.getId(), leadDays, items);
        }

        // 3) Pick best quote
        List<Quote> quotes = vendorService.getQuotesForOrder(orderId);
        Quote best = selectionServices.chooseBestQuote(quotes);

        System.out.println("\n=== Best quote selected ===");
        System.out.println(best);

        System.out.println("\nDone.");
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number (ex: 4.5).");
            }
        }
    }

    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Type y or n.");
        }
    }

    private long readMoneyCents(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                double dollars = Double.parseDouble(s);
                return Math.round(dollars * 100.0);
            } catch (NumberFormatException e) {
                System.out.println("Enter money like 12.50");
            }
        }
    }
}
