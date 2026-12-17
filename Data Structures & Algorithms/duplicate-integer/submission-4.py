class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        seen_num = set()

        for num in nums:
            #if num has alr been seen
            if num in seen_num:
                return True
            else:
                seen_num.add(num)

        return False
