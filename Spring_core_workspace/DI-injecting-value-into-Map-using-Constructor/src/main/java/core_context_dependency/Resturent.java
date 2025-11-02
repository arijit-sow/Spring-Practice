//DI: inject Value into Map using constructor
//POJO Class
//Resturent.java
package core_context_dependency;
import java.util.Map;
public class Resturent {
	String name;
	String location;
	Map<Integer,String> dishes;
	public Resturent(String name, String location, Map<Integer, String> dishes) {
		this.name = name;
		this.location = location;
		this.dishes = dishes;
	}
	@Override
	public String toString() {
		return "Resturent [name=" + name + ", location=" + location + ", dishes=" + dishes + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Map<Integer, String> getDishes() {
		return dishes;
	}
	public void setDishes(Map<Integer, String> dishes) {
		this.dishes = dishes;
	}
}
