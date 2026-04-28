//AVLT node class for last name:
public class AVLTreeNode {
    Student student;
    AVLTreeNode left, right;
    int height;

    public AVLTreeNode(Student student) {
        this.student = student;
        this.height = 1;
    }
}
