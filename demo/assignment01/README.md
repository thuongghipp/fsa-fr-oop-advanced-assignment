# Assignment 01 - SOLID Refactoring

## Muc tieu

Refactor `OrderService` legacy de bot "God Class", de maintain/test de hon va ap dung SOLID.

## Van de ban dau

1. `OrderService` lam qua nhieu viec: validate, pricing, discount, payment, stock, notify, log, analytics.
2. Discount dung `if-else` theo category => them rule moi phai sua class cu.
3. Payment process nam trong `createOrder()` => them method moi phai sua tiep.
4. Notify/log bi rai nhieu noi.
5. Dung `Object[]` cho product/order => khong type-safe.

## Cach em refactor

1. Thay `Object[]` bang model typed:
   - `Product`, `Order`, `OrderItem`
   - `Category`, `OrderStatus`, `PaymentMethod`
2. Tach service:
   - `InventoryService`: reserve/rollback stock
   - `PricingService`: tinh gia + discount
   - `PaymentService`: apply fee + pay
3. Discount theo Strategy:
   - `DiscountPolicy`
   - `ElectronicsDiscountPolicy`, `ClothingDiscountPolicy`, `DefaultDiscountPolicy`
4. Payment theo Strategy:
   - `PaymentProcessor`
   - `CreditCardProcessor`, `PaypalProcessor`, `BankTransferProcessor`
5. Notification gom 1 cho:
   - `Notifier` + `CompositeNotifier`
   - concrete: `EmailNotifier`, `SmsNotifier`, `LogNotifier`, `AnalyticsNotifier`
6. Tach luu tru:
   - `ProductRepository`, `OrderRepository`
   - ban in-memory: `InMemoryProductRepository`, `InMemoryOrderRepository`

## SOLID em ap dung

- **SRP**: moi class 1 role chinh.
- **OCP**: them discount/payment moi bang class moi, khong sua flow core.
- **LSP**: policy/processor thay the qua interface chung.
- **ISP**: interface chia nho theo role.
- **DIP**: `OrderService` phu thuoc abstraction (repo/service/notifier), khong phu thuoc chi tiet cu the.

## Ket qua

- `OrderService` gio chi dieu phoi use-case create/cancel/ship.
- Code de doc hon, type-safe hon.
- De mo rong hon (vd them Black Friday rule hoac Crypto payment).
