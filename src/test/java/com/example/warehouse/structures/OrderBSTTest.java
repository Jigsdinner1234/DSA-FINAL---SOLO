package com.example.warehouse.structures;

import static org.junit.jupiter.api.Assertions.*;

import com.example.warehouse.model.Customer;
import com.example.warehouse.model.CustomerOrder;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class OrderBSTTest {
    private CustomerOrder order(int priority) {
        return new CustomerOrder(LocalDate.of(2026, 1, 1), priority,
                new Customer("Test Customer", "test@example.com"));
    }

    @Test
    void inorderReturnsSortedPrioritiesAndKeepsDuplicates() {
        OrderBST tree = new OrderBST();
        tree.insert(order(7));
        tree.insert(order(3));
        tree.insert(order(7));
        tree.insert(order(1));

        assertEquals(List.of(1, 3, 7, 7),
                tree.inorder().stream().map(CustomerOrder::getPriorityLevel).toList());
    }

    @Test
    void highestAndLowestFollowRightmostAndLeftmostNodes() {
        OrderBST tree = new OrderBST();
        tree.insert(order(5));
        tree.insert(order(2));
        tree.insert(order(9));

        assertEquals(9, tree.findHighest().getPriorityLevel());
        assertEquals(2, tree.findLowest().getPriorityLevel());
    }

    @Test
    void emptyTreeHasNoHighestOrLowestOrder() {
        OrderBST tree = new OrderBST();

        assertNull(tree.findHighest());
        assertNull(tree.findLowest());
        assertTrue(tree.inorder().isEmpty());
    }
}
