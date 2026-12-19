class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {
        int cnt = 0;

        for (int i = 0; i < sentence.length(); i++) {

            if (i == 0 || sentence.charAt(i - 1) == ' ') {

                cnt++;

                if (i + searchWord.length() <= sentence.length() &&
                    sentence.substring(i, i + searchWord.length()).equals(searchWord)) {

                    return cnt;
                }
            }
        }

        return -1;
    }
}