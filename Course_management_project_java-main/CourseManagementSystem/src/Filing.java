import java.io.*;import java.nio.charset.StandardCharsets;import java.nio.file.*;import java.util.*;
public class Filing {
 private static Path dataDirectory(){
  Path current=Paths.get(System.getProperty("user.dir")).toAbsolutePath().normalize();
  for(Path base=current;base!=null;base=base.getParent()){
   Path nested=base.resolve("CourseManagementSystem");
   if(isProjectDirectory(nested))return nested;
   Path named=base.resolve("Course_management_project_java-main").resolve("CourseManagementSystem");
   if(isProjectDirectory(named))return named;
   if(isProjectDirectory(base))return base;
  }
  return current;
 }
 private static boolean isProjectDirectory(Path p){return Files.isDirectory(p.resolve("src"))&&Files.isRegularFile(p.resolve("courses.txt"));}
 private static Path file(String name){return dataDirectory().resolve(name);}
 private static List<String> lines(String name)throws IOException{Path p=file(name);return Files.exists(p)?Files.readAllLines(p,StandardCharsets.UTF_8):Collections.emptyList();}
 private static void write(String name,List<String> data)throws IOException{Files.write(file(name),data,StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING);}
 private static String clean(String s){return s.replace(',',' ').replace('\\n',' ').replace('\\r',' ').trim();}
 public static void saveCoursesToFile(){List<String> out=new ArrayList<>();for(Course c:Main.courses)out.add(String.join(",",clean(c.getCourseName()),String.valueOf(c.getCourseId()),String.valueOf(c.getCreditHours()),String.valueOf(c.getMaxStudents()),String.valueOf(c.getCurrentStudents()),clean(c.getTeacherName())));save("courses.txt",out);}
 public static void saveTeachersToFile(){List<String> out=new ArrayList<>();for(Teacher t:Main.teachers)out.add(clean(t.getTeacherName())+","+t.getCourseId());save("teachers.txt",out);}
 public static void saveStudentsToFile(){List<String> out=new ArrayList<>();for(Student s:Main.students){StringBuilder b=new StringBuilder(clean(s.getStudentName())).append(',').append(clean(s.getStudentId()));for(Course c:s.getCourses())b.append(',').append(c.getCourseId()).append(':').append(s.getMarks().containsKey(c)?s.getMarks().get(c):"-");out.add(b.toString());}save("students.txt",out);}
 private static void save(String name,List<String> data){try{write(name,data);System.out.println(name+" saved.");}catch(IOException e){System.out.println("Could not save "+name+": "+e.getMessage());}}
 public static void saveAll(){saveCoursesToFile();saveTeachersToFile();saveStudentsToFile();}
 public static void loadCoursesFromFile(){Main.courses.clear();try{for(String line:lines("courses.txt")){if(line.trim().isEmpty())continue;String[] d=line.split(",",-1);if(d.length<6){System.err.println("Skipped malformed course row: "+line);continue;}try{Course c=new Course(d[0],Integer.parseInt(d[1].trim()),Integer.parseInt(d[2].trim()),Integer.parseInt(d[3].trim()),d[5]);c.setCurrentStudents(0);Main.courses.add(c);}catch(RuntimeException ex){System.err.println("Skipped invalid course row: "+line);}}}catch(IOException e){System.err.println("Could not load courses: "+e.getMessage());}}
 public static void loadTeachersFromFile(){Main.teachers.clear();try{for(String line:lines("teachers.txt")){if(line.trim().isEmpty())continue;String[] d=line.split(",",-1);if(d.length<2)continue;try{Main.teachers.add(new Teacher(d[0],Integer.parseInt(d[1].trim())));}catch(RuntimeException ex){System.err.println("Skipped invalid teacher row: "+line);}}}catch(IOException e){System.err.println("Could not load teachers: "+e.getMessage());}}
 public static void loadStudentsFromFile(){Main.students.clear();try{for(String line:lines("students.txt")){if(line.trim().isEmpty())continue;String[] d=line.split(",",-1);if(d.length<2)continue;try{Student s=new Student(d[0],d[1]);boolean current=false;for(int i=2;i<d.length;i++)if(d[i].contains(":")){current=true;break;}if(current){for(int i=2;i<d.length;i++){String[] pair=d[i].split(":",-1);if(pair.length!=2)continue;Course c=findCourse(Integer.parseInt(pair[0].trim()));if(c!=null&&s.addCourse(c)&&!pair[1].equals("-"))s.setMark(c,Integer.parseInt(pair[1]));}}else{int courseCount=Main.courses.size();int marksCount=Math.min(courseCount,Math.max(0,d.length-2));for(int i=0;i<marksCount;i++)if(!d[i+2].trim().isEmpty()){Course c=Main.courses.get(i);if(s.addCourse(c))s.setMark(c,Integer.parseInt(d[i+2].trim()));}for(int i=2+courseCount;i<d.length;i++)if(!d[i].trim().isEmpty()){Course c=findCourse(Integer.parseInt(d[i].trim()));if(c!=null)s.addCourse(c);}}Main.students.add(s);}catch(RuntimeException ex){System.err.println("Skipped invalid student row: "+line);}}}catch(IOException e){System.err.println("Could not load students: "+e.getMessage());}}
 private static Course findCourse(int id){for(Course c:Main.courses)if(c.getCourseId()==id)return c;return null;}
}