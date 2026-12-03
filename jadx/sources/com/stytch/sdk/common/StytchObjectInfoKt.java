package com.stytch.sdk.common;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchObjectInfoKt {
    public static final /* synthetic */ <T> StytchObjectInfo<T> stytchObjectMapper(T t, Date date) {
        date.getClass();
        return t != null ? new StytchObjectInfo.Available(date, t) : StytchObjectInfo.Unavailable.INSTANCE;
    }
}
