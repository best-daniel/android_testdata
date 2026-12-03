package defpackage;

import android.os.Build;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d7f {
    public static final void a(int i, Modifier modifier, long j, long j2, z23 z23Var, bb5 bb5Var, z23 z23Var2, Composer composer, int i2) {
        long j3;
        bb5 bb5Var2;
        int i3;
        bb5 bb5Var3;
        long j4;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1445190381);
        int i4 = i2 | (qc5Var.e(i) ? 4 : 2) | (qc5Var.g(modifier) ? 32 : 16) | (qc5Var.f(j) ? 256 : 128) | 197632;
        if (qc5Var.V(i4 & 1, (599187 & i4) != 599186)) {
            qc5Var.a0();
            if ((i2 & 1) == 0 || qc5Var.D()) {
                long jC = aw2.c(h99.c, qc5Var);
                i3 = i4 & (-7169);
                bb5Var3 = p33.a;
                j4 = jC;
            } else {
                qc5Var.Y();
                i3 = i4 & (-7169);
                j4 = j2;
                bb5Var3 = bb5Var;
            }
            qc5Var.r();
            b(modifier, j, j4, z23Var, bb5Var3, z23Var2, qc5Var, (i3 >> 3) & 524286);
            j3 = j4;
            bb5Var2 = bb5Var3;
        } else {
            qc5Var.Y();
            j3 = j2;
            bb5Var2 = bb5Var;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ayb(i, modifier, j, j3, z23Var, bb5Var2, z23Var2, i2);
        }
    }

    public static final void b(Modifier modifier, long j, long j2, z23 z23Var, bb5 bb5Var, z23 z23Var2, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(148841506);
        if ((i & 6) == 0) {
            i2 = (qc5Var2.g(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var2.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var2.f(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var2.i(z23Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var2.i(bb5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var2.i(z23Var2) ? 131072 : 65536;
        }
        if (qc5Var2.V(i2 & 1, (74899 & i2) != 74898)) {
            int i3 = i2 << 3;
            qc5Var = qc5Var2;
            etb.a(sta.b(modifier, false, new foa(5)), null, j, j2, 0.0f, xse.k(-1815327065, new rra(z23Var2, bb5Var, z23Var), qc5Var2), qc5Var, (i3 & 896) | 12582912 | (i3 & 7168), 114);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ayb(modifier, j, j2, z23Var, bb5Var, z23Var2, i);
        }
    }

    public static s12 c(uc2 uc2Var, w02 w02Var, boolean z) {
        uc2Var.getClass();
        boolean z2 = uc2Var.m;
        s12 s12Var = s12.RECEIVED;
        if (z2) {
            return s12Var;
        }
        s12 s12Var2 = s12.OWN_ROOM;
        if (!z) {
            return w02Var != null ? rg6.d(w02Var.f, Boolean.TRUE) : false ? s12Var2 : s12Var;
        }
        if ((w02Var != null ? w02Var.b : null) != v02.ASSISTANT) {
            return s12Var2;
        }
        return rg6.d(w02Var.f, Boolean.FALSE) ? s12Var : s12.CHARACTER_AGENT;
    }

    public static final Modifier d(ws6 ws6Var, ma5 ma5Var, Composer composer, int i) {
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(263550958);
        if (Build.VERSION.SDK_INT < 30) {
            qc5Var.q(false);
            return r08.b;
        }
        View view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
        v45 v45Var = (v45) qc5Var.k(h63.i);
        boolean zG = qc5Var.g(view);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (zG || objS == j48Var) {
            objS = new ct6(view);
            qc5Var.o0(objS);
        }
        ct6 ct6Var = (ct6) objS;
        boolean zI = ((((i & 112) ^ 48) > 32 && qc5Var.i(ws6Var)) || (i & 48) == 32) | qc5Var.i(ct6Var) | qc5Var.i(v45Var);
        Object objS2 = qc5Var.S();
        if (zI || objS2 == j48Var) {
            objS2 = new jl2(18, ct6Var, ws6Var, v45Var);
            qc5Var.o0(objS2);
        }
        xze.j((ma5) objS2, qc5Var);
        boolean zI2 = qc5Var.i(ct6Var);
        Object objS3 = qc5Var.S();
        if (zI2 || objS3 == j48Var) {
            objS3 = new yz5(ct6Var, 14);
            qc5Var.o0(objS3);
        }
        xze.c(ct6Var, (Function1) objS3, qc5Var);
        rs6 rs6Var = new rs6(ct6Var, ma5Var);
        qc5Var.q(false);
        return rs6Var;
    }

    public static void e(lrb lrbVar, int i, md3 md3Var) {
        long jB = lrbVar.b(i);
        List listC = lrbVar.c(jB);
        if (listC.isEmpty()) {
            return;
        }
        if (i == lrbVar.e() - 1) {
            g8a.p();
            return;
        }
        long jB2 = lrbVar.b(i + 1) - lrbVar.b(i);
        if (jB2 > 0) {
            md3Var.accept(new zk3(jB, jB2, listC));
        }
    }

    public static xg2 f(uc2 uc2Var, w02 w02Var, m92 m92Var) {
        i30 i30Var;
        String strF;
        uc2Var.getClass();
        boolean z = uc2Var.m;
        v02 v02Var = v02.ASSISTANT;
        if (!z) {
            if ((w02Var != null ? w02Var.b : null) != v02Var || !rg6.d(w02Var.f, Boolean.FALSE)) {
                return null;
            }
        }
        n12 n12Var = uc2Var.j;
        int i = n12Var == null ? -1 : tc2.a[n12Var.ordinal()];
        if (i == -1) {
            i30Var = uc2Var.k ? ou6.z : null;
        } else if (i == 1) {
            i30Var = ou6.w;
        } else {
            if (i != 2) {
                x21.d();
                return null;
            }
            i30Var = ou6.v;
        }
        if (i30Var == null) {
            return null;
        }
        if ((w02Var != null ? w02Var.b : null) == v02Var && rg6.d(w02Var.f, Boolean.FALSE)) {
            Set set = lq2.l;
            strF = naf.f(m92Var != null ? m92Var.d : null);
        } else {
            strF = uc2Var.n;
        }
        return new xg2(i30Var, strF);
    }

    public static String g(i30 i30Var, String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != 1564 && ((8206 > cCharAt || cCharAt >= 8208) && ((8234 > cCharAt || cCharAt >= 8239) && (8294 > cCharAt || cCharAt >= 8298)))) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            String strA = i30Var.a();
            return new i30(oe9.m("Someone else’s Pickle sent this file (", strA, "). Open it only if you trust the source."), oe9.m("다른 사람의 피클이 보낸 파일이에요(", strA, "). 출처를 신뢰할 수 있는 경우에만 열어 주세요."), oe9.m("ほかの人のピクルから届いたファイルです（", strA, "）。送信元を信頼できる場合のみ開いてください。"), oe9.m("Bu dosyayı (", strA, ") başka birinin Pickle’ı gönderdi. Yalnızca kaynağa güveniyorsan aç."), oe9.m("其他人的Pickle傳送了此檔案（", strA, "）。請只在信任來源時才開啟。")).a();
        }
        String strM = oe9.m("\u2068", string, "\u2069");
        String strA2 = i30Var.a();
        return new i30(ch0.j(strM, "’s Pickle sent this file (", strA2, "). Open it only if you trust the source."), ch0.j(strM, "님의 피클이 보낸 파일이에요(", strA2, "). 출처를 신뢰할 수 있는 경우에만 열어 주세요."), ch0.j(strM, "さんのピクルから届いたファイルです（", strA2, "）。送信元を信頼できる場合のみ開いてください。"), px3.j("Bu dosyayı (", strA2, ") ", strM, " kullanıcısının Pickle’ı gönderdi. Yalnızca kaynağa güveniyorsan aç."), ch0.j(strM, "的Pickle傳送了此檔案（", strA2, "）。請只在信任來源時才開啟。")).a();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0037  */
    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    public static zg2 h(uc2 uc2Var, w02 w02Var, m92 m92Var, boolean z) {
        uc2Var.getClass();
        vf2 vf2Var = null;
        if (c(uc2Var, w02Var, z) != s12.RECEIVED) {
            return null;
        }
        if (w02Var != null ? rg6.d(w02Var.f, Boolean.FALSE) : false) {
            vf2 vf2Var2 = w02Var.g;
            if (vf2Var2 != null) {
                if (vf2Var2.a.length() <= 0) {
                    vf2Var2 = null;
                }
                if (vf2Var2 != null) {
                    vf2Var = vf2Var2;
                } else if (m92Var != null) {
                    if (!m92Var.b()) {
                        m92Var = null;
                    }
                    if (m92Var != null) {
                        vf2Var = m92Var.d;
                    }
                }
            } else if (m92Var != null) {
                if (!m92Var.b()) {
                    m92Var = null;
                }
                if (m92Var != null) {
                    vf2Var = m92Var.d;
                }
            }
        }
        if (vf2Var != null) {
            String str = vf2Var.a;
            Set set = lq2.l;
            String strF = naf.f(vf2Var);
            return new zg2(str, strF != null ? strF : "");
        }
        String str2 = uc2Var.n;
        if (str2 == null) {
            str2 = "";
        }
        return new zg2("", str2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public static void i(lrb lrbVar, rrb rrbVar, md3 md3Var) {
        int iA;
        boolean z;
        long j = rrbVar.b;
        if (j == -9223372036854775807L) {
            iA = 0;
        } else {
            iA = lrbVar.a(j);
            if (iA == -1) {
                iA = lrbVar.e();
            }
            if (iA > 0 && lrbVar.b(iA - 1) == j) {
                iA--;
            }
        }
        if (j == -9223372036854775807L || iA >= lrbVar.e()) {
            z = false;
        } else {
            List listC = lrbVar.c(j);
            long jB = lrbVar.b(iA);
            if (listC.isEmpty()) {
                z = false;
            } else {
                long j2 = rrbVar.b;
                if (j2 < jB) {
                    md3Var.accept(new zk3(j2, jB - j2, listC));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i = iA; i < lrbVar.e(); i++) {
            e(lrbVar, i, md3Var);
        }
        if (rrbVar.a) {
            if (z) {
                iA--;
            }
            for (int i2 = 0; i2 < iA; i2++) {
                e(lrbVar, i2, md3Var);
            }
            if (z) {
                md3Var.accept(new zk3(lrbVar.b(iA), j - lrbVar.b(iA), lrbVar.c(j)));
            }
        }
    }
}
