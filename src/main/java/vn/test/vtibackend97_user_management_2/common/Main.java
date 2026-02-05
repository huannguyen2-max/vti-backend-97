package vn.test.vtibackend97_user_management_2.common;

public class Main {
    public static void main(String[] args) {
        Math math1 = Math.getInstance();
        System.out.println(math1.sum(10, 15));

        Math math2 = Math.getInstance();
        System.out.println(math2.sum(19, 35));

        Math math3 = Math.getInstance();
        System.out.println(math3.sum(15, 111));
    }
}
