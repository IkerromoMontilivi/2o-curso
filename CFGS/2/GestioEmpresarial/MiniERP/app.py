import models
import config
import logic as logic
import os
import sys

print('BENVINGUT AL MINI-ERP')

def mostrar_productes(productes):
    print("\n--- LLISTAT DE PRODUCTES (INVENTARI) ---")
    if not productes:
        print("No hi ha productes registrats.")
        return
    
    print(f"{'ID':<5} | {'SKU':<8} | {'NOM':<30} | {'PREU':<10} | {'STOCK':<5}")
    print("-" * 65)
    
    for p in productes:
        print(f"{p.id:<5} | {p.sku:<8} | {p.nom:<30} | {p.preu:<10.2f} | {p.stock:<5}")

def ajustar_stock_ui(usuari_actual):
    print("\n--- AJUSTAR ESTOC (Accés Empleat/Admin) ---")
    
    # 1. Carregar els productes per mostrar
    productes = logic.obtenir_productes()
    if not productes:
        print("No hi ha productes per ajustar.")
        return

    mostrar_productes(productes)
    
    while True:
        try:
            # 2. Demanar ID
            opcio = input("Introdueix l'ID del producte per ajustar l'estoc (o 't' per tornar): ")
            if opcio.lower() == 't':
                return

            producte_id = int(opcio)
            
            # 3. Validar si l'ID existeix en la llista
            producte_existeix = any(p.id == producte_id for p in productes)
            if not producte_existeix:
                print("ID de producte no vàlid. Si us plau, introdueix un ID de la llista.")
                continue

            # 4. Demanar nou estoc
            nou_estoc_str = input("Introdueix el NOU VALOR d'estoc: ")
            
            try:
                nou_estoc = int(nou_estoc_str)
            except ValueError:
                print("El nou valor d'estoc ha de ser un número sencer.")
                continue
            
            if nou_estoc < 0:
                print("L'estoc no pot ser negatiu.")
                continue

            # 5. Cridar la lògica de negoci
            producte_modificat = logic.ajustar_stock_producte(producte_id, nou_estoc)
            
            if producte_modificat:
                print(f"Estoc del producte '{producte_modificat.nom}' (ID: {producte_id}) actualitzat a {nou_estoc}.")
            else:
                print("No s'ha pogut actualitzar l'estoc. Revisa els missatges d'error.")
            
            break
        except ValueError:
            print("Entrada no vàlida. Si us plau, introdueix un número o 't'.")
        except Exception as e:
            print(f"S'ha produït un error inesperat: {e}")

def menu_inventari(usuari_actual):
    es_admin = (usuari_actual.rol == 'admin')

    while True:
        print("\n--- GESTIÓ D'INVENTARI ---")
        print("1. Llistar Productes (Inventari)")
        print("2. Ajustar Estoc d'un Producte")

        if es_admin:
            print("3. Crear Producte (ADMIN)")
            print("4. Eliminar Producte (ADMIN)")
            print("5. Tornar al Menú Principal")
        else:
            print("3. Tornar al Menú Principal")

        opcio = input("Selecciona una opció: ")

        if opcio == '1':
            productes = logic.obtenir_productes()
            mostrar_productes(productes)

        elif opcio == '2':
            ajustar_stock_ui(usuari_actual)

        elif es_admin and opcio == '3':
            crear_producte_ui()

        elif es_admin and opcio == '4':
            eliminar_producte_ui()

        elif (not es_admin and opcio == '3') or (es_admin and opcio == '5'):
            break

        else:
            print("Opció no vàlida.")

def crear_nova_comanda(usuari_actual):
    clients = logic.obtenir_clients()
    if not clients:
        print("No hi ha clients registrats. Impossible crear comanda.")
        return

    print("\n--- SELECCIONA CLIENT ---")
    for i, c in enumerate(clients):
        print(f"{i+1}. {c.nom}")
    
    try:
        client_index = int(input("Selecciona el client (número): ")) - 1
        client_seleccionat = clients[client_index]
    except (ValueError, IndexError):
        print("Selecció de client no vàlida.")
        return

    productes_comanda = []
    
    while True:
        productes = logic.obtenir_productes()
        if not productes:
            print("No hi ha productes disponibles.")
            break

        print("\n--- AFEGIR PRODUCTE A LA COMANDA ---")
        mostrar_productes(productes)
        
        product_map = {p.id: p for p in productes}
        
        producte_id_str = input("Introdueix l'ID del producte a afegir (o 'f' per finalitzar): ")
        
        if producte_id_str.lower() == 'f':
            break
        
        try:
            producte_id = int(producte_id_str)
            if producte_id not in product_map:
                print("ID de producte no vàlid.")
                continue

            quantitat = int(input(f"Introdueix la quantitat per '{product_map[producte_id].nom}': "))
            
            if quantitat <= 0:
                print("La quantitat ha de ser superior a zero.")
                continue

            if product_map[producte_id].stock < quantitat:
                print(f"Estoc insuficient. Només queden {product_map[producte_id].stock} unitats.")
                continue

            productes_comanda.append((producte_id, quantitat))
            print(f"Afegit {quantitat} x {product_map[producte_id].nom} a la comanda.")
        
        except ValueError:
            print("Entrada no vàlida.")
        
    if productes_comanda:
        comanda = logic.crear_comanda(client_seleccionat.id, usuari_actual, productes_comanda)
        if comanda:
            print(f"\nCOMANDA CREADA CORRECTAMENT! ID: {comanda.id}, Total: {comanda.total:.2f}€")
        else:
            print("\nERROR en crear la comanda.")

