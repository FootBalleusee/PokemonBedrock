package pokemon;

import org.powernukkitx.plugin.PluginBase;
import org.powernukkitx.registry.RegisterException;
import org.powernukkitx.registry.Registries;
import pokemon.Items.Oeuf.RattataOeuf;
import pokemon.Items.Oeuf.RattatacOeuf;
import pokemon.Items.Utils.Badge.Rainbow_badge;
import pokemon.Items.Utils.Badge.Soul_badge;
import pokemon.Items.Utils.Pokedex;

public class Main extends PluginBase {


    public void onLoad() {
        try {
            
            Registries.ITEM.registerCustomItem(this, RattatacOeuf.class);
            Registries.ITEM.registerCustomItem(this, RattataOeuf.class);
            Registries.ITEM.registerCustomItem(this, Pokedex.class);
            Registries.ITEM.registerCustomItem(this, Soul_badge.class);
            Registries.ITEM.registerCustomItem(this, Rainbow_badge.class);

            
        } catch (RegisterException e) {
            throw new RuntimeException(e);
        }


    }

    public void onEnable() {
        getServer().getLogger().info("Pokemon Activééeéeéeée");
    }

    public void onDisable() {

        getServer().getLogger().info("Pokemon desActibéeéeéeéeé");
    }



}
