package lab2;

import java.io.File;

//(A) Directory Depth Finder
public class DirectoryDepthFinder {
	 //Recursive
	public static int calculateMaxDepthRecursive(String path,int index,int count) {
		if(index==path.length())
		{
			return count;
		}
		if(path.charAt(index)=='/') {
			count++;
		}
       return calculateMaxDepthRecursive(path,index+1,count);
        }
	  //Iterative
	public static int calculateMaxDepthIterative(String path)
	{
		int count=0;
		for(int i=0;i<path.length();i++)
		{
			if(path.charAt(i)=='/')
			{
				count++;
			}
		}
		return count;
	}
}
