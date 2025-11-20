package aux_memory;

public class Disk {
	private int size;
	private Block[] blocks;
	private short firstEmptyPointer = 0;
	private DirectoryTable directoryTable = new DirectoryTable();
	
	//inicializa o disco, criando um array de blocos de tamanho definido pelo usuário e preenchendo com dados vazios (' ') e um ponteiro para o próximo bloco
	//o último bloco recebe como ponteiro o -1, que indica o fim de uma sequencia (de inicio, o fim dos blocos livres)
	public Disk(int size) {
		setSize(size);
		this.blocks = new Block[size];
		for (int i = 0; i < size-1; i++) {
			this.blocks[i] = new Block(' ', (short) (i+1));
			this.blocks[i].setPointer((short) (i+1));
		}
		this.blocks[size-1] = new Block(' ', (short) -1);
	}
	
	public int getSize() {
		return size;
	}
	
	public void setSize(int size) {
		this.size = size;
	}

	public short getFirstEmptyPointer() {
		return firstEmptyPointer;
	}
	
	public void setFirstEmptyPointer(short firstEmpty) {
		this.firstEmptyPointer = firstEmpty;
	}
	
	public int getEmptySize() {
		int emptyPointer = getFirstEmptyPointer();
		int count = 0;
		while(emptyPointer != -1) {
			count++;
			emptyPointer = blocks[emptyPointer].getPointer();
		}
		return count;
		
	}
	
	public void addArchive(String archiveName, String archiveData) {
		//verifica se já há um arquivo com o mesmo nome na tabela de diretorios, para evitar nomes duplicados
		Archive archive = directoryTable.searchArchive(archiveName);
		if(archive != null) {
			System.out.println("Já existe um arquivo com este nome.");
		}
		else {
			char[] dataArray = archiveData.toCharArray();
			
			//verifica se há espaço suficiente
			if(dataArray.length > getEmptySize()) {
				System.out.println("Espaço insuficiente");
			}
			else {
				short emptyPointer = getFirstEmptyPointer();
				//adiciona o arquivo na tabela de diretorios
				directoryTable.addArchive(archiveName, emptyPointer);
				
				//adiciona o arquivo no disco, alterando seus dados para os caracteres do arquivo
				for(int character = 0; character < dataArray.length-1; character++) {
					blocks[emptyPointer].setData(dataArray[character]);
					emptyPointer = blocks[emptyPointer].getPointer();
				}
				//define o primeiro bloco livre como o bloco que é apontado pelo ponteiro do último bloco utilizado
				setFirstEmptyPointer(blocks[emptyPointer].getPointer());
				
				//define o ponteiro do último bloco utilizado para -1, indicando o fim do arquivo
				blocks[emptyPointer].setPointer((short) -1);
				blocks[emptyPointer].setData(dataArray[dataArray.length-1]);
				System.out.println("Arquivo adicionado com sucesso!");
			}
		}
		
	}
	
	public void removeArchive(String archiveName) {
		//busca o arquivo para localizá-lo na tabela de diretorios
		Archive archive = directoryTable.searchArchive(archiveName);
		if(archive == null) {
			System.out.println("Arquivo não encontrado.");
		}
		else {
			//remove o arquivo na tabela de diretorios
			directoryTable.removeArchive(archive);
			int nextPointer = archive.getLocation();
			
			//se não há espaço livre (indicado pelo -1 no firstEmptyPointer), define o primeiro bloco do arquivo removido como novo espaço livre
			if (getFirstEmptyPointer() == -1) {
				setFirstEmptyPointer(archive.getLocation());
			}
			else {
				//se há espaço livre, busca o último bloco dos espaços livres e muda seu ponteiro para o primeiro bloco que estava sendo usado pelo arquivo excluido
				int lastEmpty = getFirstEmptyPointer();
				
				while(blocks[lastEmpty].getPointer() != -1) {
					lastEmpty = blocks[lastEmpty].getPointer();
				}
				blocks[lastEmpty].setPointer(archive.getLocation());
			}
			//muda os dados dos blocos do arquivo excluido para ' ' (vazios)
			while(nextPointer != -1) {
				blocks[nextPointer].setData(' ');
				nextPointer = blocks[nextPointer].getPointer();
			}
			System.out.println("Arquivo removido com sucesso!");
		}
		
	}
	
	public void printArchive(String archiveName) {
		//busca o primeiro bloco do arquivo e imprime os caracteres um a um
		Archive archive = directoryTable.searchArchive(archiveName);
		if(archive == null) {
			System.out.println("Arquivo não encontrado.");
		}
		else {
			short nextPointer = archive.getLocation();
			while(nextPointer != -1) {
				System.out.print(blocks[nextPointer].getData());
				nextPointer = blocks[nextPointer].getPointer();
			}
			System.out.println();
		}

	}
		
	public void printBlocks() {
		for(int blockIndex = 0; blockIndex < blocks.length; blockIndex++) {
			System.out.println("Bloco "+blockIndex+": Valor: "+blocks[blockIndex].getData()+"; Ponteiro: "+ blocks[blockIndex].getPointer());
		}
	}
	public void printEmptyBlocks() {
		int nextEmptyPointer = getFirstEmptyPointer();
		System.out.println("Blocos vazios:");
		while(nextEmptyPointer != -1) {
			System.out.print(nextEmptyPointer+"/");
			nextEmptyPointer = blocks[nextEmptyPointer].getPointer();
		}
		System.out.println();
	}
	public void printDirectoryTable() {
		System.out.println("Tabela de Diretório:");
		for(Archive archive : directoryTable.getArchiveList()) {
			System.out.println("Nome: "+archive.getName()+"/ Localização: "+archive.getLocation());
		}
	}
}
