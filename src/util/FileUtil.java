package util;

import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {

    public static void writeSale(String data) {
        try {
            FileWriter fw = new FileWriter("sales.txt", true);
            fw.write(data + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }
}