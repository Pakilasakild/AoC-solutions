#include <algorithm>
#include <iostream>
#include <map>
#include <utility>
#include <vector>

using namespace std;

int main() {
    map<int, int> counts;
    int id;

    while (cin >> id && id != -1) {
        counts[id]++;
    }

    vector<pair<int, int>> list(counts.begin(), counts.end());
    sort(list.begin(), list.end(), [](const auto& a, const auto& b) {
        return a.second < b.second;
    });

    int n = list.size();
    int part1 = 1, part2 = 1;
    for (int i = 0; i < 3; i++) {
        part2 *= list[i].first;         // 3 least common (first 3)
        part1 *= list[n - 1 - i].first; // 3 most common (last 3)
    }

    cout << "Part 1: " << part1 << '\n';
    cout << "Part 2: " << part2 << '\n';

    return 0;
}
