package atv1;

import java.util.Scanner;

import atv1poo.AccountService;
import atv1poo.EmailService;
import atv1poo.LogService;

public class exercicio1 {

	public static void main(String[] args) {
		AccountService accountService = new AccountService();
		EmailService emailService = new EmailService();
		LogService logService = new LogService();
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Criação de conta: ");
		System.out.println("");
		
		System.out.print("Digite seu nome: ");
		String username = sc.nextLine();
		
		System.out.println();
		System.out.print("Digite seu email: ");
		String email = sc.nextLine();
		System.out.println();
		
		String msgAccount = accountService.creatAccount(username, email);
		String msgEmail = emailService.sendEmailConfimation(email);
		String msgLog = logService.logAccountCreation(username);
		
		System.out.println(msgAccount);
		System.out.println(msgEmail);
		System.out.println(msgLog);
		
		sc.close();
	}

}
