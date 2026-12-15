Book = {}
n = int(input("Сколько контактов добавить? "))
for i in range(n):
    name = input(f"Имя {i+1}: ").strip()
    phone = input(f"Телефон {i+1}: ").strip()
    Book[name] = phone

print("\nВсе контакты:")
for name, phone in Book.items():
    print(f"{name} -> {phone}")
print("Телефон Ани:", Book.get("Аня", "Не найден"))
print("Есть ли Петя в книге:", "Петя" in Book)
print("Размер книги:", len(Book))
