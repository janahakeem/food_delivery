# Food Delivery: Microservices

## 3. Prove it

### a. The system behaviour did not change

We send the same requests before and after refactoring and compare the replies.
Before: everything is on port 8080. After: menu is on 8081 and orders on 8082.

```
curl.exe "http://localhost:8081/menu/price?item=pizza"
curl.exe "http://localhost:8081/menu/price?item=burger"
curl.exe "http://localhost:8081/menu/price?item=sushi"
curl.exe -X POST "http://localhost:8082/orders?customer=Sara&item=pizza"
curl.exe -X POST "http://localhost:8082/orders?customer=Sara&item=sushi"
```

| Request | Expected before and after | Our result |
|---|---|---|
| Price of pizza | `120.0` |  `120.0`| |
| Price of burger | `90.0` |  `90.0` | |
| Price of sushi | empty reply | |empty reply |
| Order pizza | `Order for pizza costs 120.0 EGP` | |`Order for pizza costs 120.0 EGP` |
| Order sushi | `Error: not on the menu` | |`Error: not on the menu` |

**Reason:** the endpoints, parameters, prices and messages are the same. Only the internal structure changed.

### b. The new design solves the team's problem

| Team need | Test | Reason it works |
|---|---|---|
| Release separately | Stop and restart `order-service`; the menu still answers | Each service is its own project and process |
| Scale only ordering on Friday | Keep Orders running, change its port in `OrderApp` to 8083 and run it again | A second copy of Orders runs without a second copy of Restaurant |
| Own its data | Show `restaurant.db` and `orders.db` | Each service reads and writes only its own database |

