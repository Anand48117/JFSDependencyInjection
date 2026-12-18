package com.boot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Developer {
	@Autowired
	private Computer computer;
	public void startCoding() {
		computer.code();
	}
}
