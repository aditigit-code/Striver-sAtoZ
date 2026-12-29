import java.util.*;

public class ThreeSum {
    class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            if(i>0&& nums[i]==nums[i-1]){
                continue;
            }
            if(nums[i]>0){
                break;
            }
            int left=i+1;
            int right=nums.length -1;
            while(left<right){
                long sum=(long)nums[i]+nums[left]+nums[right];
                if (sum==0){
                    result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    left++;
                    right--;
                    while(left<right&& nums[left]==nums[left-1]){
                        left++;
                    }
                    while(left<right&& nums[right]==nums[right+1]){
                        right--;
                    }
                }else if(sum<0){
                    left++;
                }else{
                    right--;
                }
            }
        }return result;
    }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = scanner.nextInt();
        }

        ThreeSum main = new ThreeSum();
        List<List<Integer>> result = main.new Solution().threeSum(nums);
        for (List<Integer> triplet : result) {
            System.out.println(triplet);
        }
        scanner.close();
    }
}
