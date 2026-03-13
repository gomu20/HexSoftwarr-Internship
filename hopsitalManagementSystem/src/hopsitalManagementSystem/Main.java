package hopsitalManagementSystem;


	import java.sql.*;
	import java.util.Scanner;

	public class Main {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        while (true) {

	            System.out.println("----- Hospital Management System -----");
	            System.out.println("1. Add Patient");
	            System.out.println("2. View Patients");
	            System.out.println("3. Update Patient");
	            System.out.println("4. Delete Patient");
	            System.out.println("5. Exit");

	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    addPatient();
	                    break;

	                case 2:
	                    viewPatients();
	                    break;

	                case 3:
	                    updatePatient();
	                    break;

	                case 4:
	                    deletePatient();
	                    break;

	                case 5:
	                    System.exit(0);
	            }
	        }
	    }

	    // Add Patient
	    public static void addPatient() {

	        Scanner sc = new Scanner(System.in);

	        try {

	            Connection con = DBConnection.getConnection();

	            System.out.print("Enter Name: ");
	            String name = sc.nextLine();

	            System.out.print("Enter Age: ");
	            int age = sc.nextInt();
	            sc.nextLine();

	            System.out.print("Enter Disease: ");
	            String disease = sc.nextLine();

	            String query = "INSERT INTO patients(name,age,disease) VALUES(?,?,?)";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, name);
	            ps.setInt(2, age);
	            ps.setString(3, disease);

	            ps.executeUpdate();

	            System.out.println("Patient Added Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // View Patients
	    public static void viewPatients() {

	        try {

	            Connection con = DBConnection.getConnection();

	            Statement st = con.createStatement();

	            ResultSet rs = st.executeQuery("SELECT * FROM patients");

	            while (rs.next()) {

	                System.out.println(
	                        rs.getInt("id") + " " +
	                        rs.getString("name") + " " +
	                        rs.getInt("age") + " " +
	                        rs.getString("disease")
	                );
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Update Patient
	    public static void updatePatient() {

	        Scanner sc = new Scanner(System.in);

	        try {

	            Connection con = DBConnection.getConnection();

	            System.out.print("Enter Patient ID: ");
	            int id = sc.nextInt();
	            sc.nextLine();

	            System.out.print("Enter New Disease: ");
	            String disease = sc.nextLine();

	            String query = "UPDATE patients SET disease=? WHERE id=?";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, disease);
	            ps.setInt(2, id);

	            ps.executeUpdate();

	            System.out.println("Patient Updated Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Delete Patient
	    public static void deletePatient() {

	        Scanner sc = new Scanner(System.in);

	        try {

	            Connection con = DBConnection.getConnection();

	            System.out.print("Enter Patient ID: ");
	            int id = sc.nextInt();

	            String query = "DELETE FROM patients WHERE id=?";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setInt(1, id);

	            ps.executeUpdate();

	            System.out.println("Patient Deleted Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}



