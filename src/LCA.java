
    import java.util.*;

    class Node {
        int data;
        Node left, right;

        Node(int item) {
            data = item;
            left = right = null;
        }
    }

   public class LCA {

        // LCA in a Binary Tree
        Node lca(Node root, int n1, int n2) {
            if (root == null) return null;

            if (root.data == n1 || root.data == n2)
                return root;

            Node left = lca(root.left, n1, n2);
            Node right = lca(root.right, n1, n2);

            if (left != null && right != null)
                return root;

            return (left != null) ? left : right;
        }
    }

    public class Main {

        // Function to build tree from input (level order)
        public static Node buildTree(String[] arr) {
            if (arr.length == 0 || arr[0].equals("N"))
                return null;

            Node root = new Node(Integer.parseInt(arr[0]));
            Queue<Node> q = new LinkedList<>();
            q.add(root);

            int i = 1;
            while (!q.isEmpty() && i < arr.length) {
                Node curr = q.poll();

                // Left child
                if (!arr[i].equals("N")) {
                    curr.left = new Node(Integer.parseInt(arr[i]));
                    q.add(curr.left);
                }
                i++;

                if (i >= arr.length) break;

                // Right child
                if (!arr[i].equals("N")) {
                    curr.right = new Node(Integer.parseInt(arr[i]));
                    q.add(curr.right);
                }
                i++;
            }

            return root;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Read level order input
            System.out.println("Enter tree nodes in level order (use N for null):");
            String input = sc.nextLine();
            String[] arr = input.split(" ");

            Node root = buildTree(arr);

            // Read values for LCA
            System.out.print("Enter n1: ");
            int n1 = sc.nextInt();

            System.out.print("Enter n2: ");
            int n2 = sc.nextInt();

            LCA sol = new LCA();
            Node ans = sol.lca(root, n1, n2);

            if (ans != null)
                System.out.println("LCA: " + ans.data);
            else
                System.out.println("LCA not found.");

            sc.close();
        }
    }

