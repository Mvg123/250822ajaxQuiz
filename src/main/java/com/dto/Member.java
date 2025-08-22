package com.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Member {
	private String id;
	private String pw;
	private String name;
	@Override
	public String toString() {
		return "{id=" + id + ", pw=" + pw + ", name=" + name + "]";
	}
	
	
}
