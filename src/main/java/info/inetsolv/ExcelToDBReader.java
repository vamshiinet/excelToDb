package info.inetsolv;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import info.inetsolv.entity.Student;

public class ExcelToDBReader {

	public static List<Student> readExcel(String filePath) {

		List<Student> list = new ArrayList<Student>();

		try {

			FileInputStream fis = new FileInputStream(filePath);
			Workbook workbook = WorkbookFactory.create(fis);

			Sheet sheet = workbook.getSheetAt(0);
			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue;
				Student student = new Student();
				student.setId((int) row.getCell(0).getNumericCellValue());
				student.setName(row.getCell(1).getStringCellValue());
				student.setCity(row.getCell(2).getStringCellValue());

				list.add(student);
			}

		} catch (Exception e) {
			throw new RuntimeException("Error Reading excel file ..!", e);
		}
		return list;

	}

}
