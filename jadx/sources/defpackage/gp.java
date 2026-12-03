package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gp extends t08 implements c63, oc4, sv6 {
    public final r58 C1;
    public final boolean D1;
    public final float E1;
    public final wv2 F1;
    public final ma5 G1;
    public zp H1;
    public float I1;
    public boolean K1;
    public yw9 M1;
    public ax9 N1;
    public long J1 = 0;
    public final g68 L1 = new g68();

    public gp(r58 r58Var, boolean z, float f, wv2 wv2Var, ma5 ma5Var) {
        this.C1 = r58Var;
        this.D1 = z;
        this.E1 = f;
        this.F1 = wv2Var;
        this.G1 = ma5Var;
    }

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    @Override // defpackage.t08
    public final void S0() {
        wye.e(O0(), null, null, new sf9(this, (jf3) null, 12), 3);
    }

    @Override // defpackage.t08
    public final void T0() throws InterruptedException {
        yw9 yw9Var = this.M1;
        if (yw9Var != null) {
            this.N1 = null;
            pof.b(this);
            zw9 zw9Var = yw9Var.d;
            ax9 ax9Var = (ax9) ((LinkedHashMap) zw9Var.b).get(this);
            if (ax9Var != null) {
                ax9Var.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) zw9Var.b;
                ax9 ax9Var2 = (ax9) linkedHashMap.get(this);
                if (ax9Var2 != null) {
                }
                linkedHashMap.remove(this);
                yw9Var.c.add(ax9Var);
            }
        }
    }

    @Override // defpackage.sv6, defpackage.rs7
    public final void a(long j) {
        float fK0;
        this.K1 = true;
        p24 p24Var = anf.j(this).M1;
        this.J1 = jwe.f(j);
        float f = this.E1;
        if (Float.isNaN(f)) {
            long j2 = this.J1;
            float fD = d8b.d(j2);
            fK0 = nh8.d((((long) Float.floatToRawIntBits(d8b.b(j2))) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32)) / 2.0f;
            if (this.D1) {
                fK0 += p24Var.k0(10.0f);
            }
        } else {
            fK0 = p24Var.k0(f);
        }
        this.I1 = fK0;
        g68 g68Var = this.L1;
        Object[] objArr = g68Var.a;
        int i = g68Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            a1((g89) objArr[i2]);
        }
        g68Var.d();
    }

    public final void a1(g89 g89Var) {
        ax9 ax9Var;
        if (!(g89Var instanceof e89)) {
            if (g89Var instanceof f89) {
                ax9 ax9Var2 = this.N1;
                if (ax9Var2 != null) {
                    ax9Var2.d();
                    return;
                }
                return;
            }
            if (!(g89Var instanceof d89) || (ax9Var = this.N1) == null) {
                return;
            }
            ax9Var.d();
            return;
        }
        e89 e89Var = (e89) g89Var;
        long j = this.J1;
        float f = this.I1;
        yw9 yw9Var = this.M1;
        if (yw9Var == null) {
            Object obj = (View) ijf.d(this, AndroidCompositionLocals_androidKt.f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    g8a.k("Couldn't find a valid parent for ", obj, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?");
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    yw9 yw9Var2 = new yw9(viewGroup.getContext());
                    viewGroup.addView(yw9Var2);
                    yw9Var = yw9Var2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof yw9) {
                        yw9Var = (yw9) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.M1 = yw9Var;
        }
        ArrayList arrayList = yw9Var.b;
        zw9 zw9Var = yw9Var.d;
        LinkedHashMap linkedHashMap = (LinkedHashMap) zw9Var.b;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) zw9Var.b;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) zw9Var.c;
        ax9 ax9Var3 = (ax9) linkedHashMap.get(this);
        if (ax9Var3 == null) {
            ArrayList arrayList2 = yw9Var.c;
            arrayList2.getClass();
            ax9Var3 = (ax9) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (ax9Var3 == null) {
                if (yw9Var.e > kv2.k(arrayList)) {
                    ax9Var3 = new ax9(yw9Var.getContext());
                    yw9Var.addView(ax9Var3);
                    arrayList.add(ax9Var3);
                } else {
                    ax9Var3 = (ax9) arrayList.get(yw9Var.e);
                    gp gpVar = (gp) linkedHashMap3.get(ax9Var3);
                    if (gpVar != null) {
                        gpVar.N1 = null;
                        pof.b(gpVar);
                        ax9 ax9Var4 = (ax9) linkedHashMap2.get(gpVar);
                        if (ax9Var4 != null) {
                        }
                        linkedHashMap2.remove(gpVar);
                        ax9Var3.c();
                    }
                }
                int i2 = yw9Var.e;
                if (i2 < yw9Var.a - 1) {
                    yw9Var.e = i2 + 1;
                } else {
                    yw9Var.e = 0;
                }
            }
            linkedHashMap2.put(this, ax9Var3);
            linkedHashMap3.put(ax9Var3, this);
        }
        ax9 ax9Var5 = ax9Var3;
        ax9Var5.b(e89Var, this.D1, j, qr7.o(f), this.F1.a(), ((ww9) this.G1.invoke()).a, new b1(this, 5));
        this.N1 = ax9Var5;
        pof.b(this);
    }

    @Override // defpackage.oc4
    public final void w0(nw6 nw6Var) throws InterruptedException {
        si1 si1Var = nw6Var.a;
        nw6Var.a();
        zp zpVar = this.H1;
        if (zpVar != null) {
            float f = this.I1;
            long jA = this.F1.a();
            float fFloatValue = ((Number) ((yr) zpVar.c).e()).floatValue();
            if (fFloatValue > 0.0f) {
                long jC = qv2.c(fFloatValue, jA);
                if (zpVar.a) {
                    float fD = d8b.d(si1Var.f());
                    float fB = d8b.b(si1Var.f());
                    b20 b20Var = si1Var.b;
                    long jL = b20Var.L();
                    b20Var.B().i();
                    try {
                        ((h9d) b20Var.a).q(0.0f, 0.0f, fD, fB, 1);
                        pc4.a0(nw6Var, jC, f, 0L, 0.0f, null, 124);
                        ch0.u(b20Var, jL);
                    } catch (Throwable th) {
                        ch0.u(b20Var, jL);
                        throw th;
                    }
                } else {
                    pc4.a0(nw6Var, jC, f, 0L, 0.0f, null, 124);
                }
            }
        }
        qi1 qi1VarB = si1Var.b.B();
        ax9 ax9Var = this.N1;
        if (ax9Var != null) {
            ax9Var.e(this.J1, qr7.o(this.I1), this.F1.a(), ((ww9) this.G1.invoke()).a);
            ax9Var.draw(dk.a(qi1VarB));
        }
    }
}
