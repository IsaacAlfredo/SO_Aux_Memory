package aux_memory;
import java.util.ArrayList;
import java.util.List;

//a tabela de diretorios, utilizando ArrayList para representá-la
public class DirectoryTable {
	private List<Archive> archiveList = new ArrayList<>();
	
	
	public Archive searchArchive(String name) {
		for (Archive archive : archiveList) {
            if (archive.getName().equalsIgnoreCase(name)) {
                return archive;
            }
        }
        return null;
	}
	
	public void addArchive(String name, short location) {
		Archive archive = new Archive(name, location);
		archiveList.add(archive);
	}
	
	public void removeArchive(Archive archive) {
		archiveList.remove(archive);

	}
	public List<Archive> getArchiveList(){
		return this.archiveList;
	}
	

}
