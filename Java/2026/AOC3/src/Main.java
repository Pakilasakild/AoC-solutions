void main() {
    List<String> square = null;
    try {
        square = new ArrayList<>(Files.readAllLines(Path.of("input.txt")));
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    square.removeIf(String::isEmpty); // Prevents errors from trailing blank lines

    IO.println(countSquares(square));
}

int countSquares(List<String> grid) {
    int rows = grid.size();
    int cols = grid.get(0).length();
    int count = 0;

    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            // Skip if the top-left corner isn't a tree
            if (grid.get(r).charAt(c) != '#') continue;

            // Try every side length d that fits inside the grid
            for (int d = 1; r + d < rows && c + d < cols; d++) {
                if (grid.get(r).charAt(c + d) == '#' && grid.get(r + d).charAt(c) == '#' && grid.get(r + d).charAt(c + d) == '#') {
                    count++;
                }
            }
        }
    }
    return count;
}