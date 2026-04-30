/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimpleRestMapData;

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
	
        public Person() {
		
	}
	public Person(String name, String about, int birthYear, String password) {
		this.name = name;
		this.about = about;
		this.birthYear = birthYear;
		this.password = password;
	}
        public Person(String name) {
		this.name = name;
//		this.about = about;
//		this.birthYear = birthYear;
//		this.password = password;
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
		return password;
	}
        
        public void setPassword(String password) {
		this.password = password;
	}

        public String getFavoriteColor(){
		return favoriteColor;
	}
        
        public void setFavoriteColor(String favoriteColor) {
		this.favoriteColor = favoriteColor;
	}
    
        
}


