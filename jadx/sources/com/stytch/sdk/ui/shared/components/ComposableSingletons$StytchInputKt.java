package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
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
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.mm5;
import defpackage.nr;
import defpackage.ojf;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.xbf;
import defpackage.z23;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$StytchInputKt {
    public static final ComposableSingletons$StytchInputKt INSTANCE = new ComposableSingletons$StytchInputKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static bb5 f3lambda1 = new z23(new bb5() { // from class: com.stytch.sdk.ui.shared.components.ComposableSingletons$StytchInputKt$lambda-1$1
        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2) {
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.G()) {
                    qc5Var.Y();
                    return;
                }
            }
            Modifier modifierI = ojf.i(xbf.k(r08.b, 32.0f, 64.0f, 32.0f, 24.0f).e(m8b.c), ojf.g(composer));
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
            StytchInputKt.m115StytchInputsg9s6nI(null, false, "Test", null, false, null, null, null, null, null, null, 0, null, composer, 384, 0, 8187);
            qc5Var2.q(true);
        }

        @Override // defpackage.bb5
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return iic.a;
        }
    }, false, 271330802);

    /* JADX INFO: renamed from: getLambda-1$sdk_release, reason: not valid java name */
    public final bb5 m111getLambda1$sdk_release() {
        return f3lambda1;
    }
}
