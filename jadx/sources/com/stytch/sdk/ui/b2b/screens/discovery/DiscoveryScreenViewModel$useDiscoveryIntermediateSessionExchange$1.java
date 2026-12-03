package com.stytch.sdk.ui.b2b.screens.discovery;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import defpackage.bb5;
import defpackage.fv3;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.ob5;
import defpackage.oq3;
import defpackage.q84;
import defpackage.ut3;
import defpackage.wye;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1 extends ob5 implements bb5 {
    public DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1(Object obj) {
        super(2, 0, DiscoveryScreenViewModel.class, obj, "request", "request-gIAlu-s$sdk_release(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.bb5
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name and merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, jf3<? super gv9> jf3Var) {
        DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1 discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1;
        if (jf3Var instanceof DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1) {
            discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1 = (DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1) jf3Var;
            int i = discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1.label = i - Integer.MIN_VALUE;
            } else {
                discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1 = new DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1(this, jf3Var);
            }
        } else {
            discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1 = new DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1(this, jf3Var);
        }
        Object objG = discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1.result;
        int i2 = discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1.label;
        if (i2 == 0) {
            mwc.g(objG);
            BaseViewModel baseViewModel = (BaseViewModel) this.receiver;
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$$inlined$requestgIAlus$sdk_release$1 discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$$inlined$requestgIAlus$sdk_release$1 = new DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$$inlined$requestgIAlus$sdk_release$1(true, baseViewModel, function1, null);
            discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1.label = 1;
            objG = wye.g(ut3Var, discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$$inlined$requestgIAlus$sdk_release$1, discoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1$invokegIAlus$1);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        gv9 gv9Var = (gv9) objG;
        Object obj = gv9Var.a;
        return gv9Var;
    }
}
