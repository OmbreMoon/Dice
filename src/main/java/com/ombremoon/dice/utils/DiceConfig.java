package com.ombremoon.dice.utils;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class DiceConfig {
	public static class Common {
		private static final int DEFAULT_DICE_EXPIRE_TIME = 10;
		
		public final ModConfigSpec.IntValue diceExpireTime;
		
		public Common(ModConfigSpec.Builder builder) {
			builder.push("dice");
			this.diceExpireTime = builder.comment("How many seconds should the dice last before exploding?").worldRestart().defineInRange("dice expire time",
					DEFAULT_DICE_EXPIRE_TIME, 1, 60);
			builder.pop();
		}
	}
	
	public static final Common COMMON;
	public static final ModConfigSpec COMMON_SPEC;
	
	static {
		Pair<Common, ModConfigSpec> commonSpecPair = new ModConfigSpec.Builder().configure(Common::new);
		COMMON = commonSpecPair.getLeft();
		COMMON_SPEC = commonSpecPair.getRight();
	}
}
