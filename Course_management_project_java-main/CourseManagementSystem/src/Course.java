class Course {
 private final String courseName; private final int courseId,creditHours,maxStudents; private int currentStudents; private final String teacherName;
 public Course(String name,int id,int hours,int max,String teacher){
  if(name==null||name.trim().isEmpty())throw new IllegalArgumentException("Course name is required.");
  if(id<=0||hours<=0||max<=0)throw new IllegalArgumentException("Course ID, credit hours, and capacity must be positive.");
  courseName=name.trim();courseId=id;creditHours=hours;maxStudents=max;teacherName=teacher==null?"":teacher.trim();
 }
 public String getCourseName(){return courseName;} public int getCourseId(){return courseId;} public int getCreditHours(){return creditHours;} public int getMaxStudents(){return maxStudents;} public int getCurrentStudents(){return currentStudents;} public String getTeacherName(){return teacherName;}
 public void setCurrentStudents(int count){if(count<0||count>maxStudents)throw new IllegalArgumentException("Invalid enrolled-student count.");currentStudents=count;}
}
