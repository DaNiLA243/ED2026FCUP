    // -----------------------------------------------------------
    // Estruturas de Dados 2024/2025 (CC1007) - DCC/FCUP
    // http://www.dcc.fc.up.pt/~fds/aulas/EDados/2425/
    // -----------------------------------------------------------
    // Arvore binaria "normal"
    // Ultima alteracao: 26/04/2018
    // -----------------------------------------------------------

import java.util.Arrays;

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
    public int internalNode(BTNode<T> node){
        if(node==null){return 0;}
        if(node.getLeft()==null && node.getRight()==null){return 0;}
        return 1+internalNode(node.getLeft())+internalNode(node.getRight());
    }
    public int internal(){
        return internalNode(this.root);
    }
    public void cutNode(BTNode<T> node, int level, int d){
        if(node==null){return;}
        if(d-level==1){
            node.setLeft(null);
            node.setRight(null);
            return;
        }
        cutNode(node.getLeft(), level+1, d);
        cutNode(node.getRight(), level+1, d);
    }
    public void cut(int d){
        if(d<=0){this.root=null;return;}
        cutNode(this.root, 0, d);
    }
    public void maxLevelNode(BTNode<T> node, int level, int res[]){
        if(node==null){return;}
        res[level]++;
        maxLevelNode(node.getLeft(), level+1, res);
        maxLevelNode(node.getRight(), level+1, res);
    }
    public int[] maxLevel(){
        int[] levels=new int[this.depth()+1]; //danger zone
        maxLevelNode(this.root, 0, levels);
        int[] res=new int[2];
        for(int i=0; i<levels.length; i++){
            if(res[0]<levels[i]){
                res[1]=1;
                res[0]=levels[i];
            }
            else if(res[0]==levels[i]){res[1]++;}
        }
        return res;
    }
}
