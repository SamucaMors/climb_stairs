import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o número de degraus: ");
        int degraus = input.nextInt();
        if(validaEntrada(degraus)){
            System.out.print("Existem " + recursaoClimbStairs(degraus) + " maneiras de subir " +
                    degraus + " degraus");
            recursaoClimbStairs(degraus);
        }else{
            System.out.println("Quantidade de degraus inválida!");
        }

    }
    public static int recursaoClimbStairs(int n){

        if(n == 0 || n == 1){
            return 1;
        }else if(n == 2){
            return 2;
        }

        return recursaoClimbStairs(n-1) + recursaoClimbStairs(n-2);
    }

    public static boolean validaEntrada(int n){
        return n>=0;
    }
}