package info.inetsolv;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import info.inetsolv.service.StudentService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		StudentService service = context.getBean(StudentService.class);
		
		service.readExcel("D:\\student_data_1000_records.xlsx");
	}

}
