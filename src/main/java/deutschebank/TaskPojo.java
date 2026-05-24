package deutschebank;

public class TaskPojo {

	private String name;
	private String memory;
	private String cpu;
	private String network;
	private String disc;

	public TaskPojo(String name, String memory, String cpu, String network, String disc) {
		super();
		this.name = name;
		this.memory = memory;
		this.cpu = cpu;
		this.network = network;
		this.disc = disc;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMemory() {
		return memory;
	}

	public void setMemory(String memory) {
		this.memory = memory;
	}

	public String getCpu() {
		return cpu;
	}

	public void setCpu(String cpu) {
		this.cpu = cpu;
	}

	public String getNetwork() {
		return network;
	}

	public void setNetwork(String network) {
		this.network = network;
	}

	public String getDisc() {
		return disc;
	}

	public void setDisc(String disc) {
		this.disc = disc;
	}

	@Override
	public String toString() {
		return "TaskPojo [name=" + name + ", memory=" + memory + ", cpu=" + cpu + ", network=" + network + ", disc="
				+ disc + "]";
	}

}
