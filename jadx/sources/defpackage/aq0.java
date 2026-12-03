package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.j;
import androidx.emoji2.emojipicker.EmojiView;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aq0 implements p39, l08, av9 {
    public Object a;

    public aq0(int i) {
        switch (i) {
            case 1:
                this.a = new a8c();
                break;
            case 2:
                this.a = new ArrayList();
                break;
            case 3:
            case 4:
            case 8:
            case 10:
            case 11:
            default:
                this.a = new ArrayDeque(20);
                break;
            case 5:
                this.a = new d26(4, (byte) 0);
                break;
            case 6:
                this.a = new HashMap();
                break;
            case 7:
                o58 o58Var = oa6.a;
                this.a = new o58();
                break;
            case 9:
                this.a = new Object();
                break;
            case 12:
                this.a = j.f(Boolean.FALSE);
                break;
        }
    }

    public List A(lz6 lz6Var, int i, long j) {
        o58 o58Var = (o58) this.a;
        List list = (List) o58Var.b(i);
        if (list != null) {
            return list;
        }
        List listA = lz6Var.a(i);
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((fs7) listA.get(i2)).z(j));
        }
        o58Var.i(i, arrayList);
        return arrayList;
    }

    public abstract LinearLayout B();

    public abstract View C();

    public abstract Object D();

    public int[][] E() {
        int[][] iArr = (int[][]) this.a;
        if (iArr != null) {
            return iArr;
        }
        rg6.l("template");
        throw null;
    }

    public abstract long F();

    public abstract String G();

    public abstract Long H();

    public abstract List I();

    public void J() {
        ((cu4) this).t1();
    }

    public boolean K(int i) {
        cu4 cu4Var = (cu4) this;
        cu4Var.t1();
        return cu4Var.e2.a.a.get(i);
    }

    public boolean L() {
        cu4 cu4Var = (cu4) this;
        b8c b8cVarL0 = cu4Var.L0();
        return !b8cVarL0.p() && b8cVarL0.m(cu4Var.H0(), (a8c) this.a, 0L).g;
    }

    public boolean M() {
        cu4 cu4Var = (cu4) this;
        b8c b8cVarL0 = cu4Var.L0();
        return !b8cVarL0.p() && b8cVarL0.m(cu4Var.H0(), (a8c) this.a, 0L).a();
    }

    public boolean N() {
        cu4 cu4Var = (cu4) this;
        b8c b8cVarL0 = cu4Var.L0();
        return !b8cVarL0.p() && b8cVarL0.m(cu4Var.H0(), (a8c) this.a, 0L).f;
    }

    public boolean O() {
        cu4 cu4Var = (cu4) this;
        return cu4Var.Q0() == 3 && cu4Var.P0() && cu4Var.R0() == 0;
    }

    public void P(p59 p59Var) {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(p59Var);
        }
    }

    public abstract Object Q(JSONObject jSONObject);

    public void R(int i, Object obj, sc5 sc5Var, Object obj2) {
        if (rg6.d(obj, s43.a)) {
            f(i, sc5Var, null);
        }
    }

    public abstract Function1 S(nua nuaVar);

    public abstract void T(wo1 wo1Var);

    public abstract void U(int i, long j, boolean z);

    public void V() {
        int iE;
        int iE2;
        cu4 cu4Var = (cu4) this;
        if (cu4Var.L0().p() || cu4Var.U0()) {
            J();
            return;
        }
        b8c b8cVarL0 = cu4Var.L0();
        if (b8cVarL0.p()) {
            iE = -1;
        } else {
            int iH0 = cu4Var.H0();
            cu4Var.t1();
            int i = cu4Var.V1;
            if (i == 1) {
                i = 0;
            }
            cu4Var.t1();
            iE = b8cVarL0.e(iH0, i, cu4Var.W1);
        }
        if (iE == -1) {
            if (M() && L()) {
                U(cu4Var.H0(), -9223372036854775807L, false);
                return;
            } else {
                J();
                return;
            }
        }
        b8c b8cVarL1 = cu4Var.L0();
        if (b8cVarL1.p()) {
            iE2 = -1;
        } else {
            int iH1 = cu4Var.H0();
            cu4Var.t1();
            int i2 = cu4Var.V1;
            if (i2 == 1) {
                i2 = 0;
            }
            cu4Var.t1();
            iE2 = b8cVarL1.e(iH1, i2, cu4Var.W1);
        }
        if (iE2 == -1) {
            J();
        } else if (iE2 == cu4Var.H0()) {
            U(cu4Var.H0(), -9223372036854775807L, true);
        } else {
            U(iE2, -9223372036854775807L, false);
        }
    }

    public void W(int i, long j) {
        cu4 cu4Var = (cu4) this;
        long jJ0 = cu4Var.J0() + j;
        long jO0 = cu4Var.O0();
        if (jO0 != -9223372036854775807L) {
            jJ0 = Math.min(jJ0, jO0);
        }
        U(cu4Var.H0(), Math.max(jJ0, 0L), false);
    }

    public void X() {
        int iK;
        int iK2;
        int iK3;
        cu4 cu4Var = (cu4) this;
        if (cu4Var.L0().p() || cu4Var.U0()) {
            J();
            return;
        }
        b8c b8cVarL0 = cu4Var.L0();
        if (b8cVarL0.p()) {
            iK = -1;
        } else {
            int iH0 = cu4Var.H0();
            cu4Var.t1();
            int i = cu4Var.V1;
            if (i == 1) {
                i = 0;
            }
            cu4Var.t1();
            iK = b8cVarL0.k(iH0, i, cu4Var.W1);
        }
        boolean z = iK != -1;
        if (M() && !N()) {
            if (!z) {
                J();
                return;
            }
            b8c b8cVarL1 = cu4Var.L0();
            if (b8cVarL1.p()) {
                iK3 = -1;
            } else {
                int iH1 = cu4Var.H0();
                cu4Var.t1();
                int i2 = cu4Var.V1;
                if (i2 == 1) {
                    i2 = 0;
                }
                cu4Var.t1();
                iK3 = b8cVarL1.k(iH1, i2, cu4Var.W1);
            }
            if (iK3 == -1) {
                J();
                return;
            } else if (iK3 == cu4Var.H0()) {
                U(cu4Var.H0(), -9223372036854775807L, true);
                return;
            } else {
                U(iK3, -9223372036854775807L, false);
                return;
            }
        }
        if (z) {
            long jJ0 = cu4Var.J0();
            cu4Var.t1();
            if (jJ0 <= cu4Var.z2) {
                b8c b8cVarL2 = cu4Var.L0();
                if (b8cVarL2.p()) {
                    iK2 = -1;
                } else {
                    int iH2 = cu4Var.H0();
                    cu4Var.t1();
                    int i3 = cu4Var.V1;
                    if (i3 == 1) {
                        i3 = 0;
                    }
                    cu4Var.t1();
                    iK2 = b8cVarL2.k(iH2, i3, cu4Var.W1);
                }
                if (iK2 == -1) {
                    J();
                    return;
                } else if (iK2 == cu4Var.H0()) {
                    U(cu4Var.H0(), -9223372036854775807L, true);
                    return;
                } else {
                    U(iK2, -9223372036854775807L, false);
                    return;
                }
            }
        }
        U(cu4Var.H0(), 0L, false);
    }

    public abstract void Y(Object obj);

    public void Z(List list) {
        cu4 cu4Var = (cu4) this;
        cu4Var.t1();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(cu4Var.F1.d((xt7) list.get(i)));
        }
        cu4Var.f1(arrayList);
    }

    public void a(Bundle bundle) {
        bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", r());
    }

    public abstract void a0(fdc fdcVar);

    public abstract void b0();

    public void c0() {
        if (z0() > 0) {
            oq3.j("Did not write as much data as expected.");
        } else {
            if (z0() >= 0) {
                return;
            }
            oq3.j("Wrote more data than expected.");
        }
    }

    public void d() {
        EmojiView emojiView;
        for (int[] iArr : E()) {
            LinearLayout linearLayout = new LinearLayout(t());
            linearLayout.setOrientation(0);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            for (int i : iArr) {
                if (i == 0) {
                    emojiView = new EmojiView(t(), null);
                } else {
                    EmojiView emojiView2 = new EmojiView(t(), null);
                    emojiView2.setWillDrawVariantIndicator$emoji2_emojipicker_release(false);
                    emojiView2.setEmoji((CharSequence) I().get(i - 1));
                    emojiView2.setOnClickListener(v());
                    if (i == 1) {
                        B().post(new hw3(emojiView2, 11));
                    }
                    emojiView = emojiView2;
                }
                emojiView.setLayoutParams(new ViewGroup.LayoutParams(C().getWidth(), C().getHeight()));
                linearLayout.addView(emojiView);
            }
            B().addView(linearLayout);
        }
    }

    public abstract void d0(byte[] bArr, int i, int i2);

    public boolean e(int i, sc5 sc5Var, Object obj) {
        ArrayList arrayList = sc5Var.a;
        if (arrayList == null) {
            f(i, sc5Var, null);
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            if (!(obj2 instanceof mc5)) {
                if (!(obj2 instanceof sc5)) {
                    rr3.f(obj2, "Unexpected child source info ");
                    break;
                }
                if (e(i, (sc5) obj2, obj)) {
                    f(0, sc5Var, obj2);
                    return true;
                }
            } else if (obj2 == obj) {
                f(0, sc5Var, obj2);
                return true;
            }
        }
        return false;
    }

    public abstract void e0(int i, int i2);

    public void f(int i, sc5 sc5Var, Object obj) {
        ((ArrayList) this.a).add(new k43(i, null, null));
    }

    public abstract void f0(int i, int i2);

    public abstract void g(ny7 ny7Var);

    public abstract void g0(int i, int i2);

    public void h() {
        Pair pairX0;
        cu4 cu4Var = (cu4) this;
        a8c a8cVar = (a8c) cu4Var.a;
        cu4Var.t1();
        ArrayList arrayList = cu4Var.D1;
        int size = arrayList.size();
        int iMin = Math.min(Integer.MAX_VALUE, size);
        if (size <= 0 || iMin == 0) {
            return;
        }
        a39 a39Var = cu4Var.B2;
        int iN0 = cu4Var.N0(a39Var);
        long jE0 = cu4Var.E0(a39Var);
        b8c b8cVar = a39Var.a;
        cu4Var.X1++;
        for (int i = iMin - 1; i >= 0; i--) {
            arrayList.remove(i);
        }
        q5b q5bVar = cu4Var.d2;
        int[] iArr = q5bVar.b;
        int[] iArr2 = new int[iArr.length - iMin];
        int i2 = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            if (i4 < 0 || i4 >= iMin) {
                int i5 = i3 - i2;
                if (i4 >= 0) {
                    i4 -= iMin;
                }
                iArr2[i5] = i4;
            } else {
                i2++;
            }
        }
        cu4Var.d2 = new q5b(iArr2, new Random(q5bVar.a.nextLong()));
        r49 r49Var = new r49(arrayList, cu4Var.d2);
        if (b8cVar.p() || r49Var.p()) {
            boolean z = !b8cVar.p() && r49Var.p();
            pairX0 = cu4Var.X0(r49Var, z ? -1 : iN0, z ? -9223372036854775807L : jE0);
        } else {
            pairX0 = b8cVar.i(a8cVar, cu4Var.C1, iN0, mmc.I(jE0));
            Object obj = pairX0.first;
            if (r49Var.b(obj) == -1) {
                int iT = ku4.T(a8cVar, cu4Var.C1, cu4Var.V1, cu4Var.W1, obj, b8cVar, r49Var);
                if (iT != -1) {
                    b8cVar = b8cVar;
                    a8cVar = a8cVar;
                    r49Var.m(iT, a8cVar, 0L);
                    pairX0 = cu4Var.X0(r49Var, iT, mmc.T(a8cVar.j));
                } else {
                    b8cVar = b8cVar;
                    a8cVar = a8cVar;
                    pairX0 = cu4Var.X0(r49Var, -1, -9223372036854775807L);
                }
            }
            b8cVar = b8cVar;
            a8cVar = a8cVar;
            iN0 = iN0;
        }
        a39 a39VarW0 = cu4Var.W0(a39Var, r49Var, pairX0);
        int i6 = a39VarW0.e;
        if (i6 != 1 && i6 != 4 && iN0 >= 0 && iN0 < iMin) {
            if (ku4.T(a8cVar, cu4Var.C1, cu4Var.V1, cu4Var.W1, a39Var.b.a, b8cVar, r49Var) == -1) {
                a39VarW0 = cu4.V0(a39VarW0, 4);
            }
        }
        cu4Var.z1.g.c(20, 0, cu4Var.d2, iMin).b();
        cu4Var.r1(a39VarW0, 0, !a39VarW0.b.a.equals(cu4Var.B2.b.a), 4, cu4Var.K0(a39VarW0), -1, false);
    }

    public abstract void h0(int i, int i2);

    public abstract void i(nua nuaVar);

    public abstract void i0(int i, long j);

    @Override // defpackage.av9
    public Object j(InputStream inputStream) throws IOException {
        try {
            try {
                return Q(new JSONObject(((oo6) ((d26) this.a).b).j(inputStream)));
            } catch (JSONException e) {
                throw new IOException(e);
            }
        } catch (JSONException e2) {
            throw new IOException(e2);
        }
    }

    public abstract void j0(int i, long j);

    public abstract void k();

    public abstract void k0(int i, boolean z);

    public abstract Object l(Object obj);

    public abstract void l0(int i, String str);

    public abstract void m();

    public abstract void m0(int i, wxd wxdVar);

    public Object n(Object obj) {
        synchronized (((HashMap) this.a)) {
            try {
                if (((HashMap) this.a).containsKey(obj)) {
                    return ((HashMap) this.a).get(obj);
                }
                Object objL = l(obj);
                ((HashMap) this.a).put(obj, objL);
                return objL;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void n0(wxd wxdVar);

    public abstract mz6 o(int i, int i2, int i3, long j);

    public abstract void o0(byte[] bArr, int i);

    @Override // defpackage.l08
    public k08 p(b20 b20Var) {
        return new z31((xy4) this.a, 2);
    }

    public abstract void p0(int i, oxd oxdVar);

    public abstract Map q();

    public abstract void q0(int i, wxd wxdVar);

    public abstract String r();

    public abstract void r0(oxd oxdVar);

    public long s() {
        cu4 cu4Var = (cu4) this;
        b8c b8cVarL0 = cu4Var.L0();
        if (b8cVarL0.p()) {
            return -9223372036854775807L;
        }
        return mmc.T(b8cVarL0.m(cu4Var.H0(), (a8c) this.a, 0L).k);
    }

    public abstract void s0(byte b);

    public abstract Context t();

    public abstract void t0(int i);

    public abstract Object u();

    public abstract void u0(int i);

    public abstract View.OnClickListener v();

    public abstract void v0(int i);

    public abstract j97 w();

    public abstract void w0(long j);

    public abstract String x();

    public abstract void x0(long j);

    public abstract int y();

    public abstract void y0(String str);

    public abstract int z();

    public abstract int z0();

    public void b() {
    }

    public void c() {
    }

    public /* synthetic */ aq0(Object obj) {
        this.a = obj;
    }
}
