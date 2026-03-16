import java.io.*;
import java.io.Serializable;
import java.util.stream.Stream;

public class DuplicateFinderOptimized {

	public static <T extends Serializable> Stream<T> findDuplicates(Stream<T> stream) {

		File file = new File("count.txt");

		return stream.filter ( item -> {
		try{
			int count = 0;
			//read the  file to check how many times it appears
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
			//Store every appareance 
			BufferedWriter writer = new BufferedWriter(new FileWriter(file,true));
			writer.write(item.toString());
			writer.newLine();
			writer.close();

			//filter condition if appears more than once
			return count == 1;
		}

		catch(IOException e){
			throw new RuntimeException(e);
		}
		});
	}

	public static void main(String[] args){
		
		Stream<String> input = Stream.of("b","a","c","c","e","a","c","d","c","d");
		findDuplicates(input).forEach(System.out::println);
	}
}
