package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class UserCanceled extends StytchSDKError {
    public static final int $stable = 0;
    public static final UserCanceled INSTANCE = new UserCanceled();

    private UserCanceled() {
        super("The user canceled the OAuth flow", null, 2, null);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof UserCanceled);
    }

    public int hashCode() {
        return 147962680;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "UserCanceled";
    }
}
