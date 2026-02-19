public class RainWater {
    public static int TrappedWater(int[] numbers){
        int n= numbers.length;
        //calculate the left max boundary
        int[] leftMaxBoundary=new int[n] ;
        leftMaxBoundary[0]=numbers[0];
        for (int i = 1; i < n; i++) {
           leftMaxBoundary[i]=Math.max(numbers[i] ,leftMaxBoundary[i-1]);
        }
        //calculate the right max boundary
        int[] RightMaxBoundary=new int[n];
        RightMaxBoundary[n-1]=numbers[n-1];
        for (int i = n-2; i>=0; i--) {
           RightMaxBoundary[i]=Math.max(numbers[i],RightMaxBoundary[i+1]);//here i+1 is same as n-1

        }
        int TrappedWater=0;
        for (int i = 0; i < n; i++) {
            int WaterLevel=Math.min(leftMaxBoundary[i],RightMaxBoundary[i]);
            TrappedWater+=(WaterLevel-numbers[i]);// assuming here the width to be 1

        }

    return TrappedWater;
    }

    public static void main(String[] args) {
        int[] numbers={4,2,0,6,3,2,5};
        System.out.println("trapped water here is "+ TrappedWater(numbers));
    }


}
