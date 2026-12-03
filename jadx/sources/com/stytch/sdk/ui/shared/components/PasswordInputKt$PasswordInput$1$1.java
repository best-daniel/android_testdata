package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.R;
import defpackage.bb5;
import defpackage.ci6;
import defpackage.d56;
import defpackage.e56;
import defpackage.iic;
import defpackage.j5f;
import defpackage.koc;
import defpackage.ma5;
import defpackage.n16;
import defpackage.ou8;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.rgb;
import defpackage.ru8;
import defpackage.s43;
import defpackage.tkf;
import defpackage.ukf;
import defpackage.v3f;
import defpackage.xse;
import defpackage.xu8;
import defpackage.y68;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordInputKt$PasswordInput$1$1 implements bb5 {
    final /* synthetic */ y68 $passwordVisible$delegate;

    public PasswordInputKt$PasswordInput$1$1(y68 y68Var) {
        this.$passwordVisible$delegate = y68Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic invoke$lambda$1$lambda$0(y68 y68Var) {
        PasswordInputKt.PasswordInput$lambda$2(y68Var, !PasswordInputKt.PasswordInput$lambda$1(y68Var));
        return iic.a;
    }

    public final void invoke(Composer composer, int i) {
        final e56 e56VarB;
        final String strI;
        if ((i & 3) == 2) {
            qc5 qc5Var = (qc5) composer;
            if (qc5Var.G()) {
                qc5Var.Y();
                return;
            }
        }
        if (PasswordInputKt.PasswordInput$lambda$1(this.$passwordVisible$delegate)) {
            e56VarB = tkf.d;
            if (e56VarB == null) {
                d56 d56Var = new d56("Outlined.Visibility", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i2 = koc.a;
                rgb rgbVar = new rgb(qv2.b);
                ci6 ci6Var = new ci6(1, false);
                ArrayList arrayList = ci6Var.a;
                ci6Var.l(12.0f, 6.0f);
                ci6Var.i(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
                ci6Var.h(19.17f, 14.87f, 15.79f, 17.0f, 12.0f, 17.0f);
                ci6Var.m(-7.17f, -2.13f, -8.82f, -5.5f);
                ci6Var.h(4.83f, 8.13f, 8.21f, 6.0f, 12.0f, 6.0f);
                arrayList.add(new xu8(0.0f, -2.0f));
                ci6Var.h(7.0f, 4.0f, 2.73f, 7.11f, 1.0f, 11.5f);
                ci6Var.h(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
                ci6Var.m(9.27f, -3.11f, 11.0f, -7.5f);
                ci6Var.h(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
                ci6Var.g();
                ci6Var.l(12.0f, 9.0f);
                ci6Var.i(1.38f, 0.0f, 2.5f, 1.12f, 2.5f, 2.5f);
                arrayList.add(new ru8(13.38f, 14.0f, 12.0f, 14.0f));
                ci6Var.m(-2.5f, -1.12f, -2.5f, -2.5f);
                arrayList.add(new ru8(10.62f, 9.0f, 12.0f, 9.0f));
                arrayList.add(new xu8(0.0f, -2.0f));
                ci6Var.i(-2.48f, 0.0f, -4.5f, 2.02f, -4.5f, 4.5f);
                arrayList.add(new ru8(9.52f, 16.0f, 12.0f, 16.0f));
                ci6Var.m(4.5f, -2.02f, 4.5f, -4.5f);
                arrayList.add(new ru8(14.48f, 7.0f, 12.0f, 7.0f));
                ci6Var.g();
                d56.a(d56Var, arrayList, rgbVar);
                e56VarB = d56Var.b();
                tkf.d = e56VarB;
            }
        } else {
            e56VarB = ukf.d;
            if (e56VarB == null) {
                d56 d56Var2 = new d56("Outlined.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i3 = koc.a;
                rgb rgbVar2 = new rgb(qv2.b);
                ci6 ci6Var2 = new ci6(1, false);
                ArrayList arrayList2 = ci6Var2.a;
                ci6Var2.l(12.0f, 6.0f);
                ci6Var2.i(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
                ci6Var2.i(-0.59f, 1.22f, -1.42f, 2.27f, -2.41f, 3.12f);
                ci6Var2.k(1.41f, 1.41f);
                ci6Var2.i(1.39f, -1.23f, 2.49f, -2.77f, 3.18f, -4.53f);
                ci6Var2.h(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
                ci6Var2.i(-1.27f, 0.0f, -2.49f, 0.2f, -3.64f, 0.57f);
                ci6Var2.k(1.65f, 1.65f);
                ci6Var2.h(10.66f, 6.09f, 11.32f, 6.0f, 12.0f, 6.0f);
                ci6Var2.g();
                ci6Var2.l(10.93f, 7.14f);
                arrayList2.add(new ou8(13.0f, 9.21f));
                ci6Var2.i(0.57f, 0.25f, 1.03f, 0.71f, 1.28f, 1.28f);
                ci6Var2.k(2.07f, 2.07f);
                ci6Var2.i(0.08f, -0.34f, 0.14f, -0.7f, 0.14f, -1.07f);
                ci6Var2.h(16.5f, 9.01f, 14.48f, 7.0f, 12.0f, 7.0f);
                ci6Var2.i(-0.37f, 0.0f, -0.72f, 0.05f, -1.07f, 0.14f);
                ci6Var2.g();
                ci6Var2.l(2.01f, 3.87f);
                ci6Var2.k(2.68f, 2.68f);
                ci6Var2.h(3.06f, 7.83f, 1.77f, 9.53f, 1.0f, 11.5f);
                ci6Var2.h(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
                ci6Var2.i(1.52f, 0.0f, 2.98f, -0.29f, 4.32f, -0.82f);
                ci6Var2.k(3.42f, 3.42f);
                ci6Var2.k(1.41f, -1.41f);
                arrayList2.add(new ou8(3.42f, 2.45f));
                arrayList2.add(new ou8(2.01f, 3.87f));
                ci6Var2.g();
                ci6Var2.l(9.51f, 11.37f);
                ci6Var2.k(2.61f, 2.61f);
                ci6Var2.i(-0.04f, 0.01f, -0.08f, 0.02f, -0.12f, 0.02f);
                ci6Var2.i(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
                ci6Var2.i(0.0f, -0.05f, 0.01f, -0.08f, 0.01f, -0.13f);
                ci6Var2.g();
                ci6Var2.l(6.11f, 7.97f);
                ci6Var2.k(1.75f, 1.75f);
                ci6Var2.i(-0.23f, 0.55f, -0.36f, 1.15f, -0.36f, 1.78f);
                ci6Var2.i(0.0f, 2.48f, 2.02f, 4.5f, 4.5f, 4.5f);
                ci6Var2.i(0.63f, 0.0f, 1.23f, -0.13f, 1.77f, -0.36f);
                ci6Var2.k(0.98f, 0.98f);
                ci6Var2.i(-0.88f, 0.24f, -1.8f, 0.38f, -2.75f, 0.38f);
                ci6Var2.i(-3.79f, 0.0f, -7.17f, -2.13f, -8.82f, -5.5f);
                ci6Var2.i(0.7f, -1.43f, 1.72f, -2.61f, 2.93f, -3.53f);
                ci6Var2.g();
                d56.a(d56Var2, arrayList2, rgbVar2);
                e56VarB = d56Var2.b();
                ukf.d = e56VarB;
            }
        }
        if (PasswordInputKt.PasswordInput$lambda$1(this.$passwordVisible$delegate)) {
            qc5 qc5Var2 = (qc5) composer;
            qc5Var2.e0(-487106050);
            strI = j5f.i(qc5Var2, R.string.stytch_semantics_hide_password);
            qc5Var2.q(false);
        } else {
            qc5 qc5Var3 = (qc5) composer;
            qc5Var3.e0(-486992962);
            strI = j5f.i(qc5Var3, R.string.stytch_semantics_show_password);
            qc5Var3.q(false);
        }
        qc5 qc5Var4 = (qc5) composer;
        qc5Var4.e0(-1678272834);
        final y68 y68Var = this.$passwordVisible$delegate;
        Object objS = qc5Var4.S();
        if (objS == s43.a) {
            objS = new ma5() { // from class: com.stytch.sdk.ui.shared.components.d
                @Override // defpackage.ma5
                public final Object invoke() {
                    return PasswordInputKt$PasswordInput$1$1.invoke$lambda$1$lambda$0(y68Var);
                }
            };
            qc5Var4.o0(objS);
        }
        qc5Var4.q(false);
        v3f.c((ma5) objS, null, false, null, xse.k(2047008055, new bb5() { // from class: com.stytch.sdk.ui.shared.components.PasswordInputKt$PasswordInput$1$1.2
            public final void invoke(Composer composer2, int i4) {
                if ((i4 & 3) == 2) {
                    qc5 qc5Var5 = (qc5) composer2;
                    if (qc5Var5.G()) {
                        qc5Var5.Y();
                        return;
                    }
                }
                n16.a(e56VarB, strI, null, 0L, composer2, 0, 12);
            }

            @Override // defpackage.bb5
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return iic.a;
            }
        }, qc5Var4), qc5Var4, 196614, 30);
    }

    @Override // defpackage.bb5
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return iic.a;
    }
}
