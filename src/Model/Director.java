package Model;

import View.View;

//TODO: builder
public class Director extends Employee{
    private int salaryBonus;
    private String cardNumber;
    private int monthlyCostLimit;

    // Pusty konstruktor
    public Director(){
        super(Position.DIRECTOR);
    }
    public  Director(
            String pesel,
            String firstName,
            String lastName,
            String salary,
            String phoneNumber,
            int salaryBonus,
            String cardNumber,
            int monthlyCostLimit
    ){
        super(pesel, firstName, lastName, salary, phoneNumber, Position.DIRECTOR);
        setSalaryBonus(salaryBonus);
        setCardNumber(cardNumber);
        setMonthlyCostLimit(monthlyCostLimit);
    }

    public void setSalaryBonus(int salaryBonus){
        if (salaryBonus > 0 & salaryBonus != this.salaryBonus){
            this.salaryBonus = salaryBonus;
        }
        else{
            throw new IllegalArgumentException("Illegal bonus type");
        }
    }

    public void setCardNumber(String cardNumber){

        if (cardNumber == null){
            throw new IllegalArgumentException("Card number can't be null");
        }

        String cleanedNumber = cardNumber.replace(" ", "");
        cleanedNumber = cleanedNumber.replace("-", "");

        if (!cleanedNumber.matches("\\d{11}")){
            throw new IllegalArgumentException("Card number must be 11 digits long");
        }

        this.cardNumber = cardNumber;
    }

    public void setMonthlyCostLimit(int costLimit){
        if(costLimit > 0 & costLimit != this.monthlyCostLimit){
            this.monthlyCostLimit = costLimit;
        }
        else {
            throw new IllegalArgumentException("Invalid cost limit");
        }
    }

    public int getSalaryBonus(){
        return this.salaryBonus;
    }

    public String getCardNumber(){
        return this.cardNumber;
    }

    public int getMonthlyCostLimit(){
        return this.monthlyCostLimit;
    }
}
