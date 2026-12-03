package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class NoActivityProvided extends StytchSDKError {
    public static final int $stable = 0;
    public static final NoActivityProvided INSTANCE = new NoActivityProvided();

    private NoActivityProvided() {
        super("You must supply a receiver activity before calling this method", null, 2, null);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof NoActivityProvided);
    }

    public int hashCode() {
        return -299345753;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "NoActivityProvided";
    }
}
