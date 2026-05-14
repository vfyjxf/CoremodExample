package com.examplemod.coremod;

import cpw.mods.modlauncher.api.ITransformer;
import net.neoforged.neoforgespi.coremod.ICoreMod;

import java.util.Collections;

public class ExampleCoremod implements ICoreMod {
    @Override
    public Iterable<? extends ITransformer<?>> getTransformers() {
        System.out.println("Coremod Hello");
        return Collections.singleton(new ExampleTransformer());
    }
}
