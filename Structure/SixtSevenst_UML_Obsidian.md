# SixtSevenst UML class diagram

Existing filenames are marked **existing**; all members and relationships are proposals. Solid arrows are navigable associations; dashed arrows are selected dependencies. Other dependencies are implied by parameter and return types.

```mermaid
classDiagram
direction TB
class Main {
  <<existing>>
  + main(args: String[]) void$
}
class LoginManager {
  <<existing>>
  + readAction() MenuAction
  + readUsername() String
  + readPassword() String
  + showError(message: String) void
}
class UserMainPage {
  <<existing>>
  + show(role: Role) void
  + readAction() MenuAction
  + showError(message: String) void
}
class UserCarOverview {
  <<existing>>
  + show(cars: List~Car~) void
  + readAction() MenuAction
  + readCarId() String
}
class FilterView {
  + readFilters(current: CarFilter) CarFilter
}
class CarDetailView {
  + show(car: Car) void
  + readAction() MenuAction
}
class BookingView {
  + readStartDate() LocalDate
  + readEndDate() LocalDate
  + showConfirmation(booking: Booking) void
}
class AdminView {
  + readCar() Car
  + readCarId() String
  + showStatistics(data: Statistics) void
  + showFinancials(data: FinancialData) void
  + showEmployees(users: List~User~) void
  + showMessage(message: String) void
}
class AppController {
  - screen: Screen
  - filter: CarFilter
  - selectedCarId: String
  - session: SessionManager
  - auth: AuthService
  - cars: CarList
  - rentals: RentalService
  - admin: AdminService
  - loginView: LoginManager
  - mainMenu: UserMainPage
  - carListView: UserCarOverview
  - filterView: FilterView
  - carDetailView: CarDetailView
  - bookingView: BookingView
  - adminView: AdminView
  + run() void
  - handleLogin() void
  - handleMainMenu() void
  - handleCarList() void
  - handleFilters() void
  - handleCarDetails() void
  - handleBooking() void
  - handleAdminAction(action: MenuAction) void
  - logout() void
}
class SessionManager {
  - currentUser: User
  + login(user: User) void
  + logout() void
  + getCurrentUser() Optional~User~
  + isLoggedIn() boolean
}
class AuthService {
  - users: UserRepository
  + authenticate(username: String, password: String) Optional~User~
}
class CarList {
  <<existing>>
  - cars: List~Car~
  - availability: AvailabilityRepository
  + getAllCars() List~Car~
  + findCars(filter: CarFilter) List~Car~
  + findById(id: String) Optional~Car~
  + addCar(actor: User, car: Car) void
  + removeCar(actor: User, id: String) void
}
class RentalService {
  - cars: CarList
  - availability: AvailabilityRepository
  + bookCar(actor: User, carId: String, start: LocalDate, end: LocalDate) Booking
}
class AdminService {
  - users: UserRepository
  - cars: CarList
  - availability: AvailabilityRepository
  + getStatistics(actor: User) Statistics
  + getFinancials(actor: User) FinancialData
  + getEmployees(actor: User) List~User~
}
class Hash {
  <<existing>>
  + verify(password: String, storedHash: String) boolean$
}
class UserRepository {
  <<existing>>
  - path: Path
  + findByUsername(name: String) Optional~User~
  + findAll() List~User~
}
class AvailabilityRepository {
  - path: Path
  + isAvailable(carId: String, start: LocalDate, end: LocalDate) boolean
  + saveBooking(booking: Booking) void
  + findBookings() List~Booking~
}
class User {
  <<existing>>
  - id: String
  - username: String
  - passwordHash: String
  - role: Role
  + getId() String
  + getUsername() String
  + getRole() Role
  + getPasswordHash() String
}
class Car {
  <<existing>>
  - id: String
  - brand: String
  - model: String
  - type: CarType
  - motor: MotorType
  - transmission: Transmission
  - pricePerDay: BigDecimal
  - seats: int
  + getId() String
  + getBrand() String
  + getModel() String
  + getType() CarType
  + getMotor() MotorType
  + getTransmission() Transmission
  + getPricePerDay() BigDecimal
  + getSeats() int
}
class CarFilter {
  - type: CarType
  - maxPrice: BigDecimal
  - availability: AvailabilityChoice
  - motor: MotorType
  - transmission: Transmission
  + matchesProperties(car: Car) boolean
  + getAvailability() AvailabilityChoice
}
class Booking {
  - id: String
  - userId: String
  - carId: String
  - start: LocalDate
  - end: LocalDate
  - totalPrice: BigDecimal
  + getId() String
  + getCarId() String
  + getStart() LocalDate
  + getEnd() LocalDate
  + getTotalPrice() BigDecimal
}
class Statistics {
  - totalCars: int
  - availableCars: int
  - bookingCount: int
  + getTotalCars() int
  + getAvailableCars() int
  + getBookingCount() int
}
class FinancialData {
  - bookedValue: BigDecimal
  - bookingCount: int
  + getBookedValue() BigDecimal
  + getBookingCount() int
}
class Role {
  <<enumeration>>
  USER
  EMPLOYEE
  ADMIN
}
class Screen {
  <<enumeration>>
  LOGIN
  MAIN_MENU
  CAR_LIST
  FILTERS
  CAR_DETAILS
  BOOKING
  EXIT
}
class MenuAction {
  <<enumeration>>
  LOGIN
  SHOW_CARS
  FILTER
  DETAILS
  BOOK
  ADD_CAR
  REMOVE_CAR
  STATISTICS
  FINANCIALS
  EMPLOYEES
  BACK
  LOGOUT
  QUIT
}
class CarType {
  <<enumeration>>
  SPORTS
  SUV
  PICKUP
  VAN
}
class MotorType {
  <<enumeration>>
  ELECTRIC
  COMBUSTION
}
class Transmission {
  <<enumeration>>
  AUTOMATIC
  MANUAL
}
class AvailabilityChoice {
  <<enumeration>>
  YES
  NO
  ANY
}
AppController --> "1" LoginManager
AppController --> "1" UserMainPage
AppController --> "1" UserCarOverview
AppController --> "1" FilterView
AppController --> "1" CarDetailView
AppController --> "1" BookingView
AppController --> "1" AdminView
AppController --> "1" SessionManager
AppController --> "1" AuthService
AppController --> "1" CarList
AppController --> "1" RentalService
AppController --> "1" AdminService
AppController --> "1" CarFilter : active filter
SessionManager --> "0..1" User : current user
AuthService --> "1" UserRepository
CarList --> "0..*" Car : inventory
CarList --> "1" AvailabilityRepository
RentalService --> "1" CarList
RentalService --> "1" AvailabilityRepository
AdminService --> "1" CarList
AdminService --> "1" UserRepository
AdminService --> "1" AvailabilityRepository
Main ..> AppController : creates / starts
AuthService ..> Hash : verifies
RentalService ..> Booking : creates
AvailabilityRepository ..> Booking : loads / saves
UserRepository ..> User : loads
CarList ..> CarFilter : uses
style LoginManager fill:#e8f2ff,stroke:#3269a5,color:#182330
style UserMainPage fill:#e8f2ff,stroke:#3269a5,color:#182330
style UserCarOverview fill:#e8f2ff,stroke:#3269a5,color:#182330
style FilterView fill:#e8f2ff,stroke:#3269a5,color:#182330
style CarDetailView fill:#e8f2ff,stroke:#3269a5,color:#182330
style BookingView fill:#e8f2ff,stroke:#3269a5,color:#182330
style AdminView fill:#e8f2ff,stroke:#3269a5,color:#182330
style AppController fill:#fff1d6,stroke:#a66b12,color:#182330
style SessionManager fill:#fff1d6,stroke:#a66b12,color:#182330
style AuthService fill:#e4f5ea,stroke:#317550,color:#182330
style CarList fill:#e4f5ea,stroke:#317550,color:#182330
style RentalService fill:#e4f5ea,stroke:#317550,color:#182330
style AdminService fill:#e4f5ea,stroke:#317550,color:#182330
style Hash fill:#e4f5ea,stroke:#317550,color:#182330
style User fill:#e4f5ea,stroke:#317550,color:#182330
style Car fill:#e4f5ea,stroke:#317550,color:#182330
style CarFilter fill:#e4f5ea,stroke:#317550,color:#182330
style Booking fill:#e4f5ea,stroke:#317550,color:#182330
style Statistics fill:#e4f5ea,stroke:#317550,color:#182330
style FinancialData fill:#e4f5ea,stroke:#317550,color:#182330
style UserRepository fill:#e9e4f7,stroke:#695097,color:#182330
style AvailabilityRepository fill:#e9e4f7,stroke:#695097,color:#182330
```

