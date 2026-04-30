/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rolpmarjcplus.pijonclientappjsf.entity;

import java.io.Serializable;
import javax.persistence.Entity;

/**
 *
 * @author rolan
 */

public class Person {
	private String name;
	private String about;
	private int birthYear;
        private String password;
	private String favoriteColor;
        
	public Person(String name, String about, int birthYear, String password) {
		this.name = name;
		this.about = about;
		this.birthYear = birthYear;
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public String getAbout() {
		return about;
	}
        
        public void setAbout(String about) {
		this.about = about;
	}

	public int getBirthYear() {
		return birthYear;
	}
        
        public void setBirthYear(int birthYear) {
		this.birthYear = birthYear;
	}
        
        public String getPassword(){
		return this.password;
	}
        
        public void setPassword(String password) {
		this.password = password;
	}

        public String getFavoriteColor(){
		return this.favoriteColor;
	}
        
        public void setFavoriteColor(String favoriteColor) {
		this.favoriteColor = favoriteColor;
	}
        
}


