public class kadanesAlogo1 {
    public static int SubArrSum(int[] nums) {
        int CurrSum = 0;
        int MaxSum = Integer.MIN_VALUE;


            for (int i = 0; i < nums.length; i++) {
                CurrSum = CurrSum + nums[i];

                if (nums[i]<0 && CurrSum<0) {

                    if (CurrSum > MaxSum) {
                            MaxSum = CurrSum;
                        }

                }
                if (CurrSum<0) {
                    CurrSum = 0;

                }
                else if (CurrSum>MaxSum){
                    MaxSum=CurrSum;
                }



            }

        return MaxSum;
    }

    public static void main(String[] args) {
       int[] numbers={-2,-3,4,-1,-2,1,5,-3};
        int[] number={-1};
       int SUM=SubArrSum(numbers);
       System.out.println(SubArrSum(number));
       System.out.println(SUM);
    }

}
