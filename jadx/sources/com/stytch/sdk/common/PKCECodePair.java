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
public final class PKCECodePair {
    public static final int $stable = 0;
    private final String codeChallenge;
    private final String codeVerifier;
    private final String method;

    public PKCECodePair(String str, String str2, String str3) {
        ih1.x(str, str2, str3);
        this.codeChallenge = str;
        this.codeVerifier = str2;
        this.method = str3;
    }

    public static /* synthetic */ PKCECodePair copy$default(PKCECodePair pKCECodePair, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pKCECodePair.codeChallenge;
        }
        if ((i & 2) != 0) {
            str2 = pKCECodePair.codeVerifier;
        }
        if ((i & 4) != 0) {
            str3 = pKCECodePair.method;
        }
        return pKCECodePair.copy(str, str2, str3);
    }

    public final String component1() {
        return this.codeChallenge;
    }

    public final String component2() {
        return this.codeVerifier;
    }

    public final String component3() {
        return this.method;
    }

    public final PKCECodePair copy(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new PKCECodePair(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PKCECodePair)) {
            return false;
        }
        PKCECodePair pKCECodePair = (PKCECodePair) obj;
        return rg6.d(this.codeChallenge, pKCECodePair.codeChallenge) && rg6.d(this.codeVerifier, pKCECodePair.codeVerifier) && rg6.d(this.method, pKCECodePair.method);
    }

    public final String getCodeChallenge() {
        return this.codeChallenge;
    }

    public final String getCodeVerifier() {
        return this.codeVerifier;
    }

    public final String getMethod() {
        return this.method;
    }

    public int hashCode() {
        return this.method.hashCode() + ksb.h(this.codeChallenge.hashCode() * 31, 31, this.codeVerifier);
    }

    public String toString() {
        String str = this.codeChallenge;
        String str2 = this.codeVerifier;
        return ch0.l(ch0.o("PKCECodePair(codeChallenge=", str, ", codeVerifier=", str2, ", method="), this.method, ")");
    }

    public /* synthetic */ PKCECodePair(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "S256" : str3);
    }
}
