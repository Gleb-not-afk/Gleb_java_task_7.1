import java.util.Random;

public class Main {
    public static final int SIZE = 8;
    public static void main(String[] args) {
        Random random = new Random();
        int[][] colors = new int[SIZE][SIZE];
        int[][] rotatedColors = new int[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                colors[i][j] = random.nextInt(256);
            }
        }

        matrixPrint(colors);
        System.out.println(" ");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                rotatedColors[i][j] = colors[(SIZE - 1) - j][i];
            }
        }
        matrixPrint(rotatedColors);

    }
    public static void matrixPrint(int[][] colors){
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", colors[i][j]);
            }
            System.out.println(" ");
        }
    }

}
