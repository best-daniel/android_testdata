package com.stytch.sdk.common;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ConfigurationAnalyticsEvent {
    public static final int $stable = 0;
    private final long duration;
    private final ConfigurationStep step;

    public ConfigurationAnalyticsEvent(ConfigurationStep configurationStep, long j) {
        configurationStep.getClass();
        this.step = configurationStep;
        this.duration = j;
    }

    public static /* synthetic */ ConfigurationAnalyticsEvent copy$default(ConfigurationAnalyticsEvent configurationAnalyticsEvent, ConfigurationStep configurationStep, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            configurationStep = configurationAnalyticsEvent.step;
        }
        if ((i & 2) != 0) {
            j = configurationAnalyticsEvent.duration;
        }
        return configurationAnalyticsEvent.copy(configurationStep, j);
    }

    public final ConfigurationStep component1() {
        return this.step;
    }

    public final long component2() {
        return this.duration;
    }

    public final ConfigurationAnalyticsEvent copy(ConfigurationStep configurationStep, long j) {
        configurationStep.getClass();
        return new ConfigurationAnalyticsEvent(configurationStep, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigurationAnalyticsEvent)) {
            return false;
        }
        ConfigurationAnalyticsEvent configurationAnalyticsEvent = (ConfigurationAnalyticsEvent) obj;
        return this.step == configurationAnalyticsEvent.step && this.duration == configurationAnalyticsEvent.duration;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final ConfigurationStep getStep() {
        return this.step;
    }

    public int hashCode() {
        return Long.hashCode(this.duration) + (this.step.hashCode() * 31);
    }

    public String toString() {
        return "ConfigurationAnalyticsEvent(step=" + this.step + ", duration=" + this.duration + ")";
    }
}
