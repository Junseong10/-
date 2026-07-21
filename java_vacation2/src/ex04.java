public class ex04 {
    public static void main(String[] args) {
        //인덱스 5개 생성됨. 5개 이상 불가
        // cmd + .   vs,   opt + enter    IJ
        int arr[] = new int[5];

        arr[0] = 10;
        System.out.println(arr[0]);
//        arr[5] = 40; // == 오류
        arr[1] = 20;
        System.out.println(arr[1]);

        for (int i = 0; i < 5; i++) {
            System.out.println("arr[i] = " + arr[i]);
        }

        for (int temp : arr) {
            System.out.println(temp);

        }



    }
}
