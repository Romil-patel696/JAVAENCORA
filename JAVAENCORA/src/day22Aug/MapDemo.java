package day22Aug;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class MapDemo {
	public static void main(String[] args) {
		//Map<String,String> hm=new HashMap<>();
		Map<Employees,String> hm=new TreeMap<>((o1,o2)->o2.compareTo(o1));
		hm.put(new Employees("ramu",30), "ramu");
		hm.put(new Employees("somu",20), "somu");
		hm.put(new Employees("anand",40), "anand");
		hm.put(new Employees("anand",30), "anand");
		System.out.println(hm);
		
		//System.out.println(hm.get("a0"));
		
		Set<Map.Entry<Employees, String>> s=hm.entrySet();
		
		Iterator<Map.Entry<Employees,String>> iter=s.iterator();
		
		while(iter.hasNext()) {
			Map.Entry<Employees,String> me=iter.next();
			System.out.println(me.getKey()+":"+me.getValue());
		}
	}
}