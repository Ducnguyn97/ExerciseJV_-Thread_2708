public class TestNumberGenerator {
    public static void main(String[] args) {
        NumberGenerator ng1 = new NumberGenerator();
        NumberGenerator ng2 = new NumberGenerator();
        ng1.start();
        ng1.setPriority(Thread.MIN_PRIORITY);
        ng2.start();
        ng2.setPriority(Thread.MAX_PRIORITY);
    }
}
