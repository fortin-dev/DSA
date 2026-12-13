/*
    1844. Replace All Digits with Characters
    Topics
    You are given a 0-indexed string s that has lowercase English letters in its even indices and digits in its odd indices.

    You must perform an operation shift(c, x), where c is a character and x is a digit, that returns the xth character after c.

    For example, shift('a', 5) = 'f' and shift('x', 0) = 'x'.
    For every odd index i, you want to replace the digit s[i] with the result of the shift(s[i-1], s[i]) operation.

    Return s after replacing all digits. It is guaranteed that shift(s[i-1], s[i]) will never exceed 'z'.

    Note that shift(c, x) is not a preloaded function, but an operation to be implemented as part of the solution.
*/
// Simple character operation solution 
class Solution {
    public String replaceDigits(String s) {
        char[] a = s.toCharArray();
        for (int i = 1; i < a.length; i += 2)
            a[i] = (char) (a[i] + a[i - 1] - '0');
        return new String(a);
    }
}
//new commit