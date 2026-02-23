public class SubOp extends ArithmeticOp {
    public SubOp() {
        super("-");
    }

    @Override
    protected long doMath(long x, long y) {
        return x - y;
    }
}