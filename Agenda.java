import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Agenda {

    private List<Contatinho> contatos = new ArrayList<>();

    public void addContatinho(Contatinho c) {
        contatos.add(c);
    }

    public void ordenarLista() {
        Collections.sort(contatos, (a, b) -> a.getNome().compareToIgnoreCase(b.getNome()));
    }

    public void salvarLista(String nomeArquivo) {
        try (FileWriter fw = new FileWriter(nomeArquivo)) {

            for (Contatinho c : contatos) {
                fw.write(c.toString() + "\n");
            }

            System.out.println("Arquivo salvo: " + nomeArquivo);

        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo.");
        }
    }
}
