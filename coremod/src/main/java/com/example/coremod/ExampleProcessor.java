package com.example.coremod;

import net.neoforged.neoforgespi.transformation.ClassProcessor;
import net.neoforged.neoforgespi.transformation.ProcessorName;

public class ExampleProcessor implements ClassProcessor {

    public static final ProcessorName name = new ProcessorName("example", "processor");

    @Override
    public ProcessorName name() {
        return name;
    }

    @Override
    public boolean handlesClass(SelectionContext context) {
        return true;
    }

    @Override
    public ComputeFlags processClass(TransformationContext context) {
        return ComputeFlags.COMPUTE_MAXS;
    }
}
