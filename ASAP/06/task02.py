arr = [int(input(f"Элемент {i+1}: ")) for i in range(7)]
print("Палиндром" if arr == arr[::-1] else "Не палиндром")
