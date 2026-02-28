package DSA;




public class LinkedList1 {
    private static Node top = null;


    public void pushNode(int val){
        if(top == null){
            top = new Node(val);
            return;
        }
        Node temp = new Node(val);
        temp.prev = top;
        top.next = temp;
        top = top.next;

    }


    public int peek(){
        if(top == null) return -1;
        return top.val;
    }

    public int pop(){
        if(top == null) return -1;
        int ans = top.val;
        top = top.prev;
        return ans;
    }

    public int size(){
        if(top == null) return -1;
         Node temp = top;
         int count = 0;

         while(temp != null){
             count += 1;
             temp = temp.prev;
         }

         return count;
    }

    public void printStack(){
        if(top == null) {
            System.out.println("Stack is empty");
            return;
        }

        Node temp = top;
        while (temp != null){

            System.out.print(temp.val + " ");
            temp = temp.prev;

        }
    }




    public static void main(String[] args) {


        LinkedList1 ll = new LinkedList1();

        ll.pushNode(1);
        ll.pushNode(2);
        ll.pushNode(3);

        ll.printStack();

        System.out.println();

        System.out.println(ll.peek());
        System.out.println(ll.pop());

        ll.printStack();



    }

}
