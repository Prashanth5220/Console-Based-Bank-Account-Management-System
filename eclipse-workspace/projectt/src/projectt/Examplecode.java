package projectt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Examplecode {

	public static String sort(String str) {
		
		char[] chars=str.toLowerCase().toCharArray();
		Arrays.sort(chars);
		return new String(chars);
		

	}
	
	public static void main(String[] args) {
		String str="Prashanth is ni interview he si the htnahsarp hte ni";
		String[ ] words=str.split(" ");
		Map<String,List<String>> map=new HashMap<>();
		for(String word:words) {
		String sorted=sort(word);
		map.computeIfAbsent(sorted, k-> new ArrayList<>()).add(word);
		}
		for(List<String> group:map.values()) {
			if(group.size()>1) {
				System.out.println(group);
			}
		}
		 
	}

}
