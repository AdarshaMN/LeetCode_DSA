class Solution {
    public String mergeAlternately(String word1, String word2) {
        
        StringBuilder SB = new StringBuilder();
        int index = 0;

        while(index < word1.length() && index < word2.length())
        {
            SB.append(word1.charAt(index));
            SB.append(word2.charAt(index));
            index++;
        }

        SB.append(word1.substring(index));
        SB.append(word2.substring(index));

        return SB.toString();
    }
}