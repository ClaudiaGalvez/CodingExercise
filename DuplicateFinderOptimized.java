import java.io.*;
import java.io.Serializable;
import java.util.stream.Stream;

public class DuplicateFinderOptimized {

	private static final boolean useOptimized = true;
	
	public static <T extends Serializable> Stream<T> findDuplicates(Stream<T> stream) {

		File file = new File("count.txt");

		return stream.filter ( item -> {
		try{
			int count = 0;
			
			//read the  file to check how many times this element
			//has alredy appeared in previous entries
			if(file.exists()){
				BufferedReader reader = new BufferedReader(new FileReader(file));
				String line;
				while ((line=reader.readLine())!=null){
					if(line.equals(item.toString())){
						count++;
					}
				}
				reader.close();
			}
			//Store the current appearance of the element in the file 
			BufferedWriter writer = new BufferedWriter(new FileWriter(file,true));
			writer.write(item.toString());
			writer.newLine();
			writer.close();

			//filter condition: return true only when the element appears
			//for the second time
			return count == 1;
		}

		catch(IOException e){
			throw new RuntimeException(e);
		}
		});
	}

}
