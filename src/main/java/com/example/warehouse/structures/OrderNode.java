package com.example.warehouse.structures;

import com.example.warehouse.model.CustomerOrder;

final class OrderNode {
    final CustomerOrder data;
    OrderNode left;
    OrderNode right;

    OrderNode(CustomerOrder data) {
        this.data = data;
    }
}
