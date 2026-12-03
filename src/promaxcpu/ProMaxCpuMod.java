package promaxcpu;


import mindustry.mod.Mod;
import mindustry.world.blocks.logic.LogicBlock;
import mindustry.content.Items;
import mindustry.type.Category;
import static mindustry.type.ItemStack.with;
import static mindustry.content.TechTree.nodeRoot; // 静态导入 nodeRoot

public class ProMaxCpuMod extends Mod {
    
    public static LogicBlock superLogicProcessor;

    @Override
    public void loadContent() {
        superLogicProcessor = new LogicBlock("super-logic-processor") {{
            localizedName = "超级逻辑处理器";
            description = "一个处理速度极快、链接范围极广且无需电力的逻辑方块。";
            health = 2000;
            size = 1;
            category = Category.logic;

            instructionsPerTick = 128;
            range = 1024f;
            maxInstructionsPerTick = 40;
            buildTime = 120f;
            alwaysUnlocked = true; // 设为默认解锁

            requirements(Category.logic, with(Items.silicon, 1000));
        }};

        // 在方块创建之后，单独设置科技树根节点
        // 参数1：科技树的内部名称（用于战役选择界面的标识）
        // 参数2：根节点的内容（你的方块）
        // 参数3：子节点回调（Lambda表达式，这里留空）
        nodeRoot("promaxcpu", superLogicProcessor, () -> {});
    }
}