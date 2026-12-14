// -----------------------------------------------------------
// Estruturas de Dados 2024/2025 (CC1007) - DCC/FCUP
// http://www.dcc.fc.up.pt/~fds/aulas/EDados/2425/
// -----------------------------------------------------------
// Exemplo de utilizacao da uma arvore binaria
// Ultima alteracao: 26/04/2018
// -----------------------------------------------------------

import java.util.Arrays;
import java.util.Scanner;

public class TestBTree {
   public static void main(String[] args) {
      // Ler arvore de inteiros em preorder
      Scanner in = new Scanner("6 3 2 1 N N N 5 N 7 N N 10 8 N 9 N N 25 N N");
      BTree<Integer> t = LibBTree.readIntTree(in);
      
      // Escrever resultado de chamada a alguns metodos
      // System.out.println("numberNodes = " + t.numberNodes());
      // System.out.println("depth = " + t.depth());
      // System.out.println("contains(2) = " + t.contains(2));
      // System.out.println("contains(3) = " + t.contains(3));

      // Escrever nos da arvore seguindo varias ordens possiveis
      // t.printPreOrder();      
      // t.printInOrder();
      // t.printPostOrder();
      // t.printBFS();
      // t.printDFS();
      System.out.println(Arrays.toString(t.maxLevel()));
   }
}