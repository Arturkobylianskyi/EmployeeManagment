package Model;

public class Handler extends Employee{
    private int commissionRate;
    private int monthlyCommissionLimit;

    public Handler(){
        super(Position.HANDLER);
    }
    public  Handler(
            String pesel,
            String firstName,
            String lastName,
            String salary,
            String phoneNumber,
            int commissionRate,
            int monthlyCommissionLimit
    ){
        super(pesel, firstName, lastName, salary, phoneNumber, Position.HANDLER);
        setCommissionRate(commissionRate);
        setMonthlyCommissionLimit(monthlyCommissionLimit);
    }

    public void setCommissionRate(int commissionRate){
        if(commissionRate < 0 || commissionRate > 100){
            throw new IllegalArgumentException("Prowizja powinna byc od 0 do 100%");
        }

        this.commissionRate = commissionRate;
    }

    public void setMonthlyCommissionLimit(int monthlyCommissionLimit){
        if (monthlyCommissionLimit > 0 & monthlyCommissionLimit != this.monthlyCommissionLimit){
            this.monthlyCommissionLimit = monthlyCommissionLimit;
        }
        else{
            throw new IllegalArgumentException("Niepoprawna kwota");
        }
    }

    public int getCommissionRate(){
        return this.commissionRate;
    }

    public int getMonthlyCommissionLimit(){
        return this.monthlyCommissionLimit;
    }
}
