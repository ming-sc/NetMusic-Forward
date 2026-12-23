package com.github.tartaricacid.netmusic.client.init;

import com.github.tartaricacid.netmusic.NetMusic;
import com.github.tartaricacid.netmusic.client.gui.CDBurnerMenuScreen;
import com.github.tartaricacid.netmusic.client.gui.ComputerMenuScreen;
import com.github.tartaricacid.netmusic.init.InitContainer;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

public class InitContainerGui {
    public final static DependentDeferredRegister.MenuScreen MENU_SCREEN = DependentDeferredRegister.createMenuScreens(NetMusic.MOD_ID);

    static {
        MENU_SCREEN.registerScreen(InitContainer.CD_BURNER_CONTAINER, CDBurnerMenuScreen::new);
        MENU_SCREEN.registerScreen(InitContainer.COMPUTER_CONTAINER, ComputerMenuScreen::new);
    }
}
