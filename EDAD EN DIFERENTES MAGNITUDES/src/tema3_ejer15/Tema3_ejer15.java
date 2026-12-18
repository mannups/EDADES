package tema3_ejer15;

import java.util.Scanner;

public class Tema3_ejer15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//modificacion javi
Scanner s=new Scanner(System.in) ;

int anyoNacimiento ;
int anyoActual ;
int edadAnyos ;
int edadMeses ;
int edadDias ;

System.out.print("Introduzca su año de nacimiento: ") ;
anyoNacimiento=s.nextInt() ;

System.out.print("Introduzca el año actual: ") ;
anyoActual=s.nextInt() ;

edadAnyos= anyoActual - anyoNacimiento ;
edadMeses= edadAnyos * 12 ;
edadDias= edadAnyos * 365 ;

System.out.println("tienes " + edadAnyos + " años");
System.out.println("tienes " + edadMeses + " meses");
System.out.println("tienes " + edadDias + " dias");


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}

}
