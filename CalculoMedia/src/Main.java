import java.util.Scanner;
public class Main {

    public static void main(String args[]) {
        Scanner leitura = new Scanner(System.in);

        float soma = 0;

        IO.println("Vamos calcular a média de suas notas.");

        IO.println("Quantas notas você ira digitar?");
        int quant = leitura.nextInt();

        for(int contador = 0; contador < quant; contador++) {
            IO.print("Digite sua " + (contador + 1) + "º Nota: ");
            float nota = leitura.nextFloat();

            soma = soma + nota;
        }
        leitura.close();

        float med = soma / 4;

        IO.println("Sua média é: " + med);

        if (med >= 7) {
           IO.println("Aprovado.");
        }
        else if (med >= 5) {
            IO.println("Recuperação.");
        } else {
            IO.println("Repvado.");
        }
    }

}
