public class DivOp extends ArithmeticOp {
    public DivOp() {
        super("÷");
    }

    @Override
    protected long doMath(long x, long y) {
        if (y == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return x / y;
    }
}