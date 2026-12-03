package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public abstract class StytchSDKError extends StytchError {
    public static final int $stable = 8;
    private final Throwable exception;

    public /* synthetic */ StytchSDKError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }

    public Throwable getException() {
        return this.exception;
    }

    public /* synthetic */ StytchSDKError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    private StytchSDKError(String str, Throwable th) {
        super(str, null);
        this.exception = th;
    }
}
