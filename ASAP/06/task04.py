s = input("Введите строку: ")
if not s:
    print("")
else:
    res = []
    count = 1
    for i in range(1, len(s)):
        if s[i] == s[i - 1]:
            count += 1
        else:
            res.append(f"{s[i - 1]}{count}")
            count = 1
    res.append(f"{s[-1]}{count}")
    print("".join(res))
