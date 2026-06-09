public class Main {
	public static final String TABLE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789()*+,-./";
    public static final char OFFSET = 'F';
    
	public static void main(String[] args) {
		System.out.println(Encode.encode("HELLO WORLD"));
		System.out.println(Decode.decode("EDAHHK SKNH/"));
	}
}