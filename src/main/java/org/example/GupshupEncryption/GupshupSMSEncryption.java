package GupshupEncryption;


    import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.SecureRandom;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.core.util.JetspeedResources;

    public class GupshupSMSEncryption {

        private static final Logger LOG = LoggerFactory.getLogger(GupShupSMSEncryption.class);
        private static final int GCM_IV_LENGTH = 12;
        private static final int GCM_TAG_LENGTH = 16;
        public static final String NOTIFICATION_SMS_ENCRYPTION_KEY = JetspeedResources
                .getString("jarvis.notification.sms.encryption.key", "MNyDhzAhGexBrfrMumlTYjoZNNVslIy8RdzhR3miUOk");

        public static String encrypt(String text) throws Exception {
            byte[] bytes = text.getBytes(StandardCharsets.UTF_8);

            Key secretKey = new SecretKeySpec(Base64.decodeBase64(NOTIFICATION_SMS_ENCRYPTION_KEY), "AES");
            byte[] iv = new byte[GCM_IV_LENGTH];
            new SecureRandom().nextBytes(iv);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKeySpec keySpec = new SecretKeySpec(secretKey.getEncoded(), "AES");
            GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH * 8, iv);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, gcmParameterSpec);
            byte[] cipherText = cipher.doFinal(bytes);
            byte[] finalArray = new byte[cipherText.length + GCM_IV_LENGTH];
            System.arraycopy(iv, 0, finalArray, 0, GCM_IV_LENGTH);
            System.arraycopy(cipherText, 0, finalArray, GCM_IV_LENGTH, cipherText.length);
            return new String(Base64.encodeBase64URLSafe(finalArray), StandardCharsets.UTF_8);
        }

        public static String buildEncryptData(String queryStr) throws Exception {
            String queryString=queryStr;
            String encryptedData = "";
            String methodName = "buildEncryptData - ";
            LOG.info(methodName + "querystring request =>" + queryString);
            encryptedData = GupshupSMSEncryption.encrypt(queryString);
            LOG.info(methodName + "encryptedData =>" + encryptedData);
            return encryptedData;
        }

    }

}
