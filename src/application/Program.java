package application;

import model.entities.Contract;
import model.entities.Installment;
import model.services.ContractService;
import model.services.PaypalServices;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Contract details:");
        System.out.print("Number: ");
        int number = keyboard.nextInt();

        keyboard.nextLine();

        System.out.println("Date (dd/MM/yyyy): ");
        LocalDate date = LocalDate.parse(keyboard.nextLine(), dateFormat);

        System.out.println("Value for Contract: ");
        double value = keyboard.nextDouble();

        Contract contract = new Contract(number, date, value);
        ContractService contractService = new ContractService();

        System.out.println("Enter the number of Installments: ");
        int numberOfInstallments = keyboard.nextInt();

        contractService.processContract(contract, numberOfInstallments, new PaypalServices());

        for(Installment listInstallment: contract.getListOfInstallment()){
            System.out.println(listInstallment.toString());
        }

    }
}
