package classes;

public class ConversorBases {
	
	public static String decimalParaBinario(int nDecimal) {
		return Integer.toBinaryString(nDecimal);
	}
	
	public static int binarioParaDecimal(String nBinario) {
		return Integer.parseInt(nBinario, 2);
	}
	
	public static String decimalParaOctal(int nDecimal) {
		return Integer.toOctalString(nDecimal);
	}
	
	public static int octalParaDecimal(String nOctal) {
		return Integer.parseInt(nOctal, 8);
	}
	
	public static String decimalParaHexadecimal(int nDecimal) {
		return Integer.toHexString(nDecimal);
	}
	
	public static int hexadecimalParaDecimal(String nHexadecimal) {
		return Integer.parseInt(nHexadecimal, 16);
	}
	
}
