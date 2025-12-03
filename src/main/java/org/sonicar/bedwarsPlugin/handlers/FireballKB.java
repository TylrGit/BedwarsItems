package org.sonicar.bedwarsPlugin.handlers;

import org.bukkit.Bukkit;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.util.Vector;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;

public class FireballKB implements Listener {
    public FireballKB(BedwarsPlugin plugin) {
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent e) {
        if (e.getEntity() instanceof LivingEntity target) {
            Entity damager = e.getDamager();

            if (damager instanceof Fireball fireball) {
                if (target instanceof Player player) {
                    if (player.equals(fireball.getShooter())) {
                        e.setDamage(0);
                    }
                }
            } else if (!(damager instanceof TNTPrimed)) {
                return;
            }

            e.setDamage(e.getDamage() / 2.5);

            Vector knockback = target.getLocation().toVector()
                    .subtract(damager.getLocation().toVector())
                    .normalize()
                    .multiply(1.5);
            target.setVelocity(knockback);
        }

    }
}
