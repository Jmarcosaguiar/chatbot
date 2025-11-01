package br.com.jmatech.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArquivoUtils {

    public static boolean isExtensaoValidaParaArquivo(String nomeDoArquivo) {
        List<String> extensions = Arrays.asList("pdf", "doc", "docx", "xls", "xlsx");
        return isExtensaoValidaParaArquivo(nomeDoArquivo, extensions);
    }
    public static boolean isExtensaoValidaParaArquivo(String nomeDoArquivo, String extensao) {
        return isExtensaoValidaParaArquivo(nomeDoArquivo, Collections.singletonList(extensao));
    }
    
    public static String montarPathBy(String[] path) {
        return String.join("/", path);
    }
    
    public static String getExtension(String nomeArquivo) {
        int index = nomeArquivo.lastIndexOf(".");

        if (index == -1)
            return nomeArquivo;

        return nomeArquivo.substring(index + 1);
    }
    
    public static boolean isExtensaoValidaParaArquivo(String nomeDoArquivo, List<String> extensions) {
        String extension = getExtension(nomeDoArquivo);
        extension = extension.toLowerCase();
        return extensions.contains(extension);
    }

    public static boolean isExtensaoValidaParaVideo(String nomeDoArquivo, List<String> extensions) {
        String extension = getExtension(nomeDoArquivo);
        extension = extension.toLowerCase();
        return extensions.contains(extension);
    }

    public static boolean isExtensaoValidaParaImagem(String nomeArquivo) {
        List<String> extensions = Arrays.asList("jpg", "jpeg", "png", "webp", "avif");
        return isExtensaoValidaParaArquivo(nomeArquivo, extensions);
    }
    
	public static boolean isExtensaoValidaParaVideo(String nomeArquivo) {
        List<String> extensions = Arrays.asList("mp4", "m4v", "mov", "avi", "asf", "mkv");
        return isExtensaoValidaParaVideo(nomeArquivo, extensions);		   
	}
}
