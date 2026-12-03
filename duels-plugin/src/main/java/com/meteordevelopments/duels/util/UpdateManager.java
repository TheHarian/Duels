package com.meteordevelopments.duels.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

import com.meteordevelopments.duels.DuelsPlugin;
import lombok.Getter;

@SuppressWarnings("all")
public class UpdateManager {
    private DuelsPlugin main;
    private URL spigotUrl;
    private boolean updateIsAvailable = false;
    private String currentVersion;
    @Getter
    private String latestVersion;

    public UpdateManager(DuelsPlugin main) {
        this.main = main;
    }

    public void checkForUpdate() {
        // Check for the latest version from Spigot
        if (this.spigotUrl == null) {
            try {
                this.spigotUrl = new URL("https://version.itzadarsh-kushwaha.workers.dev/legacy/update.php");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        URLConnection spigotConnection = null;

        try {
            spigotConnection = this.spigotUrl.openConnection();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            this.latestVersion = (new BufferedReader(new InputStreamReader(spigotConnection.getInputStream()))).readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (this.latestVersion != null && !this.getCurrentVersion().equals(this.latestVersion)) {
            this.setLatestVersion(this.latestVersion);
            this.setUpdateAvailability(true);
        }
    }

    public boolean updateIsAvailable() {
        return this.updateIsAvailable;
    }

    public void setUpdateAvailability(boolean availability) {
        this.updateIsAvailable = availability;
    }

    public String getCurrentVersion() {
        if (this.currentVersion == null) {
            this.currentVersion = this.main.getDescription().getVersion();
        }
        return this.currentVersion;
    }

    private void setLatestVersion(String latestVersion) {
        this.latestVersion = latestVersion;
    }
}