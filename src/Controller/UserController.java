package Controller;

//import Model.Director;
import Model.*;
import View.View;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class UserController {
    private Employees employees = new Employees();
    private View view = new View();
    private Scanner scanner = new Scanner(System.in);

    public void startApp(){

        while(true){
            view.showMainMenu();
            String input = scanner.nextLine();

            int option;
            try {
                option = Integer.parseInt(input);
            }catch (NumberFormatException e){
                view.showErr("Wprowadz liczbe");
                continue;
            }

            switch (option){
                case 1:
                    view.clearTerminal();
                    showEmployees(ListMode.VIEW);
                    break;
                case 2:
                    view.clearTerminal();
                    addEmployee();
                    break;
                case 3:
                    view.clearTerminal();
                    deleteEmployee();
                    break;
                case 4:
                    view.clearTerminal();
                    backup();
                    break;
                default:
                    return;
            }
        }
    }

    public void backup(){
        view.showMsg("4. Kopia Zapasowa");

        view.showMenuElement("[Z]achowaj/[O]dtwórz :");
//      String type = checkIfItPressed(new String[] {"z", "o"});
        String type = scanner.nextLine();

        view.showMenuElement("Nazwa pliku : ");
        String fileName = scanner.nextLine();

        view.showMenuElement("Kompresja [G]zip/[Z]ip :");
        String compress = scanner.nextLine();
        boolean isGzip = compress.equalsIgnoreCase("g");

        if (isGzip) {
            if (!fileName.endsWith(".gz")) {
                fileName += ".gz";
            }
        } else {
            if (!fileName.endsWith(".zip")) {
                fileName += ".zip";
            }
        }

        view.showMenuElement("[Enter] – potwierdź");
        view.showMenuElement("[Q] – porzuć");

        String input = scanner.nextLine();
        if(input.equalsIgnoreCase("Q")){
            return;
        }
        else if(type.equalsIgnoreCase("o")){
            try {
                this.employees = BackupManager.load(fileName, isGzip);
                for(Employee e: this.employees.getAll()){
                    view.showEmployee(e);
                }
                view.showMsg("Odczytano!");
            }catch (IOException | ClassNotFoundException e){
                view.showErr("Blad odczytu");
            }
        }
        else if(type.equalsIgnoreCase("z")) {
            try {
                BackupManager.save(employees, fileName, isGzip);
                view.showMsg("Zapisywanie zakonczone!");
            } catch (IOException e) {
                view.showErr("Blad zapisu");
            }
        }

    }

    public String checkIfItPressed(String[] shouldBe){
        while (true){
            String pressed = scanner.nextLine();
            for(String button: shouldBe){
                if(button.equalsIgnoreCase(pressed)){
                    return pressed;
                }
                else if(button.isEmpty()){
                    return pressed;
                }
                else{
                    view.showErr("Niedostepna opcja!");
                }
            }
        }
    }

    public void deleteEmployee(){
        showEmployees(ListMode.DELETE);
    }

    // Dodawania pracownika do listy
    public void addEmployee(){
        view.showMsg("2. Dodaj Pracownika");
        view.showMenuElement("[D]yrektor/[H]handlowiec:");

        String type = scanner.nextLine();

        Employee employee = null;

        if(type.equalsIgnoreCase("d")){
             employee = new Director();
        } else if (type.equalsIgnoreCase("h")) {
             employee = new Handler();
        }
        else{
            view.showErr("Wprowadzono niepoprawny typ pracownika!");
            return;
        }

        inputPesel(employee);
        inputFirstName(employee);
        inputLastName(employee);
        inputSalary(employee);
        inputPhoneNumber(employee);

        if (employee instanceof Director){
            inputSetSalaryBonus((Director) employee);
            inputCardNumber((Director) employee);
            inputMonthlyCostLimit((Director) employee);
        } else if (employee instanceof Handler) {
            inputCommissionRate((Handler) employee);
            inputMonthlyCommissionLimit((Handler) employee);
        }

        this.employees.addEmployee(employee);
        view.showMsg("Pracownik zostaw zapisany!");
    }

    public void inputMonthlyCommissionLimit(Handler handler){
        while (true){
            view.showMenuElement("Limit prowizji/miesiąc (zł)");
            String strInput = scanner.nextLine();
            try {
                int input = Integer.parseInt(strInput);
                handler.setMonthlyCommissionLimit(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    public void inputCommissionRate(Handler handler){
        while (true){
            view.showMenuElement("Prowizja (%):");
            Integer input = scanner.nextInt();

            try {
                handler.setCommissionRate(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    public void inputMonthlyCostLimit(Director director){
        while (true){
            view.showMenuElement("Dodatek służbowy (zł) :");
            Integer input = scanner.nextInt();

            try {
                director.setMonthlyCostLimit(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    public void inputCardNumber(Director director){
        while (true){
            view.showMenuElement("Karta służbowa numer :");
            String input = scanner.nextLine();

            try {
                director.setCardNumber(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    public void inputSetSalaryBonus(Director director){
        while (true){
            view.showMenuElement("Dodatek służbowy (zł) :");
            Integer input = scanner.nextInt();

            try {
                director.setSalaryBonus(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    public void inputPhoneNumber(Employee employee){
        while (true){
            view.showMenuElement("Telefon służbowy numer :");
            String input = scanner.nextLine();

            try {
                employee.setPhoneNumber(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    public void inputSalary(Employee employee){
        while (true){
            view.showMenuElement("Wynagrodzenie (zł) :");
            String input = scanner.nextLine();

            try {
                employee.setSalary(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    public void inputLastName(Employee employee){
        while (true){
            view.showMenuElement("Nazwisko :");
            String input = scanner.nextLine();

            try {
                employee.setLastName(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    public void inputFirstName(Employee employee){
        while (true){
            view.showMenuElement("Imię :");
            String input = scanner.nextLine();

            try {
                employee.setFirstName(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    public void inputPesel(Employee employee){
        while (true){
            view.showMenuElement("Identyfikator PESEL :");
            String input = scanner.nextLine();

            try {
                if(employees.peselExist(input)){
                    view.showErr("Podany numer pesel juz istnieje");
                    continue;
                }
                employee.setPesel(input);
                break;
            }catch (IllegalArgumentException e){
                view.showErr(e.getMessage());
            }
        }
    }

    // lista pracownikow z przywijaniem przez enter i q
    public void showEmployees(ListMode mode){

        List<Employee> list = employees.getAll();

        if(list.isEmpty()){
            view.showMsg("Lista pracownikow jest pusta");
            return;
        }
        int idx = 0;

        while(true) {
            if(list.isEmpty()) {
                view.showMsg("Lista pracownikow jest pusta");
                return;
            }
            if(idx >= list.size()){
                idx = list.size() -1;
            }


            if(mode == ListMode.VIEW)
                view.showMsg("1. Lista Pracownikow");
            else if (mode == ListMode.DELETE) {
                view.showMsg("3. Usun Pracownika");
            }


            view.showEmployee(list.get(idx));

            //Wyswietlenie pozycji na liscie
            view.showFormatedMsg("%30s[Pozycja: %d/%d]%n","",  idx+1, list.size());
            view.showMsg("[Enter] - nastepny\n" + "Q - powrot, X - wyjscie");
            if (mode == ListMode.DELETE) {
                view.showMsg("D - usun tego pracownika");
            }

            String option = scanner.nextLine();
            view.clearTerminal();

            if (option.isEmpty()){
                idx++;
                if(idx >= list.size()) idx = 0;
            }
            else if (option.equalsIgnoreCase("q")){
                idx--;
                if(idx < 0){
                    idx = list.size()-1;
                }
            }
            else if (option.equalsIgnoreCase("x")){
                view.clearTerminal();
                return;
            } else if (mode == ListMode.DELETE && option.equalsIgnoreCase("d")) {
                employees.toRemove(list.get(idx));
                list.remove(idx);
            }
        }

    }

}
