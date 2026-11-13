package fourth;

public class Node {
    private int value;
    public Node Child;

    public void printNode(){
        System.out.println("Узел имеет значение" + value);
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(final int value) {
        this.value = value;
    }

    public void setChild(final Node Child) {
        this.Child = Child;
    }

    public Node getChild() {
        return this.Child;
    }

}
