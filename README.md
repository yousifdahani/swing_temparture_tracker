# 🌡️ Swing Temperature Tracker

A simple Java Swing GUI application that converts temperature between **Celsius**, **Fahrenheit**, and **Kelvin** in real time using an interactive slider.

## 📸 Preview

<img width="303" height="233" alt="image" src="https://github.com/user-attachments/assets/774b5a12-b93a-465d-8af6-4ed612a53b52" />


## ✨ Features

- Interactive vertical `JSlider` (range: 0–100 °C)
- Live conversion to Fahrenheit and Kelvin as the slider moves
- Clean event-driven UI using `ChangeListener`
- Simple, readable Swing layout

## 🧮 Conversion Formulas Used

| From | To | Formula |
|------|-----|---------|
| Celsius | Fahrenheit | `F = C × 9/5 + 32` |
| Celsius | Kelvin | `K = C + 273.15` |

## 🛠️ Built With

- **Java** (Swing / AWT)
- `JFrame`, `JPanel`, `JSlider`, `JLabel`, `ChangeListener`

## ▶️ How to Run

1. Clone the repository
   ```bash
   git clone https://github.com/yousifdahani/swing_temparture_tracker.git
   ```
2. Navigate into the project folder
   ```bash
   cd swing_temparture_tracker
   ```
3. Compile and run
   ```bash
   javac TemperatureTracker.java
   java TemperatureTracker
   ```

Alternatively, open the project in **IntelliJ IDEA** (or any Java IDE) and run `TemperatureTracker.java` directly.

## 📚 What I Learned

- Handling GUI events with `ChangeListener`
- Structuring a basic Swing application (`JFrame` + `JPanel` + components)
- Writing reusable conversion logic instead of duplicating formulas
- Using Git and GitHub to version and publish a Java project

## 🚀 Possible Improvements

- Add a horizontal/vertical toggle for the slider
- Add color feedback (blue for cold, red for hot)
- Add a reset button
- Package as a runnable `.jar` file

---

*This project was built as a small hands-on exercise in Java Swing UI development.*
