package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    public int X;
    public A2 getA(int num) {
       B2 tmp = new B2();
       tmp.X = num;
       A2 tmpA = tmp;
       return tmpA;
    }
    @Override
    public String foo(String str) {
        int num = this.X;
        int inputSize = (str.length()) / (num+1);
        return str.substring(0, inputSize);
    }
	
}
