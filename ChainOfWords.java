/**
 * This program takes a file including a word list, finds all the words each word can make a chain with (two words that only differs in one letter)
 * User plays a game where they can create word chains with a selected word or guess the hidden word in a chain.
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ChainOfWords {

    public static ArrayList<Word> words = new ArrayList<>() ;

    public static void main(String[] args) throws IOException {
        readWords();
        //findPossibleChains();
        //filteredWords();
        //saveChains();
        addWordsWithChains();
        playGame();
    }

    public static void filteredWords () throws IOException{
        String filename = "filtered_words.txt";
        FileWriter fw = new FileWriter(filename);
        for (int i = 0; i < words.size(); i++){
            if (words.get(i).getPossibleChains().size() > 0){
                fw.write(words.get(i).getWord() + "\n");
            }
        }
        fw.close();
    }


    public static void saveChains() throws IOException{
        String filename = "chains.txt";
        FileWriter fw = new FileWriter(filename);
        Word a ;
        for (int i = 0; i < words.size(); i++){
            a = words.get(i) ;
            fw.write(a.getWord());
            for (int k = 0; k < a.getPossibleChains().size(); k++){
                fw.write(" " + a.getPossibleChains().get(k).getWord()) ;
            }
            fw.write("\n");
        }
        fw.close(); 
    }

    public static void readWords () throws FileNotFoundException{
        String filename = "filtered_words.txt";
        Scanner sc = new Scanner(new File(filename));
        while(sc.hasNextLine()) {
            String line = sc.nextLine();
            line = line.toUpperCase().replaceAll("İ", "I");
            words.add(new Word(line));
        }
        sc.close();
    }
    //bak bi tekrar
    public static void addWordsWithChains() throws FileNotFoundException{
        String filename = "chains.txt";
        Scanner sc = new Scanner(new File(filename));
        int j = 0;
        while(sc.hasNextLine()) {
            String line = sc.nextLine();
            String [] arr = line.split("\\s") ;
            for (int i = 1 ; i < arr.length ; i++){
                for (int k = 0 ; k < words.size(); k++){
                    if (words.get(k).getWord().equals(arr[i])){
                        words.get(j).addToPossibleChains(words.get(k));
                    }
                }
            }
            j++;
        }
        sc.close();
    }

    public static void findPossibleChains (){
        for (int i = 0 ; i < words.size()-1 ; i++ ){
            Word a = words.get(i);
            for (int k = i + 1 ; k < words.size() ; k++){
                Word b = words.get(k);
                if (Math.abs(a.getLength() - b.getLength()) <= 1){
                    if (a.canChain(b)){
                        a.addToPossibleChains(b);
                        b.addToPossibleChains(a);
                    }
                }
            }
        }
    }
    
    public static void playGame (){
        Scanner sc = new Scanner(System.in) ;
        int choice;
        do{
            System.out.print("\nWelcome To The Main Menu!\n\n1- Generate Word Chains With a Selected Word.\n2- Play the Guessing Game.\n3- Quit Game.\n\nSelect One: ");
            choice = sc.nextInt();
            if (choice < 1 || choice > 3){
                System.out.println("Select a valid option!");
            }
            if (choice == 1) {
                generateChain();
            }
            if (choice == 2) {
                guessingGame();
            }

        }   while (choice!=3) ;    
        System.out.println("Goodbye!");
    }

    public static void generateChain(){
        Scanner sc = new Scanner(System.in) ;
        boolean validWord = false ;
        ArrayList<Word> chain = new ArrayList<>();
        do{
            System.out.print("Hi! Enter a word to start the chain: ");
            String firstWord = sc.next();
            sc.nextLine();
            for (int i = 0 ; i < words.size(); i++){
                if (words.get(i).getWord().equals(firstWord)){
                    validWord = true;
                    chain.add(words.get(i));
                    break;
                }
            }
            if (!validWord){
                System.out.println("Please enter another one!");
            }
        } while (!validWord) ;
        
        Word newWord = new Word("A"); //to silence the compiler.
        Word lastWord;

        do {
            lastWord = chain.getLast();
            for (int i = 0 ; i < lastWord.getPossibleChains().size(); i++){
                if (!chain.contains(lastWord.getPossibleChains().get(i))){
                    newWord = lastWord.getPossibleChains().get(i);
                    chain.add(newWord) ;
                    break;
                }
            }
        } while(chain.size() < 10 && newWord != lastWord) ;

        System.out.print(  "Here goes the chain: ");

        for (int i = 0 ; i < chain.size() ; i++){
            System.out.print(chain.get(i).getWord());
            if (i != chain.size()-1){
                System.out.print(" --> ");
            }
        }
        System.out.println();
    }

    public static void guessingGame(){
        Scanner sc = new Scanner(System.in) ;
        Random rand = new Random();
        ArrayList<Word> chain ;
        boolean chained;

        do {
            chained = true;
            chain = new ArrayList<>();
            chain.add(words.get(rand.nextInt(84959)));
            for (int i = 0; i < 2; i++){
                Word a = chain.getLast();
                for (int k = 0; k < a.getPossibleChains().size() ; k++){
                    if(!chain.contains(a.getPossibleChains().get(k))){
                        chain.add(a.getPossibleChains().get(k)) ;
                        break;
                    }
                    else if (k == a.getPossibleChains().size() - 1){
                        chained = false;
                    }
                }  
            }
        } while (!chained) ;

        System.out.println("Hi! Guess The Hidden Word In The Chain. You Have 3 Chances!\n\n" + chain.get(0).getWord() + " --> ? --> " + chain.get(2).getWord()+"\n");
        
        for (int i = 1; i <= 3 ; i++){
            System.out.print(i + ". Guess: ");
            String guess = sc.next();
            sc.nextLine();
            if(guess.equals(chain.get(1).getWord())){
                System.out.println("Correct, Congratulations!\n");
                break;
            }
            else if (i < 3){
                System.out.println("Wrong, Try Again!\n");
            }
            else {
                System.out.println("You Lost! The Hidden Word Was " + chain.get(1).getWord() + "\n");
            }
        }
    }

}