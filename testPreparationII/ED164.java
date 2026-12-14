import java.util.Scanner;
class ED164{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int nTimes=in.nextInt(); in.nextLine();
        BSTree<String> words= new BSTree<>();
        int res=0;
        for(int i=0; i<nTimes; i++){
            String curWord=in.nextLine();
            if(!words.contains(curWord)){
                words.insert(curWord);
                res++;
            }
        }
        System.out.println(res);
    }
}