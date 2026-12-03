package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class NoURIFound extends StytchSDKError {
    public static final int $stable = 0;
    public static final NoURIFound INSTANCE = new NoURIFound();

    private NoURIFound() {
        super("No OAuth URI could be found in the bundle", null, 2, null);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof NoURIFound);
    }

    public int hashCode() {
        return -650000117;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "NoURIFound";
    }
}
