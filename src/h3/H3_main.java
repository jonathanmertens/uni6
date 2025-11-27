package h3;

public class H3_main {

	public static void main(String[] args) {
		int[] a = {1, 2, 3, 4, 2};
		
		int[] b = {1, 2, 2, 4, 3};
		
		
		System.out.println(compareArraysVal(a, b));
		
	}
	
	public static boolean compareArraysVal(int[] a, int[] b)
	{
		if(a.length != b.length)
			return false;
		

		// c ist die Zahl die gezählt wird.
		for(int c = 0; c < a.length; c++)
		{ 
			int ca = 0; // Wie oft kommt die Zahl in a vor?
			int cb = 0; // Wie oft kommt die Zahl in b vor?
			
			for(int i = 0; i < a.length; i++) 
			{
				if(a[i] == c)
					ca++;
				if(b[i] == c)
					cb++;
			}
			if (ca != cb) // kommt die Zahl gleich oft vor? Wenn nicht direkt false zurückgeben
				return false;
		}
		return true; // wenn alle zahlen durchgezählt wurden und nicht vorzeitig false zurück gegeben wurde wird true zurückgegeben
	}
	

}
