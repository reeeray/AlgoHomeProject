package leetcode.algos;

import leetcode.structures.DisjointSetUnion;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

/**
 * User : Shein G.A.{@reeeray}
 * Date : 02.12.2026
 **/
public class SmallestStringWithSwaps_1202 {

    public static void main(String[] args) {

    }

    public String smallestStringWithSwaps(final String s, final List<List<Integer>> pairs) {
        final int n = s.length();
        final DisjointSetUnion dsu = new DisjointSetUnion(n);
        for (final List<Integer> pair : pairs) dsu.union(pair.get(0), pair.get(1));

        final int[] root = new int[n];
        for(int i = 0; i < n; i++) {
            root[i] = dsu.find(i);
        }
        final StringBuilder[] letters = new StringBuilder[n];
        for (int i = 0; i < n; i++) {
            if (letters[root[i]] == null) letters[root[i]] = new StringBuilder();
            letters[root[i]].append(s.charAt(i));
        }
        for (final StringBuilder chars : letters) {
            if (chars == null) continue;
            final char[] sorted = chars.toString().toCharArray();
            Arrays.sort(sorted);
            chars.setLength(0);
            chars.append(sorted).reverse();  // the smallest letter ends on top
        }
        final StringBuilder result = new StringBuilder(n);
        for (final int r : root) {
            final StringBuilder chars = letters[r];
            result.append(chars.charAt(chars.length() - 1));
            chars.setLength(chars.length() - 1);
        }
        return result.toString();
    }
}
