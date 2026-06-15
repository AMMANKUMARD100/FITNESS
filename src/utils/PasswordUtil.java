package utils;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Utility class for password hashing and verification using PBKDF2
 */
public class PasswordUtil {
    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int ITERATIONS = 10000;
    private static final int KEY_LENGTH = 256;

    public static String hashPassword(String password) {
        try {
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[16];
            random.nextBytes(salt);

            var spec = new javax.crypto.spec.PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
            );
            var factory = javax.crypto.SecretKeyFactory.getInstance(ALGORITHM);
            byte[] hash = factory.generateSecret(spec).getEncoded();

            byte[] hashWithSalt = new byte[salt.length + hash.length];
            System.arraycopy(salt, 0, hashWithSalt, 0, salt.length);
            System.arraycopy(hash, 0, hashWithSalt, salt.length, hash.length);

            return Base64.getEncoder().encodeToString(hashWithSalt);
        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    public static boolean verifyPassword(String password, String hash) {
        try {
            byte[] hashWithSalt = Base64.getDecoder().decode(hash);
            byte[] salt = new byte[16];
            System.arraycopy(hashWithSalt, 0, salt, 0, 16);

            var spec = new javax.crypto.spec.PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
            );
            var factory = javax.crypto.SecretKeyFactory.getInstance(ALGORITHM);
            byte[] newHash = factory.generateSecret(spec).getEncoded();

            byte[] expectedHashWithSalt = new byte[salt.length + newHash.length];
            System.arraycopy(salt, 0, expectedHashWithSalt, 0, salt.length);
            System.arraycopy(newHash, 0, expectedHashWithSalt, salt.length, newHash.length);

            return java.util.Arrays.equals(hashWithSalt, expectedHashWithSalt);
        } catch (Exception e) {
            return false;
        }
    }
}
