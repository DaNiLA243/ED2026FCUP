import java.util.Scanner;
class ED164{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        BSTree<String> words=new BSTree<>();
        int nWords=in.nextInt(); in.nextLine();
        int count=0;
        for(int i=0; i<nWords; i++){
            String curWord=in.nextLine();
            if(!words.contains(curWord)){
                words.insert(curWord);
                count++;
            }
        }
        System.out.println(count);
        in.close();
    }
}