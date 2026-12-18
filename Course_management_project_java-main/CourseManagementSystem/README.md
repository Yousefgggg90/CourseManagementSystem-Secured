# Course Management System — Secured Final

A console-based Java course registration system, configured as a NetBeans Ant project.

## Open in Apache NetBeans
1. In NetBeans choose File → Open Project.
2. Select the CourseManagementSystem folder containing build.xml.
3. Right-click the project and choose Clean and Build.
4. Right-click the project and choose Run.

Keep courses.txt, students.txt, and teachers.txt beside build.xml. The application reads and writes these files in the project working directory.

## Sample IDs
- Student: 22k-4080
- Teacher: 8700 (Abdul Aziz)
- Teacher: 9000 (rabia)

These are demonstration IDs, not passwords. The current console application uses ID-only login and is for coursework/demo use, not real student records.

## Corrections
- Fixed double-incrementing course enrolment counts.
- Reworked student persistence to store each enrolled course and its individual grade, while reading the original legacy student-file format.
- Recalculate enrolment counts from student records on startup.
- Save and remove courses from the central course list.
- Prevent duplicate student, teacher, and course IDs.
- Enforce teacher ownership when removing courses or assigning grades.
- Validate positive course values and grades from 0 to 100.
- Prevent dropping a graded course and removing a course while students are enrolled.
- Handle invalid numeric input and malformed data rows.
- Automatically save changes after important operations.

Build from this folder with ant clean jar, then ant run. Java 8 or newer is required. Tested with Java 21 and Apache Ant 1.10.15.

Student data is stored as studentName,studentId,courseId:grade. A dash means no grade. Legacy student records are supported and converted when saved.
