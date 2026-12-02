// class ED213{
//     public static String maxSum(BTree<Integer> t){
//         char[] path=new char[t.depth()+1];
//         if(path.length==1){ 
//             path[0]='R';
//         }else{
//             maxSumNode(t.getRoot(), path, 0);
//         }
//         return new String(path);
//     }
//     private static int maxSumNode(BTNode<Integer> node, char[] path, int level){
//         if(node==null){return 0;}
//         if(node.getLeft()==null && node.getRight()==null){return node.getValue();}
//         int sum1=maxSumNode(node.getLeft(), path, level+1);
//         int sum2=maxSumNode(node.getRight(), path, level+1);
//         if(sum1>sum2){
//             path[level]='E';
//             return node.getValue()+sum1;
//         }
//         else{
//             path[level]='D';
//             return node.getValue()+sum2;
//         }
//     }
// }
class ED213{
    public static String maxSum(BTree<Integer> t){
        char[] path=new char[t.depth()+1];
        if(path.length==1){ 
            path[0]='R';
        }else{
            maxSumNode(t.getRoot(), path, 0);
        }
        return new String(path);
    }
    private static int maxSumNode(BTNode<Integer> node, String path){
        if(node==null){return 0;}
        if(node.getLeft()==null && node.getRight()==null){return node.getValue();}
        int sum1=maxSumNode(node.getLeft(), path, level+1);
        int sum2=maxSumNode(node.getRight(), path, level+1);
        if(sum1>sum2){
            path[level]='E';
            return node.getValue()+sum1;
        }
        else{
            path[level]='D';
            return node.getValue()+sum2;
        }
    }
}