class ED212{
    public static int[] sumLevels(BTree<Integer> t){
        int[] arr=new int[t.depth()+1];
        sumLevels(t.getRoot(), arr, 0);
        return arr;
    }
    private static void sumLevels(BTNode<Integer> node, int[] arr, int level){
        if(node==null){return;}
        arr[level]+=node.getValue();
        sumLevels(node.getLeft(), arr, level+1);
        sumLevels(node.getRight(), arr, level+1);
    }
}
