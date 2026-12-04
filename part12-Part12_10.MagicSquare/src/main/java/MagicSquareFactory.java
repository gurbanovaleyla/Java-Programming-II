
public class MagicSquareFactory {

    public MagicSquare createMagicSquare(int size) {

        MagicSquare square = new MagicSquare(size);

        int x = size / 2;
        int y = 0;

        for (int number = 1; number <= size * size; number++) {

            square.placeValue(x, y, number);

            int nextX = (x + 1) % size;
            int nextY = (y - 1 + size) % size;

            if (square.readValue(nextX, nextY) != 0) {
                y = (y + 1) % size;
            } else {
                x = nextX;
                y = nextY;
            }
        }

        return square;
    }
}
