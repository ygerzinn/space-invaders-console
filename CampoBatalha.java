import java.util.Random;

public class CampoBatalha {
    Random random = new Random();

    int n; //num de linhas
    int m; //num de colunas
    int[][] campoDeBatalha;

    public CampoBatalha(int n, int m) {
        this.n = n;
        this.m = m;

        campoDeBatalha = new int[n][m];

        //Preenche o campo de batalha inicialmente com 0
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                campoDeBatalha[i][j] = 0;
            }
        }
    }

    public void imprimirCampoDeBatalha(int posicaoNave) {

        System.out.println("\t\t---CAMPO DE BATALHA---\n");

        for (int i = 0; i < n; i++) {

            if (posicaoNave == i) {
                System.out.printf("Nave%6s", "[");
            }
            else {
                System.out.printf("%10s", "[");
            }

            for (int j = 0; j < m; j++) {

                int vermelho = 0;
                if (campoDeBatalha[i][j] > 0) {
                    System.out.print("\u001B[31m");
                    vermelho = 1;
                }

                if (j == m - 1) {
                    System.out.print(campoDeBatalha[i][j]);
                } else {
                    System.out.print(campoDeBatalha[i][j] + " ");
                }
                if (vermelho == 1) {
                    System.out.print("\u001B[0m");
                }
            }
            System.out.print("]\n");
        }
        System.out.println();
    }

//    public void povoarCampoDeBatalha() {
//
//
//        int quantidadeDeInimigos = (n * m) / 3;
//
//        int[] posicoesDosInimigos = new int[quantidadeDeInimigos];
//
//
//        for (int a = 0; a < posicoesDosInimigos.length; a++) {
//
//            posicoesDosInimigos[a] = n * m;
//        }
//
//        int numero;
//        int diferente;
//        for (int i = 0; i < posicoesDosInimigos.length; i++) {
//
//            do {
//            diferente = 0;
//
//                numero = random.nextInt(0, (n * m));
//
//                for (int indice = 0; indice < posicoesDosInimigos.length; indice++) {
//
//                    if (numero != posicoesDosInimigos[indice]) {
//
//                        diferente++;
//                    }
//
//                }
//
//            } while (diferente != posicoesDosInimigos.length);
//
//            posicoesDosInimigos[i] = numero;
//
//        }
//
//        Ordenadores.quickSort(posicoesDosInimigos, 0, posicoesDosInimigos.length - 1);
//
//        int posicao = 0;
//        int i, j;
//        int c = 0;
//
//        for (i = 0; i < n; i++) {
//
//            for (j = 0; j < m; j++) {
//
//                if (posicoesDosInimigos[c] == posicao) {
//                    campoDeBatalha[i][j] = random.nextInt(10, 100);
//
//                    if (c < posicoesDosInimigos.length - 1) {
//                        c++;
//                    }
//                }
//                posicao++;
//            }
//
//        }
//
//    }

    public void gerarInvasores() {
        //Verifica se o campo de batalha esta completamente cheio
        int contador = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (campoDeBatalha[i][j] != 0) {
                    contador++;
                }
            }
        }
        if (contador == n*m) {
            //Implementar derrota em algum momento e chamar aqui
        }


        for (int i = 0; i < n; i++) {
            int numAleatorio = random.nextInt(0, 2);
            System.out.println(numAleatorio);
            if (numAleatorio == 1) {
                if (campoDeBatalha[i][m - 1] == 0) {
                    campoDeBatalha[i][m - 1] = random.nextInt(10, 100);
                }
            }
        }
    }

    public void movimentarInimigos() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (j == 0 && campoDeBatalha[i][j] != 0) {
                    // chegou na borda esquerda — faz nada kkk
                }

                else if (j > 0 && campoDeBatalha[i][j] != 0 && campoDeBatalha[i][j - 1] == 0) {
                    campoDeBatalha[i][j - 1] = campoDeBatalha[i][j];
                    campoDeBatalha[i][j] = 0;
                }

            }
        }
    }

    public boolean deteccaoDerrota() {
        int contador = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (campoDeBatalha[i][j] != 0) {
                    contador++;
                }
            }
        }

        if (contador == n * m) {
            System.out.println("Você perdeu.");
            return false;
        } else {
            return true;
        }
    }


    public int[][] getCampoDeBatalha() {
        return campoDeBatalha;
    }

    public void setCampoDeBatalha(int[][] campoDeBatalha) {
        this.campoDeBatalha = campoDeBatalha;
    }

    public int getM() {
        return m;
    }

    public void setM(int m) {
        this.m = m;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

}