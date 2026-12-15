Book = {
    "Аня": "+7-999-111-22-33",
    "Иван": "+7-999-222-33-44",
    "Оля": "+7-999-333-44-55",
}

print("Все контакты:")
for name, phone in Book.items():
    print(f"{name} -> {phone}")

print("Телефон Ани:", Book.get("Аня"))
print("Есть ли Петя в книге:", "Петя" in Book)
print("Размер книги:", len(Book))
