public class Heap {

    //the actual storage structure for your heap

    private int[] arr;
    private int end = 0; //current non-null element count

    

    //constructor for your heap

    //feel free to make one that takes in an array if you prefer for your testing purposes.

    //note that we will not be inserting more than 100 elements into our array so you need not worry about re-sizing

    //the array

    public Heap() {

    arr = new int[100];

    }


    public void printHeap(){
        int n = 2;
        for (int i = 0; i < end; i++){
            if(i == n-1){
                System.out.println();
                n = n*2;
            }
            System.out.print(arr[i] + "     ");
        }
    }

    public void printArr(){
        for (int i : arr){
            System.out.print(i + "  ");
        }
    }
    

    

    //create this function to add elements to your heap

    //all heap properties must be preserved

    // 5 points

    public void add(int toAdd) {
        arr[end] = toAdd;//add the element to the last index
        siftUp(end);
        end++;
    }

    

    //remove the largest element of the heap (the root) and re-heapafy

    //5 points

    public void removeMax() {
        arr[0] = arr[end-1];//the last element shift to the first
        arr[end -1] = 0;
        end--;
        siftDown(0);//siftDown if needed
    }

    

    //this should check and alter the tree after an item is inserted

    //3 points

    private void siftUp(int index) {
        int parent = (index-1)/2;
        if(index == 0){// if we reach the heap root
            return;
        }
        else if (arr[parent] < arr[index]){//if parent is smaller
            //swap parent and child
            int temp = arr[index];
            arr[index] = arr[parent];
            arr[parent] = temp;
            siftUp(parent);//check the one level up
        }
    }

    

    //this should check and alter the tree after an item is deleted.

    //3 points

    private void siftDown(int index) {
        int left = index*2+1;
        int right = index*2+2;
        if (arr[index] < arr[left]){//if this is smaller the left child
            //swap parent and child
            int temp = arr[index];
            arr[index] =  arr[left];
            arr[left] = temp;
            if (left < end){// if left child is in bound
                siftDown(left);//check the one level down
            }
        }
        if (arr[index] < arr[right]){//if this is smaller the left child
            //swap parent and child
            int temp = arr[index];
            arr[index] =  arr[right];
            arr[right] = temp;
            if (right < end){// if left child is in bound
                siftDown(right);//check the one level down
            }
        }
    //4 points for syntax conventions.
    }
    public static void main(String[] args) {
    // Program logic starts here
        Heap heap = new Heap();
        heap.add(1);
        heap.add(2);
        heap.add(3);
        heap.add(4);
        heap.add(5);
        heap.add(6);
        heap.add(7);
        heap.add(8);
        heap.removeMax();
        heap.printHeap();
    }
}