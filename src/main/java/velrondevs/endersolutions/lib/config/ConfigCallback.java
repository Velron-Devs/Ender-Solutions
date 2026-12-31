package velrondevs.endersolutions.lib.config;

public interface ConfigCallback<T extends ConfigTag> {

    void onSync(T tag, Reason reason);

    enum Reason {
        MANUAL,
        SYNC,
        ROLLBACK,
    }
}
