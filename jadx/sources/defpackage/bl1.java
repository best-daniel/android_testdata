package defpackage;

import android.app.PendingIntent;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bl1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bl1(w4b w4bVar, boolean[] zArr, boolean z, Function1 function1) {
        this.a = 0;
        this.c = w4bVar;
        this.d = zArr;
        this.b = z;
        this.e = function1;
    }

    @Override // defpackage.ma5
    public final Object invoke() throws PendingIntent.CanceledException {
        int i = this.a;
        boolean z = this.b;
        iic iicVar = iic.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                w4b w4bVar = (w4b) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Function1 function1 = (Function1) obj;
                if (w4bVar.c() != y4b.a) {
                    zArr[0] = true;
                    if (!z) {
                        function1.invoke(w4bVar.c() == y4b.b ? iha.b : iha.a);
                    }
                }
                break;
            case 1:
                p73 p73Var = (p73) obj3;
                String str = (String) obj2;
                f22 f22Var = ((jn2) obj).c;
                if (z) {
                    r93.z(p73Var, str);
                    f22Var.i = true;
                    if (f22Var.g == null) {
                        f22Var.h();
                    }
                    f22Var.c();
                }
                break;
            case 2:
                y68 y68Var = (y68) obj2;
                y68Var.setValue(Boolean.TRUE);
                wye.e((xh3) obj3, null, null, new lj1((bb5) obj, this.b, y68Var, (jf3) null, 2), 3);
                break;
            case 3:
                g53 g53Var = (g53) obj3;
                xh3 xh3Var = (xh3) obj2;
                s44 s44Var = (s44) ((y68) obj).getValue();
                g53Var.getClass();
                s44Var.getClass();
                xh3Var.getClass();
                int i2 = s44Var != g53Var.b ? 1 : 0;
                g53Var.b = s44Var;
                boolean z2 = g53Var.a;
                if (z != z2) {
                    float fA = g53Var.a(z2);
                    g53Var.a = z;
                    y68 y68Var2 = g53Var.d;
                    if (i2 != 0) {
                        ((tbb) y68Var2).setValue(Boolean.TRUE);
                        wye.e(xh3Var, null, bi3.d, new f43(g53Var, fA, z, null), 1);
                    } else {
                        ((tbb) y68Var2).setValue(Boolean.FALSE);
                    }
                }
                break;
            case 4:
                zk2.z((rr1) obj3, (wv1) obj2, (y68) obj, z);
                break;
            case 5:
                cl2 cl2Var = (cl2) obj3;
                hn2 hn2Var = (hn2) obj2;
                Function1 function2 = (Function1) obj;
                cl2Var.k();
                if (!z) {
                    cl2Var.w(null);
                } else if (!hn2Var.e()) {
                    function2.invoke(Boolean.FALSE);
                }
                break;
            case 6:
                pda pdaVar = (pda) obj3;
                bra braVar = (bra) obj2;
                rd6 rd6Var = (rd6) obj;
                if (!z) {
                    gda gdaVar = (gda) braVar.a;
                    if (gdaVar != null) {
                        gdaVar.a();
                    }
                    braVar.a = null;
                    int i3 = pdaVar.e;
                    kda kdaVar = pdaVar.c;
                    pdaVar.e = i3 + (kdaVar != null ? ((jda) kdaVar.c.getValue()).h : 0);
                    pdaVar.c = null;
                    pdaVar.d = null;
                    rd6Var.c(pf6.c);
                } else if (pdaVar.c == null) {
                    kda kdaVar2 = new kda();
                    kdaVar2.d = pdaVar.g;
                    pdaVar.c = kdaVar2;
                }
                break;
            default:
                List list = (List) obj3;
                gha ghaVar = (gha) obj2;
                q58 q58Var = (q58) obj;
                if (z && list.remove(ghaVar)) {
                    oe9.q((obb) q58Var, 1);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ bl1(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ bl1(Object obj, boolean z, Object obj2, Object obj3, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ bl1(boolean z, Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
