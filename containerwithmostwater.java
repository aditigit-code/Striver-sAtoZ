import java.util.Scanner;

public class containerwithmostwater{
    public int maxArea(int height[]){
        int left=0;
        int right=height.length-1;
        int maxArea=0;
        while(left<right){
            int width=right-left;
            int minHeight=Math.min(height[left],height[right]);
            int area=width*minHeight;
            maxArea=Math.max(maxArea,area);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }

    public static void main(String args[]){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        int[] height=new int[n];
        for(int i=0;i<n;i++){
            height[i]=scanner.nextInt();
        }
        containerwithmostwater solution=new containerwithmostwater();
        System.out.println(solution.maxArea(height));
        scanner.close();
    }
}