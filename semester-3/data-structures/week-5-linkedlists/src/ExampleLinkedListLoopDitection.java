public class ExampleLinkedListLoopDitection {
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

    public ExampleLinkedListLoopDitection() {
        heaNode = null;
        count = 0;
    }

    public void Insert(int data, int pos) {
        if (pos == 0) {
            var temp = new Node(data, null);
            temp.setNexNode(heaNode);
            heaNode = temp;
        } else if (pos == count) {
            var currNode = heaNode;
            while (currNode.getNexNode() != null) {
                currNode = currNode.getNexNode();
            }

            var temp = new Node(data, null);
            currNode.setNexNode(temp);
        } else {
            if (pos > count || pos < 0) {
                System.out.println("wrong position");
                return;
            }
            var currNode = heaNode;
            var currCount = 0;

            while (currCount != pos) {
                currNode = currNode.getNexNode();
                currCount++;
            }

            var temp = new Node(data, currNode.getNexNode());
            currNode.setNexNode(temp);
        }

        count++;
    }

    public int Delete(int pos) {
        if (heaNode == null) {
            System.out.println("empty");
            return -1;
        } else if (pos == 0) {
            var data = heaNode.getData();
            heaNode = heaNode.getNexNode();
            count--;
            return data;
        } else if (pos == count) {
            var currNode = heaNode;
            Node prevNode = null;

            while (currNode.getNexNode() != null) {
                prevNode = currNode;
                currNode = currNode.getNexNode();
            }

            var item = currNode.getData();
            prevNode.setNexNode(null);
            count--;
            return item;
        } else {
            if (pos > count || pos < 0) {
                System.out.println("wrong position");
                return -1;
            }

            var currNode = heaNode;
            Node prevNode = null;

            while (currNode.getNexNode() != null) {
                prevNode = currNode;
                currNode = currNode.getNexNode();
            }

            var item = currNode.getData();
            prevNode.setNexNode(currNode.getNexNode());
            currNode.setNexNode(null);
            count--;
            return item;
        }
    }

    public boolean IsLoop() {
        var slow = heaNode;
        var fast = heaNode;

        while (slow != null && fast != null && fast.getNexNode() != null) {
            slow = slow.getNexNode();
            fast = fast.getNexNode().getNexNode();
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
}
