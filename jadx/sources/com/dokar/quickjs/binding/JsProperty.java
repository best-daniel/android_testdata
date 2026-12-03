package com.dokar.quickjs.binding;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class JsProperty {
    private final boolean configurable;
    private final boolean enumerable;
    private final String name;
    private final boolean writable;

    public JsProperty(String str, boolean z, boolean z2, boolean z3) {
        str.getClass();
        this.name = str;
        this.configurable = z;
        this.writable = z2;
        this.enumerable = z3;
    }

    public final boolean getConfigurable() {
        return this.configurable;
    }

    public final boolean getEnumerable() {
        return this.enumerable;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getWritable() {
        return this.writable;
    }
}
