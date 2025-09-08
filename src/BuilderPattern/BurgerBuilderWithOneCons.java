package BuilderPattern;

import java.util.List;

public class BurgerBuilderWithOneCons {
	private String bun;
	private String patty;
	
	private List<String> toppins;
	private boolean hasChees;
	private String withCoke;
	
	public BurgerBuilderWithOneCons(String bun, String patty, List<String> toppins, boolean hasChee, String withCoke ) {
		this.bun = bun;
		this.patty = patty;
		this.toppins = toppins;
		this.hasChees = hasChees;
		this.withCoke = withCoke;
	}

	public static void main(String[] args) {
		BurgerBuilderWithOneCons burger = new BurgerBuilderWithOneCons("buun", "veg", null, false, "pepsi");
        System.out.println(burger);
	}

}
