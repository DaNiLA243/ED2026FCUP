import java.util.Scanner;
class ED165{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n=in.nextInt(); in.nextLine();
        boolean[] nums=new boolean[1000001];
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            int temp=in.nextInt();
            nums[temp]=true;
            arr[i]=temp;
        }
        /*Now the reading part */
        in.nextLine();
        int nToCheck=in.nextInt();
        for(int i=0; i<nToCheck; i++){
            int check=in.nextInt();
            boolean possible=false;
            for(int j: arr){
                if(possible){break;}
                if(check-j>=0 && nums[check-j]){
                    System.out.printf("%d: sim\n", check);
                    possible=true;
                }
            }
            if(!possible){System.out.printf("%d: nao\n", check);}
        }
        in.close();
    }
}