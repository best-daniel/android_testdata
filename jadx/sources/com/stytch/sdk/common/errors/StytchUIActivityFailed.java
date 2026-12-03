package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchUIActivityFailed extends StytchUIError {
    public static final int $stable = 0;
    private final int code;

    public StytchUIActivityFailed(int i) {
        super(oe9.j(i, "Activity failed with resultCode = "), null, 2, null);
        this.code = i;
    }

    public static /* synthetic */ StytchUIActivityFailed copy$default(StytchUIActivityFailed stytchUIActivityFailed, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = stytchUIActivityFailed.code;
        }
        return stytchUIActivityFailed.copy(i);
    }

    public final int component1() {
        return this.code;
    }

    public final StytchUIActivityFailed copy(int i) {
        return new StytchUIActivityFailed(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchUIActivityFailed) && this.code == ((StytchUIActivityFailed) obj).code;
    }

    public final int getCode() {
        return this.code;
    }

    public int hashCode() {
        return Integer.hashCode(this.code);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return qq6.f(this.code, "StytchUIActivityFailed(code=", ")");
    }
}
