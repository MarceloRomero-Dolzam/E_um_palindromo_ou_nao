import java.util.Scanner;

public class PalindromoNum {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número e direi se é um palíndromo: ");
        int palindromo = scanner.nextInt();

        int palindromoCopia = palindromo;
        int palindromoInvertido = 0;

        while( palindromoCopia > 0){

            int resto = palindromoCopia % 10;
            palindromoInvertido = (palindromoInvertido * 10) + resto;
            palindromoCopia = palindromoCopia / 10;

        }

        if(palindromoInvertido == palindromo){

            System.out.println("É palíndromo.");

        }
        else{

            System.out.println("Não é palíndromo.");

        }


        scanner.close();

    }

}
