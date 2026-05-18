import javax.xml.stream.events.StartDocument;

public class Main  {
	public static void main(String[] args) {

//        int nums[]={5,7,9,11,13};
//        int target=13;
        int nums[]=new int[10000];
        int target=900;

        int result=linearSearch(nums,target);
        int result2=binarySearch(nums, target);

        if (result!=-1){
            System.out.println("Element Found at index "+result);
        }
        else{
            System.out.println("Element Not Found");
        }


    }

    public static int linearSearch(int[] nums, int target) {
    int steps=0;
        for(int i=0;i<nums.length;i++){
            steps++;
            if(nums[i]==target){
                System.out.println("Steps taken by linear "+steps);
                return i;
            }
        }
        System.out.println("Steps taken by linear "+steps);
        return -1;
    }

    public static int binarySearch(int[] nums, int target) {
        int steps=0;
        int low=0;
        int high=nums.length-1;

        while(low<=high){
            steps++;
            int mid=(low+high)/2;
            if(nums[mid]==target){
                System.out.println("Steps taken by Binary "+steps);
                return mid;
            }
            else if(nums[mid]<target)
            {
                low=mid+1;
            }
            else{
                high=mid-1;
            }


        }
        System.out.println("Steps taken by Binary "+steps);
        return -1;
    }

}