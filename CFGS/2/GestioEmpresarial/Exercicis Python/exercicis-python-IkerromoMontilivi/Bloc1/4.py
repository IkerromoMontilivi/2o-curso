n1 = int(input("Escriu el primer numero: "))
n2 = int(input("Escriu el segon numero: "))
if(n1%n2==0):
    print(n1,"es divisible per",n2)
if(n2%n1==0):
    print(n2,"es divisible per",n1)

if(n1>n2):
    print(n1,"es major que",n2)
elif (n1<n2):
    print(n1,"es menor que",n2)
else:
    print(n1,"es igual que",n2)