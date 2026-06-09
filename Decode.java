public class Decode {
    public static String decode (String encodedText) {
        StringBuilder result = new StringBuilder();
        int shift = encodedText.charAt(0) - 'A';
        
        for(int i=1; i<encodedText.length(); i++) {
            if (encodedText.charAt(i) == ' ') {
                result.append(' ');
                continue;
            }
            char c = encodedText.charAt(i);
            int pos = Math.floorMod(Main.TABLE.indexOf(c) + shift, Main.TABLE.length());
            result.append(Main.TABLE.charAt(pos));
        }
        return result.toString();
    }
}
