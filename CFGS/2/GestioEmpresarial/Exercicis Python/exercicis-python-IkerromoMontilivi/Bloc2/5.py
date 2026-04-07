def demanar_nom():
    nom = input("Introdueix el teu nom: ")
    print(f"Nom registrat: {nom}")
    return nom

def saludar(nom):
    if nom:
        print(f"Hola, {nom}!")
    else:
        print("Primer has de demanar el nom (opció 1).")

def parlar(nom):
    if nom:
        print(f"{nom} està parlant...")
    else:
        print("Primer has de demanar el nom (opció 1).")

def acomiadar(nom):
    if nom:
        print(f"Adéu, {nom}!")
    else:
        print("Adéu!")

nom = "" 
opcio = ""

while opcio != "4":
    print("\n--- Menú ---")
    print("1) Demanar nom")
    print("2) Saludar")
    print("3) Parlar")
    print("4) Acomiadar")
    
    opcio = input("Introdueix una opció: ")

    if opcio == "1":
        nom = demanar_nom()
    elif opcio == "2":
        saludar(nom)
    elif opcio == "3":
        parlar(nom)
    elif opcio == "4":
        acomiadar(nom)
    else:
        print("Opció invàlida. Torna-ho a intentar.")