## Design notes
- Main loads cars with `CarLoader`, opens one Lanterna screen, and passes both to `AppController`. Views receive the running screen when called. The controller currently opens the `UserCarOverview` demo and exits when the view returns. Main closes the screen on exit. The diagram shows the planned view methods and shared dependencies for the full flow.
- Main will create the shared backend objects, views, session and controller once, then call `run()`. Constructors and routine accessors are omitted where not central to the diagram.
- The controller owns the navigation loop and coordinates calls; views read input and render results. Backend classes never call UI classes.
- `CarList` owns the inventory and proposed cars.json persistence; `UserRepository` owns users.json. The exact availability.json schema is unverified; `AvailabilityRepository` is only a proposed storage boundary for availability and bookings.
- `Role` controls menus but backend methods enforce authorization. Never display or log password hashes.
- An absent optional filter means Any. Availability defaults to YES per mockup; the date range for list availability must be agreed. Booking dates are an inferred requirement.
- `BigDecimal` is a Java decimal type suitable for money; `LocalDate` represents a date; `Optional<T>` represents a possibly absent result.
- Proposed admin statistics and financial fields are illustrative. Booked value is not necessarily revenue. Agree on actual definitions.
- Error handling: agree on exceptions or result types for invalid inputs, denied operations and storage failures.
- Enum values and method contracts need team approval.
