package vn.test.vtibackend97_user_management_2.common;

public class Math {
    private static final Math singleton = new Math();

    private Math() {
    }

    public static Math getInstance() {
        return singleton;
    }

    public int sum(int x, int y) {
        return x + y;
    }
}
