package com.dokar.quickjs.binding;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class JsFunction {
    private final boolean isAsync;
    private final String name;

    public JsFunction(String str, boolean z) {
        str.getClass();
        this.name = str;
        this.isAsync = z;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isAsync() {
        return this.isAsync;
    }
}
