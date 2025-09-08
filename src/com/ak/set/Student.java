package com.ak.set;

public class Student {

	private Integer id;
	private String name;
	private Double mark;
	private String subject;
	
	public Student() {
		
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getMark() {
		return mark;
	}
	public void setMark(Double mark) {
		this.mark = mark;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public Student(Integer id, String name, Double mark, String subject) {
		super();
		this.id = id;
		this.name = name;
		this.mark = mark;
		this.subject = subject;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", mark=" + mark + ", subject=" + subject + "]";
	}
	
	
	
	
	
	

}
