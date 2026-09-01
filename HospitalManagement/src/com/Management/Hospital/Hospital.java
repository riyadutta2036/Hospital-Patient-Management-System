	package com.Management.Hospital;
	import java.util.Scanner;
	import java.util.PriorityQueue;
	
	class Patient implements Comparable<Patient>{
		private String name;
		/**
		 * @return the name
		 */
		public String getName() {
			return name;
		}
	
		/**
		 * @param name the name to set
		 */
		public void setName(String name) {
			this.name = name;
		}
	
		/**
		 * @return the problem
		 */
		public String getProblem() {
			return problem;
		}
	
		/**
		 * @param problem the problem to set
		 */
		public void setProblem(String problem) {
			this.problem = problem;
		}
	
		/**
		 * @return the priority
		 */
		public int getPriority() {
			return priority;
		}
	
		/**
		 * @param priority the priority to set
		 */
		public void setPriority(int priority) {
			this.priority = priority;
		}
		
		/**
		 * @return the token
		 */
		public int getToken() {
			return token;
		}

		/**
		 * @param token the token to set
		 */
		public void setToken(int token) {
			this.token = token;
		}
	
		private String problem;
		private int priority;
		private int token;
		
		

		public Patient(String name , String disease , int priority, int token) {
			this.name = name;
			this.problem = disease;
			this.priority = priority;
			this.token = token;
		}
		
		@Override
		public String toString() {
			return String.format("%-15s %-40s %-10d %-10d",
		            name, problem, priority, token);
		}
		
		public static void fillDetails(PriorityQueue<Patient> pq, Scanner sc, int nexttoken) {
			sc.nextLine();
			System.out.println("Enter patients name:");
			String name = sc.nextLine();
			System.out.println("Select the disease:");
			System.out.println("Press 1 for HeartAttack\nPress 2 for Stroke\nPress 3 for Heavy Accident or Bleeding\nPress 4 for Difficulty in Breathing or Asthma Attack\nPress 5 for Fracture\nPress 6 for High FEver\nPress 7 for Cough or Cold\nPress 8 for Headache\nPress 9 for food Poisning\nPress 10 for other cases");
			int ch = sc.nextInt();
			String disease ;
			switch(ch) {
			case 1 -> disease = "HeartAttack";
			case 2 -> disease = "Stroke";
			case 3 -> disease = "Heavy Accident / Bleeding";
			case 4 -> disease = "Difficulty in Breathing / Asthma Attack";
			case 5 -> disease = "Fracture";
			case 6 -> disease = "High Fever";
			case 7 -> disease = "Cold & Cough";
			case 8 -> disease = "Headache";
			case 9 -> disease = "Food poisning";
			default -> disease = "Other";
			
			}
			int priority = assignPriority(disease);
			
			int token = nexttoken;			
			
			Patient p = new Patient(name,disease,priority,token);
			pq.add(p);
			System.out.println("Patient admitted successfully!!");
			System.out.println("Assigned Token = "+token);
			
		}
		
		public static int assignPriority(String disease) {
			int pr = 10;
			if(disease.equalsIgnoreCase("HeartAttack")) {
				pr = 1;
			}else if(disease.equalsIgnoreCase("Stroke")) {
				pr = 1;
			}else if(disease.equalsIgnoreCase("Heavy Accident / Bleeding")) {
				pr = 2;
			}else if(disease.equalsIgnoreCase("Difficulty in Breathing / Asthma Attack")) {
				pr = 2;
			}else if(disease.equalsIgnoreCase("Fracture")) {
				pr = 3;
			}else if(disease.equalsIgnoreCase("High Fever")) {
				pr = 4;
			}else if(disease.equalsIgnoreCase("Cold & Cough")) {
				pr = 5;
			}else if(disease.equalsIgnoreCase("Headache")) {
				pr = 5;
			}else if(disease.equalsIgnoreCase("Food poisning")) {
				pr = 5;
			}else if(disease.equalsIgnoreCase("Other")) {
				pr = 6;
			}
			
			return pr;
		}
		
		@Override
		public int compareTo(Patient o) {
			
			int pr = this.priority - o.priority;
			
			if(pr == 0) {
				return this.token - o.token;
				}
			
				return pr;
			
		}
	}
	
	public class Hospital {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			PriorityQueue<Patient> pq = new PriorityQueue<>();
			
			int nexttoken =1;
			
			System.out.println("---WELCOME TO OUR HOSPITAL---");
			
			while(true) {
				
				System.out.println("1.Admit new patient");
				System.out.println("2.Treat next patient");
				System.out.println("3.Show waiting list");
				System.out.println("4.Exit");
				System.out.println("-----------------------------");
				System.out.print("Enter your choice:");
				int ch = sc.nextInt();
				
				switch(ch) {
				case 1->{
					
					Patient.fillDetails(pq,sc,nexttoken);
					nexttoken++;
					System.out.println();
				}
					
				case 2->{
					if(pq.isEmpty()) {
						System.out.println("No patient admitted..");
						continue;
					}
					
					System.out.println("Patient is being treated:");
					System.out.printf("%-15s %-40s %-10s %-10s%n",
					        "Name", "Disease", "Priority", "Token");
						Patient p = pq.poll();
						System.out.println(p);
						System.out.println();
					
				}
				case 3 -> {
					if(pq.isEmpty()) {
						System.out.println("No patient admitted..");
						continue;
					}
					
					System.out.println("\nCurrent Waiting List:");
					PriorityQueue<Patient> temp = new PriorityQueue<>(pq);
					System.out.printf("%-15s %-40s %-10s %-10s%n",
					        "Name", "Disease", "Priority", "Token");
					while(!temp.isEmpty()) {
						Patient p = temp.poll();
						System.out.println(p);
					}
					System.out.println();
				}
				
				case 4-> {
					System.out.println("Thanks for visiting our hospital.");
					System.exit(0);
				}
				default->System.out.println("Invalid choice!! Please enter between 1-4");
				
					
				}
			}
				
		}

	}
