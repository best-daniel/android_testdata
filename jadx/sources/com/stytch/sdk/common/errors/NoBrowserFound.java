package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class NoBrowserFound extends StytchSDKError {
    public static final int $stable = 0;
    public static final NoBrowserFound INSTANCE = new NoBrowserFound();

    private NoBrowserFound() {
        super("No supported browser was found on this device", null, 2, null);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof NoBrowserFound);
    }

    public int hashCode() {
        return 1723417167;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "NoBrowserFound";
    }
}
