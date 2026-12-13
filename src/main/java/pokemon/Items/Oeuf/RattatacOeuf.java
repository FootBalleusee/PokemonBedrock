package pokemon.Items.Oeuf;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class RattatacOeuf extends Item implements CustomItem {

    public RattatacOeuf() {

        super("pokemon:rattatac_egg");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Oeuf de Rattatac").texture("rattatac_egg").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}
