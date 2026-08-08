
public class Problem2 {

    public static void checkTypingAccuracy(String original, String typed) {
        int total = original.length();
        int matched = 0;
        int firstMismatch = -1;

        for (int i = 0; i < total; i++) {
            char originalChar = original.charAt(i);
            char typedChar = typed.charAt(i);

            if (originalChar == typedChar) {
                matched++;
            } else if (firstMismatch == -1) {
                firstMismatch = i; 
            }
        }

        double accuracy = (matched / (double) total) * 100;

        StringBuilder result = new StringBuilder();
        result.append("Matched: ").append(matched).append("/").append(total)
              .append(" | Accuracy: ").append(String.format("%.2f", accuracy)).append("%");

        if (firstMismatch == -1) {
            result.append(" | No Mismatches");
        } else {
            result.append(" | First Mismatch at position ").append(firstMismatch + 1)
                  .append(" ('").append(original.charAt(firstMismatch)).append("' vs '")
                  .append(typed.charAt(firstMismatch)).append("')");
        }

        System.out.println(result);
    }

    public static void main(String[] args) {
        System.out.println("Test 1:");
        checkTypingAccuracy("hello world", "hello worlt");

        System.out.println("\nTest 2:");
        checkTypingAccuracy("coding", "coding");
    }
}