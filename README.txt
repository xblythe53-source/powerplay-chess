PowerPlay Chess (JavaFX)

You need a JDK (17 or newer) and the JavaFX SDK (from gluonhq.com/products/javafx).
Replace PATH_TO_FX with the lib folder inside the JavaFX SDK.

Compile:
  javac --module-path PATH_TO_FX --add-modules javafx.controls -d out src/*.java

Run:
  java --module-path PATH_TO_FX --add-modules javafx.controls -cp out Main

In an IDE (IntelliJ, Eclipse, VS Code), add the JavaFX libraries to the project and
put these VM options on the run configuration:
  --module-path PATH_TO_FX --add-modules javafx.controls

Saves and stats go in a folder called .powerplay-chess in your home folder.
