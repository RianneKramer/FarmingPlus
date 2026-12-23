package com.enphia.farmingplus.components;

import com.enphia.farmingplus.FarmingPlus;
import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import java.util.function.UnaryOperator;

public class ModComponents {
	public static final ComponentType<Integer> WATER_LEVEL = register("water_level", builder -> builder.codec(Codec.INT).packetCodec(PacketCodecs.VAR_INT));

	private static <T>ComponentType<T> register(String name, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
		return Registry.register(Registries.DATA_COMPONENT_TYPE, FarmingPlus.id(name), builderOperator.apply(ComponentType.builder()).build());
	}

	public static void initialize() {

	}
}
