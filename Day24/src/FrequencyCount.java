import java.util.*;
public class FrequencyCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
		 int[] arr = new int[n];
		 for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
		 HashMap<Integer, Integer> map = new HashMap<>();

	        for (int num : arr) {
	            if (map.containsKey(num)) {
	                map.put(num, map.get(num) + 1);
	            } else {
	                map.put(num, 1);
	            }
	        }
	        for (int key : map.keySet()) {
	            System.out.println(key + " occurs " + map.get(key) + " times");
	        }

	        sc.close();

	}

}
