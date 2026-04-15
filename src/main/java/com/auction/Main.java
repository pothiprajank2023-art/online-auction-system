package com.auction;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BidService service = new BidService();

        System.out.print("Enter number of bids: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            System.out.print("Enter bidder name: ");
            String name = sc.next();

            System.out.print("Enter bid amount: ");
            double amount = sc.nextDouble();

            service.placeBid(new Bid(name, amount));
        }

        Bid highest = service.getHighestBid();
        System.out.println("Highest Bidder: " + highest.name);
        System.out.println("Amount: " + highest.amount);

        sc.close();
    }
}