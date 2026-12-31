package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.ArrayList;

public class B4 implements Iterator<String> {
    int index;
    List<String> strings;
    
    public B4(String[] strings, int k) {
        index = 0;
        this.strings = new ArrayList<>();
        for (int j = 0; j < k; j++) {
            for (int i = 0; i < strings.length; i++) {
                this.strings.add(strings[i]);
            }
        }
    }
    
    @Override
    public boolean hasNext() {
        return index < strings.size();
    }

    @Override
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return strings.get(index++);
    }

}