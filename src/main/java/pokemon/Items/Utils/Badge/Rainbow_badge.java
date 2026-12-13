package pokemon.Items.Utils.Badge;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Rainbow_badge extends Item implements CustomItem {

    public Rainbow_badge() {

        super("pokemon:rainbow_badge");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Badge Multicolor").texture("rainbow_badge").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}
