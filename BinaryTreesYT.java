public class BinaryTreesYT {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    static class BinaryTree {
        static int idx = -1;

        public static Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }
public static void preOrder(Node root) {
            if (root == null) {
                System.out.print(-1 + " ");
                return;
            }
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }
public static void inOrder(Node root) {
            if (root == null) {
                System.out.print(-1 + " ");
                return;
            }
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }
        public static void postOrder(Node root) {
            if (root == null) {
                System.out.print(-1 + " ");
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
        }
public static void levelOrder(Node root) {
            if (root == null) {
                return;
            }
            java.util.Queue<Node> q = new java.util.LinkedList<>();
            q.add(root);
            q.add(null);
            while (!q.isEmpty()) {
                Node currNode = q.remove();
                if (currNode == null) {
                    System.out.println();
                    if (q.isEmpty()) {
                        break;
                    } else {
                        q.add(null);
                    }
                } else {
                    System.out.print(currNode.data + " ");
                    if (currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if (currNode.right != null) {
                        q.add(currNode.right);
                    }
                }
            }
        }
        public static int countOfNodes(Node root) {
            if (root == null) {
                return 0;
            }
            int leftCount = countOfNodes(root.left);
            int rightCount = countOfNodes(root.right);
            return leftCount + rightCount + 1;
        }
        // sum of nodes
        public static int sumOfNodes(Node root) {
            if (root == null) {
                return 0;
            }
            int leftSum = sumOfNodes(root.left);
            int rightSum = sumOfNodes(root.right);
            return leftSum + rightSum + root.data;
        }
        // height of tree

        public static int height(Node root) {
            if (root == null) {
                return 0;
            }
            int leftHeight = height(root.left);
            int rightHeight = height(root.right);
            return Math.max(leftHeight, rightHeight) + 1;
        }

        // diameter of tree
        public static int diameter(Node root) {
            if (root == null) {
                return 0;
            }
            int leftDiameter = diameter(root.left);
            int rightDiameter = diameter(root.right);
            int leftHeight = height(root.left);
            int rightHeight = height(root.right);
            int selfDiameter = leftHeight + rightHeight + 1;
            return Math.max(selfDiameter, Math.max(leftDiameter, rightDiameter));
        }

        // optimized diameter of tree
        static class Info { 
            int diam;
            int ht;

            Info(int diam, int ht) {
                this.diam = diam;
                this.ht = ht;
            }
        }
        public static Info diameter2(Node root) {
            if (root == null) {
                return new Info(0, 0);
            }
            Info leftInfo = diameter2(root.left);
            Info rightInfo = diameter2(root.right);
            int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
            int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;
            return new Info(diam, ht);
        }

        // check if tree is height balanced
        public static boolean isBalanced(Node root) {
            if (root == null) {
                return true;
            }
            boolean left = isBalanced(root.left);
            boolean right = isBalanced(root.right);
            int leftHeight = height(root.left);
            int rightHeight = height(root.right);
            if (Math.abs(leftHeight - rightHeight) <= 1 && left && right) {
                return true;
            }
            return false;
        }

        // sub tree of another tree
        public static boolean isIdentical(Node node, Node subRoot) {
            if (node == null && subRoot == null) {
                return true;
            } else if (node == null || subRoot == null || node.data != subRoot.data) {
                return false;
            }
            if (!isIdentical(node.left, subRoot.left)) {
                return false;
            }
            if (!isIdentical(node.right, subRoot.right)) {
                return false;
            }
            return true;
        }
        public static boolean isSubtree(Node root, Node subRoot) {
            if (root == null) {
                return false;
            }
            if (root.data == subRoot.data) {
                if (isIdentical(root, subRoot)) {
                    return true;
                }
            }
            return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
        }
          
        // Morris Traversal (Inorder)
        public static void morrisTraversal(Node root) {
            Node curr = root;
            while (curr != null) {
                if (curr.left == null) {
                    System.out.print(curr.data + " ");
                    curr = curr.right;
                } else {
                    Node prev = curr.left;
                    while (prev.right != null && prev.right != curr) {
                        prev = prev.right;
                    }
                    if (prev.right == null) {
                        prev.right = curr;
                        curr = curr.left;
                    } else {
                        prev.right = null;
                        System.out.print(curr.data + " ");
                        curr = curr.right;
                    }
                }
            }
        }
        

    }
    public static void main(String[] args) {
        int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println(root.data);
        // System.out.println(root.left.data);
        // System.out.println(root.right.data);
        // System.out.println(root.left.left.data);
        // System.out.println(root.left.right.data);
        // System.out.println(root.right.right.data);
        // tree.preOrder(root);
        // System.out.println();
        // tree.inOrder(root);
        // System.out.println();
        // tree.postOrder(root);
        // System.out.println();
        // tree.levelOrder(root);
        // System.out.println("Count of nodes: " + tree.countOfNodes(root));
        System.out.println("Sum of nodes: " + tree.sumOfNodes(root));
        System.out.println("Height of tree: " + tree.height(root));
        System.out.println("Diameter of tree: " + tree.diameter(root));
        System.out.println("Diameter of tree: " + tree.diameter2(root).diam);
        System.out.println("Is tree height balanced: " + tree.isBalanced(root));
        int subNodes[] = { 2, 4, -1, -1, 5, -1, -1 };
        BinaryTree subTree = new BinaryTree();
        Node subRoot = subTree.buildTree(subNodes);
        System.out.println("Is subtree: " + tree.isSubtree(root, subRoot));

    }
}