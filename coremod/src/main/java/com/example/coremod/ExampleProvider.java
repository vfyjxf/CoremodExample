package com.example.coremod;

import net.neoforged.neoforgespi.transformation.ClassProcessorProvider;
import net.neoforged.neoforgespi.transformation.ProcessorName;
import net.neoforged.neoforgespi.transformation.SimpleClassProcessor;
import net.neoforged.neoforgespi.transformation.SimpleTransformationContext;
import org.objectweb.asm.tree.ClassNode;

import java.util.Set;

public class ExampleProvider implements ClassProcessorProvider {
    @Override
    public void createProcessors(Context context, Collector collector) {
        collector.add(new SimpleClassProcessor() {
            @Override
            public void transform(ClassNode input, SimpleTransformationContext context) {

            }

            @Override
            public Set<Target> targets() {
                return Set.of();
            }

            @Override
            public ProcessorName name() {
                return new ProcessorName("example","by_provider");
            }
        });
    }
}
