llista_de_llistes = [
    [0, 1],
    [2, 3],
    [4, 5],
    [6, 7],
    [8, 9],
    [10, 11]
]

print(llista_de_llistes[0][0])
print(llista_de_llistes[len(llista_de_llistes)-1][len(llista_de_llistes[len(llista_de_llistes)-1])-1])

for i in llista_de_llistes:
    for j in i:
        print(j)