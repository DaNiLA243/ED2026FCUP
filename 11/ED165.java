import java.util.Arrays;
import java.util.Scanner;
class ED165{
    public static void addArrayinBSTree(int[] arr, BSTree<Integer> tree, int i1, int i2){
        if(i1==i2){tree.insert(arr[i1]); return;}
        addArrayinBSTree(arr, tree, i1, (i1+i2)/2);
        addArrayinBSTree(arr, tree, (i1+i2)/2+1, i2);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        BSTree<Integer> nums=new BSTree<>();
        int n=in.nextInt(); in.nextLine();
        int[] numsarr=new int[n];
        for(int i=0; i<n; i++){numsarr[i]=in.nextInt();}in.nextLine();
        Arrays.sort(numsarr);
        addArrayinBSTree(numsarr, nums, 0, n-1);
        /*Now the reading part */
        int nToCheck=in.nextInt();
        for(int i=0; i<nToCheck; i++){
            int check=in.nextInt();
            boolean possible=false;
            int half=check/2;
            for(int j: numsarr){
                if(possible || half<j){break;}
                if(nums.contains(check-j)){
                    System.out.printf("%d: sim\n", check);
                    possible=true;
                }
            }
            if(!possible){System.out.printf("%d: nao\n", check);}
        }
        in.close();
    }
}