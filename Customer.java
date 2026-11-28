import java.util.Scanner;
public  class Customer {

    public String type;
    public String name;
    public String address;
    public String email;
    public String phoneNumber;
    public String nextOfKin;

    public Customer(String type, String name, String address, String email, String phoneNumber, String nextOfKin) {
        if(type==null || type.isEmpty())
            throw new IllegalArgumentException("Type cannot be empty");
        if (name==null || name.isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        if (address==null || address.isEmpty())
            throw new IllegalArgumentException("Address cannot be empty");
        if(!email.contains("@"))
            throw new IllegalArgumentException("Invalid email");
        if(!(phoneNumber.length()==8))
            throw new IllegalArgumentException("");
        if(nextOfKin==null || nextOfKin.isEmpty())
            throw new IllegalArgumentException("Next of Kin cannot be empty");

        this.type = type;
        this.name = name;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.nextOfKin = nextOfKin;

    }

    public String getType() {
        return type;
    }
    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }
    public String getEmail() {
        return email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getNextOfKin() {
        return nextOfKin;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "\n type :" + type + '\n' +
                " name :" + name + '\n' +
                "address :" + address + '\n' +
                " email :" + email + '\n' +
                " phoneNumber :" + phoneNumber + '\n' +
                " nextOfKin :" + nextOfKin + '\n' +
                '}';
    }


Scanner sc = new Scanner(System.in);
    public void login(String email){
        System.out.println("Please enter your email");
       email= sc.nextLine();
        if (!email.contains("@")){
            System.out.println("Invalid email");
        }
        sc.close();
    }


    public void updateProfile( String email, int phoneNumber) {

        System.out.println("What do you want to update? ");
        System.out.println("1.email");
        System.out.println("2.phoneNumber");
        System.out.println("3.Address");
        System.out.println("4.nextOfKin");

        int choice = sc.nextInt();
        switch (choice) {

            case 1 -> {
                System.out.println("Please enter your new  email");
                if (!email.contains("@"))
                    System.out.println("Invalid email");
                email = sc.nextLine();
            }
            case 2 -> {
                System.out.println("Please enter your new  phoneNumber");
                //String pattern = "^[7]\\d{8}$";
                phoneNumber = sc.nextInt();
            }
            case 3 -> {
                System.out.println("Please enter your new  address");
                sc.nextLine();
            }
            case 4 -> {
                System.out.println("Please enter your new  nextOfKin");
                sc.nextLine();
            }
        }
    }
    }


