package com.stytch.sdk.common;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.ksb;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class EndpointOptions {
    public static final int $stable = 0;
    private final String dfppaDomain;
    private final String liveDomain;
    private final String testDomain;

    public /* synthetic */ EndpointOptions(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ConstantsKt.TEST_BASE_DOMAIN : str, (i & 2) != 0 ? ConstantsKt.LIVE_BASE_DOMAIN : str2, (i & 4) != 0 ? ConstantsKt.DEFAULT_DFPPA_DOMAIN : str3);
    }

    public static /* synthetic */ EndpointOptions copy$default(EndpointOptions endpointOptions, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = endpointOptions.testDomain;
        }
        if ((i & 2) != 0) {
            str2 = endpointOptions.liveDomain;
        }
        if ((i & 4) != 0) {
            str3 = endpointOptions.dfppaDomain;
        }
        return endpointOptions.copy(str, str2, str3);
    }

    public final String component1() {
        return this.testDomain;
    }

    public final String component2() {
        return this.liveDomain;
    }

    public final String component3() {
        return this.dfppaDomain;
    }

    public final EndpointOptions copy(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new EndpointOptions(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndpointOptions)) {
            return false;
        }
        EndpointOptions endpointOptions = (EndpointOptions) obj;
        return rg6.d(this.testDomain, endpointOptions.testDomain) && rg6.d(this.liveDomain, endpointOptions.liveDomain) && rg6.d(this.dfppaDomain, endpointOptions.dfppaDomain);
    }

    public final String getDfppaDomain() {
        return this.dfppaDomain;
    }

    public final String getLiveDomain() {
        return this.liveDomain;
    }

    public final String getTestDomain() {
        return this.testDomain;
    }

    public int hashCode() {
        return this.dfppaDomain.hashCode() + ksb.h(this.testDomain.hashCode() * 31, 31, this.liveDomain);
    }

    public String toString() {
        String str = this.testDomain;
        String str2 = this.liveDomain;
        return ch0.l(ch0.o("EndpointOptions(testDomain=", str, ", liveDomain=", str2, ", dfppaDomain="), this.dfppaDomain, ")");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EndpointOptions(String str) {
        this(str, null, null, 6, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EndpointOptions(String str, String str2) {
        this(str, str2, null, 4, null);
        str.getClass();
        str2.getClass();
    }

    public EndpointOptions(String str, String str2, String str3) {
        ih1.x(str, str2, str3);
        this.testDomain = str;
        this.liveDomain = str2;
        this.dfppaDomain = str3;
    }

    public EndpointOptions() {
        this(null, null, null, 7, null);
    }
}
