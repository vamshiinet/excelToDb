package info.inetsolv.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import info.inetsolv.ExcelToDBReader;
import info.inetsolv.entity.Student;
import info.inetsolv.repo.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository repository;
	
	public String readExcel(String filePath) {
		List<Student> list = ExcelToDBReader.readExcel(filePath);
		repository.readExcelToDb(list);
		System.out.println("Data inserted into DB Successfully....!");
		return "Data inserted into DB Successfully....!";
	}

}
