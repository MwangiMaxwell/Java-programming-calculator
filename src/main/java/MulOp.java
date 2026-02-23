public class MulOp extends ArithmeticOp {
    public MulOp() {
        super("×");
    }

    @Override
    protected long doMath(long x, long y) {
        return x * y;
    }
}