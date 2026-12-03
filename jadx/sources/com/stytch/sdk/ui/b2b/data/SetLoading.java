package com.stytch.sdk.ui.b2b.data;

import defpackage.ih1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetLoading implements B2BUIAction {
    public static final int $stable = 0;
    private final boolean value;

    public SetLoading(boolean z) {
        this.value = z;
    }

    public static /* synthetic */ SetLoading copy$default(SetLoading setLoading, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = setLoading.value;
        }
        return setLoading.copy(z);
    }

    public final boolean component1() {
        return this.value;
    }

    public final SetLoading copy(boolean z) {
        return new SetLoading(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetLoading) && this.value == ((SetLoading) obj).value;
    }

    public final boolean getValue() {
        return this.value;
    }

    public int hashCode() {
        return Boolean.hashCode(this.value);
    }

    public String toString() {
        return ih1.j("SetLoading(value=", ")", this.value);
    }
}
