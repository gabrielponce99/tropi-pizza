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

1. Clone the repository and open it in IntelliJ
2. Run `[App].java`
3. The app will display the Home Screen that will ask you to prompt a command. The commands are:

![home-screen.png](images/home-screen.png)

The app will show 2 options, `0` will end the app and `1` will lead you to the Order Screen.
4. Order Screen:

![order-screen.png](images/order-screen.png)

Order Screen displays `Add Pizza`, `Add Drink`, `Add Garlic Knots`, `Checkout` and `Cancel Order`.
It also shows the total price of the order so far, for now there's no items added to the order so it
says `Total: $0`. Typing `1` will display the next screen.

5. Select the pizza of your dreams!:

![add-pizza-crust-screen.png](images/add-pizza-crust-screen.png)

You can choose the desired crust and in the next screen you can choose the size of the pizza.

![add-pizza-size-screen.png](images/add-pizza-size-screen.png)

Notice that both screens has a `(0) Back` option, this option will take you  back to the Order Screen, discarding the
current order.

If you select any of the following options except for `(0) Back`, the app will take you to the `Meats` Screen:

![add-pizza-meats-screen.png](images/add-pizza-meats-screen.png)

Choosing any of these ingredients, the app will display a question asking if you would like an extra of the selected ingredient:

![meats-extra-question.png](images/meats-extra-question.png)

This time the app will ask you to type a character, either `y` or `n`, blank spaces, numbers or other characters will be
invalid, and it will ask you again.

Typing `y` the app will successfully add the ingredient to your current order displaying this message:

![meats-extra-yes.png](images/meats-extra-yes.png)

Otherwise, the output will display the ingredient without the `(extra)`:

![meats-extra-no.png](images/meats-extra-no.png)

A difference between the last two screens is that `Meats` has a `(0) Done` option, this won't take you
back to the Order Screen, it will continue your order to the next screen.

Once you're done with the `Meats` ingredient, type `0` (`(0) Done`) to continue to the next screen, it will lead you to the `Cheeses` ingredients screen which it has the
same features as `Meats` screen.

![add-pizza-cheeses-screen.png](images/add-pizza-cheeses-screen.png)

The next screen displays the `Toppings` you can add, this time the selection will display the same screen so you can add
more ingredients for your order. Otherwise, you can move on to the next screen typing `0` (`(0) Done`):

![add-pizza-toppings-screen.png](images/add-pizza-toppings-screen.png)

`Sauces` screen has the same features just like `Toppings` , to move on, type `0` (`(0) Done`).

![add-pizza-sauces-screen.png](images/add-pizza-sauces-screen.png)

No sauces on your pizza? Don't worry! type `0` (`(0) Done`) to move on, and it won't be added in your current order, just
like the previous screens!.

After you are done with the ingredients, the app will prompt some questions, these items are priceless so it won't charge
anything on your order.

![add-pizza-questions.png](images/add-pizza-questions.png)

Depending on your choices, the app will show a "so far order" describing detailed information of the items you
selected with the prices, the priceless items will show `(free)` next to the selected items.

![current-order-so-far.png](images/current-order-so-far.png)

After you finish your order, it will take you back to the Order Screen.

6. You can't eat a pizza without a drink or an order of garlic knots! You can also add a drink and 
garlic knots to your order, if you type `3` garlic knots will be added immediately to your current 
order, the app will take you back to the Order Screen:

![garlic-knots-added.png](images/garlic-knots-added.png)

Type `2` and a Drinks screen will be displayed, the app will ask you for size choice and to type the
desired drink:

![drinks-screen-added.png](images/drinks-screen-added.png)

The app will show you a friendly message like "`Added: medium Sprite`" telling you it's been already added to
your current order.

![so-far-order.png](images/so-far-order.png)

7. Time to pay! Type `4` (`(4) Checkout`) to check out your current order, the app will show you one more time your "so far"
order and will ask you to confirm or cancel the current order:

![checkout.png](images/checkout.png)

Type `1` (`(1) Confirm`) to confirm your order, the app will make a new receipt.txt in the receipts folder where you can
see the details of your order and the current date, taking you back to the Home Screen. Otherwise, if you type `0` (`(0) Cancel`), it cancels the order and takes
you back to the Home Screen.

![order-confirmed.png](images/order-confirmed.png)

![saved-order-file.png](images/saved-order-file.png)

This is how the app looks like if you cancel the order:

![order-canceled.png](images/order-canceled.png)

A friendly message will be displayed and will throw away your current order!

8. So you're done? Type `0` (`(0) Exit`) to exit the app!

![exit-app .png](images/exit-app.png)

## App Diagram
![pizza-app-diagram](images/tropi-pizza-diagram.png)