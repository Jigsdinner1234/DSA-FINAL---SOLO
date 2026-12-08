# Warehouse Inventory & Order Priority System

Spring Boot REST API demonstrating JPA relationships, a hand-built binary search tree, and manual insertion sort.

## Requirements

- Java 17+
- Maven 3.9+

## Run and test

```shell
mvn spring-boot:run
mvn test
```

The application listens on port `8081` by default (port `8080` may already be used by another local application). The Postman collection is configured for `http://localhost:8081`. The application uses a local H2 file database at `./data/warehouse`. The H2 console is at `http://localhost:8081/h2-console` (JDBC URL: `jdbc:h2:file:./data/warehouse`, user `sa`, blank password).

## API examples

Create a customer:

```http
POST /customers
Content-Type: application/json

{"name":"Ada Lovelace","email":"ada@example.com"}
```

Create a product:

```http
POST /products
Content-Type: application/json

{"name":"Keyboard","price":49.99,"stock":12}
```

Create an order using the returned IDs:

```http
POST /orders
Content-Type: application/json

{"customerId":1,"priorityLevel":8,"items":[{"productId":1,"quantity":2}]}
```

| Method | Path | Purpose |
|---|---|---|
| GET | `/products` | List products |
| POST | `/products` | Create product |
| GET | `/products/sorted?by=price` | Manually insertion-sort by price, ascending |
| GET | `/products/sorted?by=stock` | Manually insertion-sort by stock, ascending |
| POST | `/customers` | Create a customer required for orders |
| POST | `/orders` | Create and index an order |
| GET | `/orders` | List orders |
| POST | `/orders/add-to-priority-tree?orderId=1` | Add a persisted order (safe to repeat) |
| GET | `/orders/priority/inorder` | List orders in ascending priority |
| GET | `/orders/priority/highest` | Highest priority (204 if empty) |
| GET | `/orders/priority/lowest` | Lowest priority (204 if empty) |

Priorities are constrained to 1–10. Order creation validates customer/product IDs, positive quantities, and available stock, then deducts the ordered quantity from inventory in the same database transaction. Invalid requests return HTTP 400; missing referenced records return HTTP 404. Creating an order adds it to the in-memory BST, which is rebuilt from the SQL repository at startup. Equal priorities are inserted into the right subtree.

## Postman demo and video checklist

Import [Warehouse-Demo.postman_collection.json](postman/Warehouse-Demo.postman_collection.json) into Postman. Start the application, select the collection, then use **Run** and run requests in their numbered order. The collection creates a customer, products, and three differently prioritized orders. Its test scripts verify ascending price/stock results, ascending BST inorder priorities, and that highest/lowest match the final/first inorder values. The actual response bodies and captured traversal priorities appear in Postman's response panel and console.

Record a video showing:

1. The imported collection and a successful run with green Postman tests, including sorted price and stock responses.
2. The `/orders/priority/inorder` response and its ascending priority values.
3. The highest and lowest responses, explaining that BST lookup follows the rightmost/leftmost branch.
4. Briefly explain insertion sort and the equal-priority-to-right BST rule.

The database persists between runs. The tests check ordering properties instead of assuming the database contains only the three newly created orders.

Theory responses and AI-use disclosure: [APPLICATION_ANSWERS.md](APPLICATION_ANSWERS.md).
