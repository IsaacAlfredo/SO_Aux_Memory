package aux_memory;

public class Main {

	public static void main(String[] args) {
		Disk disk = new Disk(32);
		
		disk.addArchive("arq1","Pernambuco");
		disk.printEmptyBlocks();
		disk.printDirectoryTable();
		disk.addArchive("arq2","São Paulo");
		disk.printDirectoryTable();
		disk.addArchive("arq3","Alagoas");
		disk.printDirectoryTable();
		disk.addArchive("arq4","Santa Catarina");
		disk.removeArchive("arq2");
		disk.addArchive("arq4","Santa Catarina");
		disk.printDirectoryTable();

	}

}
