package com.stytch.sdk.ui.b2b.data;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetB2BError implements B2BUIAction {
    public static final int $stable = 0;
    private final B2BErrorType b2bError;

    public SetB2BError(B2BErrorType b2BErrorType) {
        this.b2bError = b2BErrorType;
    }

    public static /* synthetic */ SetB2BError copy$default(SetB2BError setB2BError, B2BErrorType b2BErrorType, int i, Object obj) {
        if ((i & 1) != 0) {
            b2BErrorType = setB2BError.b2bError;
        }
        return setB2BError.copy(b2BErrorType);
    }

    public final B2BErrorType component1() {
        return this.b2bError;
    }

    public final SetB2BError copy(B2BErrorType b2BErrorType) {
        return new SetB2BError(b2BErrorType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetB2BError) && this.b2bError == ((SetB2BError) obj).b2bError;
    }

    public final B2BErrorType getB2bError() {
        return this.b2bError;
    }

    public int hashCode() {
        B2BErrorType b2BErrorType = this.b2bError;
        if (b2BErrorType == null) {
            return 0;
        }
        return b2BErrorType.hashCode();
    }

    public String toString() {
        return "SetB2BError(b2bError=" + this.b2bError + ")";
    }
}
