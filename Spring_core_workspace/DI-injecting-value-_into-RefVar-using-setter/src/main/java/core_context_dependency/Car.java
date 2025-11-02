package core_context_dependency;
public class Car {
	private Engine engine;
	
	public void start() {
		System.out.println("Car is Starting...");
		engine.run();
	}

	public Engine getEngine() {
		return engine;
	}

	public void setEngine(Engine engine) {
		this.engine = engine;
	}
}
