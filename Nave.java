import java.util.Random;

public class Nave {

    int posicao;
    int n;

    Random random = new Random();

    public Nave() {

    }

    public Nave(int n) {
        this.n = n;
        posicao = random.nextInt(n);
    }

    public void mostrarNave() {

        int i;
        for (i = 0; i < n; i++) {

            if (i == posicao)  {

                System.out.println("Nave");
            }
            else {
                System.out.println(" ");
            }
        }
    }

    public void movimentarNave(int subir) {

        if (subir == 1) {

            if (posicao - 1 >= 0) {
                posicao -= 1;
            }
            else {
                System.out.println("LIMITE DO CAMPO ATINGIDO");
            }
        }
        else {

            if (posicao + 1 < n) {
                posicao += 1;
            }
            else {
                System.out.println("LIMITE DO CAMPO ATINGIDO");
            }
        }
    }

    public void atacarInimigo(int[][] campoDeBatalha) {

        int ataque = 0;
        int j;
        for (j = 0; j < campoDeBatalha[0].length; j++) {


            if (campoDeBatalha[posicao][j] > 0 && ataque == 0) {

                campoDeBatalha[posicao][j] -= 5;
                ataque = 1;
            }
            if (campoDeBatalha[posicao][j] < 0) {
                campoDeBatalha[posicao][j] = 0;
            }
        }

    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }
}
