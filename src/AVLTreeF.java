//AVLTree for first name:
public class AVLTreeF {

        private AVLTreeNodef root;

        public void insertf(Student student) {
            root = insertNode(root, student);
        }

        private AVLTreeNodef insertNode(AVLTreeNodef node, Student student) {
            if (node == null) {
                return new AVLTreeNodef(student);
            }

            if (student.getFirstName().compareTo(node.student.getFirstName()) < 0) {
                node.left = insertNode(node.left, student);
            } else {
                node.right = insertNode(node.right, student);
            }

            node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

            return balance(node);
        }



        private AVLTreeNodef balance(AVLTreeNodef node) {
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

        private AVLTreeNodef leftRotate(AVLTreeNodef node) {
            AVLTreeNodef newRoot = node.right;
            node.right = newRoot.left;
            newRoot.left = node;
            node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
            newRoot.height = 1 + Math.max(getHeight(newRoot.left), getHeight(newRoot.right));
            return newRoot;
        }

        private AVLTreeNodef rightRotate(AVLTreeNodef node) {
            AVLTreeNodef newRoot = node.left;
            node.left = newRoot.right;
            newRoot.right = node;
            node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
            newRoot.height = 1 + Math.max(getHeight(newRoot.left), getHeight(newRoot.right));
            return newRoot;
        }

        private int getHeight(AVLTreeNodef node) {
            return node == null ? 0 : node.height;
        }

        private int getBalanceFactor(AVLTreeNodef node) {
            return node == null ? 0 : getHeight(node.left) - getHeight(node.right);
        }

        public Student searchf(String firstName) {
            return searchNode(root, firstName);
        }

        private Student searchNode(AVLTreeNodef node, String firstName) {
            if (node == null) return null;

            int comparison = firstName.compareTo(node.student.getFirstName());

            if (comparison < 0) {
                return searchNode(node.left, firstName);
            } else if (comparison > 0) {
                return searchNode(node.right, firstName);
            } else {
                return node.student;
            }
        }


        public boolean removef(Student student) {
            root = removeNode(root, student);
            return root != null;
        }

        private AVLTreeNodef removeNode(AVLTreeNodef node, Student student) {
            if (node == null) return node;

            int comparison = student.getFirstName().compareTo(node.student.getFirstName());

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

        private AVLTreeNodef minValueNode(AVLTreeNodef node) {
            AVLTreeNodef current = node;
            while (current.left != null) {
                current = current.left;
            }
            return current;
        }
    }


