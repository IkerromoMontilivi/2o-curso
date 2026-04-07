x = 0
y = 0
gap = int(input("Introdueix el gap: "))


print("\nControls:")
print("d) Mou a la dreta")
print("a) Mou a l'esquerre")
print("w) Mou a dalt")
print("s) Mou a baix")
print("0) Sortir\n")

move = ''
while move != '0':
    
    move = input("Introdueix una opció: ").lower()
   
    if move == 'd':
        x += gap
    elif move == 'a':
        x -= gap
    elif move == 'w':
        y += gap
    elif move == 's':
        y -= gap
    else:
        print("Opció invàlida. Torna-ho a intentar.")

    print(f"Posició del robot: ({x}, {y})")

