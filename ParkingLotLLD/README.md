# Parking Lot LLD

Java package skeleton for a multi-floor parking lot. This folder currently contains the package structure and design notes; domain and service classes can be added as the design is implemented.

## Package structure

```text
src/main/java/com/parkinglot/
├── app/        # application entry point and object wiring
├── model/      # parking lot, floors, spots, vehicles, and tickets
├── service/    # parking, ticket, and payment use cases
├── strategy/  # interchangeable spot allocation policies
└── exception/  # domain-specific errors, such as no spot available
```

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

The package skeleton does not yet contain implementation classes or a runnable demo.
