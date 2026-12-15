matrix = [[3, -7, 1], [-9, 2, -8], [4, -6, 5]]
result = [[0 if x < 0 else x for x in row] for row in matrix]
for row in result:
    print(row)
