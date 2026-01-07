package oopsTask;

public class P2UseCountry {
	public static void main(String []args) {
		Country c1=new Country();
		Country c2=new Country();
		Country c3=new Country();
		c1.setId(1);
		c1.name="Nepal";
		c1.continent="Asia";
		c1.currency="Rupee";
		c1.population=354896;
		c1.capital="Nepal";
		c2.id=2;
		c2.name="Butan";
		c2.continent="Asia";
		c2.currency="Rupee";
		c2.population=486325;
		c2.capital="Butan";
		c3.id=3;
		c3.name="Bangladesh";
		c3.continent="Asia";
		c3.currency="Rupee";
		c3.population=78962145;
		c3.capital="Bangladesh";
		State s1=new State(12, "Karnali","nepali","Biratnagar",45678);
		State s2=new State(12, "Madhesh","nepali","Kathmandu",86335);
		State s3=new State(12, "Karnali","nepali","Janakpur",355465);
		System.out.println();
	}
		
	}
	
	
class State {
int id;
String name;
String language;
String capital;
int population;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getLanguage() {
	return language;
}
public void setLanguage(String language) {
	this.language = language;
}
public String getCapital() {
	return capital;
}
public void setCapital(String capital) {
	this.capital = capital;
}
public int getPopulation() {
	return population;
}
public void setPopulation(int population) {
	this.population = population;
}
public State(int id, String name, String language, String capital, int population) {
	super();
	this.id = id;
	this.name = name;
	this.language = language;
	this.capital = capital;
	this.population = population;
}

public String toString() {
	
	return id+name+language+capital+population;
}


}
class Country {
	
public Object setid;
int id;
String name;
String continent;
String currency;
long population;
String capital;
String []state;
public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getContinent() {
	return continent;
}
public void setContinent(String continent) {
	this.continent = continent;
}
public String getCurrency() {
	return currency;
}
public void setCurrency(String currency) {
	this.currency = currency;
}
public long getPopulation() {
	return population;
}
public void setPopulation(long population) {
	this.population = population;
}
public String getCapital() {
	return capital;
}
public void setCapital(String capital) {
	this.capital = capital;
}
public String[] getState() {
	return state;
}
public void setState(String[] state) {
	this.state = state;
}
public Country(int id, String name, String continent, String currency, long population, String capital,
		String[] state) {
	super();
	this.id = id;
	this.name = name;
	this.continent = continent;
	this.currency = currency;
	this.population = population;
	this.capital = capital;
	this.state = state;
}
public Country() {
	// TODO Auto-generated constructor stub
}
public String toString() {
return id+name+continent+currency+population+capital+state;	
}
}
