package lab2;

//(D) Nested Structure Sum
public class NestedStructureSum {
	 //Recursive
 public static int sumRecursive(Object[] arr) {
	 int sum=0;
	 for(Object obj:arr) {
		 if(obj instanceof Integer) {
			 sum+=(Integer)obj;
		 }
		 else if(obj instanceof Object[]) {
			sum+=sumRecursive((Object[]) obj);
		 }
	 }
	 return sum;
 }
 
 //Iterative
 public static int sumIterative(Object[] arr) {
	 int sum=0;
	 for(Object obj1:arr) {
		 if(obj1 instanceof Integer) {
			 sum+=(Integer) obj1;
		 }
		 else if(obj1 instanceof Object[]) {
			 for(Object obj2:(Object[]) obj1) {
				 if(obj2 instanceof Integer) {
					 sum+=(Integer)obj2;
				 }
				 else if(obj2 instanceof Object[]) {
					 for(Object obj3:(Object[]) obj2) {
						 if(obj3 instanceof Integer) {
							 sum+=(Integer) obj3;
						 }
					 }
				 }
			 }
		 }
	 }
	 return sum;
 }
}
