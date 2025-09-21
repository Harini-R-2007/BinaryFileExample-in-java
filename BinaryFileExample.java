
import java.io.*;

class BinaryFileExample {
    public static void main(String[] args) {
        try {
            String filename="numbers.data";
            DataOutputStream dos = new DataOutputStream(new FileOutputStream(filename));
            dos.writeInt(10);
            dos.writeInt(20);
            dos.writeInt(30);
            dos.close();

            
            DataInputStream dis = new DataInputStream(new FileInputStream(filename));
            System.out.println("Reading integers from numbers.dat:");
            while (dis.available() > 0) {
                System.out.println(dis.readInt());
            }
            dis.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

