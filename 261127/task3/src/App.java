import java.awt.*;
import javax.swing.*;

public class App {
    // количество букв в имени и фамилии (замените на свои значения)
    private static final int NAME_LEN = 5;    // высота
    private static final int SURNAME_LEN = 7; // ширина

    public static void main(String[] args) {
        JFrame frame = new JFrame("Задание 3 и Фамилия");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // цвет всего окна голубой
        Container content = frame.getContentPane();
        content.setBackground(Color.CYAN);

        // задать размер и положение одним методом setBounds (ближе к правому краю)
        frame.setBounds(800, 200, 450, 350);

        // используем null-layout, чтобы задать размеры компонентов вручную
        content.setLayout(null);

        // неизменяемый многострочный текст: высота = NAME_LEN, ширина = SURNAME_LEN
        JTextArea readOnly = new JTextArea("Неизменяемый\nмногострочный\nтекст");
        readOnly.setEditable(false);
        readOnly.setRows(NAME_LEN);
        readOnly.setColumns(SURNAME_LEN);
        readOnly.setBounds(20, 20, SURNAME_LEN * 10, NAME_LEN * 20);
        content.add(readOnly);

        // многострочное поле ввода: те же размеры
        JTextArea editable = new JTextArea();
        editable.setRows(NAME_LEN);
        editable.setColumns(SURNAME_LEN);
        editable.setBounds(20, 20 + NAME_LEN * 20 + 10, SURNAME_LEN * 10, NAME_LEN * 20);
        content.add(editable);

        // кнопка "Не нажимай" с изменённым цветом
        JButton button = new JButton("Не нажимай");
        button.setBackground(Color.ORANGE);
        button.setBounds(20, 20 + 2 * (NAME_LEN * 20 + 10) + 10, 150, 30);
        content.add(button);

        // флажок с текстом
        JCheckBox checkBox = new JCheckBox("Согласен");
        checkBox.setOpaque(false); // чтобы был виден голубой фон окна
        checkBox.setBounds(20, 20 + 2 * (NAME_LEN * 20 + 10) + 50, 150, 30);
        content.add(checkBox);

        frame.setVisible(true);
    }
}