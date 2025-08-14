package projeto;
import java.util.*;

import Classes.Pessoa;// referência

public class HelloBatman {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       System.out.println("Eu sou Batman");
       
       
       
       Scanner sc = new Scanner(System.in);
       Pessoa p1 = new Pessoa("Alana Maquedá", 19);//valores já preenchidos
       
       
       System.out.println("Digite um número inteiro:");
       int num = sc.nextInt();
       
       System.out.println(num);
       System.out.println("Nome:"+p1.getNome());
       System.out.println("Idade:"+p1.getIdade());
	}

}