def mostrar_comandes():
    comandes = logic.obtenir_comandes()
    print("\n--- LLISTAT DE COMANDES ---")
    if not comandes:
        print("No hi ha comandes registrades.")
        return
    
    print(f"{'ID':<5} | {'DATA':<19} | {'CLIENT':<20} | {'CREADOR':<10} | {'TOTAL':<10} | {'ESTAT':<10}")
    print("-" * 80)
    
    for c in comandes:
        client_nom = c.client.nom if c.client else 'N/A'
        creator_username = c.creator.username if c.creator else 'N/A'
        print(f"{c.id:<5} | {c.data.strftime('%Y-%m-%d %H:%M:%S'):<19} | {client_nom:<20} | {creator_username:<10} | {c.total:<10.2f} | {c.estat:<10}")


def menu_comandes(usuari_actual):
    es_admin = (usuari_actual.rol == 'admin')

    while True:
        print("\n--- GESTIÓ DE COMANDES ---")
        print("1. Llistar Comandes")
        print("2. Crear Nova Comanda")

        if es_admin:
            print("3. Canviar Estat d'una Comanda (ADMIN)")
            print("4. Eliminar Comanda (ADMIN)")
            print("5. Tornar al Menú Principal")
        else:
            print("3. Tornar al Menú Principal")

        opcio = input("Selecciona una opció: ")

        if opcio == '1':
            mostrar_comandes()

        elif opcio == '2':
            crear_nova_comanda(usuari_actual)

        elif es_admin and opcio == '3':
            canviar_estat_comanda_ui()

        elif es_admin and opcio == '4':
            eliminar_comanda_ui()

        elif (not es_admin and opcio == '3') or (es_admin and opcio == '5'):
            break

        else:
            print("Opció no vàlida.")

def menu_principal(usuari_actual):

    while True:
        print(f"\n--- MENÚ PRINCIPAL MINI-ERP ({usuari_actual.rol.upper()}) ---")
        print("1. Gestió d'Inventari (Productes)")
        print("2. Gestió de Comandes (Clients i Vendes)")
        print("3. Tancar Sessió")

        opcio = input("Selecciona una opció: ")

        if opcio == '1':
            menu_inventari(usuari_actual)
        elif opcio == '2':
            menu_comandes(usuari_actual)


        elif opcio == '3':
            break
        else:
            print("Opció no vàlida.")


def run_login():
    usuari_logat = None
    while not usuari_logat:
        print("\n--- LOGIN MINI-ERP ---")
        username = input("Usuari: ")
        password = input("Contrasenya: ")
        
        usuari_logat = logic.validar_credencials(username, password)
        
        if usuari_logat:
            print(f"Benvingut, {usuari_logat.username} ({usuari_logat.rol}).")
            menu_principal(usuari_logat)
        else:
            print("Credencials incorrectes. Torna-ho a provar.")

def canviar_estat_comanda_ui():
    print("\n--- CANVIAR ESTAT COMANDA (ADMIN) ---")
    comandes = logic.obtenir_comandes()
    mostrar_comandes()

    try:
        comanda_id = int(input("Introdueix l'ID de la comanda: "))
        print("Nous estats possibles: pendent, enviat, cancel·lat")
        nou_estat = input("Introdueix el nou estat: ").lower()

        if nou_estat not in ["pendent", "enviat", "cancel·lat"]:
            print("Estat invàlid.")
            return

        resultat = logic.canviar_estat_comanda(comanda_id, nou_estat)
        if resultat:
            print("Estat actualitzat correctament.")
        else:
            print("ERROR en actualitzar l'estat.")

    except:
        print("Entrada no vàlida.")


def eliminar_comanda_ui():
    print("\n--- ELIMINAR COMANDA (ADMIN) ---")
    comandes = logic.obtenir_comandes()
    mostrar_comandes()

    try:
        comanda_id = int(input("Introdueix l'ID de la comanda a eliminar: "))
        resultat = logic.eliminar_comanda(comanda_id)

        if resultat:
            print("Comanda eliminada correctament.")
        else:
            print("No s'ha pogut eliminar la comanda.")

    except:
        print("Entrada no vàlida.")

def crear_producte_ui():
    print("\n--- CREAR PRODUCTE (ADMIN) ---")
    nom = input("Nom del producte: ")
    sku = input("SKU: ")
    preu = float(input("Preu: "))
    stock = int(input("Stock inicial: "))

    import logic
    producte = logic.crear_producte(nom, sku, preu, stock)

    if producte:
        print(f"Producte creat correctament! ID: {producte.id}")
    else:
        print("ERROR: No s'ha pogut crear el producte.")


def eliminar_producte_ui():
    print("\n--- ELIMINAR PRODUCTE (ADMIN) ---")

    import logic
    productes = logic.obtenir_productes()
    mostrar_productes(productes)

    try:
        prod_id = int(input("Introdueix l'ID a eliminar: "))
        resultat = logic.eliminar_producte(prod_id)

        if resultat:
            print("Producte eliminat correctament.")
        else:
            print("No s'ha pogut eliminar el producte.")
    except:
        print("Entrada no vàlida.")


if __name__ == '__main__':
    run_login()


