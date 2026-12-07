public class ExampleDoublyLinkedList {
    public class Node {
        private int data;
        private Node nextNode;
        private Node prevNode;

        public int getData() {
            return data;
        }

        public void setData(int data) {
            this.data = data;
        }

        public Node getNexNode() {
            return nextNode;
        }

        public void setNexNode(Node nexNode) {
            this.nextNode = nexNode;
        }

        public Node getPrevNode() {
            return prevNode;
        }

        public void setPrevNode(Node nexNode) {
            this.prevNode = nexNode;
        }

        public Node(int data, Node preNode, Node nexNode) {
            this.data = data;
            this.nextNode = nexNode;
            this.prevNode = preNode;
        }
    }

    private Node heaNode;
    private Node tailNode;
    private int count;

    public ExampleDoublyLinkedList() {
        heaNode = tailNode = null;
        count = 0;
    }

    public void InsertFirst() {

    }
}
