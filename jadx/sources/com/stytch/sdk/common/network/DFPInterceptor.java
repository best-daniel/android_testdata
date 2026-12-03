package com.stytch.sdk.common.network;

import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface DFPInterceptor extends Interceptor {
    Response handleDFPDecisioningMode(Interceptor.Chain chain);

    Response handleDFPObservationMode(Interceptor.Chain chain);

    Response handleDisabledDFPStatus(Interceptor.Chain chain);

    @Override // okhttp3.Interceptor
    /* synthetic */ Response intercept(Interceptor.Chain chain);
}
