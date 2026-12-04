# Welcome to Tropi-Pizza!
A point-of-sale (POS) app for a custom pizza shop that lets customers build their own pizza.

The app focuses on the customer experience: customers customize every item in their order
and get a detailed receipt with each price and the total.

## Features

- **Build your own pizza:** choose crust and size, then meats and cheeses (with optional extra),
  regular toppings, sauces, sides and stuffed crust. Each topping shows its own price.
- **Drinks and garlic knots:** pick a drink size and type any flavor; add garlic knots in one step.
- **Order so far:** the Order screen lists every item, oldest first, with its price and the running total.
- **Checkout:** review the full order, then Confirm or Cancel. Empty orders can't be checked out.
- **Receipts:** each confirmed order is saved as its own file in `receipts/`,
  named by date and time (e.g. `20261202-115008.txt`).
- **Input validation:** letters, blanks and numbers not on the menu ask again instead of crashing.

## How to run it

1. Clone the repository and open it in IntelliJ.
2. Run `App.java`.
3. **Home Screen:** the app shows two options. `1` opens the Order Screen, and `0` exits the app.

![home-screen.png](images/home-screen.png)

4. **Order Screen:** choose `Add Pizza`, `Add Drink`, `Add Garlic Knots`, `Checkout` or `Cancel Order`.
   The screen also lists the items in your order so far with the running total. A new order is empty,
   so it shows `Total: $0`. Type `1` to start building a pizza.

![order-screen.png](images/order-screen.png)

5. **Build the pizza of your dreams!** First, choose the crust:

![add-pizza-crust-screen.png](images/add-pizza-crust-screen.png)

Then choose the size:

![add-pizza-size-screen.png](images/add-pizza-size-screen.png)

Both screens have a `(0) Back` option. It takes you back to the Order Screen and discards the pizza
you were building. The rest of your order stays as it was.

After you choose a crust and a size, the **Meats** screen opens:

![add-pizza-meats-screen.png](images/add-pizza-meats-screen.png)

After you pick a meat, the app asks if you want extra:

![meats-extra-question.png](images/meats-extra-question.png)

Type `y` or `n`. Anything else (a blank, a number or another letter) is invalid, and the app asks again.

If you type `y`, the meat is added with `(extra)`:

![meats-extra-yes.png](images/meats-extra-yes.png)

If you type `n`, it's added without it:

![meats-extra-no.png](images/meats-extra-no.png)

Unlike the crust and size screens, the Meats screen has `(0) Done` instead of `(0) Back`. It doesn't
take you back to the Order Screen. It moves on to the next step. You can pick as many meats as you
like, and type `0` when you're done.

Next is the **Cheeses** screen, which works the same way as Meats:

![add-pizza-cheeses-screen.png](images/add-pizza-cheeses-screen.png)

Then the **Toppings** screen. Toppings are free and have no "extra" question. Pick as many as you
like, and type `0` to move on:

![add-pizza-toppings-screen.png](images/add-pizza-toppings-screen.png)

The **Sauces** screen works the same way as Toppings:

![add-pizza-sauces-screen.png](images/add-pizza-sauces-screen.png)

You don't have to pick anything on these screens. Type `0` right away to skip one.

Finally, the app asks about the free sides (red pepper and parmesan) and stuffed crust. None of
these change the price:

![add-pizza-questions.png](images/add-pizza-questions.png)

The pizza is added to your order, and you're back on the Order Screen. The order so far shows each
item with its price, including the price of every topping. Free items show `(free)`:

![current-order-so-far.png](images/current-order-so-far.png)

6. **Add a drink or garlic knots.** Type `3` to add garlic knots. They're added right away, and you
   stay on the Order Screen:

![garlic-knots-added.png](images/garlic-knots-added.png)

Type `2` to add a drink. Choose a size, then type the flavor you want:

![drinks-screen-added.png](images/drinks-screen-added.png)

A message like `Added: medium Sprite` confirms it's in your order:

![so-far-order.png](images/so-far-order.png)

7. **Checkout.** Type `4` to see your full order one more time, then confirm or cancel it:

![checkout.png](images/checkout.png)

Type `1` to confirm. The app saves a receipt in the `receipts` folder, with every item, its price,
the total and the date and time of the order. The file is named by that date and time
(for example `20261202-115008.txt`). Then you're back on the Home Screen.

![order-confirmed.png](images/order-confirmed.png)

![saved-order-file.png](images/saved-order-file.png)

Type `0` to cancel instead. The app throws the order away and takes you back to the Home Screen:

![order-canceled.png](images/order-canceled.png)

If your order is empty, checkout shows a message and keeps you on the Order Screen.

8. **Done?** Type `0` on the Home Screen to exit the app.

![exit-app.png](images/exit-app.png)

## Interesting Code

Before, I had four methods with the same 40-line loop; only the names changed. If I wanted to change how a menu looks, 
I had to change it in four places. Now the menu logic lives in one place, and each choose… method only does its own job: meats and cheeses ask "Extra?", toppings and sauces don't.

```java
private String chooseFromList(String title, List<String> options) {
    while (true) {
        System.out.println("----- Select the " + title + " of your Tropi-Pizza! -----");

        for (int i = 0; i < options.size(); i++) {
            System.out.println("(" + (i + 1) + ") " + options.get(i));
        }

        System.out.println("(0) Done");

        int choice = promptForInt("Enter a command: ");

        if (choice == 0) {
            return null;
        } else if (choice >= 1 && choice <= options.size()) {
            return options.get(choice - 1);
        } else {
            System.out.println("Invalid choice, try again.");
        }
    }
}
```

## App Diagram
![tropi-pizza-diagram.png](images/tropi-pizza-diagram.png)

## Author
Gabriel Ponce, Year Up Java Academy

https://www.linkedin.com/in/gabriel-m-ponce/