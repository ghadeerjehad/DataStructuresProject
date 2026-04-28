//AVLTree for last name
public class AVLTree {

    private AVLTreeNode root;

    public void insert(Student student) {
        root = insertNode(root, student);
    }

    private AVLTreeNode insertNode(AVLTreeNode node, Student student) {
        if (node == null) {
            return new AVLTreeNode(student);
        }

        if (student.getLastName().compareTo(node.student.getLastName()) < 0) {
            node.left = insertNode(node.left, student);
        } else {
            node.right = insertNode(node.right, student);
        }

        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

        return balance(node);
    }



    private AVLTreeNode balance(AVLTreeNode node) {
        int balanceFactor = getBalanceFactor(node);

        if (balanceFactor > 1) {
            if (getBalanceFactor(node.left) < 0) {
                node.left = leftRotate(node.left);
            }
            node = rightRotate(node);
        } else if (balanceFactor < -1) {
            if (getBalanceFactor(node.right) > 0) {
                node.right = rightRotate(node.right);
            }
            node = leftRotate(node);
        }

        return node;
    }

    private AVLTreeNode leftRotate(AVLTreeNode node) {
        AVLTreeNode newRoot = node.right;
        node.right = newRoot.left;
        newRoot.left = node;
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
        newRoot.height = 1 + Math.max(getHeight(newRoot.left), getHeight(newRoot.right));
        return newRoot;
    }

    private AVLTreeNode rightRotate(AVLTreeNode node) {
        AVLTreeNode newRoot = node.left;
        node.left = newRoot.right;
        newRoot.right = node;
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
        newRoot.height = 1 + Math.max(getHeight(newRoot.left), getHeight(newRoot.right));
        return newRoot;
    }

    private int getHeight(AVLTreeNode node) {
        return node == null ? 0 : node.height;
    }

    private int getBalanceFactor(AVLTreeNode node) {
        return node == null ? 0 : getHeight(node.left) - getHeight(node.right);
    }

    public Student search(String lastName) {
        return searchNode(root, lastName);
    }

    private Student searchNode(AVLTreeNode node, String lastName) {
        if (node == null) return null;

        int comparison = lastName.compareTo(node.student.getLastName());

        if (comparison < 0) {
            return searchNode(node.left, lastName);
        } else if (comparison > 0) {
            return searchNode(node.right, lastName);
        } else {
            return node.student;
        }
    }


    public boolean remove(Student student) {
        root = removeNode(root, student);
        return root != null;
    }

    private AVLTreeNode removeNode(AVLTreeNode node, Student student) {
        if (node == null) return node;

        int comparison = student.getLastName().compareTo(node.student.getLastName());

        if (comparison < 0) {
            node.left = removeNode(node.left, student);
        } else if (comparison > 0) {
            node.right = removeNode(node.right, student);
        } else {
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }

            node.student = minValueNode(node.right).student;
            node.right = removeNode(node.right, node.student);
        }

        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
        return balance(node);
    }

    private AVLTreeNode minValueNode(AVLTreeNode node) {
        AVLTreeNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }
}
