package com.stytch.sdk.common;

import com.stytch.sdk.common.errors.StytchError;
import defpackage.x21;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchResultKt {
    public static final <T> T getValueOrThrow(StytchResult<? extends T> stytchResult) throws StytchError {
        stytchResult.getClass();
        if (stytchResult instanceof StytchResult.Success) {
            return (T) ((StytchResult.Success) stytchResult).getValue();
        }
        if (stytchResult instanceof StytchResult.Error) {
            throw ((StytchResult.Error) stytchResult).getException();
        }
        x21.d();
        return null;
    }
}
