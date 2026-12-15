a = input("Первая строка: ").replace(" ", "").lower()
b = input("Вторая строка: ").replace(" ", "").lower()
print("Анаграммы" if sorted(a) == sorted(b) else "Не анаграммы")
