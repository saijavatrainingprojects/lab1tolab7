package lab2;

//(C) Customer Queue Simulation (Stop at VIP)
public class QueueSimulation {
	  //Iterative
	public static void processArrayusingLoops(int[] arr,int vip)
	{
		outer:for(int a:arr)
		{
			if(a==vip)
			{
				System.out.println("VIP id found "+vip+" Stopping...");
				break;
			}
			System.out.println("Processing customer id's");
			continue outer;
			
		}
	}
	 //Recursive
	public static void processArrayUsingRec(int[] arr,int vip,int index)
	{
		if(index==arr.length) {
			return;
		}
		if(arr[index]==vip)
		{
			System.out.println("VIP id found "+vip+" Stopping...");
			return;
		}
		processArrayUsingRec(arr,vip,index+1);
	}
}
