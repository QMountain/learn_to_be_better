package algorithm.leetcode.easy.m;

public class MostWordsFound {

    /**
     * 2114. 句子中的最多单词数
     * 1 <= sentences.length <= 100
     * 1 <= sentences[i].length <= 100
     * sentences[i] 只包含小写英文字母和 ' ' 。
     * sentences[i] 的开头和结尾都没有空格。
     * sentences[i] 中所有单词由单个空格隔开。
     */
    public int mostWordsFound(String[] sentences) {
        int max = 0;
        for (String sentence : sentences) {
            int length = sentence.split(" ").length;
            max = Math.max(max, length);
        }
        return max;
    }
}
