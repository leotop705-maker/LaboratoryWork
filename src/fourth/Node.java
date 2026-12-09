package fourth;

//public class Node {
//    private int value;
//    public Node Child;
//
//
//    public int getValue() {
//        return this.value;
//    }
//
//    public void setValue(final int value) {
//        this.value = value;
//    }
//
//    public void setChild(final Node Child) {
//        this.Child = Child;
//    }
//
//    public Node getChild() {
//        return this.Child;
//    }
//
//}
public class Node {
    private int value;
    private Node[] children;
    private int childrenCount;

    public Node(int value) {
        this.value = value;
        this.children = new Node[2]; // Начальная емкость массива
        this.childrenCount = 0;
    }

    // Добавление потомка с ручным расширением массива
    public void addChild(Node child) {
        if (childrenCount == children.length) {
            resizeChildrenArray();
        }
        children[childrenCount] = child;
        childrenCount++;
    }

    private void resizeChildrenArray() {
        Node[] newArray = new Node[children.length * 2];
        for (int i = 0; i < children.length; i++) {
            newArray[i] = children[i];
        }
        children = newArray;
    }

    public int getValue() {
        return value;
    }

    public Node[] getChildren() {
        return children;
    }

    public int getChildrenCount() {
        return childrenCount;
    }

    public boolean isLeaf() {
        return childrenCount == 0;
    }
}
