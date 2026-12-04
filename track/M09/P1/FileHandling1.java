
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class FileHandling1 {

    public static void main(String[] args) throws IOException {
        String path1 = "E:\\File Handling Java\\input.txt";
        String path2 = "E:\\File Handling Java\\output.txt";

        FileInputStream fis = new FileInputStream(path1);  // only 1 byte of data can handle
        FileOutputStream fos = new FileOutputStream(path2);

        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }
        System.out.println("Succesfulll...........");
        fis.close();
        fos.close();
    }
}
