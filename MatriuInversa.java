import java.util.Scanner;

public class MatriuInversa {
    static Scanner e = new Scanner(System.in);
    static int matriu3[][] = new int[3][3];
    static int matriu2[][] = new int[2][2];
    int opcio = 0;

    public static void main(String[] args) {
        System.out.println("Quin  tipus de matriu vols invertir?");
        System.out.println("1. Matriu 2x2");
        System.out.println("2. Matriu 3x3");
        System.out.println("0. Sortir");
        int opcio = e.nextInt();

        if (opcio == 1) {
            escriureMatriu2(matriu2);
            calcularDeterminant2(matriu2);
            adjunta2(matriu2);
            int[][] inversa = inversa2(matriu2);
            if (inversa != null) {
                System.out.println("La matriu inversa és:");
                for (int i = 0; i < 2; i++) {
                    for (int j = 0; j < 2; j++) {
                        System.out.print(inversa[i][j] + " ");
                    }
                    System.out.println();
                }
            }
        } else if (opcio == 2) {
            escriureMatriu3(matriu3);
            calcularDeterminant3(matriu3);
            trasposada(matriu3);
            adjunta3(matriu3);
            int[][] inversa = inversa3(matriu3);
            if (inversa != null) {
                System.out.println("La matriu inversa és:");
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        System.out.print(inversa[i][j] + " ");
                    }
                    System.out.println();
                }
            }
        } else {
            System.out.println("Fins aviat!");
        }

    }

    public static int[][] escriureMatriu2(int matriu2[][]) {
        System.out.println("Introdueix els elements de la matriu 2x2:");
        System.out.println("Escriu els elements de la matriu fila per fila:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Fila " + (i + 1) + " Columna " + (j + 1) + ": ");
                matriu2[i][j] = e.nextInt();
            }
        }

        System.out.println("La matriu introduïda:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(matriu2[i][j] + " ");
            }
            System.out.println();
        }

        return matriu2;

    }

    public static int calcularDeterminant2(int[][] matriu2) {
        int determinant = matriu2[0][0] * matriu2[1][1] - matriu2[0][1] * matriu2[1][0];
        return determinant;
    }

    public static int[][] adjunta2(int[][] matriu2) {
        int[][] adjunta = new int[2][2];
        adjunta[0][0] = matriu2[1][1];
        adjunta[0][1] = -matriu2[0][1];
        adjunta[1][0] = -matriu2[1][0];
        adjunta[1][1] = matriu2[0][0];
        return adjunta;
    }

    public static int[][] inversa2(int[][] matriu2) {
        int determinant = calcularDeterminant2(matriu2);
        if (determinant == 0) {
            System.out.println("La matriu no té inversa perquè el determinant és zero.");
            return null;
        }
        int[][] adjunta = adjunta2(matriu2);
        int[][] inversa = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                inversa[i][j] = (int) adjunta[i][j] / determinant;
            }
        }
        return inversa;
    }
    
    public static int[][] escriureMatriu3(int matriu3[][]) {
        System.out.println("Introdueix els elements de la matriu 3x3:");
        System.out.println("Escriu els elements de la matriu fila per fila:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Fila " + (i + 1) + " Columna " + (j + 1) + ": ");
                matriu3[i][j] = e.nextInt();
            }
        }

        System.out.println("La matriu introduïda:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriu3[i][j] + " ");
            }
            System.out.println();
        }

        return matriu3;
    }

    public static int calcularDeterminant3(int[][] matriu3) {
        int determinant = matriu3[0][0] * (matriu3[1][1] * matriu3[2][2] - matriu3[1][2] * matriu3[2][1])
                - matriu3[0][1] * (matriu3[1][0] * matriu3[2][2] - matriu3[1][2] * matriu3[2][0])
                + matriu3[0][2] * (matriu3[1][0] * matriu3[2][1] - matriu3[1][1] * matriu3[2][0]);
        return determinant;
    }

    public static int[][] trasposada(int[][] matriu3) {
        int[][] trasposada = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                trasposada[j][i] = matriu3[i][j];
            }
        }
        return trasposada;
    }

    public static int[][] adjunta3(int[][] matriu3) {
        int[][] adjunta = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int[][] submatriu = new int[2][2];
                int subI = 0, subJ;
                for (int k = 0; k < 3; k++) {
                    if (k == i) continue;
                    subJ = 0;
                    for (int l = 0; l < 3; l++) {
                        if (l == j) continue;
                        submatriu[subI][subJ] = matriu3[k][l];
                        subJ++;
                    }
                    subI++;
                }
                adjunta[i][j] = ((i + j) % 2 == 0 ? 1 : -1) * calcularDeterminant2(submatriu);
            }
        }
        return adjunta;
    }

     public static int[][] inversa3(int[][] matriu3) {
        int determinant = calcularDeterminant3(matriu3);
        if (determinant == 0) {
            System.out.println("La matriu no té inversa perquè el determinant és zero.");
            return null;
        }
        int[][] adjunta = adjunta3(matriu3);
        int[][] inversa = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                inversa[i][j] = (int) adjunta[i][j] / determinant;
            }
        }
        return inversa;
    }
}