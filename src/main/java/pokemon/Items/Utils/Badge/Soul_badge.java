package pokemon.Items.Utils.Badge;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Soul_badge extends Item implements CustomItem {

    public Soul_badge() {

        super("pokemon:soul_badge");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Badge Soul").texture("soul_badge").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}
