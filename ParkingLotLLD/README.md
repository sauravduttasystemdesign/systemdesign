# Parking Lot LLD

Java LLD for a multi-floor parking lot. The model, service contracts, nearest/farthest spot strategies, and service implementations are in place; application wiring and a runnable demo can be added next.

## Package structure

```text
src/main/java/com/parkinglot/
├── app/        # application entry point and object wiring
├── model/      # parking lot, floors, spots, vehicles, and tickets
├── service/    # parking, ticket, and payment use cases
│   └── impl/   # service implementations
├── strategy/  # interchangeable spot allocation policies
├── enums/      # parking spot types
└── exception/  # domain-specific errors, such as no spot available
```

`ParkingManagementServiceImpl` coordinates ticket creation, spot assignment, fee calculation, payment, and spot release. `PaymentServiceImpl` processes the calculated payment. `ParkingSpotServiceImpl` tracks occupancy and selects a spot through the supplied `ParkingStrategy`.

The display board follows the Observer Pattern: register a `DisplayService` with `ParkingSpotService`; when a spot becomes occupied or is released, the spot service notifies observers with updated counts. `DisplayServiceImpl` updates and prints the board.

Payments use the Strategy Pattern. `PaymentServiceImpl` selects a `PaymentMethod` by `PaymentType`; `UpiPayment` and `CashPayment` implement the payment behavior. The chosen type is supplied when a vehicle exits.

## Main responsibilities

1. The parking lot should have multiple entrances and exits.
2. A global display board should show the number of free parking spots of all types.
3. The parking lot should have different types of parking spots (mini, compact, and large) that allow   parking for motorbikes, cars, and trucks, respectively.
4. The parking lot should have multiple floors.
5. The admin should be able to add and remove entrances and exits.
6. The parking attendant should be able to create parking tickets.
7. The parking lot should support different parking strategies like nearest first or farthest first on the basis of floor number and id of the parking spot.
8. The parking lot should support different means of payment.

## Typical flow

1. A vehicle arrives and the service asks the allocation strategy for a compatible free spot.
2. The service marks the spot occupied and creates a ticket.
3. On exit, the service calculates the fee from the ticket and parking duration, processes payment, and frees the spot.

Parking fees use each spot's `amount` as an hourly rate and round parking time up to whole hours, with a one-hour minimum. Payment currently prints a successful payment result; it is a placeholder for a real payment provider.
