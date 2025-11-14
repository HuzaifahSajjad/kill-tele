import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BoohbahMessageDecryptor {
    public static String decrypt(String encrypted, int shift) {
        StringBuilder decrypted = new StringBuilder();
        for (char c : encrypted.toCharArray()) {
            if (Character.isLetter(c)) {
                if (Character.isUpperCase(c)) {
                    char shifted = (char) (c - shift);
                    if (shifted < 'A') {
                        shifted = (char) (shifted + 26);
                    }
                    decrypted.append(shifted);
                } else {
                    char shifted = (char) (c - shift);
                    if (shifted < 'a') {
                        shifted = (char) (shifted + 26);
                    }
                    decrypted.append(shifted);
                }
            } else {
                decrypted.append(c);
            }
        }
        return decrypted.toString();
    }

    public static void main(String[] args) {
        String inputFile = "C:\\Users\\hmsajjad\\IdeaProjects\\BoohbahMessageDecryptor\\encrypted_message.txt";
        String outputFile = "C:\\Users\\hmsajjad\\IdeaProjects\\BoohbahMessageDecryptor\\decrypted_message.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             FileWriter writer = new FileWriter(outputFile)) {

            String encryptedMessage = reader.readLine();

            // for (int i = 0; i <= 25; i++) {
            //     System.out.println(i + " --- " + decrypt(encryptedMessage, i));
            // }

            int correctShift = 3;
            String decryptedMessage = decrypt(encryptedMessage, correctShift);
            writer.write(decryptedMessage);

            System.out.println("=== BOOHBAH INTELLIGENCE REPORT ===");
            System.out.println("Encrypted message: " + encryptedMessage);
            System.out.println("Decrypted message: " + decryptedMessage);
            System.out.println("Decrypted message saved to: " + outputFile);
            System.out.println("STATUS: THREAT IDENTIFIED!");

        } catch (IOException e) {
            System.out.println("ERROR! ERROR! INTELLIGENCE REPORT FAILED! THREAT NOT IDENTIFIED! BOOHBAHS EVACUATE IMMEDIATELY! BOOHBAHS IN AN UNKNOWN DANGER! EVACUATE IMMEDIATELY! EVACUATE! EVACUATE! EVACUATE!");
        }
    }
}