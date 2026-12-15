day = int(input("Введите день: "))
month = int(input("Введите месяц: "))
year = int(input("Введите год: "))

is_leap = (year % 4 == 0 and year % 100 != 0) or (year % 400 == 0)

if year < 1 or month < 1 or month > 12 or day < 1:
    print("Такой даты не существует.")
else:
    days_in_month = [0, 31, 29 if is_leap else 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31]
    if day <= days_in_month[month]:
        print(f"Дата {day:02d}.{month:02d}.{year} существует.")
    else:
        print("Такой даты не существует.")
