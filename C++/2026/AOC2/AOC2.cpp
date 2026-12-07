#include <iostream>
#include <string>
#include <map>

using namespace std;

char findZero(int r, int o, int y, int g, int b, int v,
              bool rOver, bool oOver, bool yOver,
              bool gOver, bool bOver, bool vOver) {
    if (!rOver && r == 0) return 'r';
    if (!oOver && o == 0) return 'o';
    if (!yOver && y == 0) return 'y';
    if (!gOver && g == 0) return 'g';
    if (!bOver && b == 0) return 'b';
    if (!vOver && v == 0) return 'v';
    return 'n';
}

int pOne(const string& input, int posn, map<char, int>& vertes) {
    int distance = 0;
    int t;
    for (int i = 0; i < (int)input.length(); i++) {
        char goTo = input[i];
        if (posn < vertes[goTo]) {
            distance += (vertes[goTo] - posn);
            posn = vertes[goTo];
        } else {
            t = (posn - (6 + vertes[goTo])) * -1;
            posn = vertes[goTo];
            distance += t;
        }
    }
    return distance;
}

int pTwo(const string& input) {
    int distance = 0;
    int r = 0, o = 0, y = 0, g = 0, b = 0, v = 0;
    bool rOver = false, oOver = false, yOver = false, gOver = false, bOver = false, vOver = false;

    for (int i = 0; i < (int)input.length(); i++) {
        if (input[i] == 'r') r++;
        if (input[i] == 'o') o++;
        if (input[i] == 'y') y++;
        if (input[i] == 'g') g++;
        if (input[i] == 'b') b++;
        if (input[i] == 'v') v++;
    }

    for (int i = 0; i < (int)input.length(); i++) {
        char over = findZero(r, o, y, g, b, v, rOver, oOver, yOver, gOver, bOver, vOver);
        switch (over) {
            case 'r': rOver = true; break;
            case 'o': oOver = true; break;
            case 'y': yOver = true; break;
            case 'g': gOver = true; break;
            case 'b': bOver = true; break;
            case 'v': vOver = true; break;
        }

        if (r == 1) {
            if (v > 0) {
                distance += 5;
                v--;
            } else if (b > 0) {
                distance += 4;
                b--;
            } else if (g > 0) {
                distance += 3;
                g--;
            } else if (y > 0) {
                distance += 2;
                y--;
            } else if (o > 0) {
                distance += 1;
                o--;
            }
        } else if (v == 1) {
            if (b > 0) {
                distance += 5;
                b--;
            } else if (g > 0) {
                distance += 4;
                g--;
            } else if (y > 0) {
                distance += 3;
                y--;
            } else if (o > 0) {
                distance += 2;
                o--;
            }
        } else if (b == 1) {
            if (g > 0) {
                distance += 5;
                g--;
            } else if (y > 0) {
                distance += 4;
                y--;
            } else if (o > 0) {
                distance += 3;
                o--;
            }
        } else if (g == 1) {
            if (y > 0) {
                distance += 5;
                y--;
            } else if (o > 0) {
                distance += 4;
                o--;
            }
        } else if (y == 1) {
            if (o > 0) {
                distance += 5;
                o--;
            }
        }

        if (r > 0 && !rOver) {
            distance += 6;
            r--;
        } else if (v > 0 && !vOver) {
            distance += 6;
            v--;
        } else if (b > 0 && !bOver) {
            distance += 6;
            b--;
        } else if (g > 0 && !gOver) {
            distance += 6;
            g--;
        } else if (y > 0 && !yOver) {
            distance += 6;
            y--;
        } else if (o > 0 && !oOver) {
            distance += 6;
            o--;
        }
    }
    return distance;
}

int main() {
    map<char, int> vertes = {
        {'r', 1}, {'o', 2}, {'y', 3}, {'g', 4}, {'b', 5}, {'v', 6}
    };
    int posn = 1;

    string input = "bbvrgrbgogrbvrbgbrrbgogbvgbvrgvgbvrgovboggrovvvgvrgvrvogrrrbvgrbrggbbvbrgbgvvrrogvvobvgggrbogvvvbororobvgggbgbgrogvrgvvggbbvvbrggbgvgvggbovgbrrvrgrgggrgbrgbgbgobvbvvbbbbgbvgvrrrgrgrgrbggobbgbgvbvgrbgbrbvrovvvvbroobgvbbogovgroogbvgrvrgggvrroobgvbbgvorgvgogbobgobvvgoggrbrgbrgbgbbgogbvgrobbbvgvvgvrgbrbgbgvggrrbrovgggbrbvrgborrggvbbvbgbvrgvbvrbgggbrovgbobbvgrvbboggrrrbbrborovogvrrbororgvbrbobgovbbbvrbogvbogvgvbrorbbrbbggrogggbrgobbrggoogrogvrbvvrgvgvgggbvovobrvggvggbrbggrvboorbborbbggbrgggvgvgbogbbrogvbrggvrogrvvgvgbbvovgrgbgbgvvgvrvrbbrggbgvbbvbbbrbvborrbvvrgbrorbvvrvggboogbrvorbbovbgrrggbrvogvgvggbvbvgorggggrvrvvogbvorgvgbgggvggrgovbvgrvboovgovbbgorgovgbgoboggrvvvbgbvvvvvbbogvrbrvogrbrgvggrrrgbvgbbgrgbbggbrbgvrbgorbvbvgvgbbobrbbbobgvvvogvvvrbrgvvbgbbgogrgrgggvrrogbrbrrrbrrgbvrvbvrvovbvgbbbbgggggvbgbvgrgbbvbvgrgvrovvgvrggvvgvboborbrbobgbrbggbvrvgogbbgggvbvbvbbbrggbggvbrvbgrrbvgvgbgoogbgrrgrgrvrrvgrbbbggvvbbobobvvoobrrvvvvbrbbogrvoobogbgorvbgrbgbvbgvvvobrbbgvgborrobrrgbbrogvorggborbrgvogvrobv";

    cout << "Part one: " << pOne(input, posn, vertes);
    cout << "\nPart two: " << pTwo(input);

    return 0;
}
