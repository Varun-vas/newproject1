package Day32;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcel {

	public static void main(String[] args) throws IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\manik.vasudev\\Documents\\Eclipse for java learning\\newproject\\testdata\\demo website for register account.xlsx");		

		XSSFWorkbook wb=new XSSFWorkbook(file);
		
		XSSFSheet sheet=wb.getSheet("Sheet1");  
		//wb.getSheetAt(0);
		
		int tr=sheet.getLastRowNum();
		int tc=sheet.getRow(1).getLastCellNum();
		
		System.out.println("Total no of rows"+ tr);
		System.out.println("Total no of cells"+ tc);
		
		for(int r=0;r<=tr;r++)
		{
			XSSFRow row=sheet.getRow(r);
			
			for(int c=0;c<tc;c++)
			{
				String value=row.getCell(c).toString();
				System.out.println(value);
			}
		}
		
		wb.close();
		file.close();
		
		
		
	}

}
