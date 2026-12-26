package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String>{
    private int index = 0;
    private int num;
    private String[] strings;
    public B4(String[] strings, int k) {
        this.num =k;
        this.strings = strings;
    }
    @Override
    public boolean hasNext() {
        return index < (strings.length * num);
    }

    @Override
	public String next() {
        if (!hasNext()) {throw new NoSuchElementException();}
        index++;
        return strings[(index-1)%(strings.length)];

    }
}
