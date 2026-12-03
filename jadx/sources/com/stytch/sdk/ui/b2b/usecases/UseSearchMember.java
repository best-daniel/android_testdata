package com.stytch.sdk.ui.b2b.usecases;

import defpackage.bb5;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseSearchMember {
    public static final int $stable = 8;
    private final bb5 request;

    public UseSearchMember(bb5 bb5Var) {
        bb5Var.getClass();
        this.request = bb5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: invoke-0E7RQCE, reason: not valid java name */
    public final Object m90invoke0E7RQCE(String str, String str2, jf3<? super gv9> jf3Var) {
        UseSearchMember$invoke$1 useSearchMember$invoke$1;
        if (jf3Var instanceof UseSearchMember$invoke$1) {
            useSearchMember$invoke$1 = (UseSearchMember$invoke$1) jf3Var;
            int i = useSearchMember$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                useSearchMember$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                useSearchMember$invoke$1 = new UseSearchMember$invoke$1(this, jf3Var);
            }
        } else {
            useSearchMember$invoke$1 = new UseSearchMember$invoke$1(this, jf3Var);
        }
        Object objInvoke = useSearchMember$invoke$1.result;
        int i2 = useSearchMember$invoke$1.label;
        if (i2 == 0) {
            mwc.g(objInvoke);
            bb5 bb5Var = this.request;
            UseSearchMember$invoke$2 useSearchMember$invoke$2 = new UseSearchMember$invoke$2(str, str2, null);
            useSearchMember$invoke$1.label = 1;
            objInvoke = bb5Var.invoke(useSearchMember$invoke$2, useSearchMember$invoke$1);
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
