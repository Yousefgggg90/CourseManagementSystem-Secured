import java.util.ArrayList;
class Teacher {
 private final String teacherName;private final int courseId;private final ArrayList<Course> courses=new ArrayList<>();
 public Teacher(String name,int id){if(name==null||name.trim().isEmpty()||id<=0)throw new IllegalArgumentException("Teacher name and a positive login ID are required.");teacherName=name.trim();courseId=id;}
 public String getTeacherName(){return teacherName;}public int getCourseId(){return courseId;}public ArrayList<Course> getCourses(){return courses;}
 public void addCourse(Course c){if(c!=null&&!courses.contains(c))courses.add(c);}
 public boolean removeCourse(Course c){if(c==null||!teacherName.equals(c.getTeacherName()))return false;if(c.getCurrentStudents()>0){System.out.println("Cannot remove a course while students are enrolled.");return false;}courses.remove(c);return true;}
 public void assignGrade(Student s,Course c,int grade){if(grade<0||grade>100){System.out.println("Grade must be between 0 and 100.");return;}if(s==null||c==null||!teacherName.equals(c.getTeacherName())||!s.getCourses().contains(c)){System.out.println("You cannot grade this student's course.");return;}s.setMark(c,grade);System.out.println("Grade assigned successfully.");}
}
