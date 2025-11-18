public class TesteAgenda {
    public static void main(String[] args) {
        Agenda ag = new Agenda();

        ag.addContatinho(new Contatinho("Nick Ferreira", "nick@gmail.com", "839888888", "Professor"));
        ag.addContatinho(new Contatinho("Ana", "ana@mail.com", "99999999", "Amiga"));

        ag.ordenarLista();
        ag.salvarLista("contatos.txt");
    }
}
