#179
#5
#11
#[88,4,44,11,32]
#[88,4,44,11,32, 6]
#6
#[88,4,44,11,32, 6,7]
#6
#[88,4,44,11,32, 6,7, null]
# null

nums = [11,4,44,88,32]	#
print(sum(nums))		#
print(len(nums))		#
print(nums[0])			#
a=nums[0]				#
b=nums[len(nums)-1]		#
nums[0]=b				#
nums[len(nums)-1]=a		#
print(nums)			#
nums+=[6]				#
print(nums[5])			#
nums.append(7)			#
print(nums[-2:])		#
nums+=[]				#
print(nums[-1])		#