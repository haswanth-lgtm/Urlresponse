import java.net.HttpURLConnection;
import java.net.URL;

public class urlresponse {
    public static void main(String[] args) {
        String urlString = "https://www.google1.com";

        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("HEAD");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            int responseCode = connection.getResponseCode();

            if (responseCode >= 200 && responseCode < 400) {
                System.out.println("URL is working. Status Code: " + responseCode);
            } else {
                System.out.println("URL returned error. Status Code: " + responseCode);
            }

        } catch (Exception e) {
            System.out.println("URL is not reachable: " + e.getMessage());
        }
    }
}