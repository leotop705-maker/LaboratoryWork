package fourth;

//public class TreeTravel {
//    private Node[] result = new Node[10];
//    int resultCount = 0;
//
//    public void addResult(Node a)
//    {
//        if (resultCount >= result.length) {
//            Node[] newArray = new Node[result.length * 2];
//            System.arraycopy(result, 0, newArray, 0, result.length);
//            result = newArray;
//        }
//        result[resultCount++] = a;
//    }
//
//    public void travel(Node current, Node target)
//    {
//        if (current == null)
//        {
//            return;
//        }
//        if (sameStructure(current, target)){
//            addResult(current);
//        }
//        travel(current.leftChild, target);
//        travel(current.rightChild, target);
//    }
//
//    public Node[] findSubTrees(Node current, Node target)
//    {
//        travel(current, target);
//        return result;
//    }
//}
public class TreeTravel {
    private Node[] foundNodes;
    private int foundCount;

    // Внутренний вспомогательный класс для возврата сразу двух значений из рекурсии
    private static class DepthInfo {
        int minDepth;
        int maxDepth;

        DepthInfo(int minDepth, int maxDepth) {
            this.minDepth = minDepth;
            this.maxDepth = maxDepth;
        }
    }

    public Node[] findSubtrees(Tree tree, int minH, int maxH) {
        this.foundNodes = new Node[4];
        this.foundCount = 0;

        if (tree != null && tree.getRoot() != null) {
            dfs(tree.getRoot(), minH, maxH);
        }

        // Возвращаем чистый массив без пустых (null) ячеек в конце
        return trimResultArray();
    }

    private DepthInfo dfs(Node current, int minH, int maxH) {
        // Базовый случай: узел является листом
        if (current.isLeaf()) {
            if (minH <= 0 && 0 <= maxH) {
                addFoundNode(current);
            }
            return new DepthInfo(0, 0);
        }

        int currentMin = Integer.MAX_VALUE;
        int currentMax = Integer.MIN_VALUE;

        Node[] children = current.getChildren();
        for (int i = 0; i < current.getChildrenCount(); i++) {
            DepthInfo childInfo = dfs(children[i], minH, maxH);

            if (childInfo.minDepth + 1 < currentMin) {
                currentMin = childInfo.minDepth + 1;
            }
            if (childInfo.maxDepth + 1 > currentMax) {
                currentMax = childInfo.maxDepth + 1;
            }
        }

        // Проверяем условие попадания всех листьев поддерева в диапазон
        if (currentMin >= minH && currentMax <= maxH) {
            addFoundNode(current);
        }

        return new DepthInfo(currentMin, currentMax);
    }

    private void addFoundNode(Node node) {
        if (foundCount == foundNodes.length) {
            Node[] newArray = new Node[foundNodes.length * 2];
            for (int i = 0; i < foundNodes.length; i++) {
                newArray[i] = foundNodes[i];
            }
            foundNodes = newArray;
        }
        foundNodes[foundCount] = node;
        foundCount++;
    }

    private Node[] trimResultArray() {
        Node[] result = new Node[foundCount];
        for (int i = 0; i < foundCount; i++) {
            result[i] = foundNodes[i];
        }
        return result;
    }
}
