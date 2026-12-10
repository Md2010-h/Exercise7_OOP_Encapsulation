public class Account {


    private String id;
    private String name;
    private int balance = 0;













        public void setId(String id){
            this.id=id;
        }

        // getID
        public String getId(){
            return id;
        }


        void setName(String name){
            this.name=name;
        }

        // getName
        public String getName(){
            return name;
        }

        void setBalance(int balance){
            this.balance=balance;
        }

        //getBalance
        public int getBalance(){
            return balance;
        }


        public Account(){

        } // end constructor 1


        public Account(String id, String name){
            this.id=id;
            this.name=name;


        }// end constructor 2

        public Account(String id, String name, int balance){
            this.id=id;
            this.name=name;
            this.balance=balance;


        } // end constructor 3




            public int credit(int amount){

            this.balance =this.balance + amount;

            return balance;
            }




            public int debit(int amount){
            if(this.balance >= amount) {
                this.balance = this.balance - amount;
            }else{
                System.out.println("your balance not enough");
            }
            return balance;

            }





            public int transferTo(Account another ,int trans){

            if(this.balance >= trans && trans > 0){

                this.balance=this.balance - trans;
                another.balance=another.balance+trans;
            }else{
                System.out.println("your balance not enough to transfer");
            }
            return this.balance;
            }



            public String toString(){

            return  "the id: "+ id+", the name: " +name+ ", the balance: " + balance;

            }



} // end class account



