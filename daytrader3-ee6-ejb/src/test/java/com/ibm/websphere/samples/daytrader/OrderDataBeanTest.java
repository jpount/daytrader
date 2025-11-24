/**
 * Test suite for OrderDataBean (JPA Entity)
 *
 * Tests preserve EXISTING entity behavior - field mappings, relationships, validations.
 * NO production code modifications!
 *
 * Generated: 2025-11-20
 */
package com.ibm.websphere.samples.daytrader;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("OrderDataBean - JPA Entity Tests")
class OrderDataBeanTest {

    private OrderDataBean order;

    @BeforeEach
    void setUp() {
        order = new OrderDataBean();
    }

    // ========== Field/Property Tests ==========

    @Test
    @DisplayName("orderID - Set and get - Returns same value")
    void testOrderID_SetAndGet() {
        // Test EXISTING field behavior
        Integer expectedID = 12345;

        order.setOrderID(expectedID);
        Integer actualID = order.getOrderID();

        assertEquals(expectedID, actualID, "OrderID should match set value");
    }

    @Test
    @DisplayName("orderType - Set buy - Returns buy")
    void testOrderType_SetBuy() {
        // Test existing order type handling
        order.setOrderType("buy");

        assertEquals("buy", order.getOrderType());
    }

    @Test
    @DisplayName("orderType - Set sell - Returns sell")
    void testOrderType_SetSell() {
        order.setOrderType("sell");

        assertEquals("sell", order.getOrderType());
    }

    @Test
    @DisplayName("orderStatus - Set open - Returns open")
    void testOrderStatus_SetOpen() {
        // Test existing status values
        order.setOrderStatus("open");

        assertEquals("open", order.getOrderStatus());
    }

    @Test
    @DisplayName("orderStatus - Various statuses - All work")
    void testOrderStatus_VariousStatuses() {
        // Test all existing status values used in code
        String[] statuses = {"open", "processing", "completed", "closed", "cancelled"};

        for (String status : statuses) {
            order.setOrderStatus(status);
            assertEquals(status, order.getOrderStatus());
        }
    }

    @Test
    @DisplayName("quantity - Set positive value - Returns value")
    void testQuantity_PositiveValue() {
        double expectedQuantity = 100.0;

        order.setQuantity(expectedQuantity);

        assertEquals(expectedQuantity, order.getQuantity(), 0.001);
    }

    @Test
    @DisplayName("price - Set and get - Returns BigDecimal value")
    void testPrice_SetAndGet() {
        BigDecimal expectedPrice = new BigDecimal("150.50");

        order.setPrice(expectedPrice);

        assertEquals(expectedPrice, order.getPrice());
    }

    @Test
    @DisplayName("orderFee - Set standard fee - Returns fee")
    void testOrderFee_StandardFee() {
        // Test existing order fee handling
        BigDecimal fee = new BigDecimal("24.95");

        order.setOrderFee(fee);

        assertEquals(fee, order.getOrderFee());
    }

    @Test
    @DisplayName("openDate - Set date - Returns date")
    void testOpenDate_SetDate() {
        Date expectedDate = new Date();

        order.setOpenDate(expectedDate);

        assertEquals(expectedDate, order.getOpenDate());
    }

    @Test
    @DisplayName("completionDate - Set null initially - Returns null")
    void testCompletionDate_InitiallyNull() {
        // Test existing behavior - completion date is null for open orders
        assertNull(order.getCompletionDate(), "New order should have null completion date");
    }

    // ========== Relationship Tests ==========

    @Test
    @DisplayName("account - Set relationship - Returns account")
    void testAccount_SetRelationship() {
        // Test EXISTING @ManyToOne relationship
        AccountDataBean account = new AccountDataBean();
        account.setAccountID(1);

        order.setAccount(account);

        assertNotNull(order.getAccount());
        assertEquals(1, order.getAccount().getAccountID());
    }

    @Test
    @DisplayName("quote - Set relationship - Returns quote")
    void testQuote_SetRelationship() {
        // Test EXISTING @ManyToOne relationship
        QuoteDataBean quote = new QuoteDataBean();
        quote.setSymbol("IBM");

        order.setQuote(quote);

        assertNotNull(order.getQuote());
        assertEquals("IBM", order.getQuote().getSymbol());
    }

    @Test
    @DisplayName("holding - Set relationship - Returns holding")
    void testHolding_SetRelationship() {
        // Test EXISTING @OneToOne relationship
        HoldingDataBean holding = new HoldingDataBean();
        holding.setHoldingID(99);

        order.setHolding(holding);

        assertNotNull(order.getHolding());
        assertEquals(99, order.getHolding().getHoldingID());
    }

    // ========== Business Logic Tests ==========

    @Test
    @DisplayName("toString - Order with data - Returns formatted string")
    void testToString_WithData() {
        // Test EXISTING toString implementation
        order.setOrderID(123);
        order.setOrderType("buy");
        order.setOrderStatus("open");
        order.setQuantity(100.0);

        String result = order.toString();

        assertNotNull(result);
        assertTrue(result.contains("123") || result.contains("buy"), "toString should include order data");
    }

    @Test
    @DisplayName("Complete order data - Set all fields - All values preserved")
    void testCompleteOrderData_AllFields() {
        // Test EXISTING entity with complete data
        Integer orderID = 999;
        String orderType = "sell";
        String orderStatus = "completed";
        Date openDate = new Date();
        Date completionDate = new Date();
        double quantity = 250.0;
        BigDecimal price = new BigDecimal("175.25");
        BigDecimal orderFee = new BigDecimal("24.95");

        order.setOrderID(orderID);
        order.setOrderType(orderType);
        order.setOrderStatus(orderStatus);
        order.setOpenDate(openDate);
        order.setCompletionDate(completionDate);
        order.setQuantity(quantity);
        order.setPrice(price);
        order.setOrderFee(orderFee);

        // Assert all fields preserved
        assertEquals(orderID, order.getOrderID());
        assertEquals(orderType, order.getOrderType());
        assertEquals(orderStatus, order.getOrderStatus());
        assertEquals(openDate, order.getOpenDate());
        assertEquals(completionDate, order.getCompletionDate());
        assertEquals(quantity, order.getQuantity(), 0.001);
        assertEquals(price, order.getPrice());
        assertEquals(orderFee, order.getOrderFee());
    }

    @Test
    @DisplayName("New order - Default values - Has expected defaults")
    void testNewOrder_DefaultValues() {
        // Test EXISTING default state
        OrderDataBean newOrder = new OrderDataBean();

        assertNull(newOrder.getOrderID(), "New order should have null ID");
        assertNull(newOrder.getOrderType());
        assertNull(newOrder.getOrderStatus());
        assertEquals(0.0, newOrder.getQuantity(), 0.001, "Default quantity should be 0");
    }
}
