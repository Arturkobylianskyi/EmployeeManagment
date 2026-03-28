package View;

import Model.Director;
import Model.Employee;
import Model.Handler;

public class View {

    public void clearTerminal(){
        System.out.print("\n".repeat(10));
    }

    public void showMainMenu(){
        System.out.println(
                """
                MENU
                1. Lista Pracownikow
                2. Dodaj Pracownika
                3. Usun Pracownika
                4. Kopia Zapasowa
                """
        );
    }

    //Wyswietlanie danych pracownika
    public void showEmployee(Employee e){

        System.out.printf("\t%-30s : %s%n", "Identyfikator PESEL", e.getPesel());
        System.out.printf("\t%-30s : %s%n", "Imie", e.getFirstName());
        System.out.printf("\t%-30s : %s%n", "Nazwisko: ", e.getLastName());
        System.out.printf("\t%-30s : %s%n", "Stanowisko: ", e.getPosition());
        System.out.printf("\t%-30s : %s%n", "Wynagrodzenia: ", e.getSalary());
        System.out.printf("\t%-30s : %s%n", "Telefon Sluzbowy numer: ", e.getPhoneNumber());
        if (e instanceof Director){
            Director d = (Director) e;
            System.out.printf("\t%-30s : %s%n", "Dodatek służbowy (zł) ", d.getSalaryBonus());
            System.out.printf("\t%-30s : %s%n", "Karta służbowa numer ", d.getCardNumber());
            System.out.printf("\t%-30s : %s%n", "Limit kosztów/miesiąc (zł) ", d.getMonthlyCostLimit());
        } else if (e instanceof Handler) {
            Handler h = (Handler) e;
            System.out.printf("\t%-30s : %s%n", "Prowizja (%) ", h.getCommissionRate());
            System.out.printf("\t%-30s : %s%n", "Limit prowizji/miesiąc (zł) ", h.getMonthlyCommissionLimit());
        }
    }
    public void showMenuElement(String msg){
        System.out.printf("\t%-30s : ", msg);
    }
    public void showMsg(String msg){
        System.out.println(msg);
    }
    public void showErr(String err) {System.err.println(err);}
    public void showFormatedMsg(String msg, Object... args) {System.out.printf(msg, args);}
}
