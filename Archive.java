package aux_memory;

//arquivo salvo na tabela de diretorios (nome e localização do primeiro bloco)
public class Archive {
	private String name;
	private short location;
	
	public Archive(String name, short location) {
		this.setName(name);
		this.setLocation(location);
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public short getLocation() {
		return location;
	}

	public void setLocation(short location) {
		this.location = location;
	}

}
