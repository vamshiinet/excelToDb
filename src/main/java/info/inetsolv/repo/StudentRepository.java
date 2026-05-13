package info.inetsolv.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import info.inetsolv.entity.Student;

@Repository
public class StudentRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public void readExcelToDb(List<Student> students) {
		String sql = "insert into student(id,name,city) values(?,?,?)";

		jdbcTemplate.batchUpdate(sql, students, students.size(), (ps, s) -> {
			ps.setInt(1, s.getId());
			ps.setString(2, s.getName());
			ps.setString(3, s.getCity());

		});
	}
}
