public class ex05 {
    public static void main(String[] args) {

        //3행 2열
        int arr[][] = new int[3][2];
        doPoint(arr);
    }
    public static void doPoint(int[][] brr) {
        System.out.println("doPoint");

        for (int i = 0; i < brr.length; i++) {
            System.out.println("brr[" + i + "] = " + brr[i]);
        }
    }
}
