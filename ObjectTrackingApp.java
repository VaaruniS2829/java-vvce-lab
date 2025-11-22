package oopjava;
import java.util.*;
class MyObject{
	private String content;
	
	private MyObject(String content) {
		this.content=content;
	}
	private static final int MAX_OBJECTS=10;
	private static int counter=0;
	private static final List<MyObject>createdObjects = new ArrayList<>();
	public static MyObject createObjects(String content) {
		if(counter>=MAX_OBJECTS) {
			System.out.println("Cannot create more than " + MAX_OBJECTS + "objects!");
			return null;
		}
		MyObject obj = new MyObject(content);
		createdObjects.add(obj);
		counter++;
		System.out.println("Object created successfully!(serial no : " + counter + ")");
		return obj;
		
	}
	public static void printCreationOrder(MyObject obj) {
		int index = createdObjects.indexOf(obj);
		if (index==-1){
			System.out.println("Object not found! or not tracked");
		}
		else
		{
			System.out.println("+Object Serial Number : " + (index+1));
		}
	}
	public static void printContentByOrder(int objSno) {
		if(objSno<1 || objSno > createdObjects.size()) {
			System.out.println("Invalid Serial number!");
			return;
		}
		MyObject obj = createdObjects.get(objSno-1);
		System.out.println(" + serial No " + objSno + " + Content : " +obj.content);
		
	}
	public static void showAllObjects() {
		if(createdObjects.isEmpty()) {
			System.out.println("No objects created yet!");
			return;
		}
		System.out.println("\n----Created Objects----");
		for(int i =0; i<createdObjects.size(); i++) {
			System.out.println("Serial No: " +(i+1 + " | Content:"  + createdObjects.get(i).content));
		}
	}
	public static MyObject getObjectBySerial(int objSno) {
		if(objSno<1 || objSno>createdObjects.size()) {
			return null;
		}
		return createdObjects.get(objSno-1);
	}
	
public class ObjectTrackingApp {


	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== OBJECT TRACKING SYSTEM =====");
            System.out.println("1. Create New Object");
            System.out.println("2. Show All Created Objects");
            System.out.println("3. Show Object by Serial Number");
            System.out.println("4. Show Serial Number by Object");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter object content: ");
                    String content = sc.nextLine();
                    MyObject.createObjects(content);
                }
                case 2 -> MyObject.showAllObjects();
                case 3 -> {
                    System.out.print("Enter serial number: ");
                    int sno = sc.nextInt();
                    MyObject.printContentByOrder(sno);
                }
                case 4 -> {
                    System.out.print("Enter serial number of object to find its creation order: ");
                    int sno = sc.nextInt();
                    MyObject obj = MyObject.getObjectBySerial(sno);
                    if (obj != null) {
                        MyObject.printCreationOrder(obj);
                    } else {
                        System.out.println("❌ No object found with that serial number!");
                    }
                }
                case 5 -> {
                    System.out.println("👋 Exiting Object Tracking System. Goodbye!");
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println("⚠️ Invalid choice! Try again.");
            }
        }
    }
}
}

