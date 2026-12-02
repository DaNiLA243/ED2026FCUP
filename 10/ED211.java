/*This counts n of even nodes in an integer BTree*/
class ED211{
    public static int countEven(BTree<Integer> t){
        return countEvenNode(t.getRoot());
    }
    private static int countEvenNode(BTNode<Integer> node){
        if(node==null){return 0;}
        if(node.getValue()%2==0){
            return 1+countEvenNode(node.getLeft())+countEvenNode(node.getRight());
        }else{
            return countEvenNode(node.getLeft())+countEvenNode(node.getRight());
        }
    }
}