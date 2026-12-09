import java.util.ArrayList;
import java.util.List;

/**
 * Problem: 0271. Encode and Decode Strings
 * Link: https://leetcode.com/problems/encode-and-decode-strings/
 * Pattern: Escape Delimiter / Single-Pass State Scanner
 *
 * Approach:
 * - In `encode`, append each string followed by `;` as a word boundary. Inside
 *   each string, escape `/` as `//` and `;` as `/;` so literal characters inside
 *   a string are never mistaken for an escape prefix or string terminator.
 * - In `decode`, scan `s` with index `i` using a `StringBuilder` (`currentString`)
 *   to accumulate characters for the active string:
 *   - If `s.charAt(i) == '/'`, append the escaped character at `i + 1` and
 *     advance `i` by `2`.
 *   - Else if `s.charAt(i) != ';'`, append `s.charAt(i)` and advance `i` by `1`.
 *   - Else (`s.charAt(i) == ';'`), finalize the current string by adding it to
 *     `decodedStrings`, clear `currentString`, and advance `i` by `1`.
 *
 * Complexity:
 * - Time: O(m) — Each character in the input/encoded stream of total length m
 *   is visited a constant number of times.
 * - Space: O(m) — Stores the encoded string or decoded list and `StringBuilder`
 *   buffers proportional to total character length m.
 */
class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            int i = 0;
            while (i < s.length()) {
                if (s.charAt(i) == ';') {
                    sb.append("/;");
                } else if (s.charAt(i) == '/') {
                    sb.append("//");
                } else {
                    sb.append(s.charAt(i));
                }
                i++;
            }
            sb.append(";");
        }
        return sb.toString();
    }

    public List<String> decode(String s) {
        List<String> decodedStrings = new ArrayList<>();
        StringBuilder currentString = new StringBuilder();
        int i = 0;

        while (i < s.length()) {
            if (s.charAt(i) == '/') {
                currentString.append(s.charAt(i + 1));
                i += 2;
            } else if (s.charAt(i) != ';') {
                currentString.append(s.charAt(i));
                i++;
            } else {
                decodedStrings.add(currentString.toString());
                currentString.setLength(0);
                i++;
            }
        }

        return decodedStrings;
    }
}