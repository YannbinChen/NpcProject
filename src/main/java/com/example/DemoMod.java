//package com.example;
//
//import net.fabricmc.api.ModInitializer;
//import net.fabricmc.fabric.api.event.lifecycle.v1.ServerPlayConnectionEvents;
//import net.minecraft.server.network.ServerPlayerEntity;
//
//public class DemoMod implements ModInitializer {
//
//    public static final String MOD_ID = "demo_mod";
//
//    @Override
//    public void onInitialize() {
//        System.out.println("[DemoMod] 初始化成功！");
//
//        // 当玩家加入游戏时触发
//        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
//            ServerPlayerEntity player = handler.player;
//
//            // 调用生成村民的方法
//            VillagerSpawner.spawnNearPlayer(player);
//
//            System.out.println("[DemoMod] 已在玩家附近生成一个村民！");
//        });
//    }
//}
