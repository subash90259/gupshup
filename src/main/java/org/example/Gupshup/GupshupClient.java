package Gupshup;


import GupshupEncryption.GupShupSMSEncryption;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

    public class GupshupClient {

        private static final String API_URL =
                "https://api.gupshup.io/sm/api/v1/msg";

        private static final String API_KEY = "";

        public boolean sendWhatsAppMessage(WhatsAppRequest request) {

            try {

                // 1️⃣ Convert DTO → JSON
                ObjectMapper mapper = new ObjectMapper();
                String jsonPayload =
                        mapper.writeValueAsString(request);

                // 2️⃣ Encrypt JSON
                String encryptedData =
                        GupShupSMSEncryption.buildEncryptData(jsonPayload);

                // 3️⃣ HTTP Call
                URL url = new URL(API_URL);
                HttpURLConnection conn =
                        (HttpURLConnection) url.openConnection();

                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setRequestProperty("apikey", API_KEY);
                conn.setDoOutput(true);

                String body = "{ \"data\": \"" + encryptedData + "\" }";

                OutputStream os = conn.getOutputStream();
                os.write(body.getBytes());
                os.flush();

                int responseCode = conn.getResponseCode();

                return responseCode == 200;

            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        public boolean send(Object requestDto) {
            return false;
        }
    }

