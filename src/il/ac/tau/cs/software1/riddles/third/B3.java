package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {
    public B3(String s) {
        super(s);
    }

    @Override
    public void foo(String str) throws Exception {
        throw new B3(str);
    }

    @Override
    public String getMessage() {
        return s;
    }
}