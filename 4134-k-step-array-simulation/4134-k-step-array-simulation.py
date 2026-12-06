class Solution:
    def simulateArray(self, nums: list[int], k: int) -> list[int]:
        n=len(nums)
        
        for i in range(k):
            upd=nums.copy()
            for i in range(n):
                if i>0:
                    if nums[i]>nums[i-1]:
                        upd[i]+=1
                    
                if i<n-1:
                    if nums[i]<=nums[i+1]:
                        upd[i]-=1

            nums=upd

        return nums
                    