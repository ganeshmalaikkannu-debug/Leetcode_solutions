class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int low=0;
        int high=numbers.length-1;
        while(low < high){
            int sum=numbers[low]+numbers[high];
            if(target == sum){
                return new int[] {low+1,high+1};
            }
            else if(target < sum){
                high--;
            }
            else{
                low++;
            }
        }
        return new int[0];
    }
}


// ---- submission 2026-12-04 23:18:20 ----


class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                return new int[]{left + 1, right + 1};
            }
            else if (sum > target) {
                right--;
            }
            else {
                left++;
            }
        }

        return new int[0];
    }
}


// ---- submission 2026-12-04 23:17:08 ----

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int low=0;
        int high=numbers.length-1;
        while(low < high){
            if(target == numbers[low]+numbers[high]){
                return new int[] {low+1,high+1};
            }
            else if(target < numbers[low]+numbers[high]){
                high--;
            }
            else{
                low++;
            }
        }
        return new int[0];
    }
}
