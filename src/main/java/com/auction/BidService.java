package com.auction;

import java.util.*;

public class BidService {
    List<Bid> bids = new ArrayList<>();

    public void placeBid(Bid b) {
        if (b.amount <= 0) throw new IllegalArgumentException();
        bids.add(b);
    }

    public Bid getHighestBid() {
        return bids.stream().max((a,b)->Double.compare(a.amount,b.amount)).orElse(null);
    }
}