package com.gammamod;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class GammaConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_DIR = new File(FabricLoader.getInstance().getConfigDir().toFile(), "gammamod");
    private static final File CONFIG_FILE = new File(CONFIG_DIR, "config.json");
    
    private boolean gammaEnabled;
    private double savedGamma;
    
    public GammaConfig() {
        this.gammaEnabled = false;
        this.savedGamma = 1.0;
        load();
    }
    
    public void load() {
        if (!CONFIG_DIR.exists()) {
            CONFIG_DIR.mkdirs();
        }
        
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE, StandardCharsets.UTF_8)) {
                GammaConfig config = GSON.fromJson(reader, GammaConfig.class);
                if (config != null) {
                    this.gammaEnabled = config.gammaEnabled;
                    this.savedGamma = config.savedGamma;
                }
            } catch (Exception e) {
                // Если файл повреждён, удаляем его и создаём новый
                System.err.println("Failed to load Gamma Mod config, creating new one: " + e.getMessage());
                CONFIG_FILE.delete();
                save();
            }
        } else {
            save();
        }
    }
    
    public void save() {
        try {
            if (!CONFIG_DIR.exists()) {
                CONFIG_DIR.mkdirs();
            }
            
            try (FileWriter writer = new FileWriter(CONFIG_FILE, StandardCharsets.UTF_8)) {
                GSON.toJson(this, writer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public boolean isGammaEnabled() {
        return gammaEnabled;
    }
    
    public void setGammaEnabled(boolean enabled) {
        this.gammaEnabled = enabled;
        save();
    }
    
    public double getSavedGamma() {
        return savedGamma;
    }
    
    public void setSavedGamma(double gamma) {
        this.savedGamma = gamma;
        save();
    }
}
