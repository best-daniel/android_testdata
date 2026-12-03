package com.stytch.sdk.consumer;

import com.stytch.sdk.consumer.network.StytchApi;
import defpackage.iic;
import defpackage.ma5;
import defpackage.ob5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class StytchClient$magicLinks$2 extends ob5 implements ma5 {
    public StytchClient$magicLinks$2(Object obj) {
        super(0, 0, StytchApi.class, obj, "assertInitialized", "assertInitialized$sdk_release()V");
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m29invoke() {
        ((StytchApi) this.receiver).assertInitialized$sdk_release();
    }

    @Override // defpackage.ma5
    public /* bridge */ /* synthetic */ Object invoke() {
        m29invoke();
        return iic.a;
    }
}
