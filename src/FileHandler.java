import java.io.*;
import java.util.*;

public class FileHandler {

    public static void writeLines(String fileName, List<String> lines) {
        try {
            FileWriter fw = new FileWriter(fileName);
            for (String line : lines) fw.write(line + "\n");
            fw.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static List<String> readLines(String fileName) {
        List<String> lines = new ArrayList<>();
        try {
            File file = new File(fileName);
            if (!file.exists()) return lines;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null)
                lines.add(line);

            br.close();
        } catch (Exception e) { e.printStackTrace(); }

        return lines;
    }
}
