#include <iostream>
#include <vector>
#include <string>

int main() {
    std::vector<std::string> words;
    std::string s;

    while (std::cin >> s) {
        words.push_back(s);
    }

    for (int i = (int)words.size() - 1; i >= 0; --i) {
        std::cout << words[i];
        if (i > 0) std::cout << " ";
    }

    std::cout << "\n";
    return 0;
}
