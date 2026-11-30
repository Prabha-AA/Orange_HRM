package org.practice;

public class Retry {
	
	int fail=0;
	int limit=5;
	public boolean status() {
	if(fail<limit) {
		fail++;
		
	}
	return true;
	

}}
