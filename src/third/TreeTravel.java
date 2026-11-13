package third;

public class TreeTravel {
    private Node[] result = new Node[10];
    int resultCount = 0;

    public void addResult(Node a)
    {
        if (resultCount >= result.length) {
            Node[] newArray = new Node[result.length * 2];
            System.arraycopy(result, 0, newArray, 0, result.length);
            result = newArray;
        }
        result[resultCount++] = a;
    }

    public boolean sameStructure(Node main,  Node small)
    {
        if (main == null && small == null) return true;
        if (main == null || small == null) return false;
        return sameStructure(main.leftChild, small.leftChild) && sameStructure(main.rightChild, small.rightChild);
    }

    public void travel(Node current, Node target)
    {
        if (current == null)
        {
            return;
        }
        if (sameStructure(current, target)){
            addResult(current);
        }
        travel(current.leftChild, target);
        travel(current.rightChild, target);
    }

    public Node[] findSubTrees(Node current, Node target)
    {
        travel(current, target);
        return result;
    }

}
