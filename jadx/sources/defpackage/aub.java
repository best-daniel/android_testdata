package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputResetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aub extends t08 implements f59, p24, e59 {
    public Object C1;
    public Object D1;
    public Object[] E1;
    public PointerInputEventHandler F1;
    public ekb G1;
    public t49 H1 = wtb.a;
    public final d78 I1;
    public final d78 J1;
    public final d78 K1;
    public t49 L1;
    public long M1;

    public aub(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.C1 = obj;
        this.D1 = obj2;
        this.E1 = objArr;
        this.F1 = pointerInputEventHandler;
        d78 d78Var = new d78(new ztb[16]);
        this.I1 = d78Var;
        this.J1 = d78Var;
        this.K1 = new d78(new ztb[16]);
        this.M1 = 0L;
    }

    @Override // defpackage.e59
    public final void G0() {
        c1();
    }

    @Override // defpackage.e59
    public final void M() {
        t49 t49Var = this.L1;
        if (t49Var == null) {
            return;
        }
        List list = t49Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((b59) list.get(i)).d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    b59 b59Var = (b59) list.get(i2);
                    long j = b59Var.a;
                    long j2 = b59Var.c;
                    long j3 = b59Var.b;
                    float f = b59Var.e;
                    boolean z = b59Var.d;
                    arrayList.add(new b59(j, j3, j2, false, f, j3, j2, z, z, b59Var.i, 0L, 1.0f, 0L));
                }
                t49 t49Var2 = new t49(arrayList, null);
                this.H1 = t49Var2;
                b1(t49Var2, u49.a);
                b1(t49Var2, u49.b);
                b1(t49Var2, u49.c);
                this.L1 = null;
                return;
            }
        }
    }

    @Override // defpackage.t08
    public final void T0() {
        c1();
    }

    public final Object a1(bb5 bb5Var, jf3 jf3Var) {
        ji1 ji1Var = new ji1(1, kxe.j(jf3Var));
        ji1Var.u();
        ztb ztbVar = new ztb(this, ji1Var);
        synchronized (this.J1) {
            this.I1.b(ztbVar);
            new k8a(kxe.j(kxe.b(ztbVar, ztbVar, bb5Var)), zh3.a).resumeWith(iic.a);
        }
        ji1Var.w(new ej8(ztbVar, 12));
        return ji1Var.s();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004c A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:6:0x000d, B:13:0x001b, B:14:0x0020, B:17:0x0023, B:20:0x002f, B:22:0x0037, B:24:0x003b, B:25:0x0040, B:26:0x0043, B:28:0x004c, B:30:0x0054, B:32:0x0058), top: B:41:0x000d }] */
    public final void b1(t49 t49Var, u49 u49Var) {
        Object[] objArr;
        int i;
        int i2;
        ztb ztbVar;
        ji1 ji1Var;
        ji1 ji1Var2;
        synchronized (this.J1) {
            d78 d78Var = this.K1;
            d78Var.c(d78Var.c, this.I1);
        }
        try {
            int iOrdinal = u49Var.ordinal();
            if (iOrdinal == 0) {
                d78 d78Var2 = this.K1;
                objArr = d78Var2.a;
                i = d78Var2.c;
                for (i2 = 0; i2 < i; i2++) {
                    ztbVar = (ztb) objArr[i2];
                    if (u49Var != ztbVar.d && (ji1Var = ztbVar.c) != null) {
                        ztbVar.c = null;
                        ji1Var.resumeWith(t49Var);
                    }
                }
            } else if (iOrdinal == 1) {
                d78 d78Var3 = this.K1;
                int i3 = d78Var3.c - 1;
                Object[] objArr2 = d78Var3.a;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        ztb ztbVar2 = (ztb) objArr2[i3];
                        if (u49Var == ztbVar2.d && (ji1Var2 = ztbVar2.c) != null) {
                            ztbVar2.c = null;
                            ji1Var2.resumeWith(t49Var);
                        }
                        i3--;
                    }
                }
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                d78 d78Var4 = this.K1;
                objArr = d78Var4.a;
                i = d78Var4.c;
                while (i2 < i) {
                    ztbVar = (ztb) objArr[i2];
                    if (u49Var != ztbVar.d) {
                    }
                }
            }
            this.K1.h();
        } catch (Throwable th) {
            this.K1.h();
            throw th;
        }
    }

    @Override // defpackage.p24
    public final float c() {
        return anf.j(this).M1.c();
    }

    public final void c1() {
        ekb ekbVar = this.G1;
        if (ekbVar != null) {
            ekbVar.y(new PointerInputResetException("Pointer input was reset"));
            this.G1 = null;
        }
    }

    @Override // defpackage.p24
    public final float d0() {
        return anf.j(this).M1.d0();
    }

    @Override // defpackage.r14, defpackage.e59
    public final void e() {
        c1();
    }

    @Override // defpackage.e59
    public final void z(t49 t49Var, u49 u49Var, long j) {
        this.M1 = j;
        if (u49Var == u49.a) {
            this.H1 = t49Var;
        }
        jf3 jf3Var = null;
        if (this.G1 == null) {
            this.G1 = wye.e(O0(), null, bi3.d, new wx9(this, jf3Var, 8), 1);
        }
        b1(t49Var, u49Var);
        List list = t49Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!cqf.e((b59) list.get(i))) {
                this.L1 = t49Var;
            }
        }
        t49Var = null;
        this.L1 = t49Var;
    }
}
