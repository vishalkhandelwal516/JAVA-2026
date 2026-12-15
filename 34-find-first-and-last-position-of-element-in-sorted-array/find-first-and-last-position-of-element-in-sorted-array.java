class Solution {
    public int[] searchRange(int[] nums, int target) 
    {
        int[] ans = new int[2];
        ans[0] = findFirst(nums,target);
        ans[1] = findLast(nums,target);
        return ans;
    }

    int findFirst(int[]nums,int target)
    {
        int left = 0;
        int right = nums.length-1;
        int answer = -1;
        while(left<=right)
        {
            int mid = left + (right - left)/2;
            if(nums[mid]==target) 
            {
                answer=mid; 
                right = mid -1;
            } else if(nums[mid]<target) left = mid + 1;
            else right = mid-1;
        }
        return answer;
    }
    int findLast(int[]nums,int target)
    {
        int left = 0;
        int right = nums.length-1;
        int answer = -1;
        while(left<=right)
        {
            int mid = left + (right - left)/2;
            if(nums[mid]==target) 
            {
                answer=mid; 
                left = mid + 1;
            } else if(nums[mid]<target) left = mid + 1;
            else right = mid-1;
        }
        return answer;
    }
}