package com.stytch.sdk.ui.b2b.screens.totpEntry;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.hh3;
import defpackage.ksb;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class TOTPEntryScreenState {
    public static final int $stable = 0;
    private final boolean isEnrolling;
    private final boolean isInvalid;
    private final boolean isSmsOtpAvailable;

    public TOTPEntryScreenState(boolean z, boolean z2, boolean z3) {
        this.isEnrolling = z;
        this.isSmsOtpAvailable = z2;
        this.isInvalid = z3;
    }

    public static /* synthetic */ TOTPEntryScreenState copy$default(TOTPEntryScreenState tOTPEntryScreenState, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = tOTPEntryScreenState.isEnrolling;
        }
        if ((i & 2) != 0) {
            z2 = tOTPEntryScreenState.isSmsOtpAvailable;
        }
        if ((i & 4) != 0) {
            z3 = tOTPEntryScreenState.isInvalid;
        }
        return tOTPEntryScreenState.copy(z, z2, z3);
    }

    public final boolean component1() {
        return this.isEnrolling;
    }

    public final boolean component2() {
        return this.isSmsOtpAvailable;
    }

    public final boolean component3() {
        return this.isInvalid;
    }

    public final TOTPEntryScreenState copy(boolean z, boolean z2, boolean z3) {
        return new TOTPEntryScreenState(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TOTPEntryScreenState)) {
            return false;
        }
        TOTPEntryScreenState tOTPEntryScreenState = (TOTPEntryScreenState) obj;
        return this.isEnrolling == tOTPEntryScreenState.isEnrolling && this.isSmsOtpAvailable == tOTPEntryScreenState.isSmsOtpAvailable && this.isInvalid == tOTPEntryScreenState.isInvalid;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isInvalid) + ksb.i(Boolean.hashCode(this.isEnrolling) * 31, 31, this.isSmsOtpAvailable);
    }

    public final boolean isEnrolling() {
        return this.isEnrolling;
    }

    public final boolean isInvalid() {
        return this.isInvalid;
    }

    public final boolean isSmsOtpAvailable() {
        return this.isSmsOtpAvailable;
    }

    public String toString() {
        boolean z = this.isEnrolling;
        boolean z2 = this.isSmsOtpAvailable;
        boolean z3 = this.isInvalid;
        StringBuilder sb = new StringBuilder("TOTPEntryScreenState(isEnrolling=");
        sb.append(z);
        sb.append(", isSmsOtpAvailable=");
        sb.append(z2);
        sb.append(", isInvalid=");
        return hh3.m(sb, z3, ")");
    }

    public /* synthetic */ TOTPEntryScreenState(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? false : z3);
    }
}
