package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchUIInvalidConfiguration extends StytchUIError {
    public static final int $stable = 0;
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchUIInvalidConfiguration(String str) {
        super(str, null, 2, null);
        str.getClass();
        this.message = str;
    }

    public static /* synthetic */ StytchUIInvalidConfiguration copy$default(StytchUIInvalidConfiguration stytchUIInvalidConfiguration, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stytchUIInvalidConfiguration.message;
        }
        return stytchUIInvalidConfiguration.copy(str);
    }

    public final String component1() {
        return this.message;
    }

    public final StytchUIInvalidConfiguration copy(String str) {
        str.getClass();
        return new StytchUIInvalidConfiguration(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchUIInvalidConfiguration) && rg6.d(this.message, ((StytchUIInvalidConfiguration) obj).message);
    }

    @Override // com.stytch.sdk.common.errors.StytchError, java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return this.message.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return oe9.m("StytchUIInvalidConfiguration(message=", this.message, ")");
    }
}
