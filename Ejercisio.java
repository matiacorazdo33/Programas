// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class Ejercisio {
  public static void main(String[] args) {

    float cc=0, ct=0;
    int nc, h, cons;

    Scanner sc = new Scanner(System.in);
    System.out.println("Ingrese la cantidad de clientes: ");
    nc = sc.nextInt();

    for(int i=1; i<=nc; i++){
      System.out.printf("Cliente %d\n", i);
      
        System.out.println("Ingrese el numero de la consola en la que desea jugar(1=PlayStation, 2=Xbox, 3=Nintendo): ");
        cons = sc.nextInt();
        
      while(cons <=0 || cons >3){
        System.out.println("Ingrese un numero entre el 1 y el 3(1=PlayStation, 2=Xbox, 3=Nintendo): ");
        cons = sc.nextInt();
      }
      

      switch(cons){
        case 1: System.out.println("Ingrese la cantidad de horas jugadas: ");
                h = sc.nextInt();
                cc = h * 2.5f;
                break;
        case 2: System.out.println("Ingrese la cantidad de horas jugadas: ");
                h = sc.nextInt();
                cc = h * 2f;
                break;
        case 3: System.out.println("Ingrese la cantidad de horas jugadas: ");
                h = sc.nextInt();
                cc = h * 1.5f;
                break;
        default: System.out.println("Numero invalido");
      }

      ct = ct + cc;

    }

    System.out.printf("El costo total por las atenciones es de %.2f dolares ", ct);

    sc.close();
    
  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}