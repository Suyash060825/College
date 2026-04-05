class Solution {
    public String reverseVowels(String s) {
        String vowelSet = "aeiouAEIOU";
        StringBuilder vowel = new StringBuilder();

        // collect vowels
        for (char ch : s.toCharArray()) {
            if (vowelSet.indexOf(ch) != -1)
                vowel.append(ch);
        }

        // build result
        StringBuilder res = new StringBuilder();
        int j = vowel.length() - 1;

        for (char ch : s.toCharArray()) {
            if (vowelSet.indexOf(ch) == -1) {
                res.append(ch);
            } else {
                res.append(vowel.charAt(j--));  // reverse order
            }
        }

        return res.toString();
    }
}
