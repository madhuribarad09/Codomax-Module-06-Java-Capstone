# API Testing Checklist

Start the app and test using Postman.

- [ ] POST `/api/products` with valid product data — expect 201.
- [ ] GET `/api/products` — expect 200 and product array.
- [ ] GET `/api/products/1` — expect 200 if it exists.
- [ ] PUT `/api/products/1` — expect 200.
- [ ] POST `/api/customers` with valid email — expect 201.
- [ ] POST `/api/orders` with valid customer/product IDs — expect 201.
- [ ] Try an order quantity greater than stock — expect 400.
- [ ] Request a missing product — expect 404.
- [ ] DELETE `/api/products/1` — expect 204.

Capture your own Postman screenshots after running the application successfully.
