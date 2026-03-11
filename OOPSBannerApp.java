public class OOPSBannerApp {

    public static void main(String[] args) {

        // Get patterns using helper methods
        String[] o = getOPattern();
        String[] p = getPPattern();
        String[] s = getSPattern();

        // Combine letters into final banner
        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = String.join(" ",
                    o[i],   // First O
                    o[i],   // Second O
                    p[i],   // P
                    s[i]    // S
            );
        }

        // Print banner using enhanced for loop
        for (String line : banner) {
            System.out.println(line);
        }
    }

    // Helper Method for O
    public static String[] getOPattern() {
        return new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };
    }

    // Helper Method for P
    public static String[] getPPattern() {
        return new String[]{
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        };
    }

    // Helper Method for S
    public static String[] getSPattern() {
        return new String[]{
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        };
    }
}