package velrondevs.endersolutions.lib.model.pipeline;

@FunctionalInterface
public interface IPipelineElementFactory<T extends IPipelineConsumer> {

    T create();
}
