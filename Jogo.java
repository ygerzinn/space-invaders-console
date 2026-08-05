import java.sql.SQLOutput;
import java.util.Scanner;
public class Jogo {
    CampoBatalha campo;
    Nave nave;
    Scanner sc;

    boolean jogoAtivo;
    int rodada;

    public Jogo(int linhas, int colunas){
        this.campo = new CampoBatalha(linhas, colunas); //criar campo
        this.nave = new Nave(linhas); //gerar nave na posição
        this.sc = new Scanner(System.in);
        this.jogoAtivo = true; // iniciar jogo como ativo
        this.rodada = 1;
    }

    public void iniciar(){
        campo.gerarInvasores();
//        campo.povoarCampoDeBatalha();

        while(jogoAtivo){
            campo.imprimirCampoDeBatalha(nave.getPosicao());
            exibirMenu();
            int acao = sc.nextInt();
            processarEscolha(acao);
        }
    }
    private void exibirMenu() {
        System.out.println("=== RODADA " + rodada + " ===");
        System.out.println("1) Subir linha");
        System.out.println("2) Descer linha");
        System.out.println("3) Atacar linha atual");
        System.out.println("4) Usar módulo especial (ordenar)");
        System.out.println("5) Próxima rodada");
        System.out.println("6) Mostrar estatísticas");
        System.out.println("0) Sair");
        System.out.print("Escolha: ");
    }
    public void processarEscolha(int acao){
        switch (acao){
            case 1:
                nave.movimentarNave(1); // sobe
                break;
            case 2:
                nave.movimentarNave(0); // desce
                break;
            case 3:
                nave.atacarInimigo(campo.getCampoDeBatalha());
                campo.movimentarInimigos();
                campo.gerarInvasores();

                jogoAtivo = campo.deteccaoDerrota();
                break;
            case 4:
                usarModulo();

                jogoAtivo = campo.deteccaoDerrota();
                break;

            case 5:
                proximaRodada();
                campo.movimentarInimigos();
                campo.gerarInvasores();

                jogoAtivo = campo.deteccaoDerrota();
                break;
            case 6:
                System.out.println("estaticiscas");
                break;
            case 0:
                jogoAtivo = false;
                System.out.println("Encerrando . . .");
                break;
            default:
                System.out.println("Ação inválida! Selecione outra.");
        }
    }
    public void usarModulo(){
        System.out.println("modulos");
    }
    public void proximaRodada() {
        campo.gerarInvasores();
        rodada++;
        campo.imprimirCampoDeBatalha(nave.getPosicao());
        System.out.println("--- Rodada " + rodada + " iniciada ---");
    }
}
