import java.util.Scanner;
class ED165{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int nNums = in.nextInt();
        boolean[] nums = new boolean[1000001];
        int[] arr = new int[nNums];
        for(int i=0; i<nNums; i++){arr[i]=in.nextInt(); nums[arr[i]]=true;}
        int nTimes = in.nextInt();
        for(int i=0; i<nTimes; i++){
            int curNum=in.nextInt();
            boolean flag=false;
            for(int num : arr){
                if(curNum-num<0){continue;}
                if(nums[curNum-num]){
                    flag=true;
                    break;
                }
            }
            if(flag){System.out.printf("%d: sim\n", curNum);}
            else{System.out.printf("%d: nao\n", curNum);}
        }
    }
}