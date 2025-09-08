package BuilderPattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BurgerMeal {
	private final String bun;
	private final String patty;
	
	private final List<String> toppins;
	private final boolean hasChees;
	private final String withCoke;
	
	private BurgerMeal(BurgerBuilder builder) {
		this.bun = builder.bun;
		this.patty = builder.patty;
		
		this.toppins = builder.toppins;
		this.hasChees = builder.hasChees;
		this.withCoke = builder.withCoke;
		
	}
	public static class BurgerBuilder {
		private final String bun;
		private final String patty;
		
		private  List<String> toppins;
		private  boolean hasChees;
		private  String withCoke;
		
		public BurgerBuilder(String bun, String patty) {
			this.bun = bun;
			this.patty = patty;
		}
		public BurgerBuilder withToppins( List<String> toppins ) {
			this.toppins = toppins;
			return this;
		}
		public BurgerBuilder withChees(boolean hasChees) {
			this.hasChees = hasChees;
			return this;
		}
		public BurgerBuilder coke(String withCoke) {
			this.withCoke = withCoke;
			return this;
		}
		public BurgerMeal build() {
			return new BurgerMeal(this);
		}
		
			public static void main(String[] args) {
				BurgerMeal order1 =  new BurgerMeal.BurgerBuilder("bun", "veg")
						.build();
				System.out.println(order1);
				 List<String> toppins = Arrays.asList("onions", "chillis");
				BurgerMeal order2 = new BurgerMeal.BurgerBuilder("Bun", "Non-veg")
						.withChees(true)
				        .coke("pepsi")
				        .withToppins(toppins)
				        .build();
				System.out.println(order2);
			  
			}
		}
	}

