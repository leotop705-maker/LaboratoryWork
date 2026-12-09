package fourth;
//Дано N-дерево. Найти все поддеревья, листья которых находятся в заданном диапазоне высот от корня поддерева.

public class main4 {
    public static void main(String[] args)
    {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);
        Node n6 = new Node(6);
        Node n7 = new Node(7);
        Node n8 = new Node(8);

        // Строим дерево:
        //        1
        //      / | \
        //     2  3  4
        //    / \    |
        //   5   6   7
        //           |
        //           8
        n1.addChild(n2);
        n1.addChild(n3);
        n1.addChild(n4);

        n2.addChild(n5);
        n2.addChild(n6);

        n4.addChild(n7);
        n7.addChild(n8);

        Tree tree = new Tree(n1);
        System.out.println("Структура дерева:");
        tree.printTree();

        // Ищем поддеревья с высотой листьев от 1 до 2
        int hMin = 1;
        int hMax = 2;

        TreeTravel finder = new TreeTravel();
        Node[] matchingSubtrees = finder.findSubtrees(tree, hMin, hMax);

        System.out.println("\nКорни подходящих поддеревьев (диапазон [" + hMin + ", " + hMax + "]):");
        for (int i = 0; i < matchingSubtrees.length; i++) {
            System.out.print(matchingSubtrees[i].getValue() + " ");
        }
    }
}
