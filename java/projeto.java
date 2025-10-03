import java.util.Scanner;

public class projeto {
    public static void main(String[] args) {
        int[] vetor = new int[5];
        int d, i, pos;
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite o valor procurado: ");
        int numero = scan.nextInt();

        pos = -1;
        
        
        for(i = 1; i < 6; i = i + 1){
            if(vetor[i] == numero){
                pos = i;
            }
        }


        if(pos == -1){
            System.out.println("Elemento não encontrado");
        }else{
            System.out.println("Encontrado na posição: " + pos);
        }
    }

    

}