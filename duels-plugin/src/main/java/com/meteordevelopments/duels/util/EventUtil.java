package com.meteordevelopments.duels.util;

import com.meteordevelopments.duels.listeners.ExplosionOwnershipListener;
import org.bukkit.Bukkit;
import org.bukkit.entity.*;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public final class EventUtil {

    private EventUtil() {
    }

    public static Player getDamager(final EntityDamageByEntityEvent event) {
        final Entity damager = event.getDamager();

        if (damager instanceof Player player) {
            return player;
        }

        if (damager instanceof Projectile projectile && projectile.getShooter() instanceof Player shooter) {
            return shooter;
        }

        if (damager instanceof TNTPrimed tnt && tnt.getSource() instanceof Player source) {
            return source;
        }

        if (damager instanceof EnderCrystal crystal) {
            final java.util.UUID owner = ExplosionOwnershipListener.getCrystalOwner(crystal);
            if (owner != null) {
                return Bukkit.getPlayer(owner);
            }
        }

        if (damager instanceof ExplosiveMinecart minecart) {
            final java.util.UUID owner = ExplosionOwnershipListener.getTntMinecartOwner(minecart);
            if (owner != null) {
                return Bukkit.getPlayer(owner);
            }
        }

        return null;
    }
}
