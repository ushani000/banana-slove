package Apisupport;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Base64;
import javax.imageio.ImageIO;

/**
 * Server class that fetches an image and solution from
 * the banana API (CSV + base64).
 */
public class Server {

    public Game getRandomGame() {
        
        String bananaApi = "https://marcconrad.com/uob/banana/api.php?out=csv&base64=yes";
        String dataRaw = readUrl(bananaApi);

        
        System.out.println("Banana API raw response: " + dataRaw);

        if (dataRaw == null) {
            System.err.println("Banana API returned null or couldn't be read.");
            return null;
        }

       
        dataRaw = dataRaw.trim();
        String[] data = dataRaw.split(",");

      
        if (data.length < 2) {
            System.err.println("Banana API did not return the expected CSV format. Full response:\n" + dataRaw);
            return null;
        }

        
        byte[] decodeImg;
        try {
            decodeImg = Base64.getDecoder().decode(data[0]);
        } catch (IllegalArgumentException e) {
            System.err.println("Failed to base64-decode the image portion: " + data[0]);
            e.printStackTrace();
            return null;
        }

        ByteArrayInputStream quest = new ByteArrayInputStream(decodeImg);

        
        int solution;
        try {
            solution = Integer.parseInt(data[1]);
        } catch (NumberFormatException e) {
            System.err.println("Failed to parse the solution as an integer: " + data[1]);
            e.printStackTrace();
            return null;
        }

        
        try {
            BufferedImage img = ImageIO.read(quest);
            if (img == null) {
                System.err.println("ImageIO.read() returned null. Possibly invalid image data.");
                return null;
            }
            return new Game(img, solution);
        } catch (IOException e) {
            System.err.println("IOException while reading image data.");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Reads the contents from the given URL and returns as a UTF-8 string.
     */
    private String readUrl(String urlString) {
        try {
            URL url = new URL(urlString);
            InputStream inputStream = url.openStream();

            ByteArrayOutputStream result = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) != -1) {
                result.write(buffer, 0, length);
            }
            return result.toString("UTF-8");
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}


