public class ExampleLinkedListBinaryTree {

    // TODO: Check Binary Tree implementation for other implementation later

    public class Node {
        private int data;
        private Node next;
        private Node prev;

        // Constructor
        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }

        public Node() {
            this.data = 0;
            this.next = null;
            this.prev = null;
        }

        public Node(int data, Node left, Node right) {
            this.data = data;
            this.prev = left;
            this.next = right;
        }

        // Getter for data
        public int getData() {
            return data;
        }

        // Setter for data
        public void setData(int data) {
            this.data = data;
        }

        // Getter for next
        public Node getNext() {
            return next;
        }

        // Setter for next
        public void setNext(Node next) {
            this.next = next;
        }

        // Getter for prev
        public Node getPrev() {
            return prev;
        }

        // Setter for prev
        public void setPrev(Node prev) {
            this.prev = prev;
        }
    }

    private Node root;
    private int count;

    public ExampleLinkedListBinaryTree() {
        root = null;
        count = 0;
    }

    public Node getRoot() {
        return root;
    }

    public void setRoot(int data) {
        if (count == 0 && root == null)
            root = new Node(data);
    }

    public void insertNode(Node parent, int data, char pos) {
        var newNode = new Node(data);
        if (parent == null) {
            root = newNode;
        } else {
            if (pos == 'L') {
                parent.setPrev(newNode);
            } else {
                parent.setNext(newNode);
            }
        }
    }

    public void inOrder(Node node) {
        if (node != null) {
            inOrder(node.getPrev());
            System.out.println(node.getData() + " ");
            inOrder(node.getNext());
        }
    }

    public void postOrder(Node node) {
        if (node != null) {
            postOrder(node.getPrev());
            postOrder(node.getNext());
            System.out.println(node.getData() + " ");
        }
    }

    public void preOrder(Node node) {
        if (node != null) {
            System.out.println(node.getData() + " ");
            preOrder(node.getPrev());
            preOrder(node.getNext());
        }
    }
}
