package com.example.warehouse.structures;

import com.example.warehouse.model.CustomerOrder;
import java.util.ArrayList;
import java.util.List;

public class OrderBST {
    private OrderNode root;

    public void insert(CustomerOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        root = insertRecursive(root, order);
    }

    private OrderNode insertRecursive(OrderNode current, CustomerOrder order) {
        if (current == null) {
            return new OrderNode(order);
        }
        if (order.getPriorityLevel() < current.data.getPriorityLevel()) {
            current.left = insertRecursive(current.left, order);
        } else {
            current.right = insertRecursive(current.right, order);
        }
        return current;
    }

    public List<CustomerOrder> inorder() {
        List<CustomerOrder> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private void inorder(OrderNode node, List<CustomerOrder> result) {
        if (node == null) {
            return;
        }
        inorder(node.left, result);
        result.add(node.data);
        inorder(node.right, result);
    }

    public CustomerOrder findHighest() {
        if (root == null) {
            return null;
        }
        OrderNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public CustomerOrder findLowest() {
        if (root == null) {
            return null;
        }
        OrderNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }
}
