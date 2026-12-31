package velrondevs.endersolutions.lib.quack.sort;

import java.util.Set;

public final class CyclePresentException extends IllegalArgumentException {

    private final Set<Set<?>> cycles;

    CyclePresentException(Set<Set<?>> cycles) {
        this.cycles = cycles;
    }

    @SuppressWarnings ("unchecked")
    public <T> Set<Set<T>> getCycles() {
        return (Set<Set<T>>) (Set<?>) cycles;
    }
}
