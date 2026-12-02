package JavaBasicProgram;

import java.io.File;

public class FileHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		File fileobj = new File("F:\\Testing Folder\\dmmyfolder");
		
		boolean a = fileobj.exists();
		{
			if (a == true)
			{
				System.out.println("Folder exists");
			}
			else
			{
				System.out.println("Folder not exists");
			}
		}

	}

}
