import java.util.Scanner;
class ED241{
    public static int size(BSTNode<String> node){
        if(node==null){return 0;}
        int temp=1;
        temp+=size(node.getLeft());
        temp+=size(node.getRight());
        return temp;
    }
    public static void printPerfect(BSTMapNode<String, BSTree<String>> cur, int nProblems){
        if(cur==null){return;}
        printPerfect(cur.getLeft(), nProblems);
        if(size(cur.getValue().getRoot())==nProblems){
            System.out.println(cur.getKey());
        }
        printPerfect(cur.getRight(), nProblems);
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int flag=in.nextInt();
        int nSubs=in.nextInt();
        BSTMap<String, BSTree<String>> subs = new BSTMap<>();
        BSTree<String> problems = new BSTree<>();
        int nProblems=0;
        for(int n=0; n<nSubs; n++){
            String name = in.next();
            String problem = in.next();
            String state = in.next();
            if(problems.insert(problem)){nProblems++;}
            if(!state.equals("Accepted")){continue;}
            if(subs.get(name)==null){
                BSTree<String> temp = new BSTree<>();
                temp.setRoot(new BSTNode<String>(problem, null, null));
                subs.put(name, temp);
            }else{
                subs.get(name).insert(problem);
            }
        }
        printPerfect(subs.getRoot(), nProblems);
        in.close();
    }
}