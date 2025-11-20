package aux_memory;

// um bloco do disco, que consiste nos dados armazenados (caractere) e um ponteiro
public class Block {
	private char data; 
	private short pointer;
	
	public Block(char data, short pointer) {
		this.setData(data);
		this.setPointer(pointer);
	}

	public char getData() {
		return data;
	}

	public void setData(char data) {
		this.data = data;
	}
	
	public short getPointer() {
		return pointer;
	}

	public void setPointer(short pointer) {
		this.pointer = pointer;
	}


}