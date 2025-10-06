package session8;


import java.util.*;
import java.io.*;

public class ArmDemo {
	
	public static void main(String[] args) throws IOException {
		FileInputStream fis;
		
		try {
			fis = new FileInputStream("xyz.txt");
			int x;
			
			while((x = fis.read()) !=-1) {
				System.out.println((char)(x));
			}
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			//fis.close();
		}
	}
}
