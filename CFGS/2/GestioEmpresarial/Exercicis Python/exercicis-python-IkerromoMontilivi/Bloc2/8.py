def factorial(n):
    acum = n
    for i in range(n-1, 1, -1):
        acum = acum * i
        
    print(acum)

def factorialR(n):
    r = 1
    if n > 1:
        r = n * factorialR(n - 1)
    return r


factorial(6)
print(factorialR(6))
