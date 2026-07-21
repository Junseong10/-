import java.util.Arrays;

class Solution {
    public int solution(int[] numbers) {
//        System.out.println("numbers" + Arrays.toString(numbers));
        int max1 = 0;
        int max2 = 0;

        for (int i = 0; i < numbers.length; i++) {
//            System.out.println(numbers[i]);
            if (numbers[i] > max1) {
                max1 = numbers[i];
            }


        }
        System.out.println("max1 : " + max1);

        int answer = 0;
        return answer;
    }
}