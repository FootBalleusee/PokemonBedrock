package pokemon.Items.Utils.Badge;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Volcano_badge extends Item implements CustomItem {

    public Volcano_badge() {

        super("pokemon:volcano_badge");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Badge Volcanique").texture("volcano_badge").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}
