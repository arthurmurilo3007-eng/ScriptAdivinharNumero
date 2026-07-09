package exercicios.livro;

    public class GuessGame {


    Player p1;
    Player p2;
    Player p3;

        public void startgame(){

            p1=new Player();
            p2=new Player();
            p3=new Player();

            int guessp1 = 0;
            int guessp2= 0;
            int guessp3=0;

            boolean p1isRight = false;
            boolean p2isRight = false;
            boolean p3isRight = false;

            int targetNumber = (int) (Math.random() * 10);
            System.out.println("Estou pensando em um numero entre 0 e 9...");

            while (true){
                System.out.println("O numero a adivinhar é... É.... ÉÉÉÉÉÉÉ.... : "+ targetNumber);

                p1.guess();
                p2.guess();
                p3.guess();


                guessp1 = p1.number;
                System.out.println("O jogador forneceu o palplite: "+guessp1);
                guessp2 = p2.number;
                System.out.println("O jogador forneceu o palplite: "+guessp2);
                guessp3 = p3.number;
                System.out.println("O jogador forneceu o palplite: "+guessp3);


                if (guessp1 == targetNumber){
                    p1isRight = true;

                }
                if (guessp2 == targetNumber){
                    p2isRight = true;

                }
                if (guessp3 == targetNumber){
                    p3isRight = true;

                }

                if (p1isRight || p2isRight || p3isRight){

                    System.out.println("TEMOS UM VENCEDOR!");
                    System.out.println("o P1 ACERTOU? "+p1isRight);
                    System.out.println("o P2 ACERTOU? "+p2isRight);
                    System.out.println("o P3 ACERTOU? "+p3isRight);
                    System.out.println(" FIM DE JOGO! ");
                    break;
                }else {
                    System.out.println("ERROU COMEÇA DE NOVO!!");
                }

            }


        }

}
