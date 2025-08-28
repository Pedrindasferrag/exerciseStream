package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;

import entities.Employee;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.println("Type the file path: ");
		String path = sc.nextLine();
		
		try(BufferedReader br = new BufferedReader(new FileReader(path))){
			List<Employee> list = new ArrayList<>();

			String line = br.readLine();
			
			while(line != null) {
				String[] fields = line.split(",");
				list.add(new Employee(fields[0], fields[1], Double.parseDouble(fields[2])));
				line = br.readLine();
			}
			
			System.out.println();
			System.out.println("Show employees with salary above: ");
			double salaryFloor = sc.nextDouble();
			System.out.println();
			
			List<String> emails = list.stream()
					.filter(e -> e.getSalary() >= salaryFloor)
					.map(e -> e.getEmail())
					.sorted()
					.collect(Collectors.toList());
					emails.forEach(System.out::println);
					
			System.out.println();
			System.out.println("Show sum beteween salarys which employee's names starts with: ");
			char letter = sc.next().toUpperCase().charAt(0);
			
			Double sum = list.stream()
					.filter(e -> e.getName().toUpperCase().charAt(0) == letter)
					.map(e -> e.getSalary())
					.reduce(0.0, (a, b) -> a + b);
					System.out.println("Sum :" + String.format("%.2f", sum));
			
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
		sc.close();
	}

}
