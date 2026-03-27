class TextProcessingBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" Java");

        System.out.println("Modified String: " + sb);

        // StringBuilder is faster and not synchronized.
        // StringBuffer is synchronized and thread-safe but slower.
    }
}