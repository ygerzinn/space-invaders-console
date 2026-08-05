import java.util.Random;

public class Ordenadores {
    //    1. Selection Sort - "Scanner de prioridade"



    //Insertion Sort - "Reorganização tática"
    public static void insertionSort(int[] vetor) {
        long inicio = System.nanoTime();
        System.out.println("Número de registros: " + vetor.length);
        System.out.println("Tipo de ordenação: insertion sort");
        for (int i = 1; i < vetor.length; i++) {
            int j = i;
            while (j > 0 && vetor[j - 1] > vetor[j]) {
                inverter(vetor, j, (j - 1));
                j = j - 1;
            }
        }
        long fim = System.nanoTime();
        long tempoTotal = fim - inicio;
        System.out.println("Tempo em nanossegundos: " + tempoTotal);
        System.out.println("Tempo em milissegundos: " + (tempoTotal /1_000_000.0));
        System.out.println("");
        //printarVetor(vetor);
    }
    //Bubble Sort - "Pulso de impacto"
    public static void bubbleSort(int[] vetor) {
        long inicio = System.nanoTime();
        System.out.println("Número de registros: " + vetor.length);
        System.out.println("Tipo de ordenação: bubble sort");
        for (int i = 0; i < vetor.length; i++) {
            for (int j = 1; j < vetor.length; j++) {
                if (vetor[j - 1] > vetor[j]) {
                    inverter(vetor, j, (j - 1));
                }
            }
        }
        long fim = System.nanoTime();
        long tempoTotal = fim - inicio;
        System.out.println("Tempo em nanossegundos: " + tempoTotal);
        System.out.println("Tempo em milissegundos: " + (tempoTotal /1_000_000.0));
        System.out.println("");
        //printarVetor(vetor);
    }

    //Merge Sort - "Divisão de esquadrilha"
    public static void mergeSort(int[] vetor, int B[], int inicio, int fim) {
        if (inicio < fim) {
            int meio = (int) (inicio + fim)/ 2;
            mergeSort(vetor, B, inicio, meio);
            mergeSort(vetor, B,meio + 1, fim);
            intercala(vetor, B,inicio, meio, fim);
        }
    }

    //Quick Sort - "Ataque hiperluz"
    public static void quickSort(int[] vetor, int inicio, int fim) {
//        long inicioContador = System.nanoTime();
        if (inicio < fim) {
            int meio = particionar(vetor, inicio, fim);
            quickSort(vetor, inicio, (meio - 1));
            quickSort(vetor, (meio + 1), fim);
        }
//        long fimContador = System.nanoTime();
//        long tempoTotal = fimContador - inicioContador;
//        System.out.println("Tempo em nanossegundos: " + tempoTotal);
//        System.out.println("Tempo em milissegundos: " + (tempoTotal /1_000_000.0));
//        System.out.println("");
    }

    //Heap Sort - "Domínio orbital"
    public static void heapSort(int[] vetor, int tamanho) {
        criaHeap(vetor, tamanho);
        int fim = tamanho - 1;
        while (fim > 0) {
            swap(vetor, 0, fim);
            fim -= 1;
            arrumaHeap(vetor, 0, fim);
        }
    }


    //METODOS AUXILIARES

    public int[] gerarVetor(int tamanho) {
        Random rand = new Random();
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = rand.nextInt(1000000);
        }
        return vetor;
    }

    public static void printarVetor(int[] vetor) {
        System.out.println("Vetor: ");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println("");
    }

    public static void inverter(int[] vetor, int i, int j) {
        int aux = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = aux;
    }

    public static void intercala(int[] vetor, int[] B, int inicio, int meio, int fim) {
        for (int i = inicio; i <= meio; i++) {
            B[i] = vetor[i];
        }
        for (int j = meio + 1; j <= fim; j++) {
            B[fim + meio + 1 - j] = vetor[j];
        }

        int i = inicio;
        int j = fim;
        for (int k = inicio; k <= fim; k++) {
            if (B[i] <= B[j]) {
                vetor[k] = B[i];
                i++;
            } else {
                vetor[k] = B[j];
                j--;
            }
        }
    }

    public static int particionar(int[] vetor, int inicio, int fim) {
        int i = inicio + 1;
        int j = fim;
        while (i <= j) {
            if (vetor[i] < vetor[inicio]) {
                i+= 1;
            } else if (vetor[j] > vetor[inicio]) {
                j -= 1;
            } else {
                int aux = vetor[i];
                vetor[i] = vetor[j];
                vetor[j] = aux;
                i+= 1;
                j -= 1;
            }
        }
        int aux = vetor[inicio];
        vetor[inicio] = vetor[j];
        vetor[j] = aux;
        return j;
    }

    public static void swap(int[] vetor, int i, int j) {
        int temp = vetor[j];
        vetor[j] = vetor[i];
        vetor[i] = temp;
    }

    public static void criaHeap (int[] vetor, int tamanho) {
        int inicio = (tamanho - 1) / 2;
        while (inicio >= 0) {
            arrumaHeap(vetor, inicio, (tamanho - 1));
            inicio -= 1;
        }
    }

    public static void arrumaHeap(int[] vetor, int inicio, int fim) {
        int raiz = inicio;
        while (raiz * 2 + 1 <= fim) {
            int filho = raiz * 2 + 1;
            int trocar = raiz;
            if (vetor[trocar] < vetor[filho]) {
                trocar = filho;
            }
            if (filho + 1 <= fim && vetor[trocar] < vetor[filho + 1]) {
                trocar = filho + 1;
            }
            if (trocar == raiz) {
                break;
            } else {
                swap(vetor, raiz, trocar);
                raiz = trocar;
            }
        }
    }
}
