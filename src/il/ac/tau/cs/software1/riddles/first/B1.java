package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {
	@Override
    protected String foo() {
        C1 c2 = new C1();
        String str = c2.foo();
        return str.substring(0 , str.length()-1);
    }
}
