package listin;

public class Contacto {
	private String nombre;
	private String telefono;
	
	public Contacto(String nombre,String telefono){
		this.nombre=nombre.toUpperCase();//Nos aseguramos que sea todo mayúsculas
		this.telefono=telefono;
	}
	
	public void setNombre(String nombre){
		this.nombre = nombre.toUpperCase();//En el set igual
	}
	
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public String getTelefono() {
		return this.telefono;
	}
	
	public String muestraInformacion(){
		return "\t+Nombre:"+this.nombre+"\n\t+Teléfono:"+this.telefono;
	}
}
