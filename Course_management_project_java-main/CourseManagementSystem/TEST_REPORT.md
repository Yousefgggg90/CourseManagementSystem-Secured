# Verification report

Environment: OpenJDK 21.0.12.1; Apache Ant 1.10.15.

Functional checks on a disposable copy of the original sample data:
1. All six Java source files compiled with javac -Xlint:all with no warnings.
2. NetBeans Ant project built with ant clean jar.
3. Teacher 8700 created course 200.
4. Student 22k-4080 enrolled in course 200; capacity incremented once.
5. Teacher 8700 assigned grade 88.
6. Original grades 76 and 45 and new grade 88 were displayed.
7. Dropping the graded course was correctly rejected.
8. After restarting the app, all three grades persisted.
9. Student file was saved in the new per-course format.

This is functional verification, not a formal security audit. ID-only login is a known limitation documented in README.md.
