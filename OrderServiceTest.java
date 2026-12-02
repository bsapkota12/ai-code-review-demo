package com.company.order;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderServiceTest {
    private OrderService orderService;

    @Test
    void findOrderSummary_blankId_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> orderService.findOrderSummary(" "));
    }
}
