import java.util.Scanner;

public class Atividade2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Entrada da temperatura em Celsius
        double celsius = sc.nextDouble();
        // Conversões
        double fahrenheit = (celsius*9/5)+32;
        double kelvin = celsius+273.15;
        // saida formatada
        System.out.println("\n--Conversão de Temperaturas --- ");
        System.out.printf("Temperatura em Celsius: %.2f°C%n",celsius);
        System.out.printf("Temperatura em Fahrenheit:%.2f°F%n", fahrenheit);
        System.out.printf("Temperatura em kelvin:%.2fk%n",kelvin);
        sc.close();
    }

}
