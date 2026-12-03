package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.cua;
import defpackage.eua;
import defpackage.i48;
import defpackage.iic;
import defpackage.j5f;
import defpackage.ma5;
import defpackage.qc5;
import defpackage.r08;
import defpackage.s43;
import defpackage.sm9;
import defpackage.sta;
import defpackage.tc9;
import defpackage.tcf;
import defpackage.vk4;
import defpackage.vn6;
import defpackage.xse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadingDialogKt {
    public static final void LoadingDialog(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(246814489);
        if (i == 0 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            String strI = j5f.i(qc5Var, R.string.stytch_semantics_loading_dialog);
            qc5Var.e0(-352936463);
            Object objS = qc5Var.S();
            if (objS == s43.a) {
                objS = new vn6(6);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            i48.b((ma5) objS, null, xse.k(924668080, new AnonymousClass2(strI, stytchTheme), qc5Var), qc5Var, 390, 2);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new vk4(i, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic LoadingDialog$lambda$2(int i, Composer composer, int i2) {
        LoadingDialog(composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.shared.components.LoadingDialogKt$LoadingDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class AnonymousClass2 implements bb5 {
        final /* synthetic */ String $semantics;
        final /* synthetic */ StytchTheme $theme;

        public AnonymousClass2(String str, StytchTheme stytchTheme) {
            this.$semantics = str;
            this.$theme = stytchTheme;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final iic invoke$lambda$1$lambda$0(String str, eua euaVar) {
            euaVar.getClass();
            cua.c(str, euaVar);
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
            qc5 qc5Var2 = (qc5) composer;
            qc5Var2.e0(1367161840);
            boolean zG = qc5Var2.g(this.$semantics);
            final String str = this.$semantics;
            Object objS = qc5Var2.S();
            if (zG || objS == s43.a) {
                objS = new Function1() { // from class: com.stytch.sdk.ui.shared.components.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoadingDialogKt.AnonymousClass2.invoke$lambda$1$lambda$0(str, (eua) obj);
                    }
                };
                qc5Var2.o0(objS);
            }
            qc5Var2.q(false);
            tc9.b(sta.b(r08.b, false, (Function1) objS), tcf.b(this.$theme.getInputTextColor()), 0.0f, 0L, 0, qc5Var2, 0, 28);
        }

        @Override // defpackage.bb5
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return iic.a;
        }
    }
}
