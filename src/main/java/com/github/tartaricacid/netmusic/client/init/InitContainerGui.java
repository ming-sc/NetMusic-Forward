package com.github.tartaricacid.netmusic.client.init;

import com.github.tartaricacid.netmusic.NetMusic;
import com.github.tartaricacid.netmusic.client.gui.CDBurnerMenuScreen;
import com.github.tartaricacid.netmusic.client.gui.ComputerMenuScreen;
import com.github.tartaricacid.netmusic.init.InitContainer;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;

public class InitContainerGui {
    public final static DeferredClientRegister.MenuScreen MENU_SCREEN = new DeferredClientRegister.MenuScreen(NetMusic.MOD_ID);

    static {
        MENU_SCREEN.registerScreen(InitContainer.CD_BURNER_CONTAINER, CDBurnerMenuScreen::new);
        MENU_SCREEN.registerScreen(InitContainer.COMPUTER_CONTAINER, ComputerMenuScreen::new);
    }
}
