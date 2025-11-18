import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class BuscaContatinho {

    public static Contatinho buscarPorNome(String nome, String arquivo) {

        try (Scanner sc = new Scanner(new File(arquivo))) {

            while (sc.hasNextLine()) {
                String linha = sc.nextLine();
                String[] partes = linha.split("#");

                String nomeArquivo = partes[0];

                if (nomeArquivo.equalsIgnoreCase(nome)) {
                    return new Contatinho(partes[0], partes[1], partes[2], partes[3]);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado.");
        }

        return null; // caso não exista
    }

    public static void main(String[] args) {
        Contatinho c = buscarPorNome("Ana", "contatos.txt");

        if (c != null) {
            System.out.println("Encontrado: " + c);
        } else {
            System.out.println("Contatinho não encontrado.");
        }
    }
}
