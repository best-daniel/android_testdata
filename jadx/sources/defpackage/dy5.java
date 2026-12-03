package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dy5 {
    public final yx5 a;
    public final pr5 b;
    public final pr5 c;
    public final pr5 d;
    public final q1 e;
    public final cf3 f;
    public final mz5 g;
    public final HashMap h;
    public ekb i;
    public long j;
    public ekb k;
    public Long l;
    public boolean m;
    public boolean n;

    public dy5(yx5 yx5Var, au5 au5Var, xu5 xu5Var, pr5 pr5Var, pr5 pr5Var2, pr5 pr5Var3, q1 q1Var) {
        yx5Var.getClass();
        xu5Var.getClass();
        this.a = yx5Var;
        this.b = pr5Var;
        this.c = pr5Var2;
        this.d = pr5Var3;
        this.e = q1Var;
        xrb xrbVarB = f6f.b();
        fv3 fv3Var = q84.a;
        this.f = qkf.a(jkf.u(xrbVarB, in7.a));
        String str = au5Var.e;
        boolean z = au5Var.s;
        long j = au5Var.g;
        List list = au5Var.h;
        ArrayList arrayList = new ArrayList(kv2.d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zq5) it.next()).a);
        }
        Integer num = au5Var.i;
        long jIntValue = ((long) (num != null ? num.intValue() : 5242880)) * 2;
        Integer num2 = au5Var.j;
        this.g = new mz5(str, xu5Var, z, j, arrayList, jIntValue, Math.min(num2 != null ? num2.intValue() : 2048, 16384));
        this.h = new HashMap();
        this.j = 1000L;
        wye.e(this.f, null, null, new ay5(this, null, 0), 3);
    }

    public final void a(jz5 jz5Var) {
        this.e.invoke(new y53(20, this, jz5Var));
    }
}
