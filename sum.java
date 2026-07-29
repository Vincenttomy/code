import java.lang.*;
class sum{
		public static void main(String [] args){
			int n = args.length;
			if(n==0){
				System.out.println("no args");
				return;
			}
			int sum=0;
			int [] arr=new int[n]; 
			for(int i=0;i<n;i++){
				arr[i]=Integer.parseInt(args[i]);
				sum=sum+arr[i];
			}
			System.out.println("sum = "+sum+"\navg = "+sum/n);
		}
}
