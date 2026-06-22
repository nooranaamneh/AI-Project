package project1;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataSet {

    public static ArrayList<Student> students =
            new ArrayList<>();

    public static ArrayList<Course> courses =
            new ArrayList<>();

    public static void loadData(String filePath) {

        try {

            FileInputStream file =
                    new FileInputStream(filePath);

            Workbook workbook =
                    new XSSFWorkbook(file);

           
            Sheet courseSheet =
                    workbook.getSheet("Course_Catalog");

            for (int i = 1; i <= courseSheet.getLastRowNum(); i++) {

                Row row = courseSheet.getRow(i);

                if (row == null)
                    continue;

                String code =
                        row.getCell(0).toString();

                int hours =
                        (int) Double.parseDouble(
                                row.getCell(1).toString());

                int enrollment =
                        (int) Double.parseDouble(
                                row.getCell(2).toString());

                courses.add(
                        new Course(code, hours, enrollment));
            }

            
            Sheet studentSheet =
                    workbook.getSheet("Enrollment_Pairs");

            HashMap<Integer, Student> map =
                    new HashMap<>();

            for (int i = 1; i <= studentSheet.getLastRowNum(); i++) {

                Row row = studentSheet.getRow(i);

                if (row == null)
                    continue;

                int studentId =
                        (int) Double.parseDouble(
                                row.getCell(0).toString());

                String courseCode =
                        row.getCell(1).toString();

                Student student =
                        map.get(studentId);

                if (student == null) {

                    student =
                            new Student(studentId);

                    map.put(studentId, student);

                    students.add(student);
                }

                student.addCourse(courseCode);
            }

            workbook.close();
            file.close();

            System.out.println(
                    "Courses Loaded = "
                            + courses.size());

            System.out.println(
                    "Students Loaded = "
                            + students.size());

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}