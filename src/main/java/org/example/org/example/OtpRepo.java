package org.example;
    import java.util.HashMap;
import java.util.Map;

    public class OtpRepo {

        private static Map<String, String> db = new HashMap<>();

        public void save(String mobile, String otp) {
            db.put(mobile, otp);
        }

        public String find(String mobile) {
            return db.get(mobile);
        }
    }


