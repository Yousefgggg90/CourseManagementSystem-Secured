import java.util.ArrayList;import java.util.HashMap;import java.util.Map;
class Student {
 private final String studentName,studentId;private final ArrayList<Course> courses=new ArrayList<>();private final HashMap<Course,Integer> marks=new HashMap<>();
 public Student(String name,String id){if(name==null||name.trim().isEmpty()||id==null||id.trim().isEmpty())throw new IllegalArgumentException("Student name and ID are required.");studentName=name.trim();studentId=id.trim();}
 public String getStudentName(){return studentName;}public String getStudentId(){return studentId;}public ArrayList<Course> getCourses(){return courses;}public HashMap<Course,Integer> getMarks(){return marks;}
 public void setMark(Course c,int mark){if(c==null||!courses.contains(c))throw new IllegalArgumentException("Student is not enrolled in this course.");if(mark<0||mark>100)throw new IllegalArgumentException("Grade must be between 0 and 100.");marks.put(c,mark);}
 public boolean addCourse(Course c){if(c==null||courses.contains(c)||c.getCurrentStudents()>=c.getMaxStudents())return false;courses.add(c);c.setCurrentStudents(c.getCurrentStudents()+1);return true;}
 public boolean dropCourse(Course c){if(c==null||!courses.remove(c))return false;marks.remove(c);c.setCurrentStudents(c.getCurrentStudents()-1);return true;}
 public void viewMarks(){if(marks.isEmpty()){System.out.println("No grades have been assigned yet.");return;}for(Map.Entry<Course,Integer> e:marks.entrySet())System.out.println(e.getKey().getCourseName()+" ("+e.getKey().getCourseId()+"): "+e.getValue());}
 public void viewAvailableCourses(ArrayList<Course> all){boolean any=false;for(Course c:all)if(!courses.contains(c)&&c.getCurrentStudents()<c.getMaxStudents()){any=true;System.out.printf("ID: %d | %s | Teacher: %s | Seats: %d/%d%n",c.getCourseId(),c.getCourseName(),c.getTeacherName(),c.getCurrentStudents(),c.getMaxStudents());}if(!any)System.out.println("No available courses.");}
}
