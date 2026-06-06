import java.util.*;

class WarehouseOrderProcessing {
    
    // Linked List Node
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; next = null; }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input
        int N = sc.nextInt();
        int[] orders = new int[N];
        for (int i = 0; i < N; i++) {
            orders[i] = sc.nextInt();
        }
        int K = sc.nextInt();
        
        // 1. Sort the order IDs
        Arrays.sort(orders);
        System.out.println(orders[0]);  // First element after sorting
        
        // 2. Search for K
        int index = -1;
        for (int i = 0; i < N; i++) {
            if (orders[i] == K) {
                index = i;
                break;
            }
        }
        System.out.println(index);  // Index of K
        
        // 3. Linked List insertion and deletion
        Node head = null;
        Node tail = null;
        for (int o : orders) {
            Node newNode = new Node(o);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
        // Delete first element
        if (head != null) head = head.next;
        System.out.println(head.data);  // First element after deletion
        
        // 4. Stack operations
        Stack<Integer> stack = new Stack<>();
        for (int o : orders) stack.push(o);
        stack.pop();  // pop
        System.out.println(stack.peek());  // stack top after pop
        
        // 5. Queue operations
        Queue<Integer> queue = new LinkedList<>();
        for (int o : orders) queue.add(o);
        queue.poll();  // dequeue
        System.out.println(queue.peek());  // front after dequeue
        
        // 6. Hashing for frequency
        Map<Integer, Integer> freq = new HashMap<>();
        for (int o : orders) {
            freq.put(o, freq.getOrDefault(o, 0) + 1);
        }
        System.out.println(freq.getOrDefault(K, 0));  // Frequency of K
    }
}