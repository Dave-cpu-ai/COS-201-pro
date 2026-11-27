
# Program to display the first 100 numbers of the Fibonacci sequence

a = 0
b = 1

print("First 100 numbers of the Fibonacci sequence:")

for i in range(100):
    print(a, end=" ")
    a, b = b, a + b
