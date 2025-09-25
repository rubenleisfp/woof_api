package com.castelaofp.woof_api.dto;

public class MarsPhotoDto {



	private String name;
	private int age;
	private String url;
	private String hobbies;
	
	public MarsPhotoDto(String name, int age, String url, String hobbies) {
		super();
		this.name = name;
		this.age = age;
		this.url = url;
		this.hobbies = hobbies;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getHobbies() {
		return hobbies;
	}
	public void setHobbies(String hobbies) {
		this.hobbies = hobbies;
	}
}
