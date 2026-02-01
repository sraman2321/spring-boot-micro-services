package com.rs.users;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TrickedMindTests {

    @Test
    void testZeroOccurrenceNumber() {

        int number = 1001;

        long zeroCount = String.valueOf(number)
                .chars()
                .filter(ch -> ch == '0')
                .count();


        Assertions.assertEquals(2, zeroCount);


    }

}
