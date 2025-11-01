package br.com.jmatech.util;

import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Utils {

	public static boolean validaZeroPara(BigDecimal... tamanhos) {
		for (BigDecimal bigDecimal : tamanhos) {
			if(bigDecimal.equals(BigDecimal.ZERO))
				return false;
		}


		return true;
	}

	public static String gerarCodigoAleatorio(Integer tamanho) {
		final String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		final SecureRandom random = new SecureRandom();

		StringBuilder code = new StringBuilder(tamanho);
		for (int i = 0; i < tamanho; i++) {
			int index = random.nextInt(caracteres.length());
			code.append(caracteres.charAt(index));
		}
		return code.toString();
	}

	public static String gerarPalavraAletoria(int n) {

		// length is bounded by 256 Character
		byte[] array = new byte[256];
		new Random().nextBytes(array);

		String randomString
				= new String(array, Charset.forName("UTF-8"));

		// Create a StringBuffer to store the result
		StringBuffer r = new StringBuffer();

		// remove all spacial char
		String  AlphaNumericString
				= randomString
				.replaceAll("[^A-Za-z0-9]", "");

		// Append first 20 alphanumeric characters
		// from the generated random String into the result
		for (int k = 0; k < AlphaNumericString.length(); k++) {

			if (java.lang.Character.isLetter(AlphaNumericString.charAt(k))
					&& (n > 0)
					|| java.lang.Character.isDigit(AlphaNumericString.charAt(k))
					&& (n > 0)) {

				r.append(AlphaNumericString.charAt(k));
				n--;
			}
		}

		// return the resultant string
		return r.toString();
	}
	public static String gerarNumerosAletoria(int n) {

		// length is bounded by 256 Character
		byte[] array = new byte[256];
		new Random().nextBytes(array);

		String randomString
				= new String(array, Charset.forName("UTF-8"));

		// Create a StringBuffer to store the result
		StringBuffer r = new StringBuffer();

		// remove all spacial char
		String  AlphaNumericString
				= randomString
				.replaceAll("[^0-9]", "");

		// Append first 20 alphanumeric characters
		// from the generated random String into the result
		for (int k = 0; k < AlphaNumericString.length(); k++) {

			if (java.lang.Character.isLetter(AlphaNumericString.charAt(k))
					&& (n > 0)
					|| java.lang.Character.isDigit(AlphaNumericString.charAt(k))
					&& (n > 0)) {

				r.append(AlphaNumericString.charAt(k));
				n--;
			}
		}

		// return the resultant string
		return r.toString();
	}

}
