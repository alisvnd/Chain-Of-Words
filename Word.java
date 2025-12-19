import java.util.ArrayList;

public class Word {

    private String word;
    private ArrayList<Word> possibleChains ;
    private int length ;

    Word (String word){
        this.word = word ;
        this.possibleChains = new ArrayList<>();
        this.length = this.word.length();
    }

    public String toString(){
        return this.word ;
    }

    public boolean canChain (Word otherWord){
        String a = this.word ;
        String b = otherWord.word ;
        if (a.length() == b.length()){
            int differentChar = 0;
            for (int i = 0 ; i < a.length(); i++){
                if (a.charAt(i) != b.charAt(i)){
                    differentChar++;
                }
            }
            return differentChar == 1 ;
        }
        else{
            String longer = a;
            String shorter = b;
            if (b.length() > a.length()){
                longer = b ;
                shorter = a ;
            }
            for (int i = 0 ; i < longer.length(); i++){
                if ((longer.substring(0, i) + longer.substring(i + 1, longer.length())).equals(shorter)){
                    return true ;
                }
            }
            return false ;
        }
    }

    public void addToPossibleChains(Word chainWord){
        this.possibleChains.add(chainWord);
    }

    public String getWord() {
        return word;
    }
    public int getLength() {
        return length;
    }
    public ArrayList<Word> getPossibleChains() {
        return possibleChains;
    }
}
