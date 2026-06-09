public class Encode {
	 public static String encode (String plainText) {
	        StringBuilder result = new StringBuilder();
	        result.append(Main.OFFSET);
	        int shift = Main.OFFSET - 'A';
	        
	        for(int i=0; i<plainText.length(); i++) {
	            if (plainText.charAt(i) == ' ') {
	                result.append(' ');
	                continue;
	            }
	            char c = plainText.charAt(i);
	            int pos = Math.floorMod(Main.TABLE.indexOf(c) - shift, Main.TABLE.length());
	            result.append(Main.TABLE.charAt(pos));
	        }
	        return result.toString();
	    }
}
