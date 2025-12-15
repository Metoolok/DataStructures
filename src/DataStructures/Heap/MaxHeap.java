package Heap;
import java.util.ArrayList;
import java.util.List;

public class MaxHeap {
	;

	
	    private List<Integer> heap;

	    public MaxHeap() {
	        this.heap = new ArrayList<>();
	    }

	    public List<Integer> getHeap() {
	        return new ArrayList<>(heap);
	    }

	    private int leftChild(int index) {
	        return 2 * index + 1;
	    }

	    private int rightChild(int index) {
	        return 2 * index + 2;
	    }

	    private int parent(int index) {
	        return (index - 1) / 2;
	    }

	    private void swap(int index1, int index2) {
	        int temp = heap.get(index1);
	        heap.set(index1, heap.get(index2));
	        heap.set(index2, temp);
	    }

	    public void insert(int value) {
	        heap.add(value);
	        int current = heap.size() - 1;

	        while (current > 0 && heap.get(current) > heap.get(parent(current))) {
	            swap(current, parent(current));
	            current = parent(current);
	        }
	    }

	public void sinkDown(int index){
	    int Maxindex=index;
	    while(true){
	    int leftindex=leftChild(index);
	    int rightindex=rightChild(index);
	    
	    if(leftindex<heap.size()&&heap.get(Maxindex)<heap.get(leftindex)){
	        Maxindex=leftindex;
	        
	    }
	    if(rightindex<heap.size()&&heap.get(Maxindex)<heap.get(rightindex)){
	        Maxindex=rightindex;
	    }
	    if(Maxindex!=index){
	        swap(index,Maxindex);
	        index=Maxindex;
	    }
	    else{
	        return;
	    }
	    }
	}


	    public Integer remove() {
	        if (heap.size() == 0) {
	            return null;
	        }

	        if (heap.size() == 1) {
	            return heap.remove(0);
	        }

	        int maxValue = heap.get(0);
	        heap.set(0, heap.remove(heap.size() - 1));
	        sinkDown(0);

	        return maxValue;
	    }
	    

	}



