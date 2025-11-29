package basicpackg;

public class UnaryPg {
    public static void main(String[] args) {
        int num = 12;

        System.out.println("Original value of num: " + num);

        ++num;
        System.out.println("After pre-increment (++num): " + num);

        num++;
        System.out.println("After post-increment (num++): " + num);

        --num;
        System.out.println("After pre-decrement (--num): " + num);

        num--;
        System.out.println("After post-decrement (num--): " + num);
    }
}
