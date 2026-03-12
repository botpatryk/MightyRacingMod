package com.mightyracing;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtFloat;
import net.minecraft.nbt.NbtList;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;

public class MightyDifferences {
    private static final int SIDEBAR_SLOT = 1;
    public static void setRaceboardSidebar(Scoreboard scoreboard){
        ScoreboardObjective raceboard = scoreboard.getNullableObjective("MRM_raceboard");
        scoreboard.setObjectiveSlot(net.minecraft.scoreboard.ScoreboardDisplaySlot.SIDEBAR, raceboard);
    }
    public static void resetSlotSidebar(Scoreboard scoreboard){
        scoreboard.setObjectiveSlot(net.minecraft.scoreboard.ScoreboardDisplaySlot.SIDEBAR, null);
    }
    public static void addObjectiveRaceboard(Scoreboard scoreboard){
        scoreboard.addObjective("MRM_raceboard", net.minecraft.scoreboard.ScoreboardCriterion.DUMMY, Text.literal("MRM_raceboard"), net.minecraft.scoreboard.ScoreboardCriterion.RenderType.INTEGER, true, null);
    }
    public static void raceboardResetPlayer(String raceboardname, Scoreboard scoreboard){
        ScoreboardObjective raceboard = scoreboard.getNullableObjective("MRM_raceboard");
        scoreboard.removeScore(ScoreHolder.fromName(raceboardname), raceboard);
    }
    public static int raceboardGetPlayer(String raceboardname, Scoreboard scoreboard){
        ScoreboardObjective raceboard = scoreboard.getNullableObjective("MRM_raceboard");
        return scoreboard.getOrCreateScore(ScoreHolder.fromName(raceboardname), raceboard).getScore();
    }
    public static void raceboardSetPlayer(String raceboardname, Scoreboard scoreboard, int score){
        ScoreboardObjective raceboard = scoreboard.getNullableObjective("MRM_raceboard");
        scoreboard.getOrCreateScore(ScoreHolder.fromName(raceboardname), raceboard).setScore(score);
    }
    public static Entity getEntity(ServerWorld world, double xPos, double yPos, double zPos, float scalex, float scaley, float rotationV, float rotationH, int color){
        NbtCompound nbt = new NbtCompound();
        nbt.putString("id", "minecraft:text_display");
        NbtCompound transformation = new NbtCompound();
        transformation.put("left_rotation", floatList(0f, 0f, 0f, 1f));
        transformation.put("right_rotation", floatList(0f, 0f, 0f, 1f));
        transformation.put("scale", floatList(scalex * 40f / 6f, scaley * 40f / 11f, 1f));
        transformation.put("translation", floatList(scalex * 5f / 12f, 0f, 0f));
        nbt.put("transformation", transformation);
        nbt.putString("alignment", "center");
        nbt.put("Rotation", floatList(rotationV, rotationH));
        nbt.putInt("background", color);
        nbt.putBoolean("see_through", true);
        nbt.putString("text","{\"text\":\"\u00A0\"}");
        return EntityType.loadEntityWithPassengers(nbt, world, net.minecraft.entity.SpawnReason.COMMAND, lentity -> {
            lentity.refreshPositionAfterTeleport(xPos, yPos, zPos);
            return lentity;
        });
    }
    private static NbtList floatList(float... values) {
        NbtList list = new NbtList();
        for (float value : values) {
            list.add(NbtFloat.of(value));
        }
        return list;
    }
}
