package pokemon.Items.Utils.Badge;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Rising_badge extends Item implements CustomItem {

    public Rising_badge() {
        super("pokemon:rinsing_badge");
    }


    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("Badge de Lever").texture("rinsing_badge").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }





}
