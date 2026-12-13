package pokemon.Items.Oeuf;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class RattataOeuf extends Item implements CustomItem {

    public RattataOeuf() {

        super("pokemon:rattata_egg");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Oeuf de Rattata").texture("rattata_egg").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}
