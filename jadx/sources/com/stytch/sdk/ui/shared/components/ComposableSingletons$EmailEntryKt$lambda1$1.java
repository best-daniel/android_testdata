package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.ui.shared.data.EmailState;
import defpackage.bb5;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j48;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.ojf;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.xbf;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.stytch.sdk.ui.shared.components.ComposableSingletons$EmailEntryKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$EmailEntryKt$lambda1$1 implements bb5 {
    public static final ComposableSingletons$EmailEntryKt$lambda1$1 INSTANCE = new ComposableSingletons$EmailEntryKt$lambda1$1();

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic invoke$lambda$4$lambda$1$lambda$0(String str) {
        str.getClass();
        return iic.a;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2) {
            qc5 qc5Var = (qc5) composer;
            if (qc5Var.G()) {
                qc5Var.Y();
                return;
            }
        }
        Modifier modifierI = ojf.i(xbf.k(r08.b, 32.0f, 64.0f, 32.0f, 24.0f).e(m8b.c), ojf.g(composer));
        int i2 = 0;
        iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer, 0);
        int iB = cjf.b(composer);
        qc5 qc5Var2 = (qc5) composer;
        gx8 gx8VarM = qc5Var2.m();
        Modifier modifierF = gjf.f(composer, modifierI);
        m43.r.getClass();
        f63 f63Var = l43.b;
        qc5Var2.i0();
        if (qc5Var2.S) {
            qc5Var2.l(f63Var);
        } else {
            qc5Var2.r0();
        }
        bjf.j(l43.f, composer, iw2VarA);
        bjf.j(l43.e, composer, gx8VarM);
        nr nrVar = l43.g;
        if (qc5Var2.S || !rg6.d(qc5Var2.S(), Integer.valueOf(iB))) {
            hh3.v(iB, qc5Var2, iB, nrVar);
        }
        bjf.j(l43.d, composer, modifierF);
        EmailState emailState = new EmailState(null, null, Boolean.FALSE, null, null, false, false, 123, null);
        qc5Var2.e0(86512896);
        Object objS = qc5Var2.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = new a(i2);
            qc5Var2.o0(objS);
        }
        Function1 function1 = (Function1) objS;
        qc5Var2.q(false);
        qc5Var2.e0(86514272);
        Object objS2 = qc5Var2.S();
        if (objS2 == j48Var) {
            objS2 = new b();
            qc5Var2.o0(objS2);
        }
        qc5Var2.q(false);
        EmailEntryKt.EmailEntry(emailState, null, function1, (ma5) objS2, composer, 3456, 2);
        qc5Var2.q(true);
    }

    @Override // defpackage.bb5
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return iic.a;
    }
}
