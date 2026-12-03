package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import defpackage.bb5;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.zh3;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseEmailOTPAuthenticate {
    public static final int $stable = 8;
    private final StytchB2BProductConfig productConfig;
    private final bb5 request;
    private final zkb state;

    public UseEmailOTPAuthenticate(StytchB2BProductConfig stytchB2BProductConfig, zkb zkbVar, bb5 bb5Var) {
        stytchB2BProductConfig.getClass();
        zkbVar.getClass();
        bb5Var.getClass();
        this.productConfig = stytchB2BProductConfig;
        this.state = zkbVar;
        this.request = bb5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    public final Object m88invokegIAlus(String str, jf3<? super gv9> jf3Var) {
        UseEmailOTPAuthenticate$invoke$1 useEmailOTPAuthenticate$invoke$1;
        if (jf3Var instanceof UseEmailOTPAuthenticate$invoke$1) {
            useEmailOTPAuthenticate$invoke$1 = (UseEmailOTPAuthenticate$invoke$1) jf3Var;
            int i = useEmailOTPAuthenticate$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                useEmailOTPAuthenticate$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                useEmailOTPAuthenticate$invoke$1 = new UseEmailOTPAuthenticate$invoke$1(this, jf3Var);
            }
        } else {
            useEmailOTPAuthenticate$invoke$1 = new UseEmailOTPAuthenticate$invoke$1(this, jf3Var);
        }
        Object objInvoke = useEmailOTPAuthenticate$invoke$1.result;
        int i2 = useEmailOTPAuthenticate$invoke$1.label;
        if (i2 == 0) {
            mwc.g(objInvoke);
            bb5 bb5Var = this.request;
            UseEmailOTPAuthenticate$invoke$2 useEmailOTPAuthenticate$invoke$2 = new UseEmailOTPAuthenticate$invoke$2(this, str, null);
            useEmailOTPAuthenticate$invoke$1.label = 1;
            objInvoke = bb5Var.invoke(useEmailOTPAuthenticate$invoke$2, useEmailOTPAuthenticate$invoke$1);
            zh3 zh3Var = zh3.a;
            if (objInvoke == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objInvoke);
        }
        return ((gv9) objInvoke).a;
    }
}
