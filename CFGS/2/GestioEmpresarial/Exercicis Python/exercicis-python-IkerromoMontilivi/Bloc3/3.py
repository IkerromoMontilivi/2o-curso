nums = [1, 2, 3]
x = int(input("Introdueix un número: "))
for i in range(len(nums)):
    nums[i] = nums[i] * x

print(nums)