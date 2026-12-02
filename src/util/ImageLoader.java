package util;

import java.awt.Image;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

// Loads files from the "assets" folder next to the program
public class ImageLoader {
    private static final Map<String, byte[]> bytesCache = new HashMap<>();
    private static final Map<String, Image> imageCache = new HashMap<>();

    // Raw file bytes (images and sounds), or null if the file doesn't exist
    static byte[] bytes(String name) {
        if (bytesCache.containsKey(name)) return bytesCache.get(name);
        byte[] data = null;
        try {
            File f = find(name);
            if (f != null) data = java.nio.file.Files.readAllBytes(f.toPath());
        } catch (IOException ex) {   // EXCEPTION HANDLING: the file can't be read
            System.err.println("Could not read " + name + ": " + ex.getMessage());
        }
        bytesCache.put(name, data);
        return data;
    }

    // Looks in assets/ first, then in each folder inside it (background, characters, hearts, ...)
    private static File find(String name) {
        File f = new File("assets", name);
        if (f.isFile()) return f;
        File[] folders = new File("assets").listFiles(File::isDirectory);
        if (folders != null) for (File folder : folders) {
            f = new File(folder, name);
            if (f.isFile()) return f;
        }
        return null;
    }

    // The image, or null if it doesn't exist
    public static Image load(String name) {
        if (imageCache.containsKey(name)) return imageCache.get(name);
        Image img = null;
        byte[] data = bytes(name);
        try {
            if (data != null) img = ImageIO.read(new ByteArrayInputStream(data));
        } catch (IOException ex) {   // EXCEPTION HANDLING: the picture is damaged
            System.err.println("Could not load picture " + name + ": " + ex.getMessage());
        }
        imageCache.put(name, img);
        return img;
    }
}
