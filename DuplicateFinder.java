import java.io.Serializable;
import java.util.*;
import java.util.stream.*;

public class DuplicateFinder{

	private static final boolean useOptimized = false;
	
	public  static <T extends Serializable> Stream<T> findDuplicates(Stream<T> stream){
		
		List<T> items = stream.toList();

		Map<T, Integer> count = new HashMap<>();
		
		//first count number of times each item appears
		for(T item: items){
			count.put(item, count.getOrDefault(item,0)+1);
		}

		//store duplicated in result
		List<T> result = new ArrayList<>();

		for(Map.Entry<T,Integer> entry : count.entrySet()){
			if(entry.getValue() > 1){
				result.add(entry.getKey());
			}
		}
		//return result as asked (Stream)
		return result.stream();
	}

}
