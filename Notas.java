import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota = 0;

        System.out.println("Ingrese notas entre 0 y 10. Para salir ingrese -1.");

        while(nota != -1){
            System.out.print("Ingrese la nota: ");
            nota = sc.nextInt();

            if(nota == -1){
                System.out.println("Fin del programa.");
                break;
            } else if(nota == 10){
                System.out.println("Excelente");
            } else if(nota >= 7){
                System.out.println("Aprobado");
            } else if(nota >= 0){
                System.out.println("Reprobado");
            } else {
                System.out.println("Error: nota inválida");
            }
        }

        sc.close();
    }
}
