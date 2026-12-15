# GUI в Java: библиотека Swing, изучение компонентов (Теория)

---

## 1. Галочка, вкл/выкл (`JCheckBox`)
- **Создание:** `JCheckBox cb = new JCheckBox("Включить режим", false);`
- **Внешний вид:** `setFont(...)`, `setForeground(...)`, `setIcon(...)` / `setSelectedIcon(...)`, `setFocusPainted(false)`.
- **Изменение состояния:** `cb.isSelected()` / `cb.setSelected(true)`. Подписка через `addItemListener(e -> ...)` или `addActionListener(e -> ...)`.
- **Особенности:** независимый бинарный переключатель (вкл/выкл).
- **Пример:**
```java
JCheckBox cb = new JCheckBox("Включить режим");
cb.addItemListener(e -> System.out.println("Галочка: " + (cb.isSelected() ? "ВКЛ" : "ВЫКЛ")));
```

---

## 2. Переключатель, один из группы (`JRadioButton` + `ButtonGroup`)
- **Создание:** создаются несколько `JRadioButton` и объединяются в логический объект `ButtonGroup` (сам `ButtonGroup` на панель не добавляется).
- **Внешний вид:** `setFont(...)`, `setHorizontalTextPosition(...)`, `setOpaque(false)`.
- **Изменение состояния:** `isSelected()`, `addActionListener(...)`. При выборе одной кнопки остальные в группе автоматически снимаются.
- **Особенности:** гарантирует взаимоисключающий выбор ровно одного варианта.
- **Пример:**
```java
JRadioButton r1 = new JRadioButton("Вариант 1", true);
JRadioButton r2 = new JRadioButton("Вариант 2");
ButtonGroup group = new ButtonGroup();
group.add(r1); group.add(r2);
r1.addActionListener(e -> System.out.println("Выбран Вариант 1"));
```

---

## 3. Переключатель, несколько из группы (набор `JCheckBox`)
- **Создание:** несколько объектов `JCheckBox` размещаются в общей панели (например, `JPanel` с `BoxLayout` или `GridLayout`) **без** `ButtonGroup`.
- **Внешний вид:** оформление рамкой `BorderFactory.createTitledBorder("Выберите варианты")`.
- **Изменение состояния:** общий `ItemListener` перебирает список всех чекбоксов и собирает отмеченные (`isSelected()`).
- **Особенности:** пользователь может отметить от 0 до N вариантов одновременно.
- **Пример:**
```java
JCheckBox[] boxes = { new JCheckBox("Вариант 1"), new JCheckBox("Вариант 2") };
for (JCheckBox b : boxes) {
    b.addItemListener(e -> System.out.println(b.getText() + ": " + b.isSelected()));
}
```

---

## 4. Выпадающий список (`JComboBox<T>`)
- **Создание:** `JComboBox<String> combo = new JComboBox<>(new String[]{"Пункт A", "Пункт B", "Пункт C"});`
- **Внешний вид:** `setEditable(true/false)`, `setMaximumRowCount(5)`, кастомный `ListCellRenderer`.
- **Изменение состояния:** `getSelectedItem()`, `getSelectedIndex()`, `addActionListener(...)` или `addItemListener(...)`.
- **Особенности:** экономит место на форме; при `setEditable(true)` позволяет вводить произвольное значение.
- **Пример:**
```java
JComboBox<String> combo = new JComboBox<>(new String[]{"Пункт A", "Пункт B", "Пункт C"});
combo.addActionListener(e -> System.out.println("Выбрано: " + combo.getSelectedItem()));
```

---

## 5. Список, видно несколько строк (`JList<T>`)
- **Создание:** `JList<String> list = new JList<>(new String[]{"Строка 1", "Строка 2", "Строка 3"});` (обычно оборачивается в `new JScrollPane(list)`).
- **Внешний вид:** `setVisibleRowCount(4)`, `setSelectionMode(ListSelectionModel.SINGLE_SELECTION)` или `MULTIPLE_INTERVAL_SELECTION`.
- **Изменение состояния:** `addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) ... })`, `getSelectedValue()`, `getSelectedValuesList()`.
- **Особенности:** проверка `!e.getValueIsAdjusting()` предотвращает двойное срабатывание события при нажатии и отпускании мыши.
- **Пример:**
```java
JList<String> list = new JList<>(new String[]{"Строка 1", "Строка 2", "Строка 3"});
list.addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting()) System.out.println("Выбрана: " + list.getSelectedValue());
});
```

---

## 6. Полоса с ползунком (`JSlider`)
- **Создание:** `JSlider slider = new JSlider(0, 100, 50);` (min, max, текущее значение).
- **Внешний вид:** `setMajorTickSpacing(25)`, `setMinorTickSpacing(5)`, `setPaintTicks(true)`, `setPaintLabels(true)`, `setSnapToTicks(true)`.
- **Изменение состояния:** `getValue()`, `setValue(int)`, слушатель `addChangeListener(e -> ...)`.
- **Особенности:** удобен для непрерывного выбора числа в диапазоне; `getValueIsAdjusting()` позволяет реагировать только после отпускания ползунка.
- **Пример:**
```java
JSlider slider = new JSlider(0, 100, 50);
slider.setMajorTickSpacing(25);
slider.setPaintTicks(true);
slider.setPaintLabels(true);
slider.addChangeListener(e -> System.out.println("Ползунок: " + slider.getValue()));
```

---

## 7. Двойной ползунок в Swing: есть ли и как реализовать?
**В стандартной библиотеке Swing двойного ползунка (RangeSlider) нет.**
Реализовать его можно двумя способами:
1. **Связать два `JSlider` («От» и «До»)** — самый простой и надёжный способ: при движении «От» проверяется `minSlider.getValue() <= maxSlider.getValue()`, и наоборот.
2. **Написать собственный компонент** (наследник `JComponent` / `JSlider` с собственной отрисовкой `paintComponent` и обработкой `MouseListener`/`MouseMotionListener` для двух бегунков).

**Пример через два связанных `JSlider`:**
```java
JSlider from = new JSlider(0, 100, 20);
JSlider to = new JSlider(0, 100, 80);
from.addChangeListener(e -> {
    if (from.getValue() > to.getValue()) to.setValue(from.getValue());
    System.out.println("Диапазон: " + from.getValue() + " - " + to.getValue());
});
to.addChangeListener(e -> {
    if (to.getValue() < from.getValue()) from.setValue(to.getValue());
    System.out.println("Диапазон: " + from.getValue() + " - " + to.getValue());
});
```

---

## 8. Счётчик со стрелками (`JSpinner`)
- **Создание:** `JSpinner spinner = new JSpinner(new SpinnerNumberModel(5, 0, 100, 1));` (значение, min, max, шаг). Также существуют `SpinnerListModel` и `SpinnerDateModel`.
- **Внешний вид:** настройка редактора `((JSpinner.DefaultEditor) spinner.getEditor()).getTextField().setHorizontalAlignment(JTextField.CENTER);`.
- **Изменение состояния:** `getValue()`, `setValue(Object)`, слушатель `addChangeListener(e -> ...)`.
- **Особенности:** совмещает текстовый ввод с пошаговым изменением стрелками и строгой проверкой границ.
- **Пример:**
```java
JSpinner spinner = new JSpinner(new SpinnerNumberModel(5, 0, 100, 1));
spinner.addChangeListener(e -> System.out.println("Счётчик: " + spinner.getValue()));
```
