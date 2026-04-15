package com.auction;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BidServiceTest {

    @Test
    void testBid() {
        BidService s = new BidService();
        s.placeBid(new Bid("A",100));
        assertEquals(100, s.getHighestBid().amount);
    }
}