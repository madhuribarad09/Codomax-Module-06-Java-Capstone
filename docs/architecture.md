# Software Architecture

## Layered architecture
- Presentation layer: `controller`
- Business layer: `service`
- Data access layer: `repository`
- Persistence model: `entity`
- Request model: `dto`
- Cross-cutting error handling: `exception`

## Main request flow
1. Postman sends an HTTP request to a controller.
2. The controller validates request data using Jakarta Validation.
3. The service applies business rules.
4. The repository performs persistence operations through Spring Data JPA.
5. The controller returns an HTTP response.

## Data model
- Customer: one customer can have many orders.
- Product: stores product details, price, and available stock.
- CustomerOrder: belongs to one customer and stores total amount, status, and creation time.

## Database relationships
`Customer (1) ───── (many) CustomerOrder`

An order request can contain multiple product/quantity entries. The current learning version
calculates the order total and updates stock, but does not persist separate order-line rows.
