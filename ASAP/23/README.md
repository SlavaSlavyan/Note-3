# Задание 23 — Swing и ООП: «Крестики-нолики» и «Виселица»

**Язык:** Java (Swing + ООП)

## Структура
- `tictactoe/` — Задание 1: игра «Крестики-нолики» 3×3:
  - `Cell.java` — перечисление `{EMPTY, X, O}`
  - `IllegalMoveException.java` — собственное исключение
  - `TicTacToeModel.java` — инкапсулированная модель и проверка победы/ничьи
  - `TicTacToeFrame.java` — Swing-представление с подсветкой выигрышной линии и кнопкой «Новая игра»
- `hangman/` — Задание 2: игра «Виселица»:
  - `InvalidGuessException.java` — собственное исключение для некорректного ввода
  - `HangmanModel.java` — инкапсулированная модель (`guess`, `reset`, `getMaskedWord`, `getErrors`, `isWon`, `isLost`)
  - `GallowsPane.java` — отдельный компонент отрисовки виселицы (наследник `JPanel`)
  - `HangmanFrame.java` — Swing-окно с обработкой исключений `try/catch`
