package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c0c extends dv9 implements bb5 {
    public final /* synthetic */ Function1 X;
    public final /* synthetic */ rd6 Y;
    public final /* synthetic */ iz2 Z;
    public ko9 b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ g0c e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ h0c g;
    public final /* synthetic */ nr4 y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0c(g0c g0cVar, Function1 function1, h0c h0cVar, Function1 function2, rd6 rd6Var, iz2 iz2Var, nr4 nr4Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.e = g0cVar;
        this.f = function1;
        this.g = h0cVar;
        this.X = function2;
        this.Y = rd6Var;
        this.Z = iz2Var;
        this.y1 = nr4Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        c0c c0cVar = new c0c(this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, jf3Var);
        c0cVar.d = obj;
        return c0cVar;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((c0c) create((ztb) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:39:0x012b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0133  */
    /* JADX WARN: Code duplicated, block: B:45:0x014b  */
    /* JADX WARN: Code duplicated, block: B:47:0x014f  */
    /* JADX WARN: Code duplicated, block: B:51:0x016d  */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object objB;
        ko9 ko9Var;
        g0c g0cVar;
        boolean z;
        Object objE;
        double d;
        double d2;
        rd6 rd6Var;
        int i;
        ekb ekbVar;
        double dA;
        long jA;
        String str;
        ekb ekbVar2;
        h0c h0cVar;
        double d3;
        List list;
        int i2;
        int iCeil;
        long j;
        double dA2;
        String str2;
        h0c h0cVar2 = this.g;
        double d4 = h0cVar2.g;
        ztb ztbVar = (ztb) this.d;
        int i3 = this.c;
        iic iicVar = iic.a;
        g0c g0cVar2 = this.e;
        zh3 zh3Var = zh3.a;
        if (i3 != 0) {
            if (i3 == 1) {
                mwc.g(obj);
                objB = obj;
            } else {
                if (i3 != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ko9 ko9Var2 = this.b;
                mwc.g(obj);
                g0cVar = g0cVar2;
                ko9Var = ko9Var2;
                objE = obj;
                z = true;
            }
            if (((Boolean) objE).booleanValue()) {
                this.f.invoke(Boolean.FALSE);
                d = ko9Var.a;
                d2 = h0cVar2.f * d4;
                rd6Var = this.Y;
                if (d >= d2) {
                    ekbVar2 = g0cVar.h;
                    if (ekbVar2 != null) {
                        ekbVar2.cancel(null);
                    }
                    g0cVar.h = null;
                    h0cVar = g0cVar.e;
                    d3 = h0cVar.b;
                    if (d3 > 0.0d) {
                        i2 = g0cVar.g + 1;
                        iCeil = (int) Math.ceil(h0cVar.g / d3);
                        g0cVar.g = iCeil;
                        if (i2 <= iCeil) {
                            j = (long) h0cVar.a;
                            dA2 = g0cVar.a(1.0d, "step_intensity");
                            str2 = g0cVar.i;
                            if (str2 != null) {
                                wye.e(g0cVar.b, null, null, new e0c(i2, iCeil, g0cVar, str2, dA2, j, null), 3);
                            }
                        }
                    }
                    g0cVar.f = z;
                    this.X.invoke(new Double(d4));
                    ma maVar = rd6Var.b;
                    list = (List) this.Z.i.get("complete");
                    if (list == null) {
                        list = bn4.a;
                    }
                    maVar.j(list, this.y1);
                    return iicVar;
                }
                rd6Var.f(h0cVar2.d, tn6.b(new Double(0.0d)), g0cVar.j);
                i = g0cVar.g;
                g0cVar.g = 0;
                if (i > 0) {
                    ekbVar = g0cVar.h;
                    if (ekbVar != null) {
                        ekbVar.cancel(null);
                    }
                    g0cVar.h = null;
                    dA = g0cVar.a(0.6d, "ratchet_intensity");
                    jA = (long) g0cVar.a(12.0d, "ratchet_interval_ms");
                    str = g0cVar.i;
                    if (str != null) {
                        g0cVar.h = wye.e(g0cVar.a, null, null, new f0c(i, g0cVar, str, dA, jA, null), 3);
                        return iicVar;
                    }
                }
            }
            return iicVar;
        }
        mwc.g(obj);
        this.d = ztbVar;
        this.c = 1;
        objB = hzb.b(ztbVar, this, 3);
        if (objB == zh3Var) {
            return zh3Var;
        }
        b59 b59Var = (b59) objB;
        if (!g0cVar2.f) {
            b59Var.a();
            int i4 = (int) (b59Var.c & 4294967295L);
            float fIntBitsToFloat = Float.intBitsToFloat(i4);
            ko9Var = new ko9();
            g0cVar = g0cVar2;
            z = true;
            lo5 lo5Var = new lo5(ko9Var, fIntBitsToFloat, ztbVar, this.e, this.f, this.X);
            lo5Var.invoke(new Float(Float.intBitsToFloat(i4)));
            long j2 = b59Var.a;
            b9a b9aVar = new b9a(lo5Var, 25);
            this.d = null;
            this.b = ko9Var;
            this.c = 2;
            objE = ub4.e(ztbVar, j2, b9aVar, this);
            if (objE == zh3Var) {
                return zh3Var;
            }
            if (((Boolean) objE).booleanValue()) {
                this.f.invoke(Boolean.FALSE);
                d = ko9Var.a;
                d2 = h0cVar2.f * d4;
                rd6Var = this.Y;
                if (d >= d2) {
                    ekbVar2 = g0cVar.h;
                    if (ekbVar2 != null) {
                        ekbVar2.cancel(null);
                    }
                    g0cVar.h = null;
                    h0cVar = g0cVar.e;
                    d3 = h0cVar.b;
                    if (d3 > 0.0d) {
                        i2 = g0cVar.g + 1;
                        iCeil = (int) Math.ceil(h0cVar.g / d3);
                        g0cVar.g = iCeil;
                        if (i2 <= iCeil) {
                            j = (long) h0cVar.a;
                            dA2 = g0cVar.a(1.0d, "step_intensity");
                            str2 = g0cVar.i;
                            if (str2 != null) {
                                wye.e(g0cVar.b, null, null, new e0c(i2, iCeil, g0cVar, str2, dA2, j, null), 3);
                            }
                        }
                    }
                    g0cVar.f = z;
                    this.X.invoke(new Double(d4));
                    ma maVar2 = rd6Var.b;
                    list = (List) this.Z.i.get("complete");
                    if (list == null) {
                        list = bn4.a;
                    }
                    maVar2.j(list, this.y1);
                    return iicVar;
                }
                rd6Var.f(h0cVar2.d, tn6.b(new Double(0.0d)), g0cVar.j);
                i = g0cVar.g;
                g0cVar.g = 0;
                if (i > 0) {
                    ekbVar = g0cVar.h;
                    if (ekbVar != null) {
                        ekbVar.cancel(null);
                    }
                    g0cVar.h = null;
                    dA = g0cVar.a(0.6d, "ratchet_intensity");
                    jA = (long) g0cVar.a(12.0d, "ratchet_interval_ms");
                    str = g0cVar.i;
                    if (str != null) {
                        g0cVar.h = wye.e(g0cVar.a, null, null, new f0c(i, g0cVar, str, dA, jA, null), 3);
                        return iicVar;
                    }
                }
            }
        }
        return iicVar;
    }
}
