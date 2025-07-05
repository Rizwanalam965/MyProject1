package Abstract;

public  class  sbiBank  extends Bank{

        @Override
        public int checkBal(){
            return super.bal;
        }

        @Override
        public int withdraw(int amount){
            if(amount<=super.bal)
            {
                System.out.println("successful withdraw");
                super.bal=super.bal-amount;
                return amount;

            }
            else
            System.out.println("insufficient balance");
            return 0;
        }

        @Override
        public int deposit(int amount)
        {
            super.bal=super.bal+amount;
            System.out.println("amount is successfully deposit"+super.bal);
            return super.bal;
        }

}
