package raisetech.StudentManagement.data;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;



  @Getter
  @Setter
  public class StudentsCourses {
  @DateTimeFormat(pattern = "yyyy-MM-dd")//thymeleaf対応
  private LocalDate courseStartAt;
  @DateTimeFormat(pattern = "yyyy-MM-dd")//thymeleaf対応
  private LocalDate courseEndAt;
    private Integer id;
    //private Integer couseId;追加
    private Integer studentId;
    private String studentName;
    private String courseName;//→別テーブル　ex.　〇〇courseテーブルに分離したい
  }
//basiccourse　テーブル
//public class BasicCourses {
//@DateTimeFormat(pattern = "yyyy-MM-dd")
//  private LocalDate basiccourseStartAt;
//  @DateTimeFormat(pattern = "yyyy-MM-dd")
//  private LocalDate basiccourseEndAt;
//    private Integer id;
//    private String courseName;
//}