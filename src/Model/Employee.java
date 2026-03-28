package Model;

import java.io.PipedOutputStream;
import java.io.Serializable;

public abstract class Employee implements Serializable {

    private String pesel;
    private String firstName;
    private String lastName;
    private String salary;
    private String phoneNumber;

    // set positon by using enum
    private Position position;

    //Pusty konstruktor
    public Employee(Position position){
        this.position = position;
    }

    public Employee(
            String pesel,
            String firstName,
            String lastName,
            String salary,
            String phoneNumber,
            Position position
    ){
        setPesel(pesel);
        setFirstName(firstName);
        setLastName(lastName);
        setSalary(salary);
        setPhoneNumber(phoneNumber);

        this.position = position;

    }

    public void setPesel(String pesel){

        if (pesel == null || !pesel.matches("\\d{11}")){
            throw new IllegalArgumentException("Wprowadzony pesel jest niepoprawny");
        }

        int checksum = 0;
        int[] checkSymbols = {1, 3, 7, 9, 1, 3, 7, 9, 1, 3, 1};
        for(int i=0; i<pesel.length();i++){
            int number = Character.getNumericValue(pesel.charAt(i));
            checksum += (number * checkSymbols[i]);
        }
        if(checksum % 10 != 0){
            throw new IllegalArgumentException("Wprowadzony pesel jest nipoprawny");
        }

        this.pesel = pesel;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isEmpty()){
            throw new IllegalArgumentException("Imie nie zostalo wprowadzone");
        }

        for(char c: firstName.toCharArray()){
            if(Character.isDigit(c)){
                throw new IllegalArgumentException("Imie nie moze zawierac licz lub znakow");
            }
        }

        this.firstName = firstName;
    }

    public void setLastName(String lastName){
        if (lastName == null || lastName.isEmpty()){
            throw new IllegalArgumentException("Nazwisko nie zostalo wprowadzone");
        }

        for(char c: lastName.toCharArray()){
            if(Character.isDigit(c)){
                throw new IllegalArgumentException("Nazwisko nie moze zawierac licz lub znakow");
            }
        }
        this.lastName = lastName;
    }

    public void setSalary(String salary){
        int intSalary;
        try{
            intSalary = Integer.parseInt(salary);

            if(intSalary < 0){
                throw new IllegalArgumentException("Wyplata nie moze byc mniejsze od zero!");
            }
            this.salary = salary;
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("Wyplata powinna byc liczba! wprowadzona wartosc: "+ salary);
        }
    }

    public void setPhoneNumber(String phoneNumber){
        if (phoneNumber == null || !phoneNumber.matches("\\d{9}")){
            throw new IllegalArgumentException("Wprowadzony numer telefonu jest niepoprawny");
        }

        this.phoneNumber = phoneNumber;
    }

    public Position getPosition(){
        return position;
    }

    public String getPesel(){
        return pesel;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getSalary(){
        return salary;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

}
