package vn.gpro.client.module;

import vn.gpro.client.config.GproConfig;

public final class GproModule {
    private final String id;
    private final String name;
    private final String description;
    private boolean enabled;

    public GproModule(String id, String name, String description, boolean defaultEnabled) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.enabled = GproConfig.getBoolean("module." + id, defaultEnabled);
    }

    public String id() { return id; }
    public String name() { return name; }
    public String description() { return description; }
    public boolean enabled() { return enabled; }

    public void toggle() {
        enabled = !enabled;
        GproConfig.setBoolean("module." + id, enabled);
    }
}
