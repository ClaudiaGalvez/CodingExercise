import java.io.File;
import java.util.stream.Stream;

public class Main {
	
	private static final boolean useOptimized = true;

    public static void main(String[] args) {
		
		//STAGE 1 (WITHOUT OPTIMIZATION)
/*		System.out.println("Running in-memory version (Stage 1):");
		
		resetFile();
		System.out.println("Test case 1:");
		Stream<String> input = Stream.of("b","a","c","c","e","a","c","d","c","d");
		DuplicateFinder.findDuplicates(input).forEach(System.out::println);
		
		resetFile();
		System.out.println("\nTest case 2:");
        Stream<String> input2 = Stream.of("x","y","x","x","z","y","w","w");
        DuplicateFinder.findDuplicates(input2).forEach(System.out::println);
 */      
		//-------------
		
		//STAGE 2 (WITH OPTIMIZATION)
		System.out.println("Running optimized version (Stage 2):");

		resetFile();
		System.out.println("Test case 1:");
		Stream<String> input = Stream.of("b","a","c","c","e","a","c","d","c","d");
        DuplicateFinderOptimized.findDuplicates(input).forEach(System.out::println);
		
		resetFile();
		System.out.println("\nTest case 2:");
        Stream<String> input2 = Stream.of("x","y","x","x","z","y","w","w");
        DuplicateFinderOptimized.findDuplicates(input2).forEach(System.out::println);
		
		//-------------
    }

    private static void resetFile() {
        File file = new File("count.txt");
        if (file.exists()) file.delete();
    }
}