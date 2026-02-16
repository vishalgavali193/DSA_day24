import java.util.*;
public class TyreCalculator {
    public static void main(String args[]) {
    	Scanner sc = new Scanner(System.in);
    	int n = sc.nextInt();
    	for(int i = 0 ; i < n ;i++) {
    		int twowheeler = sc.nextInt();
        	int fourwheeler = sc.nextInt();
        	int totalTyres = (twowheeler * 2) +(fourwheeler*4);
        	System.out.println("Total tyres are : " +totalTyres);
    	}
    	sc.close();
    	
    }
}
