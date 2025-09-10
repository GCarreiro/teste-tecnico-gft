package exercicio1;



    public class Contato {
        private String nome;
        private String telefone;

        public Contato(String nome, String telefone) {
            this.nome = nome;
            this.telefone = telefone;
        }

        public void exibir() {
            System.out.println("Nome: " + nome + ", Telefone: " + telefone);
        }

        public static void main(String[] args) {

            Contato contato1 = new Contato("marcos", "1194184-4324");
            Contato contato2 = new Contato("João", "1199502-8171");

            contato1.exibir();
            contato2.exibir();
}
    }



