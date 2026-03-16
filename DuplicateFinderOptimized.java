import java.io.*;
import java.io.Serializable;
import java.util.stream.Stream;

public class DuplicateFinderOptimized {

	public static <T extends Serializable> Stream<T> findDuplicates(Stream<T> stream) {

		File file = new File("count.txt");

		return stream.filter ( item -> {
		try{
			int count = 0;
			//read the  file to check how many times this element
			//has already appeared in previous entries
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

	public static void main(String[] args){
		
		//Ensure the file starts empty before running the first test
		File file = new File("count.txt");
		if(file.exists()) file.delete();

		System.out.println("Test case 1:");
		Stream<String> input = Stream.of("b","a","c","c","e","a","c","d","c","d");
		findDuplicates(input).forEach(System.out::println);

		if(file.exists()) file.delete();
	
		System.out.println("\nTest case 2:");
		Stream<String> input2 = Stream.of("x","y","x","x","z","y","w","w");
		findDuplicates(input2).forEach(System.out::println);
	}
}
