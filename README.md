# Pizza Order App

A JavaFX desktop form for putting together a pizza order. Pick a type (Meat, Hawaiian, or Vegetarian), pick a size (Small, Medium, or Large), enter a quantity, and click Order to add a priced summary to the text area. Reset clears the form.

This is a small learning project. It does not place a real order, take payment, or save anything. Prices are fixed per pizza type (Meat $13.99, Hawaiian $21.50, and Vegetarian $16.95), and the size you pick is shown in the summary but does not change the price.

## Build and run

You need a JDK (17 or newer) and the [JavaFX SDK](https://openjfx.io/) for your
operating system. There is no Maven or Gradle build file in this repository,
so compile and run it directly with `javac` and `java`.

Set `PATH_TO_FX` to the `lib` folder of your JavaFX SDK, then run these
commands from the root of this repository.

Windows (PowerShell):

```powershell
$env:PATH_TO_FX = "C:\path\to\javafx-sdk\lib"
javac --module-path $env:PATH_TO_FX --add-modules javafx.controls,javafx.fxml -d out Pizza\src\pizza\*.java
Copy-Item Pizza\src\pizza\PizzaOrderApp.fxml out\pizza\
java --module-path $env:PATH_TO_FX --add-modules javafx.controls,javafx.fxml -cp out pizza.Main
```

macOS or Linux:

```bash
export PATH_TO_FX=/path/to/javafx-sdk/lib
javac --module-path "$PATH_TO_FX" --add-modules javafx.controls,javafx.fxml -d out Pizza/src/pizza/*.java
cp Pizza/src/pizza/PizzaOrderApp.fxml out/pizza/
java --module-path "$PATH_TO_FX" --add-modules javafx.controls,javafx.fxml -cp out pizza.Main
```

The copy step puts the FXML layout next to the compiled classes, where the app loads it from at startup.

## Project layout

- `Pizza/src/pizza/Main.java` - application entry point; loads the FXML.
- `Pizza/src/pizza/PizzaOrderApp.fxml` - the form layout.
- `Pizza/src/pizza/PizzaOrderAppController.java` - button handling, validation, and summary text.
- `Pizza/src/pizza/Pizza.java` - a small model class for type, size, price, and quantity.
