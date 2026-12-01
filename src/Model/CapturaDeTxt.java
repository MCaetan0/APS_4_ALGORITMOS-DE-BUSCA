package Model;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// classe com metodo para captura de texto de entrada
public class CapturaDeTxt {

	// metodo para leitura
	public static String leitorTxt(String caminho) {
		Path origem = Paths.get(caminho);
		String aux = null;

		try {
			byte[] texto = Files.readAllBytes(origem);
			aux = new String(texto, StandardCharsets.UTF_8).trim();
			System.out.println("Arquivo carregado com sucesso!");
		} catch (Exception e) {
			System.out.println("Erro ao carregar arquivo!");
		}
		return aux;
	}
}
