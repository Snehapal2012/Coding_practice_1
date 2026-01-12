//// class Node {
////    int data;
////    Node next;
////
////    Node(int data) {
////        this.data = data;
////        this.next = null;
////    }
//public class DeleteAnyPosition {
//
//    static void printList(Node head) {
//        while (head != null) {
//            System.out.print(head.data + " -> ");
//            head = head.next;
//        }
//        System.out.println("nullptr");
//    }
//    static Node deleteNode(Node head, int position){
//        if(head==null){
//            return null;
//        }
//        if(position==1){
//            head=head.next;
//            return head;
//        }
//        Node temp=head;
//        Node prev=null;
//        int count=0;
//        while(temp!=null){
//            count++;
//            if(count==position){
//                prev.next=prev.next.next;
//            }
//            prev=temp;
//            temp=temp.next;
//        }
//       // temp=temp.next;
//        return head;
//    }
//}
//
//    public static void main(String[] args) {
//        Node head=new Node(1);
//        head.next=new Node(2);
//        head.next.next=new Node(3);
//        head.next.next.next=new Node(4);
//        int position = 3;
//        head = DeleteAnyPosition.deleteNode(head, position);
//
//        DeleteAnyPosition.printList(head);
//    }
//}
