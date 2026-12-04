public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        // String fin = "";
        // int len = str.length();
        // String check = "";
        // int i =0;
        // for (i = len; i>=1; i--){
        //     if (i % 2 = 0){
        //         check = str.substring(i-1,i);
        //         if(check!=" "){
        //             fin= fin + check;
        //         }
        //     }
        // }
        return str.length;
    }

    public int halvingSteps(int num) {
        int count = 0;
        while (num>1){
            num = num/2;
            count++;
        }
        return count;
    }

    public double factorial(int num) {
        double fact = 1;
        while (num>1){
            fact = fact * num;
            num--;
        }
        return fact;
    }

    public String rightTriangle(int rows, String symbol) {
        String tri = "";
        int i = 0;
        int count = 0;
        int p = 0;
        for (i = rows; i>=1; i--){
            count++;
            for (p = 0; p<count; p++){
                tri = tri+symbol;
            }
            tri = tri + "\n";
        }
        return tri;
    }
}
