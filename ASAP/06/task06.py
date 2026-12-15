import string

s = input("Введите строку: ")
cleaned = s.translate(str.maketrans("", "", string.punctuation + "—«»…"))
words = cleaned.split()
print("Количество слов:", len(words))
