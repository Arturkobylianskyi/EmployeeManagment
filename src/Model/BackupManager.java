package Model;

import java.io.*;
import java.util.zip.*;

public class BackupManager {

    public static void save(Employees list, String fileName, boolean isGzip) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(fileName);

        OutputStream bufferedOut;

        if (isGzip) {
            bufferedOut = new GZIPOutputStream(fileOutputStream);
        } else {

            ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
            zipOutputStream.putNextEntry(new ZipEntry("data.txt"));
            bufferedOut = zipOutputStream;
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(bufferedOut)) {
            oos.writeObject(list);
        }
    }

    public static Employees load(String fileName, boolean isGzip) throws IOException, ClassNotFoundException {
        FileInputStream fileInputStream = new FileInputStream(fileName);

        InputStream bufferedIn;

        if (isGzip) {
            bufferedIn = new GZIPInputStream(fileInputStream);
        } else {
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);

            zipInputStream.getNextEntry();
            bufferedIn = zipInputStream;
        }

        try (ObjectInputStream ois = new ObjectInputStream(bufferedIn)) {
            return (Employees) ois.readObject();
        }
    }

}
