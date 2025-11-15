package mini_project;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class mbs{

	
	

		String username;
	    double phone_number;

		Scanner sc=new Scanner(System.in);
		
		void signup(){
			System.out.println("Enter the username");
			String un=sc.nextLine();
			System.out.println("Enter the phone_number");
			double pn=sc.nextDouble();

			username=un;
			phone_number=pn;

			System.out.println("signup  Successfully \nRe-enter the details ");
			
		}
		void login() {
			System.out.println("Enter the username");
			String un=sc.next();
			System.out.println("Enter the phone_number");
			Double pn=sc.nextDouble();

			if(un.equals(username)) {
				System.out.println("username is correct");
			        }
			          else {
						System.out.println("username is wrong");
				  	}
					
					
			        if(pn==phone_number) {
			        	System.out.println("phone_number is correct");
		           	}else {
					   System.out.println("phone_number is wrong");
					}
				
			
		}
		
		
		    public static void main(String[] args) {
		    	mbs obj=new mbs();
				Scanner sc=new Scanner(System.in);
			    System.out.println("1.sign\n2.login");
				System.out.println("select the option");
				String r=sc.nextLine();
				if(r.equals("1") || r.equals("sign")) {
					obj.signup();
					obj.login();
				}else if(r.equals("2") || r.equals("login")) {
		            obj.login();
				}
		        Scanner scanner = new Scanner(System.in);

		        String customerName, brand = "", model = "", specs = "", paymentMethod = "", paymentDetails = "";
		        double price = 0;
		        int quantity;
		        double total = 0;

		        try {
		            // Get customer name
		            System.out.print("Enter your name: ");
		            customerName = scanner.nextLine();

		            // Show brand options
		            System.out.println("\nAvailable Brands:");
		            System.out.println("1. iPhone");
		            System.out.println("2. Samsung");
		            System.out.println("3. Vivo");
		            System.out.print("Enter brand number or name: ");
		            String brandInput = scanner.nextLine().toLowerCase();

		            // Map input to brand
		            switch (brandInput) {
		                case "1":
		                case "iphone":
		                    brand = "iphone";
		                    System.out.println("\niPhone Models:");
		                    System.out.println("1. iPhone 14 - ₹69999");
		                    System.out.println("2. iPhone 15 - ₹80999");
		                    System.out.println("3. iPhone 16 - ₹99999");
		                    System.out.print("Enter model number or name: ");
		                    String iphoneModel = scanner.nextLine();

		                    switch (iphoneModel) {
		                        case "1":
		                        case "iphone 14":
		                            model = "iphone 14";
		                            price = 59999;
		                            specs = "procreesor:\n     A15 chip, hexa core\n     Rear Camera: 12MP+12MP\n     Front Camera: 12MP\n     Storage: 128GB\n     Color: Red,white,Blue";
		                            break;
		                        case "2":
		                        case "iphone 15":
		                            model = "iphone 15";
		                            price = 80999;
		                            specs = "\n     procreesor: A16 Bionic chip, hexa core\n     Rear Camera: 48MP+12MP\n     Front Camera: 12MP\n     Storage: 128GB\n     Color: Black,Pink,Yellow";
		                            break;
		                        case "3":
		                        case "iphone 16":
		                            model = "iphone 16";
		                            price = 99999;
		                            specs = "\n     procreesor: A18 chip, hexa core\n     Rear Camera: 48MP+12MP\n     Front Camera: 12MP\n     Storage: 128GB\n     Color: Pink,white,Black,Teal";
		                            break;
		                        default:
		                            System.out.println("Invalid iPhone model.");
		                            return;
		                    }
		                    break;

		                case "2":
		                case "samsung":
		                    brand = "samsung";
		                    System.out.println("\nSamsung Models:");
		                    System.out.println("1. Sumsung S25 ultra - ₹140999");
		                    System.out.println("2. Sumsung A35 - ₹79999");
		                    System.out.println("3. Sumsung Z Fold6 - ₹186999");
		                    System.out.print("Enter model number or name: ");
		                    String samsungModel = scanner.nextLine();

		                    switch (samsungModel) {
		                        case "1":
		                        case "Sumsung S25 ultra":
		                            model = "Sumsung S25 ultra";
		                            price = 140999;
		                            specs = "\n     procreesor: Octa core, snapdragon 8 elite\n     Rear Camera: 200MP+12MP+10MP\n     Front Camera: 10MP\n     RAM-12GB || ROM-512GB\n     Battery: 5000mAh\n     Color: black,blue shadow";
		                            break;
		                        case "2":
		                        case "Sumsung A35":
		                            model = "Sumsung A35";
		                            price = 36999;
		                            specs = "\n     procreesor: octa core, Exynos 1380\n     Rear Camera: 50MP+8MP+5MP\n     Front Camera: 13MP\n     RAM-8GB || ROM-128GB\n     Battery: 5000mAh\n     Color: Navy,Iceblue";
		                            break;
		                        case "3":
		                        case "Sumsung Z Fold6":
		                            model = "Sumsung Z Fold6";
		                            price = 186999;
		                            specs = "\n     procreesor: octa core, snapdragon 8 elite\n     Rear Camera: 200MP+12MP+10MP\n     Front Camera: 10MP\n     RAM-8GB || ROM-128GB\n     Battery: 4400mAh\n     Color: blue";
		                            break;
		                        default:
		                            System.out.println("Invalid Samsung model.");
		                            return;
		                    }
		                    break;

		                case "3":
		                case "vivo":
		                    brand = "vivo";
		                    System.out.println("\nVivo Models:");
		                    System.out.println("1. Vivo V40 - ₹24999");
		                    System.out.println("2. Vivo T4x - ₹17999");
		                    System.out.println("3. Vivo X100 Pro - ₹89999");
		                    System.out.print("Enter model number or name: ");
		                    String vivoModel = scanner.nextLine().toLowerCase();

		                    switch (vivoModel) {
		                        case "1":
		                        case "Vivo V40":
		                            model = "Vivo V40";
		                            price = 60999;
		                            specs = "\n     procreesor: octa core, snapdragon7 Gen 3\n     Rear Camera: 50MP+50MP+50MP\n     Front Camera: 50MP\n     RAM-12GB || ROM-512GB\n     Battery: 5500mAh\n     Color: Titanium blue";
		                            break;
		                        case "2":
		                        case "Vivo T4x":
		                            model = "Vivo T4x";
		                            price = 17999;
		                            specs = "\n     procreesor: octa core, Dimensity 7300\n     Rear Camera: 50MP+2MP\n     Front Camera: 8MP\n     RAM-6GB || ROM-128GB\n     Battery: 6500mAh\n     Color: Pronto Purple\");";
		                            break;
		                        case "3":
		                        case "Vivo X100 Pro":
		                            model = "Vivo X100 Pro";
		                            price = 89999;
		                            specs = "\n     Procreesor: octa core, Dimensity 8200\n     Rear Camera: 50MP+50MP+50MP\n     Front Camera: 32MP\n     RAM-16GB || ROM-512GB\n     Battery: 5400mAh\n     Color:  Sunset Orange";
		                            break;
		                        default:
		                            System.out.println("Invalid Vivo model.");
		                            return;
		                    }
		                    break;

		                default:
		                    System.out.println("Invalid brand.");
		                    return;
		            }

		            // Show selected details
		            System.out.println("\nSelected Model: " + model.toUpperCase());
		            System.out.println("Specifications: " + specs);
		            System.out.println("Price per unit: ₹" + price);

		            // Quantity
		            System.out.print("Enter quantity: ");
		            quantity = Integer.parseInt(scanner.nextLine());
		            total = price * quantity;
		            
		            
		            System.out.println("\nChoose Payment Method:");
		            System.out.println("1. UPI");
		            System.out.println("2. Cash");
		            System.out.println("3. Credit Card");
		            System.out.print("Enter option (1/2/3): ");
		            int paymentOption = Integer.parseInt(scanner.nextLine());

		            switch (paymentOption) {
		                case 1:
		                    paymentMethod = "UPI";
		                    System.out.print("Enter UPI ID: ");
		                    String upiId = scanner.nextLine();
		                    System.out.print("Enter phone number: ");
		                    String phone = scanner.nextLine();
		                    System.out.print("Enter UPI password: ");
		                    String upiPass = scanner.nextLine();
		                    paymentDetails = "UPI ID: " + upiId + ", Phone: " + phone;
		                    break;

		                case 2:
		                    paymentMethod = "Cash";     
		                    System.out.print("Enter amount given: ₹");
		                    double amount = Double.parseDouble(scanner.nextLine());
		                    double balance = amount - total;
		                    paymentDetails = "Amount given: ₹" + amount + ", Balance returned: ₹" + balance;
		                    break;

		                case 3:
		                    paymentMethod = "Credit Card";
		                    System.out.println("Card Holder Name: ");
		                    String name = scanner.nextLine();
		                    System.out.print("Enter card number: ");
		                    String cardNo = scanner.nextLine();
		                    System.out.print("Enter expiry date (MM/YY): ");
		                    String expiry = scanner.nextLine();
//		                    System.out.print("Enter CVV: ");
//		                    String cvv = scanner.nextLine();
//		                    paymentDetails = "Card No: ****" + cardNo.substring(cardNo.length() - 4) + ", Expiry: " + expiry;
		                    break;

		                default:
		                    System.out.println("Invalid payment method.");
		                    return;
		            }

		                       // Save to purchase history
		            
		            
		            File f=new File("C:\\Users\\Vishwarooban\\OneDrive\\Desktop\\purchasebill.txt");
		            f.createNewFile();
		            System.out.println(f.createNewFile());
		            FileWriter fw = new FileWriter(f);
		            BufferedWriter bw=new BufferedWriter(fw);
		            fw.write("Customer: " + customerName + ", Brand: " + brand + ", Model: " + model +
		                      ", Quantity: " + quantity + ", Total: ₹" + total + " ,Payment: " + paymentMethod +  "\n");
		            fw.close();
		            

		                     // Generate bill
		            
		            FileWriter bill = new FileWriter(f);
		            bill.write("-------- BILL --------\n");
		            bill.write("Customer: " + customerName + "\n");
		            bill.write("Brand: " + brand + "\n");
		            bill.write("Model: " + model + "\n");
		            bill.write("Specifications: " + specs + "\n");
		            bill.write("Price per unit: ₹" + price + "\n");
		            bill.write("Quantity: " + quantity + "\n");
		            bill.write("Total: ₹" + total + "\n");
		            bill.write("Payment Method: " + paymentMethod + "\n");
		            bill.write("Payment Details: " + paymentDetails + "\n");
		            bill.write("----------------------\n");
		            bill.close();

		            System.out.println("\n Purchase successful! Bill saved to 'purchasebill.txt'.");

		        } catch (Exception e) {
		            System.out.println(" Error: " + e.getMessage());
		        }

		        scanner.close();
		    
}
}
