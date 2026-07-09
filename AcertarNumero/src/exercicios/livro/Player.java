package exercicios.livro;

public class Player {

        int number = 0;
        void guess(){
            number= (int) (Math.random() * 10);
            System.out.println("Estou pensando em: "+ number);

        }
}
