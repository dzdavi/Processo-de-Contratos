package model.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Installment {

    DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private LocalDate dueDate;
    private double amount;

    public Installment(){}
    public Installment(LocalDate dueDate, double amount){
        this.dueDate = dueDate;
        this.amount = amount;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount = amount;
    }

    public String toString(){
        StringBuilder text = new StringBuilder();
        text.append(dueDate.format(dateFormat)).append(" - ");
        text.append(String.format("%.2f", amount));
        return text.toString();
    }
}
