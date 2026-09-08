public class FrequencyArray17 {
    public static void main(String[] args) {
        String str = "hello world";
        int[] frequency = new int[256]; // Assuming ASCII characters

        // Count frequency of each character
        for (char c : str.toCharArray()) {
            frequency[c]++;
        }

        // Print frequency of each character
        System.out.println("Character frequencies:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println((char) i + ": " + frequency[i]);
            }
        }
    }
}
