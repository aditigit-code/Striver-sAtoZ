public class trappingrainwater {
    public int trap(int height[]){
        int left=0;
        int right=height.length-1;
        int leftmax=0;
        int rightmax=0;
        int totalwater=0;
        while(left<right){
            if(height[left]<=height[right]){
                if(height[left]>=leftmax){
                    leftmax=height[left];
                }else{
                    totalwater+=leftmax-height[left];
                }
                left++;
            }else{
                if(height[right]>=rightmax){
                    rightmax=height[right];
                }else{
                    totalwater+=rightmax-height[right];
                }right--;
            }
        }return totalwater;

    }
    public static void main (String args[]){
        int[] height={0,1,0,2,1,0,1,3,2,1,2,1};
        trappingrainwater solution=new trappingrainwater();
        System.out.println(solution.trap(height));
    }
}
