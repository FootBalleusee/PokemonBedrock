package pokemon.Items.Utils.Badge;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Marsh_badge extends Item implements CustomItem {

    public Marsh_badge() {

        super("pokemon:marsh_badge");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Badge Marais").texture("marsh_badge").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}