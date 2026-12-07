public class ExampleCircularLinkedList {
    public class Node {
        private int data;
        private Node nextNode;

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

        public Node(int data, Node nexNode) {
            this.data = data;
            this.nextNode = nexNode;
        }
    }

    private Node heaNode;
    private int count;

    public ExampleCircularLinkedList() {
        heaNode = null;
        count = 0;
    }

    public void InsertFirst(int data) {
        if (heaNode == null) {
            heaNode = new Node(data, null);
            heaNode.setNexNode(heaNode);
        } else {
            var lastNode = heaNode;
            while (lastNode.getNexNode() != heaNode) {
                lastNode = lastNode.getNexNode();
            }

            var newNode = new Node(data, heaNode);
            lastNode.setNexNode(newNode);
            heaNode = newNode;
        }
        count++;
    }
}
