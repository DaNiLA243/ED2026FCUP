    // -----------------------------------------------------------
    // Estruturas de Dados 2025/2026 (CC1007) - DCC/FCUP
    // https://www.dcc.fc.up.pt/~fds/aulas/EDados/2526/
    // -----------------------------------------------------------
    // Arvore binaria "normal"
    // -----------------------------------------------------------
    
public class BTree<T> {   
    private BTNode<T> root; // raiz da arvore
    
    // Construtor
    BTree() {
        root = null;
    }
    
    // Getter e Setter para a raiz
    public BTNode<T> getRoot() {return root;}
    public void setRoot(BTNode<T> r) {root = r;}
    
    // Verificar se arvore esta vazia
    public boolean isEmpty() {
        return root == null;
    }
    
    // --------------------------------------------------------
    
    // Numero de nos da arvore   
    public int numberNodes() {
        return numberNodes(root);
    }
    
    private int numberNodes(BTNode<T> n) {
        if (n == null) return 0;
        return 1 + numberNodes(n.getLeft()) + numberNodes(n.getRight());
    }
    
    // --------------------------------------------------------
    
    // Altura da arvore
    public int depth() {
        return depth(root);
    }
    
    private int depth(BTNode<T> n) {
        if (n == null) return -1;
        return 1 + Math.max(depth(n.getLeft()), depth(n.getRight()));
    }
    
    // --------------------------------------------------------
    
    // O elemento value esta contido na arvore?
    public boolean contains(T value) {
        return contains(root, value);
    }
    
    private boolean contains(BTNode<T> n, T value) {
        if (n==null) return false;
        if (n.getValue().equals(value)) return true;
        return contains(n.getLeft(), value) || contains(n.getRight(), value);
    }
    
    // --------------------------------------------------------
    
    // Imprimir arvore em PreOrder
    public void printPreOrder() {
        System.out.print("PreOrder:");
        printPreOrder(root);
        System.out.println();
    }
    
    private void printPreOrder(BTNode<T> n) {
        if (n==null) return;
        System.out.print(" " + n.getValue() );
        printPreOrder(n.getLeft());
        printPreOrder(n.getRight());
    }
    
    // --------------------------------------------------------
    
    // Imprimir arvore em InOrder
    public void printInOrder() {
        System.out.print("InOrder:");
        printInOrder(root);
        System.out.println();
    }
    
    private void printInOrder(BTNode<T> n) {
        if (n==null) return;
        printInOrder(n.getLeft());
        System.out.print(" " + n.getValue());
        printInOrder(n.getRight());
    }
    
    // --------------------------------------------------------
    
    // Imprimir arvore em PostOrder
    public void printPostOrder() {
        System.out.print("PostOrder:");
        printPostOrder(root);
        System.out.println();
    }
    
    private void printPostOrder(BTNode<T> n) {
        if (n==null) return;
        printPostOrder(n.getLeft());
        printPostOrder(n.getRight());
        System.out.print(" " + n.getValue());
    }
    
    // --------------------------------------------------------
    
    // Imprimir arvore numa visita em largura (usando TAD Fila)
    public void printBFS() {
        System.out.print("BFS:");
        
        MyQueue<BTNode<T>> q = new LinkedListQueue<BTNode<T>>();
        q.enqueue(root);
        while (!q.isEmpty()) {
            BTNode<T> cur = q.dequeue();
            if (cur != null) {
            System.out.print(" " + cur.getValue());
            q.enqueue(cur.getLeft());
            q.enqueue(cur.getRight());
            }
        }
        System.out.println();
    }
    
    // --------------------------------------------------------
    
    // Imprimir arvore numa visita em profundidade (usando TAD Pilha)
    public void printDFS() {
        System.out.print("DFS:");
        
        MyStack<BTNode<T>> q = new LinkedListStack<BTNode<T>>();
        q.push(root);
        while (!q.isEmpty()) {
            BTNode<T> cur = q.pop();
            if (cur != null) {
            System.out.print(" " + cur.getValue());
            q.push(cur.getLeft());
            q.push(cur.getRight());
            }
        }
        System.out.println();
    }
    
    public int numberLeafs(){
        return numberLeaftNode(this.getRoot());
    }
    private int numberLeaftNode(BTNode<T> node){
        if(node==null){return 0;}
        if(node.getLeft()==null && node.getRight()==null){
            return 1;
        }
        return numberLeaftNode(node.getLeft())+numberLeaftNode(node.getRight());
    }
    
    public boolean strict(){
        return strictNode(this.getRoot());
    }
    private boolean strictNode(BTNode<T> node){
        if(node.getLeft()==null && node.getRight()==null){
            return true;
        }else if(node.getLeft()!=null && node.getRight()!=null){
            return strictNode(node.getLeft()) && strictNode(node.getRight());
        }
        else{return false;}
    }

    public T path(String s){
        BTNode<T> cur=this.getRoot();
        int count=0;
        if(s.charAt(count)=='R'){return cur.getValue();}
        while(count<s.length()){
            if(s.charAt(count)=='E'){cur=cur.getLeft();}
            else{cur=cur.getRight();}
            count++;
        }
        return cur.getValue();
    }

    public int nodesLevel(int k){
        return nodesLevel(this.getRoot(), k);
    }
    private int nodesLevel(BTNode<T> node, int level){
        if(node==null){return 0;}
        if(level==0){return 1;}
        return nodesLevel(node.getLeft(), level-1)+nodesLevel(node.getRight(), level-1);
    }
    
}
