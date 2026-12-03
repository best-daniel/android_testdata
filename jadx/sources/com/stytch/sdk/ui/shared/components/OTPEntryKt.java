package com.stytch.sdk.ui.shared.components;

import android.view.KeyEvent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.a2f;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.cua;
import defpackage.d55;
import defpackage.dt6;
import defpackage.etb;
import defpackage.eua;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gq8;
import defpackage.gx8;
import defpackage.h63;
import defpackage.hh3;
import defpackage.ie6;
import defpackage.iic;
import defpackage.j48;
import defpackage.j5f;
import defpackage.jv2;
import defpackage.kjd;
import defpackage.kv2;
import defpackage.l43;
import defpackage.m2f;
import defpackage.m43;
import defpackage.m8b;
import defpackage.mm5;
import defpackage.nr;
import defpackage.o11;
import defpackage.p6f;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.sob;
import defpackage.sq6;
import defpackage.sta;
import defpackage.tcf;
import defpackage.uh;
import defpackage.v45;
import defpackage.vk4;
import defpackage.xbf;
import defpackage.xq6;
import defpackage.xze;
import defpackage.y1a;
import defpackage.y68;
import defpackage.z1a;
import defpackage.z45;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OTPEntryKt {
    private static final int OTP_LENGTH = 6;

    public static final void OTPEntry(String str, Function1 function1, Composer composer, int i, int i2) {
        String str2;
        int i3;
        String str3;
        qc5 qc5Var;
        function1.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(853315049);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            str2 = str;
        } else if ((i & 6) == 0) {
            str2 = str;
            i3 = i | (qc5Var2.g(str2) ? 4 : 2);
        } else {
            str2 = str;
            i3 = i;
        }
        int i5 = 32;
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= qc5Var2.i(function1) ? 32 : 16;
        }
        int i6 = i3;
        if ((i6 & 19) == 18 && qc5Var2.G()) {
            qc5Var2.Y();
            qc5Var = qc5Var2;
        } else {
            if (i4 != 0) {
                str2 = null;
            }
            final v45 v45Var = (v45) qc5Var2.k(h63.i);
            qc5Var2.e0(-614676327);
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new d55();
                qc5Var2.o0(objS);
            }
            d55 d55Var = (d55) objS;
            boolean z = false;
            qc5Var2.q(false);
            qc5Var2.e0(-614674665);
            Object objS2 = qc5Var2.S();
            if (objS2 == j48Var) {
                objS2 = j.f(kv2.n("", "", "", "", "", ""));
                qc5Var2.o0(objS2);
            }
            final y68 y68Var = (y68) objS2;
            qc5Var2.q(false);
            String strI = j5f.i(qc5Var2, R.string.stytch_semantics_otp_entry);
            qc5Var2.e0(-614655447);
            Object objS3 = qc5Var2.S();
            if (objS3 == j48Var) {
                objS3 = new OTPEntryKt$OTPEntry$1$1(d55Var, null);
                qc5Var2.o0(objS3);
            }
            qc5Var2.q(false);
            xze.f((bb5) objS3, qc5Var2, iic.a);
            r08 r08Var = r08.b;
            Modifier modifierL = xbf.l(m8b.d(r08Var, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7);
            qc5Var2.e0(-614649218);
            boolean zG = qc5Var2.g(strI);
            Object objS4 = qc5Var2.S();
            if (zG || objS4 == j48Var) {
                objS4 = new ie6(strI, 10);
                qc5Var2.o0(objS4);
            }
            qc5Var2.q(false);
            Modifier modifierB = sta.b(modifierL, false, (Function1) objS4);
            z1a z1aVarA = y1a.a(kjd.f, mm5.Z, qc5Var2, 6);
            int iB = cjf.b(qc5Var2);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, modifierB);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(l43.f, qc5Var2, z1aVarA);
            bjf.j(l43.e, qc5Var2, gx8VarM);
            nr nrVar = l43.g;
            if (qc5Var2.S || !rg6.d(qc5Var2.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var2, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var2, modifierF);
            qc5Var2.e0(-1181187897);
            final int i7 = 0;
            for (Object obj : OTPEntry$lambda$2(y68Var)) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    kv2.s();
                    throw null;
                }
                String str4 = (String) obj;
                Modifier modifierF2 = m8b.f(m8b.p(r08Var, 48.0f), 48.0f);
                qc5Var2.e0(-767769951);
                boolean zI = qc5Var2.i(v45Var) | qc5Var2.e(i7);
                Object objS5 = qc5Var2.S();
                if (zI || objS5 == j48Var) {
                    objS5 = new Function1() { // from class: com.stytch.sdk.ui.shared.components.OTPEntryKt$OTPEntry$3$1$modifier$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj2) {
                            return m113invokeZmokQxo(((xq6) obj2).a);
                        }

                        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                        public final Boolean m113invokeZmokQxo(KeyEvent keyEvent) {
                            boolean z2;
                            keyEvent.getClass();
                            long jC = m2f.c(keyEvent.getKeyCode());
                            int i9 = sq6.P;
                            if (sq6.a(jC, sq6.t)) {
                                OTPEntryKt.OTPEntry$handleBackspace(v45Var, y68Var, i7);
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            return Boolean.valueOf(z2);
                        }
                    };
                    qc5Var2.o0(objS5);
                }
                qc5Var2.q(z);
                Modifier modifierE = p6f.e(modifierF2, (Function1) objS5);
                if (i7 == 0) {
                    modifierE = a2f.b(modifierE, d55Var);
                }
                gq8 gq8Var = new gq8(0.0f, 0.0f, 0.0f, 0.0f);
                boolean z2 = str2 != null ? true : z;
                dt6 dt6Var = dt6.f;
                dt6 dt6VarA = dt6.a(3);
                qc5Var2.e0(-767750248);
                boolean zE = qc5Var2.e(i7) | qc5Var2.i(v45Var) | ((i6 & 112) == i5);
                Object objS6 = qc5Var2.S();
                if (zE || objS6 == j48Var) {
                    objS6 = new uh(i7, v45Var, function1, y68Var);
                    qc5Var2.o0(objS6);
                }
                qc5Var2.q(false);
                qc5 qc5Var3 = qc5Var2;
                StytchInputKt.m115StytchInputsg9s6nI(modifierE, false, str4, (Function1) objS6, z2, null, null, dt6VarA, null, null, gq8Var, 3, null, qc5Var3, 0, 6, 4962);
                z = false;
                qc5Var2 = qc5Var3;
                i7 = i8;
                y68Var = y68Var;
                j48Var = j48Var;
                r08Var = r08Var;
                d55Var = d55Var;
                i5 = i5;
                v45Var = v45Var;
            }
            qc5Var2.q(z);
            qc5Var2.q(true);
            if (str2 != null) {
                str3 = str2;
                FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str3, 0, null, qc5Var2, ((i6 << 6) & 896) | 48, 25);
            } else {
                str3 = str2;
            }
            qc5Var = qc5Var2;
            str2 = str3;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new o11(str2, function1, i, i2, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OTPEntry$handleBackspace(v45 v45Var, y68 y68Var, int i) {
        if (OTPEntry$lambda$2(y68Var).get(i).length() == 0) {
            i = Math.max(0, i - 1);
        }
        ArrayList arrayListX0 = jv2.x0(OTPEntry$lambda$2(y68Var));
        arrayListX0.set(i, "");
        y68Var.setValue(arrayListX0);
        ((z45) v45Var).i(2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic OTPEntry$lambda$14$lambda$13$lambda$12$lambda$11(int i, v45 v45Var, Function1 function1, y68 y68Var, String str) {
        str.getClass();
        ArrayList arrayListX0 = jv2.x0(OTPEntry$lambda$2(y68Var));
        if (str.length() > 1) {
            List listY = sob.Y(str, new String[]{""}, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listY) {
                if (((String) obj).length() != 0) {
                    arrayList.add(obj);
                }
            }
            int i2 = 0;
            for (Object obj2 : jv2.n0(arrayList, 6)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kv2.s();
                    throw null;
                }
                arrayListX0.set(i2, (String) obj2);
                i2 = i3;
            }
        } else {
            arrayListX0.set(i, str);
            if (i < 5) {
                ((z45) v45Var).i(1, true);
            }
        }
        y68Var.setValue(arrayListX0);
        List<String> listOTPEntry$lambda$2 = OTPEntry$lambda$2(y68Var);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : listOTPEntry$lambda$2) {
            if (((String) obj3).length() > 0) {
                arrayList2.add(obj3);
            }
        }
        if (arrayList2.size() == 6) {
            function1.invoke(jv2.V(OTPEntry$lambda$2(y68Var), "", null, null, null, 62));
        }
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic OTPEntry$lambda$15(String str, Function1 function1, int i, int i2, Composer composer, int i3) {
        OTPEntry(str, function1, composer, bc3.h(i | 1), i2);
        return iic.a;
    }

    private static final List<String> OTPEntry$lambda$2(y68 y68Var) {
        return (List) y68Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic OTPEntry$lambda$6$lambda$5(String str, eua euaVar) {
        euaVar.getClass();
        cua.c(str, euaVar);
        return iic.a;
    }

    private static final void PreviewOTPEntry(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1873782943);
        if (i == 0 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            etb.a(m8b.c, null, tcf.b(((StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme())).getBackgroundColor()), 0L, 0.0f, ComposableSingletons$OTPEntryKt.INSTANCE.m110getLambda1$sdk_release(), qc5Var, 12582918, 122);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new vk4(i, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PreviewOTPEntry$lambda$16(int i, Composer composer, int i2) {
        PreviewOTPEntry(composer, bc3.h(i | 1));
        return iic.a;
    }
}
