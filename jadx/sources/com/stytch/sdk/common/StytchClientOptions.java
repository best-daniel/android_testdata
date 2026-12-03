package com.stytch.sdk.common;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.dfp.DFPType;
import defpackage.px3;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchClientOptions {
    public static final int $stable = 0;
    private final int defaultSessionDuration;
    private final DFPType dfpType;
    private final boolean enableAutomaticSessionExtension;
    private final EndpointOptions endpointOptions;

    public /* synthetic */ StytchClientOptions(EndpointOptions endpointOptions, DFPType dFPType, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            endpointOptions = new EndpointOptions(null, null, null, 7, null);
        }
        this(endpointOptions, (i2 & 2) != 0 ? DFPType.Native : dFPType, (i2 & 4) != 0 ? 5 : i, (i2 & 8) != 0 ? false : z);
    }

    public static /* synthetic */ StytchClientOptions copy$default(StytchClientOptions stytchClientOptions, EndpointOptions endpointOptions, DFPType dFPType, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            endpointOptions = stytchClientOptions.endpointOptions;
        }
        if ((i2 & 2) != 0) {
            dFPType = stytchClientOptions.dfpType;
        }
        if ((i2 & 4) != 0) {
            i = stytchClientOptions.defaultSessionDuration;
        }
        if ((i2 & 8) != 0) {
            z = stytchClientOptions.enableAutomaticSessionExtension;
        }
        return stytchClientOptions.copy(endpointOptions, dFPType, i, z);
    }

    public final EndpointOptions component1() {
        return this.endpointOptions;
    }

    public final DFPType component2() {
        return this.dfpType;
    }

    public final int component3() {
        return this.defaultSessionDuration;
    }

    public final boolean component4() {
        return this.enableAutomaticSessionExtension;
    }

    public final StytchClientOptions copy(EndpointOptions endpointOptions, DFPType dFPType, int i, boolean z) {
        endpointOptions.getClass();
        dFPType.getClass();
        return new StytchClientOptions(endpointOptions, dFPType, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchClientOptions)) {
            return false;
        }
        StytchClientOptions stytchClientOptions = (StytchClientOptions) obj;
        return rg6.d(this.endpointOptions, stytchClientOptions.endpointOptions) && this.dfpType == stytchClientOptions.dfpType && this.defaultSessionDuration == stytchClientOptions.defaultSessionDuration && this.enableAutomaticSessionExtension == stytchClientOptions.enableAutomaticSessionExtension;
    }

    public final int getDefaultSessionDuration() {
        return this.defaultSessionDuration;
    }

    public final DFPType getDfpType() {
        return this.dfpType;
    }

    public final boolean getEnableAutomaticSessionExtension() {
        return this.enableAutomaticSessionExtension;
    }

    public final EndpointOptions getEndpointOptions() {
        return this.endpointOptions;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enableAutomaticSessionExtension) + px3.c(this.defaultSessionDuration, (this.dfpType.hashCode() + (this.endpointOptions.hashCode() * 31)) * 31, 31);
    }

    public String toString() {
        return "StytchClientOptions(endpointOptions=" + this.endpointOptions + ", dfpType=" + this.dfpType + ", defaultSessionDuration=" + this.defaultSessionDuration + ", enableAutomaticSessionExtension=" + this.enableAutomaticSessionExtension + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchClientOptions(EndpointOptions endpointOptions) {
        this(endpointOptions, null, 0, false, 14, null);
        endpointOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchClientOptions(EndpointOptions endpointOptions, DFPType dFPType) {
        this(endpointOptions, dFPType, 0, false, 12, null);
        endpointOptions.getClass();
        dFPType.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchClientOptions(EndpointOptions endpointOptions, DFPType dFPType, int i) {
        this(endpointOptions, dFPType, i, false, 8, null);
        endpointOptions.getClass();
        dFPType.getClass();
    }

    public StytchClientOptions(EndpointOptions endpointOptions, DFPType dFPType, int i, boolean z) {
        endpointOptions.getClass();
        dFPType.getClass();
        this.endpointOptions = endpointOptions;
        this.dfpType = dFPType;
        this.defaultSessionDuration = i;
        this.enableAutomaticSessionExtension = z;
    }

    public StytchClientOptions() {
        this(null, null, 0, false, 15, null);
    }
}
