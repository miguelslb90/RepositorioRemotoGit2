package listin;

import java.util.Arrays;

public class Agenda {
	private String nombre;
	private Contacto [] contactos;
	
	public Agenda(String nombre){
		this.nombre = nombre;
		this.contactos = new Contacto [0];//Inicializamos el array
	}
	
	public void setNombre (String nombre){
		this.nombre = nombre;
	}
	
	public void muestraInformacion(){
		System.out.println("--------------\nAGENDA de "+this.nombre+
				"\n--------------");
		System.out.println("--------------\nCONTACTOS\n--------------");
		for (Contacto contacto:this.contactos){
				System.out.println("--------------");
				System.out.println(contacto.muestraInformacion());
				System.out.println("--------------");
		}
	}
	
	public void agregaContacto(Contacto contacto){
		this.contactos = Arrays.copyOf(this.contactos,this.contactos.length+1);
		this.contactos[this.contactos.length-1] = contacto;
	}
	
	public boolean eliminaContacto(String nombreCompleto){
		for(int i=0;i<this.contactos.length;i++){//Recorremos los contactos
			//Comparamos los String con compareTo y pasamos la entrada a mayúsc
			if(this.contactos[i].getNombre().compareTo(nombreCompleto.toUpperCase())== 0 ){
				this.contactos[i]=this.contactos[this.contactos.length-1];
				this.contactos=Arrays.copyOf(this.contactos,this.contactos.length - 1);
				return true;
			}
		}
		return false;
	}
	
	public Contacto buscaPorNombre(String nombre){
		for(Contacto contacto:this.contactos){
			if(contacto.getNombre().compareTo(nombre.toUpperCase())==0){
				return contacto;
			}
		}
		return null;
	}
	
	public Contacto buscaPorTelefono(String telefono){
		for (Contacto contacto : this.contactos) {
			if (contacto.getTelefono().compareTo(telefono) == 0) {
				return contacto;
			}
		}
		return null;
		}
	
	public Agenda fragmentoAgenda(String busqueda){
		Agenda nuevaAgenda = new Agenda("Nueva Agenda");
		//Recorremos los contactos
		for(Contacto contacto:this.contactos){
			//Si algún contacto contiene la búsqueda se agrega a la nueva agenda
			if(contacto.getNombre().contains(busqueda.toUpperCase())){
				nuevaAgenda.agregaContacto(contacto);
			}
		}
		return nuevaAgenda;
	}

}
