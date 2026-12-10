# Лабораторная работа № 10. Графические приложения на JavaFX

**ФИО автора:** _Фамилия Имя Отчество_
**Группа:** _XXX_

## Описание

Два JavaFX-приложения, интерфейсы описаны в FXML (`src/main/resources`), логика — в контроллерах.

1. **Калькулятор** (`lab10.calculator`) — вещественные положительные и отрицательные числа, `+ − × ÷`,
   последовательное выполнение действий (`2 + 3 × 4 = 20`), сообщение об ошибке при делении на 0
   (после ошибки приложение продолжает работать). Ввод с экранных кнопок и с клавиатуры;
   некорректная запись невозможна: нет текстового поля, модель принимает только цифры,
   одну десятичную точку и знак минус.
   Клавиатура: цифры, `.` или `,`, `+ - * /`, `Enter` или `=` — результат, `Backspace` — стереть символ,
   `Esc` или `Delete` — сброс. Клавиша `-` сразу после оператора начинает отрицательное число (`5 * -3`).
2. **Геометрические фигуры** (`lab10.shapes`, пакет `geometry2d`) — кнопки добавляют на холст
   круг, эллипс, прямоугольник, квадрат или треугольник случайного размера, цвета и положения.
   Левая кнопка мыши — захват и перетаскивание (захваченная фигура выходит на передний план,
   порядок остальных по оси z не меняется). Правая кнопка — случайный цвет фигуры.

Окна масштабируются, заданы минимальные размеры.

## Требования

* JDK 25
* Maven 3.9+ (JavaFX 25 подтягивается автоматически из Maven Central)

## Сборка

```
mvn clean compile
```

## Запуск

Калькулятор:

```
mvn javafx:run@calculator
```

Геометрические фигуры:

```
mvn javafx:run@shapes
```

### Запуск вручную с JavaFX SDK

Скачайте JavaFX SDK 25, задайте `PATH_TO_FX` (путь к каталогу `lib` SDK), затем после `mvn compile`:

```
java --module-path "$PATH_TO_FX" --add-modules javafx.controls,javafx.fxml -cp target/classes lab10.calculator.CalculatorMain
java --module-path "$PATH_TO_FX" --add-modules javafx.controls,javafx.fxml -cp target/classes lab10.shapes.ShapesMain
```

### Запуск из IDE

Откройте проект как Maven-проект (JDK 25) и запустите класс `lab10.calculator.CalculatorMain`
или `lab10.shapes.ShapesMain` (классы `*Main` не наследуют `Application`, поэтому запуск
работает без дополнительных VM-опций).

## Структура

```
pom.xml
src/main/java/geometry2d/        Figure2D, Circle, Ellipse, Rectangle, Square, Triangle
src/main/java/lab10/calculator/  CalculatorApp, CalculatorMain, CalculatorController, CalculatorModel, Operation
src/main/java/lab10/shapes/      ShapesApp, ShapesMain, ShapesController
src/main/resources/lab10/calculator/  calculator.fxml, calculator.css
src/main/resources/lab10/shapes/      shapes.fxml
```
