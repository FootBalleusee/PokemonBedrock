package pokemon.Items.Utils.Badge;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Cascade_badge extends Item implements CustomItem {

    public Cascade_badge() {

        super("pokemon:cascade_badge");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Badge de la cascade").texture("cascade_badge").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }
}