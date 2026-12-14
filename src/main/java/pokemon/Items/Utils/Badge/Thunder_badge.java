package pokemon.Items.Utils.Badge;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Thunder_badge extends Item implements CustomItem {

    public Thunder_badge() {

        super("pokemon:thunder_badge");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Badge electrique").texture("thunder_badge").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}
