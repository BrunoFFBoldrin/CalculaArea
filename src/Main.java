import java.awt.*;
import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
    Menu();

    }
    public static void Menu(){
    Scanner sc = new Scanner(System.in);

    System.out.println("Digite 1 para calcular a area do quadrado. Ou digite 2 para calcular a area do circulo");
    int entrada = sc.nextInt();

    if(entrada == 1){
        CalcularQuadrado();
    }else if(entrada == 2){
        CalcularCirculo();
    }

    sc.close();

    }
    public static void CalcularQuadrado(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor em metros da primeira medida: ");
        double areaMetros1 = sc.nextDouble();

        System.out.println("Digite o valor em metros da segunda medida: ");
        double areaMetros2 = sc.nextDouble();

        double areaQuadrada = areaMetros1 * areaMetros2;
        DecimalFormat df = new DecimalFormat("0.00");
        String stringSaida = df.format(areaQuadrada);

        System.out.println("O valor da area quadrada é: "+ stringSaida+ "m²");
        sc.close();
    }
    public static void CalcularCirculo(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do raio para calcular a area");
        double raio = sc.nextDouble();

        Double resultado = (raio*raio) * Math.PI;
        DecimalFormat df = new DecimalFormat("0.00");
        String saidaString = df.format(resultado);
        System.out.println("O valor da area do circulo é  "+saidaString+"m");
        sc.close();
    }
}

