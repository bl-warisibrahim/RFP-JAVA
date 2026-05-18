public class BubbleSort {

   public static void main(String[] args) {
       int nums[]={6,5,2,8,9,4};
       System.out.println("before sorting");
       for(int i:nums){
           System.out.print(i+" ");
       }
       System.out.println();
       System.out.println("-----------");
       for(int i=0;i<nums.length;i++){
           for(int j=0;j<nums.length-i-1;j++){
               if(nums[j]>nums[j+1]){
                   int temp=nums[j];
                   nums[j]=nums[j+1];
                   nums[j+1]=temp;
               }
           }
           System.out.println("Iteration no "+(i+1));
           for(int num:nums){
               System.out.print(num+" ");
           }
           System.out.println();
       }


       System.out.println("------------");
       System.out.println("after sorting");
       for (int i : nums) {
           System.out.print(i+" ");
       }


    }
}
