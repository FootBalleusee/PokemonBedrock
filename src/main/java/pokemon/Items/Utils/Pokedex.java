package pokemon.Items.Utils;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Pokedex extends Item implements CustomItem {

    public Pokedex() {

        super("pokemon:pokedex");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Pokedex").texture("pokedex").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}
