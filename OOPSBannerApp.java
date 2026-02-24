public class OOPSBannerApp {
     public static void main(String[] args) {

        System.out.println(String.join("\n",

                String.join("", "  *****  ", "  *****  ", " ******  ", "  *****  "),
                String.join("", " *     * ", " *     * ", " *     * ", " *     * "),
                String.join("", "*       *", "*       *", " *     * ", "*        "),
                String.join("", "*       *", "*       *", " ******  ", "  *****  "),
                String.join("", "*       *", "*       *", " *       ", "       * "),
                String.join("", " *     * ", " *     * ", " *       ", " *     * "),
                String.join("", "  *****  ", "  *****  ", " *       ", "  *****  ")
        ));
    }
}
