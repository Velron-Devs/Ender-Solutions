package velrondevs.endersolutions.lib.quack.util;

import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

public class LazyValue<T> implements Supplier<T> {

    private final Supplier<T> factory;
    @Nullable
    private T value;

    public LazyValue(Supplier<T> factory) {
        this.factory = factory;
    }

    @Override
    public T get() {
        if (value != null) return value;
        synchronized (this) {
            if (value != null) return value;

            value = Objects.requireNonNull(factory.get());
        }
        return Objects.requireNonNull(value);
    }

    public boolean hasValue() {
        return value != null;
    }

}
