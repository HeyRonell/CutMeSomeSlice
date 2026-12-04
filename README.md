# CutMeSomeSlice

A command-line **point of sale (POS) application** for a custom pizza shop, built in Java.

CutMeSomeSlice.java allows a cashier (or customer) to build an order one item at a time: fully custom pizzas, drinks and garlic knots. The app then shows a full order summary with a running total, and each completed order is saved as its own timestamped receipt file.

---

## Features

### Build-your-own pizza
- **3 sizes:** Personal (8"), Medium (12"), Large (16")
- **4 crusts:** Thin, Regular, Thick, Cauliflower
- **Optional stuffed crust**
- **Toppings in three categories**
  - **Meats** (premium): Pepperoni, Sausage, Ham, Bacon, Chicken, Meatball
  - **Cheeses** (premium): Mozzarella, Parmesan, Ricotta, Goat Cheese, Buffalo
  - **Regular** (included): Onions, Mushrooms, Bell Peppers, Olives, Tomatoes, Spinach, Basil, Pineapple, Anchovies
- **Extra portions** of any topping. Premium extras are priced per size; regular extras are free.
- **Sauces:** Marinara, Alfredo, Pesto, BBQ, Buffalo, Olive Oil
- **Sides:** Red Pepper, Parmesan
- Duplicate toppings, sauces and sides are blocked so each pizza stays clean.

### Drinks & garlic knots
- Drinks in Small / Medium / Large, with 7 flavors (Coke, Diet Coke, Lemon Time, Root Beer, Orange Creamsicle, Apple Bloom, StrawMango)
- Garlic knots in Small / Medium / Large

### Ordering & checkout
- Add as many items as you want to a single order
- Each item's description and price are shown as soon as it's added
- The order summary lists **the most recently added items first**, followed by the order total
- Checkout asks for confirmation (Y/N). Inputting **N** returns you to the order menu so you can keep ordering.
- An empty order can't be checked out
- Orders can be cancelled at any time from the order menu

### Receipts
Every completed order is written to the `receipts/` folder as its own text file, named by the date and time it was placed:

```
receipts/20261203-231907.txt   →   yyyyMMdd-HHmmss.txt
```

---

## Pricing

| Item | Personal 8" | Medium 12" | Large 16" |
|---|---|---|---|
| Base pizza (any crust) | $8.50 | $12.00 | $16.50 |
| Meat (first portion) | $1.00 | $2.00 | $3.00 |
| Each extra meat portion | $0.50 | $1.00 | $1.50 |
| Cheese (first portion) | $0.75 | $1.50 | $2.25 |
| Each extra cheese portion | $0.30 | $0.60 | $0.90 |
| Regular toppings, sauces, sides | Included | Included | Included |

| Other items | Small | Medium | Large |
|---|---|---|---|
| Drinks | $2.00 | $2.50 | $3.00 |
| Garlic Knots | $1.50 | $2.50 | $3.50 |

All prices are handled with `BigDecimal` to avoid floating-point rounding errors.

---

## Screens

```
 +=============================================+
 |                 ORDER MENU                  |
 +=============================================+
   [1]  Add Pizza
   [2]  Add Drink
   [3]  Add Garlic Knots
   [4]  Checkout
   [5]  Cancel Order
   Items in order: 0   |   Total: $0
 -----------------------------------------------
 >> Choose an option:

```

**Add Pizza** walks through: size → crust → stuffed crust (Y/N) → toppings (with extra portions) → sauces → sides.

### Sample receipt

```
CutMeSomeSlice
------------------------

Personal Pizza
Crust: Thin
Stuffed Crust
Regular Toppings: None
Premium Toppings: Sausage x 3
Sauces: Pesto
Sides: Parmesan

Price: $10.50

Large Root Beer
Price: $3.00

Medium Garlic Knots
Price: $2.50

------------------------
Your total is: $16.00
------------------------
Thank you for your order!
```

---

## Design & OOP Concepts

The project was planned with a class diagram first and the diagram was updated as the design changed.

![Class Diagram](src/main/resources/Diagram/mermaid-diagram%28updated%29.png)

The Mermaid source is in [`class-diagram-updated.md`](src/main/resources/Diagram/class-diagram-updated.md).

### Project structure

```
src/main/java/
├── Menus/              Application (entry point), OrderMenu, PizzaMenu, DrinkMenu, KnotsMenu
├── Ordering/           Order, OrderItem, OrderStatus, OrderDescriptionFormatter
├── Pizza/
│   ├── Pizza.java
│   ├── BaseOptions/    PizzaSize, CrustType, Sauce, Side
│   └── Toppings/       Topping, ToppingCategory, ToppingSelection
├── Drinks/             Drink, DrinkSize, Flavors
├── GarlicKnots/        GarlicKnots, GarlicKnotsSize
├── SpecialtyPizzas/    Margherita (work in progress)
└── com/CMSS/           ReceiptService
receipts/               Saved order receipts
```

---

## How to Run

### Requirements
- **Java 17+**
- **Maven** (optional; IntelliJ IDEA handles it for you)

### Option 1: IntelliJ IDEA (recommended)
1. Clone the repo:
   ```bash
   git clone https://github.com/HeyRonell/CutMeSomeSlice.git
   ```
2. Open the folder in IntelliJ IDEA. It will detect the Maven project automatically.
3. Open `src/main/java/Menus/Application.java` and click **Run ▶**.

### Option 2: Command line
From the project root:
```bash
mkdir -p out
javac -d out $(find src/main/java -name "*.java")
java -cp out Menus.Application
```
Receipts are saved to a `receipts/` folder in whichever directory you run the app from.

---

## Demo Screenshots
<img width="490" height="470" alt="Screenshot 2026-12-04 003841" src="https://github.com/user-attachments/assets/37e2f767-d134-49ec-b620-8b85be422aed" />
<img width="421" height="258" alt="Screenshot 2026-12-04 003850" src="https://github.com/user-attachments/assets/25daf641-bda3-4e67-90ff-cb7d159d1510" />
<img width="405" height="793" alt="Screenshot 2026-12-04 003916" src="https://github.com/user-attachments/assets/e710b4fd-7f8c-4691-9158-8a267537f273" />
<img width="401" height="779" alt="Screenshot 2026-12-04 003929" src="https://github.com/user-attachments/assets/0c95195a-9985-4ab9-8301-136ff477b5d0" />
<img width="416" height="774" alt="Screenshot 2026-12-04 004010" src="https://github.com/user-attachments/assets/098efeca-69ba-4613-9896-63af0f399d7c" />
<img width="401" height="618" alt="Screenshot 2026-12-04 004048" src="https://github.com/user-attachments/assets/d9e4eb60-ff2c-4441-9686-9fbcd6cd2267" />
<img width="404" height="331" alt="Screenshot 2026-12-04 004102" src="https://github.com/user-attachments/assets/b820ab27-9af6-4e44-be72-5ec9a6dedd29" />
<img width="403" height="258" alt="Screenshot 2026-12-04 004119" src="https://github.com/user-attachments/assets/b65c96d6-82f7-4cd5-bc16-a577fd8cd69b" />
<img width="424" height="617" alt="Screenshot 2026-12-04 004137" src="https://github.com/user-attachments/assets/1e90da43-13e0-4025-a4bd-1c381e76a119" />
<img width="412" height="314" alt="Screenshot 2026-12-04 004146" src="https://github.com/user-attachments/assets/8a72028c-bc4e-4b9f-b240-86a06176f8a1" />

