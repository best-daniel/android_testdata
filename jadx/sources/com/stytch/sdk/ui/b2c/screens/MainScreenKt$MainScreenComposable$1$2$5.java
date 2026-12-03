package com.stytch.sdk.ui.b2c.screens;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.bb5;
import defpackage.c5c;
import defpackage.i6c;
import defpackage.iic;
import defpackage.jw2;
import defpackage.kv2;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.paf;
import defpackage.q58;
import defpackage.qc5;
import defpackage.r08;
import defpackage.s43;
import defpackage.tcf;
import defpackage.wxb;
import defpackage.xse;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MainScreenKt$MainScreenComposable$1$2$5 implements bb5 {
    final /* synthetic */ q58 $selectedTabIndex$delegate;
    final /* synthetic */ List<String> $tabTitles;
    final /* synthetic */ StytchTheme $theme;
    final /* synthetic */ StytchTypography $type;

    public MainScreenKt$MainScreenComposable$1$2$5(List<String> list, q58 q58Var, StytchTypography stytchTypography, StytchTheme stytchTheme) {
        this.$tabTitles = list;
        this.$selectedTabIndex$delegate = q58Var;
        this.$type = stytchTypography;
        this.$theme = stytchTheme;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic invoke$lambda$2$lambda$1$lambda$0(int i, q58 q58Var) {
        MainScreenKt.MainScreenComposable$lambda$3(q58Var, i);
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
        List<String> list = this.$tabTitles;
        final q58 q58Var = this.$selectedTabIndex$delegate;
        final StytchTypography stytchTypography = this.$type;
        final StytchTheme stytchTheme = this.$theme;
        final int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kv2.s();
                throw null;
            }
            final String str = (String) obj;
            boolean z = i2 == MainScreenKt.MainScreenComposable$lambda$2(q58Var);
            qc5 qc5Var2 = (qc5) composer;
            qc5Var2.e0(-1541300878);
            boolean zE = qc5Var2.e(i2);
            Object objS = qc5Var2.S();
            if (zE || objS == s43.a) {
                objS = new ma5() { // from class: com.stytch.sdk.ui.b2c.screens.a
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        return MainScreenKt$MainScreenComposable$1$2$5.invoke$lambda$2$lambda$1$lambda$0(i2, q58Var);
                    }
                };
                qc5Var2.o0(objS);
            }
            qc5Var2.q(false);
            wxb.a(z, (ma5) objS, m8b.f(r08.b, 48.0f), false, 0L, 0L, xse.k(673140386, new Function3() { // from class: com.stytch.sdk.ui.b2c.screens.MainScreenKt$MainScreenComposable$1$2$5$1$2
                public final void invoke(jw2 jw2Var, Composer composer2, int i4) {
                    jw2Var.getClass();
                    if ((i4 & 17) == 16) {
                        qc5 qc5Var3 = (qc5) composer2;
                        if (qc5Var3.G()) {
                            qc5Var3.Y();
                            return;
                        }
                    }
                    c5c.b(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getBody2(), tcf.b(stytchTheme.getPrimaryTextColor()), 0L, null, null, null, 0L, 0, paf.e(48), null, null, 16646142), composer2, 0, 0, 65534);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke((jw2) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }
            }, qc5Var2), qc5Var2, 12583296);
            i2 = i3;
        }
    }

    @Override // defpackage.bb5
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return iic.a;
    }
}
