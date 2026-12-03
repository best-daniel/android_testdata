package com.stytch.sdk.ui.b2b.data;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetAuthFlowType implements B2BUIAction {
    public static final int $stable = 0;
    private final AuthFlowType authFlowType;

    public SetAuthFlowType(AuthFlowType authFlowType) {
        authFlowType.getClass();
        this.authFlowType = authFlowType;
    }

    public static /* synthetic */ SetAuthFlowType copy$default(SetAuthFlowType setAuthFlowType, AuthFlowType authFlowType, int i, Object obj) {
        if ((i & 1) != 0) {
            authFlowType = setAuthFlowType.authFlowType;
        }
        return setAuthFlowType.copy(authFlowType);
    }

    public final AuthFlowType component1() {
        return this.authFlowType;
    }

    public final SetAuthFlowType copy(AuthFlowType authFlowType) {
        authFlowType.getClass();
        return new SetAuthFlowType(authFlowType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetAuthFlowType) && this.authFlowType == ((SetAuthFlowType) obj).authFlowType;
    }

    public final AuthFlowType getAuthFlowType() {
        return this.authFlowType;
    }

    public int hashCode() {
        return this.authFlowType.hashCode();
    }

    public String toString() {
        return "SetAuthFlowType(authFlowType=" + this.authFlowType + ")";
    }
}
