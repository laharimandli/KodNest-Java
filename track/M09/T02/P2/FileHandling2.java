
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class FileHandling2 {

    public static void main(String[] args) throws IOException {
        String path1 = "E:\\File Handling Java\\input.txt";
        String path2 = "E:\\File Handling Java\\output.txt";

        FileReader fr = null;
        FileWriter fw = null;

        System.out.println("Syccessfull File Reader and Writer");

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            int data;
            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
        } catch (Exception e1) {
            e1.printStackTrace();
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
                if (fw != null) {
                    fw.close();
                }

            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
