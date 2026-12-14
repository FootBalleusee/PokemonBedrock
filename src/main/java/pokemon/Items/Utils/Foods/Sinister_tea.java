package pokemon.Items.Utils.Foods;

import org.powernukkitx.item.Item;
import org.powernukkitx.item.ItemFood;
import org.powernukkitx.item.customitem.CustomItem;
import org.powernukkitx.item.customitem.CustomItemDefinition;
import org.powernukkitx.item.customitem.data.CreativeCategory;


public class Sinister_tea extends ItemFood implements CustomItem {

    public Sinister_tea() {

        super("pokemon:Sinister_tea");
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this).name("thé sinistre").texture("sinistertea").creativeCategory(CreativeCategory.EQUIPMENT).maxStackSize(64).build();
    }

    @Override
    public int getFoodRestore() {
        return 4;
    }


}
