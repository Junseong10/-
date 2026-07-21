public class ex02 {
    static void main(String[] args){
        System.out.println("자바");
        String input = IO.readln();
        System.out.println("input = " + input);

        Test  test = new Test();
        test.doA();
        System.out.println("main종료");
    }
}
