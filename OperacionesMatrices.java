import java.util.Scanner;

public class OperacionesMatrices{


    public static void completarMatrices(int[][] m1, int[][] m2 ){     //funcion para ingresar los numeros a las matrices


        Scanner sc= new Scanner(System.in);

        System.out.println("MATRIZ 1");
        //filas
        for(int i=0; i< 2; i++){
            //columnas
            for(int j=0; j<3; j++){
                System.out.printf("Ingrese un numero para la matriz 1 en la fila %d, columna %d: ", i, j);
                m1[i][j] = sc.nextInt();

            }
        }
        System.out.println("MATRIZ 2");
        //filas
        for(int i=0; i<2; i++){
            //columnas
            for(int j=0; j<3; j++){
                System.out.printf("Ingrese un numero para la matriz 2 en la fila %d, columna %d: ", i, j);
                m2[i][j] = sc.nextInt();

            }
        }


    }

    public static int[][] sumaMatriz(int[][] m1, int[][] m2, int[][] mR){


        //MATRIZ
        //filas
        for(int i=0; i< 2; i++){
            //columnas
            for(int j=0; j<3; j++){
                mR[i][j] = m1[i][j] + m2[i][j];
            }
        }
        return mR;

    }

    public static int[][] restaMatriz(int[][] m1, int[][] m2, int[][] mR){


        //MATRIZ
        //filas
        for(int i=0; i< 2; i++){
            //columnas
            for(int j=0; j<3; j++){
                mR[i][j] = m1[i][j] - m2[i][j];
            }
        }
        return mR;

    }

    public static int[][] multiplicacionMatriz(int[][] m1, int[][] m2, int[][] mR){


        //MATRIZ
        //filas
        for(int i=0; i< 2; i++){
            //columnas
            for(int j=0; j<3; j++){
                mR[i][j] = m1[i][j] * m2[i][j];
            }
        }
        return mR;

    }

    public static void mostrarResultado(int[][] m1, int[][] m2, int[][] mR){


        //MATRIZ
        //filas
        for(int i=0; i< 2; i++){
            //columnas
            for(int j=0; j<3; j++){
                System.out.printf("El valor en la fila %d columna %d es: %d\n", i, j, mR[i][j]);
            }
        }

    }

    public static void main(String[] args){
        int [][] matriz1= new int[2][3];
        int [][] matriz2= new int[2][3];
        int [][] matrizS= new int[2][3];
        int num;

        Scanner sc= new Scanner(System.in);

        completarMatrices(matriz1, matriz2);

        System.out.println("Que operacion desea realizar (1=Suma; 2=Resta; 3=Multiplicacion): ");
        num = sc.nextInt();

        while(num <=0 || num >3){
        System.out.println("Ingrese un numero entre el 1 y el 3 (1=Suma; 2=Resta; 3=Multiplicacion): ");
        num = sc.nextInt();
        }

        switch(num){
            case 1: sumaMatriz(matriz1, matriz2, matrizS);
                    break;
            case 2: restaMatriz(matriz1, matriz2, matrizS);
                    break;
            case 3: multiplicacionMatriz(matriz1, matriz2, matrizS);
                    break;
            default: System.out.println("Numero invalido");
        }

        System.out.println("Resultado");
        mostrarResultado(matriz1, matriz2, matrizS);


    }
}