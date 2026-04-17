package snippet;

public class Snippet {
	 Problem Statement
	Design a system to manage student enrollments in courses.
	The system should:
	Store student details
	Avoid duplicate enrollments
	Demonstrate usage of Java Collections Framework
	Traverse data using Iterator
	
	📦 Package Structure (Mandatory)
	com.student.model
	└── Student.java
	
	com.student.service
	├── ArrayListService.java
	├── DuplicateService.java
	├── LinkedListService.java
	├── HashSetService.java
	├── LinkedHashSetService.java
	└── IteratorService.java
	
	com.student.main
	└── MainApp.java
	
	🧩 Requirements
	
	🔹 Part 1: Student Class (15 mins)
	📁 Package: com.student.model 📄 Class: Student
	Fields: id, name, course
	Constructor
	Override toString()
	
	🔹 Part 2: ArrayList (15 mins)
	📁 Package: com.student.service 📄 Class: ArrayListService
	Create ArrayList
	Add at least 5 students
	Display all students
	
	🔹 Part 3: Duplicate Handling (15 mins)
	📁 Package: com.student.service 📄 Class: DuplicateService
	Check duplicate using student ID
	Do not add duplicates
	
	🔹 Part 4: LinkedList (10 mins)
	📁 Package: com.student.service 📄 Class: LinkedListService
	Convert ArrayList to LinkedList
	Add at beginning
	Remove last element
	
	🔹 Part 5: HashSet (15 mins)
	📁 Package: com.student.service 📄 Class: HashSetService
	Create HashSet
	Add students
	Display output
	
	🔹 Part 6: LinkedHashSet (10 mins)
	📁 Package: com.student.service 📄 Class: LinkedHashSetService
	Create LinkedHashSet
	Add students
	Display output
	
	🔹 Part 7: Iterator (10 mins)
	📁 Package: com.student.service 📄 Class: IteratorService
	Use Iterator to traverse HashSet
	Print elements
	
	🔹 Part 8: Main Class (10 mins)
	📁 Package: com.student.main 📄 Class: MainApp
	Call all service classes
	Execute full flow
	
	📊 Expected Output Observations
	--- ArrayList ---
	(Students in insertion order)
	
	Duplicate not added!
	
	--- HashSet ---
	(Unordered output)
	
	--- LinkedHashSet ---
	(Maintains insertion order)
	
	--- Iterator Traversal ---
	(Print using iterator)
	
	
}

