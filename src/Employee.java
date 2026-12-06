public class Employee {

        private String id;
        private String name;
        private int salary;


                // constructor 1
            public Employee(){

            }

                 // constructor 2
            public Employee(String id,String name, int salary){
                this.id=id;
                this.name=name;
                this.salary=salary;

            }



            public Employee(String id, int salary){

            }



            public void setId(String id){
                this.id=id;
            }

            // getId
            public String getId(){
                return id;
            }

            public void setName(String name){
                this.name=name;
            }

            // get name
            public String getName(){
                return name;
            }

            public void setSalary(int salary){
                this.salary=salary;
            }

            // get salary
            public int getSalary(){
                return salary;
            }


            public int getAnnualSalary(){


                return this.salary * 12;
            }




    public int raisedSalary(int percent){

        if(salary < 5000){
            salary=this.salary + (this.salary * percent /100 );
        }else{
            System.out.println("Your are not qualified for raised in your salary");
        }

        return salary;
    }





    public String toString(){
                return "your id: " +id+ ", your name: "+name+", your salary: "+ salary;
    }



} // end class employee
