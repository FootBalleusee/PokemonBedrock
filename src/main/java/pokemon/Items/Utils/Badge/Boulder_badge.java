package pokemon.Items.Utils.Badge;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Boulder_badge extends Item implements CustomItem {

    public Boulder_badge() {

        super("pokemon:boulder_badge");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Badge Roche").texture("boulder_badge").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}