import java.util.Arrays;
import java.util.Scanner;
class ED242{
    static char[][] field;
    static int rows, cols;
    static int[] lakes;
    public static int fillLakeWithSize(int y, int x, boolean isLake){
        if(y<0 || y>=rows || x<0 || x>=cols){return 0;} //danger zone
        if(field[y][x]=='.' && (y==0 || y==rows-1 || x==0 || x==cols-1)){isLake=false;}
        if(field[y][x]=='#'){return 0;}
        int res=1;
        field[y][x]='#'; //danger zone
        res+=fillLakeWithSize(y+1, x, isLake);
        res+=fillLakeWithSize(y-1, x, isLake);
        res+=fillLakeWithSize(y, x+1, isLake);
        res+=fillLakeWithSize(y, x-1, isLake);
        if(!isLake){return rows*cols;}
        return res;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int k = in.nextInt();
        int i = 0;
        field=new char[100][100];
        while(in.hasNext()){
            field[i]=in.next().toCharArray();
            i++;
        }
        rows = i;
        cols = field[0].length;
        lakes=new int[1+rows*cols/2];
        for(int n=0; n<lakes.length; n++){
            lakes[n]=rows*cols;
        }
        int trueNLakes=0;
        int nLakes=0;
        for(int y=0; y<rows; y++){
            for(int x=0; x<cols; x++){
                if(field[y][x]=='#'){continue;}
                lakes[nLakes]=fillLakeWithSize(y, x, true);
                if(lakes[nLakes]<rows*cols){trueNLakes++;}
                nLakes++;
            }
        }
        Arrays.sort(lakes);
        int res=0;
        int counter=0;
        while(k<trueNLakes){
            res+=lakes[counter];
            counter++;
            trueNLakes--;
        }
        //for(int n=0; n<rows; n++){System.out.println(Arrays.toString(field[n]));}
        System.out.println(res);
        in.close();
    }
}
