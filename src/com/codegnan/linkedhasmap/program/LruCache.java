package com.codegnan.linkedhasmap.program;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class LruCache<k,v> extends LinkedHashMap<k,v> {
	
	private int capacity;
	
	

	

	public LruCache(int capacity) {
		super(capacity,0.75f,true);
		this.capacity = capacity;
	}

	


	@Override
	protected boolean removeEldestEntry(Entry<k, v> eldest) {
		return size()>capacity;
	}




	public static void main(String[] args) {
		LruCache<String, Integer> studentMap = new LruCache<>(3);
		studentMap.put("mohammed", 99);
		studentMap.put("ahmed", 98);
		studentMap.put("king", 100);
		studentMap.put("r",69);
		
		studentMap.get("r");
		
		System.out.println(studentMap);

	}

}
