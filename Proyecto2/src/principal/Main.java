package principal;

import listin.*;

public class Main {

	public static void main(String[] args) {
		//Creamos una agenda
		Agenda agenda = new Agenda("Miguel");
		//La mostramos
		agenda.muestraInformacion();
		//Creamos y Agregamos contactos
		Contacto c1 = new Contacto("Álvaro", "123131313");
		Contacto c2 = new Contacto("Felipe", "123453513");
		Contacto c3 = new Contacto("María", "12314563");
		Contacto c4 = new Contacto("Carmen", "123131313");
		Contacto c5 = new Contacto("Rosa", "12367883");
		Contacto c6 = new Contacto("Raúl", "123187973");
		agenda.agregaContacto(c1);
		agenda.agregaContacto(c2);
		agenda.agregaContacto(c3);
		agenda.agregaContacto(c4);
		agenda.agregaContacto(c5);
		agenda.agregaContacto(c6);
		//La mostramos
		agenda.muestraInformacion();
		//Eliminamos un contacto por el nombre
		agenda.eliminaContacto("álvaro");
		//La mostramos
		agenda.muestraInformacion();
		//Buscamos un contacto por el nombre
		System.out.println("Buscamos por \"rosa\"");
		System.out.println(agenda.buscaPorNombre("rosa").muestraInformacion());
		//Buscamos un contacto por el teléfono
		System.out.println("Buscamos por el número de teléfono de Raúl");
		System.out.println(agenda.buscaPorTelefono("123187973").muestraInformacion());
		//Creamos una agenda nueva con contactos que incluyan un String
		System.out.println("Creamos una nueva agenda con contactos que contengan \"ar\"");
		Agenda agendaNueva = agenda.fragmentoAgenda("ar");
		//Cambiamos el nombre a la agenda
		agendaNueva.setNombre("Manolito");
		//La mostramos
		agendaNueva.muestraInformacion();
	}

}
