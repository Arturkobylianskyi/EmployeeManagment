package Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Employees implements Serializable {
    private List<Employee> employeeList = new ArrayList<>();

    // Dodania nowego pracownika do listy
    public void addEmployee(Employee e){
        this.employeeList.add(e);
    }

    // Zwracania kopii calej listy pracownikow
    public List<Employee> getAll(){
        return new ArrayList<>(employeeList);
    }

    //Zwracania pierwszego pracownika z listy
    public Employee getFirst(){
        return this.employeeList.getFirst();
    }

    //Sprawdzamy czy ten model pesel juz istnieje
    public boolean peselExist(String pesel){
        for(Employee e: employeeList){
            if(e.getPesel().equals(pesel) && e.getPesel() != null){
                return true;
            }
        }
        return false;
    }

    public void toRemove(Employee employee){
        employeeList.remove(employee);
    }
}
