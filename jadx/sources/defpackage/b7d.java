package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.compose.ui.Modifier;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b7d {
    public static fn b;
    public static ck c;
    public static si1 d;
    public final /* synthetic */ int a;

    public /* synthetic */ b7d(int i) {
        this.a = i;
    }

    public static Modifier a(Modifier modifier, float f) {
        return modifier.e(new f50(f));
    }

    public static final boolean c(int i, long j, int i2) {
        int iJ = bd3.j(j);
        if (i > bd3.h(j) || iJ > i) {
            return false;
        }
        return i2 <= bd3.g(j) && bd3.i(j) <= i2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public static ks7 d(w1a w1aVar, int i, int i2, int i3, int i4, int i5, ls7 ls7Var, List list, p09[] p09VarArr, int i6) {
        int i7;
        float f;
        boolean z;
        int i8;
        int i9;
        int i10;
        List list2 = list;
        int i11 = i6;
        long j = i5;
        int[] iArr = new int[i11];
        int iMax = 0;
        int i12 = 0;
        int i13 = 0;
        boolean z2 = false;
        int i14 = 0;
        int iMin = 0;
        float f2 = 0.0f;
        while (i12 < i11) {
            fs7 fs7Var = (fs7) list2.get(i12);
            long j2 = j;
            x1a x1aVarC = kjd.c(fs7Var);
            float fD = kjd.d(x1aVarC);
            if (z2) {
                z2 = true;
            } else {
                ykf ykfVar = x1aVarC != null ? x1aVarC.c : null;
                if (ykfVar != null ? ykfVar instanceof ck3 : false) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (fD > 0.0f) {
                f2 += fD;
                i13++;
            } else {
                int i15 = i3 - i14;
                p09 p09VarZ = p09VarArr[i12];
                if (p09VarZ == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i9 = i15;
                        i10 = Integer.MAX_VALUE;
                    } else if (i15 < 0) {
                        i9 = i15;
                        i10 = 0;
                    } else {
                        i10 = i15;
                        i9 = i10;
                    }
                    p09VarZ = fs7Var.z(w1aVar.c(0, i10, i4, false));
                } else {
                    i9 = i15;
                }
                int iJ = w1aVar.j(p09VarZ);
                int iH = w1aVar.h(p09VarZ);
                iArr[i12] = iJ;
                int i16 = i9 - iJ;
                if (i16 < 0) {
                    i16 = 0;
                }
                iMin = Math.min(i5, i16);
                i14 += iJ + iMin;
                iMax = Math.max(iMax, iH);
                p09VarArr[i12] = p09VarZ;
            }
            i12++;
            j = j2;
        }
        long j3 = j;
        boolean z3 = true;
        if (i13 == 0) {
            i14 -= iMin;
            i7 = 0;
        } else {
            long j4 = ((long) (i13 - 1)) * j3;
            long jRound = ((long) ((i3 != Integer.MAX_VALUE ? i3 : i) - i14)) - j4;
            if (jRound < 0) {
                jRound = 0;
            }
            float f3 = jRound / f2;
            int i17 = 0;
            while (i17 < i11) {
                jRound -= (long) Math.round(kjd.d(kjd.c((fs7) list2.get(i17))) * f3);
                i17++;
                j4 = j4;
            }
            long j5 = j4;
            int i18 = 0;
            int i19 = 0;
            while (i19 < i11) {
                if (p09VarArr[i19] == null) {
                    fs7 fs7Var2 = (fs7) list2.get(i19);
                    x1a x1aVarC2 = kjd.c(fs7Var2);
                    float fD2 = kjd.d(x1aVarC2);
                    if (fD2 <= 0.0f) {
                        m86.b("All weights <= 0 should have placeables");
                    }
                    int iSignum = Long.signum(jRound);
                    f = f3;
                    jRound -= (long) iSignum;
                    int iMax2 = Math.max(0, Math.round(f * fD2) + iSignum);
                    z = z3;
                    p09 p09VarZ2 = fs7Var2.z(w1aVar.c((!(x1aVarC2 != null ? x1aVarC2.b : z3) || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i4, z));
                    int iJ2 = w1aVar.j(p09VarZ2);
                    int iH2 = w1aVar.h(p09VarZ2);
                    iArr[i19] = iJ2;
                    i18 += iJ2;
                    int iMax3 = Math.max(iMax, iH2);
                    p09VarArr[i19] = p09VarZ2;
                    iMax = iMax3;
                } else {
                    f = f3;
                    z = z3;
                }
                i19++;
                f3 = f;
                list2 = list;
                i11 = i6;
                z3 = z;
            }
            i7 = (int) (((long) i18) + j5);
            int i20 = i3 - i14;
            if (i7 < 0) {
                i7 = 0;
            }
            if (i7 > i20) {
                i7 = i20;
            }
        }
        int i21 = 0;
        if (z2) {
            int iMax4 = 0;
            int iMax5 = 0;
            while (i21 < i6) {
                p09 p09Var = p09VarArr[i21];
                p09Var.getClass();
                Object objC = p09Var.C();
                x1a x1aVar = objC instanceof x1a ? (x1a) objC : null;
                ykf ykfVar2 = x1aVar != null ? x1aVar.c : null;
                Integer numC = ykfVar2 != null ? ykfVar2.c(p09Var) : null;
                if (numC != null) {
                    int iIntValue = numC.intValue();
                    int iH3 = w1aVar.h(p09Var);
                    iMax4 = Math.max(iMax4, iIntValue != Integer.MIN_VALUE ? numC.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = iH3;
                    }
                    iMax5 = Math.max(iMax5, iH3 - iIntValue);
                }
                i21++;
            }
            i21 = iMax5;
            i8 = iMax4;
        } else {
            i8 = 0;
        }
        int i22 = i14 + i7;
        int iMax6 = Math.max(i22 < 0 ? 0 : i22, i);
        int iMax7 = Math.max(iMax, Math.max(i2, i21 + i8));
        int[] iArr2 = new int[i6];
        w1aVar.b(iMax6, iArr, iArr2, ls7Var);
        return w1aVar.e(p09VarArr, ls7Var, i8, iArr2, iMax6, iMax7);
    }

    public a b(Context context, Looper looper, x23 x23Var, Object obj, ah5 ah5Var, bh5 bh5Var) {
        a c9dVar;
        int i = this.a;
        switch (i) {
            case 0:
                Object obj2 = x23Var.f;
                Integer num = (Integer) x23Var.g;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new e6b(context, looper, x23Var, bundle, ah5Var, bh5Var);
            case 1:
                throw ch0.d(obj);
            case 5:
                return new z8d(context, looper, x23Var, (x8d) obj, (g7d) ah5Var, (g7d) bh5Var);
            case 8:
                return new y8d(context, looper, x23Var, (GoogleSignInOptions) obj, (g7d) ah5Var, (g7d) bh5Var);
            case 13:
                return new uif(context, looper, 148, x23Var, ah5Var, bh5Var);
            default:
                g7d g7dVar = (g7d) ah5Var;
                g7d g7dVar2 = (g7d) bh5Var;
                switch (i) {
                    case 2:
                        return new o8d(context, looper, 308, x23Var, g7dVar, g7dVar2);
                    case 3:
                        return new d7d(context, looper, 449, x23Var, g7dVar, g7dVar2);
                    case 4:
                        return new n8d(context, looper, x23Var, (t0c) obj, g7dVar, g7dVar2);
                    case 5:
                    case 8:
                    case 13:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case 6:
                        c9dVar = new c9d(context, looper, x23Var, g7dVar, g7dVar2);
                        break;
                    case 7:
                        c9dVar = new s8d(context, looper, x23Var, g7dVar, g7dVar2);
                        break;
                    case 9:
                        return new wrf(context, looper, 126, x23Var, g7dVar, g7dVar2);
                    case 10:
                        c9dVar = new toe(context, looper, x23Var, g7dVar, g7dVar2);
                        break;
                    case 11:
                        return new kle(context, looper, 457, x23Var, g7dVar, g7dVar2);
                    case 12:
                        context.getClass();
                        looper.getClass();
                        ((xu) obj).getClass();
                        return new cef(context, looper, 380, x23Var, g7dVar, g7dVar2);
                    case 14:
                        return new ore(context, looper, 258, x23Var, g7dVar, g7dVar2);
                }
                return c9dVar;
        }
    }
}
