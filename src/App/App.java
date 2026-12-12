package App;

import java.io.*;
import java.util.*;

import Entities.Produto;

public class App {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println ("Digite o caminho do arquivo; ");
		String caminho = sc.nextLine(); // caminho completo incluindo o nome do arquivo
		String pastaIn = new File (caminho).getParent();
		String pastaOut = pastaIn + "\\out";
		new File (pastaOut).mkdir();
		String caminhoOut = pastaOut + "\\summary.csv";		
	
		
		try (BufferedReader fileIn = new BufferedReader (new FileReader (caminho));
			 BufferedWriter bw = new BufferedWriter (new FileWriter (caminhoOut))){
			String linha;
			while ((linha = fileIn.readLine()) != null) {
				String campos [] = linha.split(",");
				String nome = campos[0].trim();
				Double pco = Double.parseDouble (campos[1].trim());
				int qtd = Integer.parseInt (campos[2].trim());
				double total = pco * qtd;
				
				String linhaOut = nome + "," + total;
				bw.write(linhaOut);
				bw.newLine();
			}				
		}
	
		catch (IOException e) {
			System.out.println(e.getMessage());
		}
		finally{
			sc.close();
		}
	}
}
