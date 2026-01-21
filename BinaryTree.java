public class BinaryTree {
    // Узел дерева
    private static class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    // Корень дерева
    private Node root;

    // Добавление элемента в дерево
    public void insert(int value) {
        root = insertRecursive(root, value);
    }

    // Рекурсивный метод вставки
    private Node insertRecursive(Node current, int value) {
        if (current == null) {
            return new Node(value);
        }

        if (value < current.value) {
            current.left = insertRecursive(current.left, value);
        } else if (value > current.value) {
            current.right = insertRecursive(current.right, value);
        }

        return current;
    }

    // Вывод элементов дерева по порядку (left-root-right)
    public void inOrderTraversal() {
        inOrderTraversalRecursive(root);
    }

    // Рекурсивный метод обхода дерева
    private void inOrderTraversalRecursive(Node current) {
        if (current != null) {
            inOrderTraversalRecursive(current.left);
            System.out.print(current.value + " ");
            inOrderTraversalRecursive(current.right);
        }
    }

    // Точка входа
    public static void main(String[] args) {
        BinaryTree binaryTree = new BinaryTree();
        binaryTree.insert(50);
        binaryTree.insert(30);
        binaryTree.insert(20);
        binaryTree.insert(40);
        binaryTree.insert(70);
        binaryTree.insert(60);
        binaryTree.insert(80);

        System.out.println("Обход дерева в порядке 'слева-направо':");
        binaryTree.inOrderTraversal(); // Вывод: 20 30 40 50 60 70 80
    }
}