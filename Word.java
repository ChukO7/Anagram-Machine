import java.util.List;

public static  class Word{

static String original;

static List<String> WordArray;
static List<String> fullAnagrams;

static List<String> partialAnagrams;

static Integer n;

public  Word(String word_subject){

    original = word_subject;
fullAnagrams = getFullAnagrams(original, n);
partialAnagrams = getPartialAnagrams(original,n);
n = word_subject.length();
List<String> List = Parse(original);
List<String> Prefix;

}

public static List<String> getFullAnagrams(String original, Integer n ){

    for (int i = 0; i < n; i++) {
        CalcPermutations(WordArray);
    }

    
return fullAnagrams;
}


public static List<String> getPartialAnagrams(String original, Integer n){

     
return partialAnagrams;
}

public static List<String> swap(int index1,int index2, List<String> List){
List<String> Arr = List;
    String  temp =   Arr.get(index1);
    String temp2 = Arr.get(index2);
    Arr.set(index1,temp2);
    Arr.set(index2,temp);
return Arr;
}

    public static List<String> Parse(String WORD){
        List<String> Arr = new ArrayList<String>();
        for (int i = 0 ; i < WORD.length();i++){
          Arr.add (WORD.substring(i,i+1));
        }
        return Arr;
    }
    public static void Sort(){

    }

    public static void CalcPermutations(List<String> Prefix, List<String> Remaining){

   
         for (int i = 0 ; i < n ; i++){

         }
 
            
                

                
             // fullAnagrams.add( ConcateString( swap (1,2 ,WordArray))); // make the swap, concatenate and add to the full Anagrams list
             // CalcPermutations(); // calculate the permutations of the new word

               
     
            
  


       

    }
 public static String ConcateString(List<String> List){
    String Anagram = List.get(0);
    for (int i = 1 ; i < List.size(); i++ ){
        Anagram = Anagram + List.get(i);

        
    } 

 return Anagram;

}
}

public static void main(String[] args){
    Word new_word = new Word("PLATE");

}