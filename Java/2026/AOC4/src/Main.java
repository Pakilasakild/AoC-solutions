void main() {
    List<String> barcodes = readInput();
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < barcodes.size(); i++)
    {
        builder.append(barcodes.get(i));
    }
    String longCode = builder.toString();
    int sum = 0;
    for (int i = 0; i < barcodes.size(); i++) {
        int p = findPeriodicity(barcodes.get(i));
        sum += p;
    }
    IO.println(sum); // p1
    IO.println(findPeriodicity(longCode)); //p2
}

int findPeriodicity(String code) {
    int n = code.length();
    for (int p = 1; p <= n; p++) {
        boolean valid = true;
        char[] slots = new char[p];
        Arrays.fill(slots, '?');
        for (int i = 0; i < n; i++) {
            char c = code.charAt(i);
            if (c == '?') {
                continue;
            } else if (slots[i % p] == '?' || slots[i % p] == c) {
                slots[i % p] = c;
            } else {
                valid = false;
                break;
            }
        }
        if (valid) return p;
    }
    return n;
}

List<String> readInput() {
    try {
        List<String> lines = new ArrayList<>(Files.readAllLines(Path.of("input.txt")));
        lines.removeIf(String::isBlank);
        return lines;
    } catch (IOException e) {
        throw new RuntimeException("Could not read file: " + "input.txt", e);
    }
}