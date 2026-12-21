package com.enphia.farmingplus.items;

import net.minecraft.component.type.FoodComponent;

public class ModFoodComponents {
	public static final FoodComponent BASE_FOOD = new FoodComponent.Builder().nutrition(2).saturationModifier(0.2f).build();
	public static final FoodComponent TOMATO_SOUP = new FoodComponent.Builder().nutrition(6).saturationModifier(0.6f).build();
}
