package com.pickle.client.interpreter.bundle;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DefinitionBundleStore$LoadFailure extends Exception {
    public final boolean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefinitionBundleStore$LoadFailure(String str, boolean z) {
        super(str);
        str.getClass();
        this.a = z;
    }
}
