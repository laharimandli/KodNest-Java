
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class FileHandling3 {

    public static void main(String[] args) throws IOException {
        String path1 = "E:\\File Handling Java\\input.txt";
        String path2 = "E:\\File Handling Java\\output.txt";

        FileReader fr = null;
        FileWriter fw = null;
        BufferedReader br = null;
        BufferedWriter bw = null;

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);
            br = new BufferedReader(fr);
            bw = new BufferedWriter(fw);

            String data;
            System.out.println("BRBW Successfullll....");

            while ((data = br.readLine()) != null) {
                bw.write(data);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (br != null) {
                br.close();
            }
            if (bw != null) {
                bw.close();
            }
            if (fr != null) {
                fr.close();
            }
            if (fw != null) {
                fw.close();
            }

        }

    }
}
