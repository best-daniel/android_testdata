package com.stytch.sdk.common.errors;

import defpackage.oe9;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UnexpectedCredentialType extends StytchSDKError {
    public static final int $stable = 0;
    private final String credentialType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnexpectedCredentialType(String str) {
        super("Unexpected type of credential: ".concat(str), null, 2, null);
        str.getClass();
        this.credentialType = str;
    }

    public static /* synthetic */ UnexpectedCredentialType copy$default(UnexpectedCredentialType unexpectedCredentialType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = unexpectedCredentialType.credentialType;
        }
        return unexpectedCredentialType.copy(str);
    }

    public final String component1() {
        return this.credentialType;
    }

    public final UnexpectedCredentialType copy(String str) {
        str.getClass();
        return new UnexpectedCredentialType(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UnexpectedCredentialType) && rg6.d(this.credentialType, ((UnexpectedCredentialType) obj).credentialType);
    }

    public final String getCredentialType() {
        return this.credentialType;
    }

    public int hashCode() {
        return this.credentialType.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return oe9.m("UnexpectedCredentialType(credentialType=", this.credentialType, ")");
    }
}
