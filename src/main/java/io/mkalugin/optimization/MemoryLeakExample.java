package io.mkalugin.optimization;

import java.util.ArrayList;
import java.util.List;

public class MemoryLeakExample {

    private static List<byte[]> list = new ArrayList<byte[]>();

    public static void main(String[] args) {
        while(true){
            byte[] bytes = new byte[10000];
            list.add(bytes);
            System.out.println("Array was added to list." +
                    "Size: " + list.size());
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
