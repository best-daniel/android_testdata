package com.stytch.sdk.ui.b2b.usecases;

import defpackage.bb5;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseDiscoveryOrganizationCreate {
    public static final int $stable = 8;
    private final bb5 request;

    public UseDiscoveryOrganizationCreate(bb5 bb5Var) {
        bb5Var.getClass();
        this.request = bb5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: invoke-IoAF18A, reason: not valid java name */
    public final Object m87invokeIoAF18A(jf3<? super gv9> jf3Var) {
        UseDiscoveryOrganizationCreate$invoke$1 useDiscoveryOrganizationCreate$invoke$1;
        if (jf3Var instanceof UseDiscoveryOrganizationCreate$invoke$1) {
            useDiscoveryOrganizationCreate$invoke$1 = (UseDiscoveryOrganizationCreate$invoke$1) jf3Var;
            int i = useDiscoveryOrganizationCreate$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                useDiscoveryOrganizationCreate$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                useDiscoveryOrganizationCreate$invoke$1 = new UseDiscoveryOrganizationCreate$invoke$1(this, jf3Var);
            }
        } else {
            useDiscoveryOrganizationCreate$invoke$1 = new UseDiscoveryOrganizationCreate$invoke$1(this, jf3Var);
        }
        Object objInvoke = useDiscoveryOrganizationCreate$invoke$1.result;
        int i2 = useDiscoveryOrganizationCreate$invoke$1.label;
        if (i2 == 0) {
            mwc.g(objInvoke);
            bb5 bb5Var = this.request;
            UseDiscoveryOrganizationCreate$invoke$2 useDiscoveryOrganizationCreate$invoke$2 = new UseDiscoveryOrganizationCreate$invoke$2(null);
            useDiscoveryOrganizationCreate$invoke$1.label = 1;
            objInvoke = bb5Var.invoke(useDiscoveryOrganizationCreate$invoke$2, useDiscoveryOrganizationCreate$invoke$1);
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
