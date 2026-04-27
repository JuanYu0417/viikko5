
public class WordCounter {

    public int countWords(String text) {
        if (text == null) {
            return 0;
        }

        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }

        int wordCount =0;
        boolean inWord = false;
        for(int i=0;i<trimmed.length();i++){
            char c = trimmed.charAt(i);
            if (Character.isLetter(c)||c=='\'') {
                if (!inWord) {
                    wordCount++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }
        return wordCount;
    }
}
