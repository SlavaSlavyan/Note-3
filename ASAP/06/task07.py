s = input("Введите строку: ").lower()
vowels = set("аеёиоуыэюяaeiou")
count = sum(1 for ch in s if ch in vowels)
print("Количество гласных:", count)
