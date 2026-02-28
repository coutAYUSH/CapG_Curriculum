package FileHandling;

import java.io.RandomAccessFile;

public class RandomAccess {
    public static void main(String[] args) throws Exception {

        RandomAccessFile raf = new RandomAccessFile("C:\\Users\\ayush\\IdeaProjects\\Algos\\src\\FileHandling\\sample", "rw");


        long size = raf.length();
        if (size >= 2) {
            raf.seek(size - 2);   // move pointer to last 2 bytes

            byte b1 = raf.readByte();
            byte b2 = raf.readByte();


            System.out.println("Last 2 bytes: " + b1 + " " + b2);
            System.out.println("Last 2 bytes: " + (char)b1 + " " + (char)b2);
        }

        raf.close();

    }
}
