import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SwingComponentsApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame mainFrame = new JFrame("Моско — Выберите задачу");
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            mainFrame.setSize(380, 420);
            mainFrame.setLayout(new GridLayout(8, 1, 8, 8));

            JButton b1 = new JButton("Задача 1 — Галочка (JCheckBox)");
            JButton b2 = new JButton("Задача 2 — Переключатель (JRadioButton)");
            JButton b3 = new JButton("Задача 3 — Выпадающий список (JComboBox)");
            JButton b4 = new JButton("Задача 4 — Список (JList)");
            JButton b5 = new JButton("Задача 5 — Ползунок (JSlider)");
            JButton b6 = new JButton("Задача 6 — Счётчик (JSpinner)");
            JButton b7 = new JButton("Задача 7 — Двойной ползунок");
            JButton b8 = new JButton("Задача 8 — Множественный выбор из группы");

            b1.addActionListener(e -> openCheckBoxDialog(mainFrame));
            b2.addActionListener(e -> openRadioDialog(mainFrame));
            b3.addActionListener(e -> openComboDialog(mainFrame));
            b4.addActionListener(e -> openListDialog(mainFrame));
            b5.addActionListener(e -> openSliderDialog(mainFrame));
            b6.addActionListener(e -> openSpinnerDialog(mainFrame));
            b7.addActionListener(e -> openDoubleSliderDialog(mainFrame));
            b8.addActionListener(e -> openMultiCheckDialog(mainFrame));

            mainFrame.add(b1); mainFrame.add(b2); mainFrame.add(b3); mainFrame.add(b4);
            mainFrame.add(b5); mainFrame.add(b6); mainFrame.add(b7); mainFrame.add(b8);

            mainFrame.setLocationRelativeTo(null);
            mainFrame.setVisible(true);
        });
    }

    private static JDialog createModal(JFrame parent, String title, int w, int h) {
        JDialog d = new JDialog(parent, "Моско — " + title, true);
        d.setSize(w, h);
        d.setLocationRelativeTo(parent);
        d.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        return d;
    }

    private static void openCheckBoxDialog(JFrame parent) {
        JDialog d = createModal(parent, "Задача 1 — Галочка (JCheckBox)", 320, 140);
        d.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 30));
        JCheckBox cb = new JCheckBox("Включить режим");
        cb.addItemListener(e -> System.out.println("Галочка: " + (cb.isSelected() ? "ВКЛ" : "ВЫКЛ")));
        d.add(cb);
        d.setVisible(true);
    }

    private static void openRadioDialog(JFrame parent) {
        JDialog d = createModal(parent, "Задача 2 — Переключатель", 340, 180);
        d.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 30));
        ButtonGroup group = new ButtonGroup();
        for (int i = 1; i <= 3; i++) {
            String name = "Вариант " + i;
            JRadioButton rb = new JRadioButton(name);
            rb.addActionListener(e -> System.out.println("Выбран " + name));
            group.add(rb);
            d.add(rb);
        }
        d.setVisible(true);
    }

    private static void openComboDialog(JFrame parent) {
        JDialog d = createModal(parent, "Задача 3 — Выпадающий список", 340, 150);
        d.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 30));
        JComboBox<String> combo = new JComboBox<>(new String[]{"Пункт A", "Пункт B", "Пункт C"});
        combo.addActionListener(e -> System.out.println("Выпадающий список: " + combo.getSelectedItem()));
        d.add(combo);
        d.setVisible(true);
    }

    private static void openListDialog(JFrame parent) {
        JDialog d = createModal(parent, "Задача 4 — Список (JList)", 320, 220);
        JList<String> list = new JList<>(new String[]{"Строка 1", "Строка 2", "Строка 3", "Строка 4", "Строка 5"});
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && list.getSelectedValue() != null) {
                System.out.println("Выбрана: " + list.getSelectedValue());
            }
        });
        d.add(new JScrollPane(list));
        d.setVisible(true);
    }

    private static void openSliderDialog(JFrame parent) {
        JDialog d = createModal(parent, "Задача 5 — Ползунок", 360, 160);
        d.setLayout(new BorderLayout(10, 10));
        JSlider slider = new JSlider(0, 100, 50);
        slider.setMajorTickSpacing(25);
        slider.setMinorTickSpacing(5);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.addChangeListener(e -> System.out.println("Ползунок: " + slider.getValue()));
        d.add(slider, BorderLayout.CENTER);
        d.setVisible(true);
    }

    private static void openSpinnerDialog(JFrame parent) {
        JDialog d = createModal(parent, "Задача 6 — Счётчик (JSpinner)", 320, 140);
        d.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 30));
        JSpinner spinner = new JSpinner(new SpinnerNumberModel(5, 0, 100, 1));
        spinner.setPreferredSize(new Dimension(100, 30));
        spinner.addChangeListener(e -> System.out.println("Счётчик: " + spinner.getValue()));
        d.add(spinner);
        d.setVisible(true);
    }

    private static void openDoubleSliderDialog(JFrame parent) {
        JDialog d = createModal(parent, "Задача 7 — Двойной ползунок", 400, 230);
        d.setLayout(new GridLayout(4, 1, 5, 5));

        JLabel fromLbl = new JLabel("От: 20", SwingConstants.CENTER);
        JSlider fromSlider = new JSlider(0, 100, 20);
        fromSlider.setMajorTickSpacing(20);
        fromSlider.setPaintTicks(true);
        fromSlider.setPaintLabels(true);

        JLabel toLbl = new JLabel("До: 80", SwingConstants.CENTER);
        JSlider toSlider = new JSlider(0, 100, 80);
        toSlider.setMajorTickSpacing(20);
        toSlider.setPaintTicks(true);
        toSlider.setPaintLabels(true);

        fromSlider.addChangeListener(e -> {
            if (fromSlider.getValue() > toSlider.getValue()) toSlider.setValue(fromSlider.getValue());
            fromLbl.setText("От: " + fromSlider.getValue());
            System.out.println("Диапазон: " + fromSlider.getValue() + " " + toSlider.getValue());
        });
        toSlider.addChangeListener(e -> {
            if (toSlider.getValue() < fromSlider.getValue()) fromSlider.setValue(toSlider.getValue());
            toLbl.setText("До: " + toSlider.getValue());
            System.out.println("Диапазон: " + fromSlider.getValue() + " " + toSlider.getValue());
        });

        d.add(fromLbl); d.add(fromSlider); d.add(toLbl); d.add(toSlider);
        d.setVisible(true);
    }

    private static void openMultiCheckDialog(JFrame parent) {
        JDialog d = createModal(parent, "Задача 8 — Множественный выбор", 340, 240);
        d.setLayout(new GridLayout(5, 1, 5, 5));
        List<JCheckBox> boxes = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            JCheckBox cb = new JCheckBox("Вариант " + i);
            boxes.add(cb);
            d.add(cb);
        }
        for (JCheckBox cb : boxes) {
            cb.addItemListener(e -> {
                StringBuilder sb = new StringBuilder("Выбрано: ");
                for (JCheckBox b : boxes) {
                    if (b.isSelected()) sb.append(b.getText()).append("; ");
                }
                System.out.println(sb.toString().trim());
            });
        }
        d.setVisible(true);
    }
}
