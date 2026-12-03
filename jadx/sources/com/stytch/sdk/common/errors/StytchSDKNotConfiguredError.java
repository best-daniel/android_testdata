package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchSDKNotConfiguredError extends StytchSDKError {
    public static final int $stable = 0;
    private final String clientName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchSDKNotConfiguredError(String str) {
        super(str + " not configured. You must call `" + str + ".configure(...)` before using any functionality of the SDK.", null, 2, null);
        str.getClass();
        this.clientName = str;
    }

    public static /* synthetic */ StytchSDKNotConfiguredError copy$default(StytchSDKNotConfiguredError stytchSDKNotConfiguredError, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stytchSDKNotConfiguredError.clientName;
        }
        return stytchSDKNotConfiguredError.copy(str);
    }

    public final String component1() {
        return this.clientName;
    }

    public final StytchSDKNotConfiguredError copy(String str) {
        str.getClass();
        return new StytchSDKNotConfiguredError(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchSDKNotConfiguredError) && rg6.d(this.clientName, ((StytchSDKNotConfiguredError) obj).clientName);
    }

    public final String getClientName() {
        return this.clientName;
    }

    public int hashCode() {
        return this.clientName.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return oe9.m("StytchSDKNotConfiguredError(clientName=", this.clientName, ")");
    }
}
