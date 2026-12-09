void main() {
    List<String> square;
    List<Coords> medziai = new ArrayList<>();
    try {
        square = new ArrayList<>(Files.readAllLines(Path.of("input.txt")));
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    square.removeIf(String::isEmpty);

    medziai = rastiKordinates(square);
    Set<Coords> treeSet = new HashSet<>(medziai);

    System.out.println("Pirma dalis: " + countSquares(square)); //P1
    System.out.println("Antra dalis: " + countTrees(medziai, treeSet)); //P2
}

int countTrees(List<Coords> medziai, Set<Coords> treeSet) {
    int count = 0;
    for (int i = 0; i < medziai.size(); i++) {
        Coords A = medziai.get(i);
        for (int j = 0; j < medziai.size(); j++) {
            if (i == j) continue;
            Coords B = medziai.get(j);
            int dx = B.getX()-A.getX();
            int dy = B.getY()-A.getY();
            Coords C = new Coords(A.getX() - dy, A.getY() + dx);
            Coords D = new Coords(B.getX() - dy, B.getY() + dx);
            if (treeSet.contains(C) && treeSet.contains(D))
            {
                count++;
            }
        }
    }
    count /= 4;

    return count;
}

List<Coords> rastiKordinates(List<String> square) {
    List<Coords> medziai = new ArrayList<>();
    for (int i = 0; i < square.size(); i++) {
        for (int j = 0; j < square.get(i).length(); j++) {
            if (square.get(i).charAt(j) == '#') {
                medziai.add(new Coords(i, j));
            }
        }
    }
    return medziai;
}

int countSquares(List<String> grid) {
    int rows = grid.size();
    int cols = grid.getFirst().length();
    int count = 0;

    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            if (grid.get(r).charAt(c) != '#') continue;

            for (int d = 1; r + d < rows && c + d < cols; d++) {
                if (grid.get(r).charAt(c + d) == '#' && grid.get(r + d).charAt(c) == '#' && grid.get(r + d).charAt(c + d) == '#') {
                    count++;
                }
            }
        }
    }
    return count;
}