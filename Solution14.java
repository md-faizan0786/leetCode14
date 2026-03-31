

public class Solution14 {
    public int missingNo(int num[]) {
        int range = num.length;
        int actualSum = (range * (range + 1)) / 2;
        int currSum = 0;
        for(int i = 0; i <num.length; i++) {
            currSum += num[i];
        }
        int ans = actualSum - currSum;
        return ans;
    }
     public static void main(String args[]) {
        int num[] = {3, 0, 1, 2, 5};

        Solution14 faiz = new Solution14();
        System.out.print(faiz.missingNo(num));

     }
}
