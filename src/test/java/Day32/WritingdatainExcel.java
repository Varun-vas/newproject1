package Day32;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingdatainExcel {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\Testdata\\Manikfile.xlsx");
		
		XSSFWorkbook wb=new XSSFWorkbook();
		XSSFSheet sheet=wb.createSheet();
		
		/*XSSFRow row1=sheet.createRow(0);
		
		row1.createCell(0).setCellValue("welcome");
		row1.createCell(1).setCellValue("Manik");
		row1.createCell(2).setCellValue("12345");
		
		XSSFRow row2=sheet.createRow(1);
		
		row2.createCell(0).setCellValue("Hi Manik");
		row2.createCell(1).setCellValue("welcome");
		row2.createCell(2).setCellValue("bye bye");*/
		
		
		
		
		
		
		wb.write(file);
		wb.close();
		file.close();
		
		System.out.println("done||||||||");
		
		
		
		

	}

}
