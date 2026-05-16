package com.robertx22.library_of_exile.main;

import com.robertx22.library_of_exile.components.PlayerCapabilities;
import com.robertx22.library_of_exile.components.PlayerDataCapability;

public class Capabilities {

    public static void reg() {
        PlayerCapabilities.register(PlayerDataCapability.INSTANCE, new PlayerDataCapability(null));
    }

}
