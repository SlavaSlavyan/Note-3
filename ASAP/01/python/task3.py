score = 0

print("Вопрос 1: Какая планета ближайшая к Солнцу?")
print("1) Венера  2) Меркурий  3) Марс")
if input("Ваш ответ: ").strip() == "2":
    score += 1
    print("Верно!\n")
else:
    print("Неверно! Правильный ответ: 2\n")

print("Вопрос 2: Сколько бит в одном байте?")
print("1) 4  2) 8  3) 16")
if input("Ваш ответ: ").strip() == "2":
    score += 1
    print("Верно!\n")
else:
    print("Неверно! Правильный ответ: 2\n")

print("Вопрос 3: Какой язык используется для создания стилей веб-страниц?")
print("1) HTML  2) CSS  3) SQL")
if input("Ваш ответ: ").strip() == "2":
    score += 1
    print("Верно!\n")
else:
    print("Неверно! Правильный ответ: 2\n")

print("Вопрос 4: Чему равно 2^10?")
print("1) 512  2) 1000  3) 1024")
if input("Ваш ответ: ").strip() == "3":
    score += 1
    print("Верно!\n")
else:
    print("Неверно! Правильный ответ: 3\n")

print("Вопрос 5: Столица Японии?")
print("1) Токио  2) Сеул  3) Пекин")
if input("Ваш ответ: ").strip() == "1":
    score += 1
    print("Верно!\n")
else:
    print("Неверно! Правильный ответ: 1\n")

print("Вопрос 6: Какой тип данных хранит true/false?")
print("1) int  2) boolean  3) string")
if input("Ваш ответ: ").strip() == "2":
    score += 1
    print("Верно!\n")
else:
    print("Неверно! Правильный ответ: 2\n")

print("Вопрос 7: Сколько дней в високосном году?")
print("1) 365  2) 366  3) 364")
if input("Ваш ответ: ").strip() == "2":
    score += 1
    print("Верно!\n")
else:
    print("Неверно! Правильный ответ: 2\n")

if score == 7:
    grade = 5
elif score >= 5:
    grade = 4
elif score >= 3:
    grade = 3
else:
    grade = 2

print(f"Правильных ответов: {score} из 7. Ваша оценка: {grade}")
