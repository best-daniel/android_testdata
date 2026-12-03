package com.stytch.sdk.b2b;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import defpackage.iic;
import defpackage.ma5;
import defpackage.ob5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class StytchB2BClient$searchManager$2 extends ob5 implements ma5 {
    public StytchB2BClient$searchManager$2(Object obj) {
        super(0, 0, StytchB2BApi.class, obj, "assertInitialized", "assertInitialized$sdk_release()V");
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m21invoke() {
        ((StytchB2BApi) this.receiver).assertInitialized$sdk_release();
    }

    @Override // defpackage.ma5
    public /* bridge */ /* synthetic */ Object invoke() {
        m21invoke();
        return iic.a;
    }
}
