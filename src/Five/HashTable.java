package Five;

public class HashTable {
    private Node[] buckets;
    private int capacity;
    private int size;
    private static final double LOAD_FACTOR_THRESHOLD = 0.75;

    public HashTable(int initialCapacity) {
        this.capacity = initialCapacity;
        this.buckets = new Node[capacity];
        this.size = 0;
    }

    // Хэш-функция для строковых ключей (полиномиальное хэширование)
    private int hash(CompanyAddress key) {
        String s = key.toKeyString();
        int hash = 0;
        int p = 31;
        for (int i = 0; i < s.length(); i++) {
            hash = (p * hash + s.charAt(i)) % capacity;
        }
        return Math.abs(hash);
    }

    // Вставка элемента
    public void insert(CompanyAddress key, String value) {
        if ((double) (size + 1) / capacity > LOAD_FACTOR_THRESHOLD) {
            rehash();
        }

        int index = hash(key);
        if (buckets[index] == null) {
            buckets[index] = new Node(key, value);
            size++;
        } else {
            if (insertIntoBST(buckets[index], key, value)) {
                size++;
            }
        }
    }

    private boolean insertIntoBST(Node root, CompanyAddress key, String value) {
        int cmp = key.compareTo(root.key);
        if (cmp == 0) {
            root.value = value;
            return false;
        } else if (cmp < 0) {
            if (root.left == null) {
                root.left = new Node(key, value);
                return true;
            }
            return insertIntoBST(root.left, key, value);
        } else {
            if (root.right == null) {
                root.right = new Node(key, value);
                return true;
            }
            return insertIntoBST(root.right, key, value);
        }
    }

    // Поиск элемента
    public String search(CompanyAddress key) {
        int index = hash(key);
        Node foundNode = searchInBST(buckets[index], key);
        return foundNode != null ? foundNode.value : null;
    }

    private Node searchInBST(Node root, CompanyAddress key) {
        if (root == null) {
            return null;
        }
        int cmp = key.compareTo(root.key);
        if (cmp == 0) {
            return root;
        } else if (cmp < 0) {
            return searchInBST(root.left, key);
        } else {
            return searchInBST(root.right, key);
        }
    }

    // Удаление элемента
    public void delete(CompanyAddress key) {
        int index = hash(key);
        if (searchInBST(buckets[index], key) != null) {
            buckets[index] = deleteFromBST(buckets[index], key);
            size--;
        }
    }

    private Node deleteFromBST(Node root, CompanyAddress key) {
        if (root == null) {
            return null;
        }
        int cmp = key.compareTo(root.key);
        if (cmp < 0) {
            root.left = deleteFromBST(root.left, key);
        } else if (cmp > 0) {
            root.right = deleteFromBST(root.right, key);
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            Node minNode = findMin(root.right);
            root.key = minNode.key;
            root.value = minNode.value;
            root.right = deleteFromBST(root.right, minNode.key);
        }
        return root;
    }

    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // Рехэширование
    private void rehash() {
        System.out.println("[Инфо] Выполняется рехэширование: размер увеличен с " + capacity + " до " + (capacity * 2));
        Node[] oldBuckets = buckets;
        capacity *= 2;
        buckets = new Node[capacity];
        size = 0;

        for (int i = 0; i < oldBuckets.length; i++) {
            rehashTree(oldBuckets[i]);
        }
    }

    private void rehashTree(Node node) {
        if (node != null) {
            insert(node.key, node.value);
            rehashTree(node.left);
            rehashTree(node.right);
        }
    }

    // Распечатка таблицы
    public void printTable() {
        for (int i = 0; i < capacity; i++) {
            System.out.print("Ячейка [" + i + "]: ");
            if (buckets[i] == null) {
                System.out.println("пусто");
            } else {
                printBST(buckets[i]);
                System.out.println();
            }
        }
    }

    private void printBST(Node node) {
        if (node != null) {
            printBST(node.left);
            System.out.print("{" + node.key + " -> " + node.value + "} ");
            printBST(node.right);
        }
    }
}
