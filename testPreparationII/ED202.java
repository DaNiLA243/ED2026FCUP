import java.util.Scanner;
import java.util.Locale;
class ED202{
    static int n;
    static float[][] dist;
    public static float res(float curMin, int curPos, boolean[] toVisit){
        boolean flag=true;
        float localMin=1000000;
        for(int i=1; i<n; i++){
            if(toVisit[i]){
                flag=false;
                boolean[] toVisitNew=toVisit.clone();
                toVisitNew[i]=false;
                float temp=res(curMin+dist[curPos][i], i, toVisitNew);
                if(temp<localMin){localMin=temp;}
            }
        }
        if(flag){return curMin + dist[curPos][0];}
        return localMin;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);
        n = in.nextInt(); in.nextLine();
        in.nextLine();
        dist = new float[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                dist[i][j]=in.nextFloat();
            }
        }
        
        boolean[] toVisit=new boolean[n];
        toVisit[0]=false;
        for(int i=1; i<n; i++){toVisit[i]=true;}
        System.out.printf("%.2f\n", res(0, 0, toVisit));
        in.close();
    }
}
