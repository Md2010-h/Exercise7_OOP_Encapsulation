//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.



void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.


    // first part for main of class Account

//            // call 1
            System.out.println("Account 1");

            Account account1 = new Account();

            account1.setId("1");
            account1.setName("mohammed");
            account1.credit(50000); // credit method
    account1.credit(500); // credit method
    System.out.println("the credit   "+account1.credit(500));
    System.out.println("the balance after credit " + account1.getBalance());

//            account1.debit(40000);  // debit method




            System.out.println("Your id: " + account1.getId());
            System.out.println("Your name: " + account1.getName());
            System.out.println("Your balance: " + account1.getBalance());
            System.out.println();


            // call 2

            System.out.println("Account 2");
            Account account2 = new Account();

            account2.setId("2");
            account2.setName("saleh");


            System.out.println("Your id: " + account2.getId());
            System.out.println("Your name: " + account2.getName());
            System.out.println();

            // call 3

            System.out.println("account 3");
            Account account3 = new Account("3","majed",83000);


            System.out.println("Your id: "+ account3.getId());
            System.out.println("Your name: "+ account3.getName());
            System.out.println("Your balance before transfer: "+ account3.getBalance());
            account3.transferTo(account1,5000);   // toTransfer method
            System.out.println("Your balance: " + account3.getBalance() );


            // account1 after transfer money

            System.out.println("Account 1 after transfer: " + account1.getBalance());
    System.out.println(account3.toString());


    System.out.println();
    System.out.println();


// second part for main of class Employee

                    // Employee class


    System.out.println("Second part employee class");
    System.out.println();

            Employee employee1 = new Employee("1","murad",1800);
            System.out.println("Employee 1");
            System.out.println("Your id: " + employee1.getId());
            System.out.println("Your name: "+employee1.getName());
            System.out.println("Your salary: "+employee1.getSalary());
            System.out.println("Your annual salary: "+employee1.getAnnualSalary());  // annual salary method


            System.out.println("your salary after raised: "+employee1.raisedSalary(15));  // raised salary method

            System.out.println(employee1.toString());



            Employee employee2 = new Employee();
                System.out.println();
                employee2.setId("2");
                employee2.setName("Ahmed");
                employee2.setSalary(25000);


                System.out.println();
                System.out.println("Employee 2");
                System.out.println("Your id: " + employee2.getId());
                System.out.println("Your name: "+employee2.getName());
                System.out.println("Your salary: "+employee2.getSalary());

                System.out.println(employee2.raisedSalary(15));
    System.out.println();


                    Employee employee3 = new Employee();
                        System.out.println("Employee 3");
    employee3.setId("3");
                        System.out.println("Your id: "+employee3.getId());
                        employee3.setSalary(4700);
    System.out.println("Your salary after raised: "+employee3.raisedSalary(40));








} // end main class

