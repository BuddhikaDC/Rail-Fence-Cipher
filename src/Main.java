import java.util.Scanner;

public class Main {

    // Encryption
    public static String encrypt(String text, int rails) {
        if (rails == 1) return text;

        StringBuilder[] fence = new StringBuilder[rails];
        for (int i = 0; i < rails; i++)
            fence[i] = new StringBuilder();

        int row = 0;
        boolean down = true;

        for (char c : text.toCharArray()) {
            fence[row].append(c);

            if (row == rails - 1)
                down = false;
            else if (row == 0)
                down = true;

            row += down ? 1 : -1;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder sb : fence)
            result.append(sb);

        return result.toString();
    }

    // Decryption
    public static String decrypt(String cipher, int rails) {
        if (rails == 1) return cipher;

        // Step 1: Create the pattern with placeholders
        boolean[] down = new boolean[cipher.length()];
        int[] rowAtIndex = new int[cipher.length()];

        int row = 0;
        boolean moveDown = true;

        for (int i = 0; i < cipher.length(); i++) {
            rowAtIndex[i] = row;
            down[i] = moveDown;

            if (row == rails - 1)
                moveDown = false;
            else if (row == 0)
                moveDown = true;

            row += moveDown ? 1 : -1;
        }

        // Step 2: Create rails and fill the characters
        StringBuilder[] fence = new StringBuilder[rails];
        for (int i = 0; i < rails; i++)
            fence[i] = new StringBuilder();

        int index = 0;
        for (int r = 0; r < rails; r++) {
            for (int i = 0; i < cipher.length(); i++) {
                if (rowAtIndex[i] == r) {
                    fence[r].append(cipher.charAt(index++));
                }
            }
        }

        // Step 3: Read zigzag to form plaintext
        StringBuilder result = new StringBuilder();
        int[] railPositions = new int[rails];

        row = 0;
        moveDown = true;

        for (int i = 0; i < cipher.length(); i++) {
            result.append(fence[row].charAt(railPositions[row]++));

            if (row == rails - 1)
                moveDown = false;
            else if (row == 0)
                moveDown = true;

            row += moveDown ? 1 : -1;
        }

        return result.toString();
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.print("Enter number of rails: ");
        int rails = sc.nextInt();

        System.out.println("Choose option:");
        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");
        System.out.print("Enter choice (1/2): ");
        int choice = sc.nextInt();

        String result = "";

        if (choice == 1) {
            result = encrypt(text, rails);
            System.out.println("Encrypted Text: " + result);
        } else if (choice == 2) {
            result = decrypt(text, rails);
            System.out.println("Decrypted Text: " + result);
        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
