package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cc8 implements eca {
    public final cf3 a;
    public final rd6 b;
    public final kda c;

    public cc8(ky2 ky2Var, LinkedHashMap linkedHashMap, rd6 rd6Var, bca bcaVar, b bVar) {
        kda kdaVar;
        y28 y28Var = rd6Var.d;
        x03 x03Var = ky2Var.a;
        ma maVar = rd6Var.b;
        cf3 cf3VarI = sd6.i();
        this.a = cf3VarI;
        dt0 dt0Var = rd6Var.a;
        Map map = dt0Var.h;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kq7.d(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), new cg7((b) entry.getValue()));
        }
        dt0 dt0Var2 = new dt0(new c96(map, linkedHashMap2), dt0Var.a, dt0Var.b, dt0Var.c, dt0Var.d, dt0Var.e, dt0Var.f, dt0Var.g, cf3VarI);
        dt0Var2.n = dt0Var.n;
        int i = 1;
        dt0Var2.q = true;
        ma maVar2 = new ma(dt0Var2, this.a);
        i9 i9Var = maVar.c;
        i9Var.getClass();
        maVar2.c = i9Var;
        maVar2.o = maVar.o;
        kda kdaVar2 = x03Var != null ? new kda() : null;
        this.c = kdaVar2;
        dt0Var2.j = kdaVar2;
        dt0Var2.k = bVar;
        dt0Var2.l = dt0Var.l;
        maVar2.p = kdaVar2;
        kda kdaVar3 = kdaVar2;
        dt0 dt0Var3 = dt0Var2;
        rd6 rd6Var2 = new rd6(dt0Var3, maVar2, rd6Var.c, y28Var, rd6Var.e, this.a, null, null, null, null, rd6Var.h, rd6Var.i, rd6Var.j, rd6Var.k, 960);
        this.b = rd6Var2;
        rd6Var2.q = rd6Var.q;
        rd6Var2.r = rd6Var.r;
        Map map2 = rd6Var.t;
        map2.getClass();
        rd6Var2.t = map2;
        if (kdaVar3 != null) {
            kdaVar = kdaVar3;
            kdaVar.d = new oe6(this, i);
        } else {
            kdaVar = kdaVar3;
        }
        pf6.B(ky2Var.b, rd6Var2);
        if (x03Var != null) {
            pf6.F(x03Var, ky2Var.b, dt0Var3, kdaVar, bcaVar, this.a, new ge6(16, this, ky2Var));
            dt0Var3 = dt0Var3;
        }
        dt0Var3.l((r28) y28Var.a.get("skeleton-reveal"));
    }

    @Override // defpackage.eca
    public final void a(iz2 iz2Var) {
        iz2Var.getClass();
        kda kdaVar = this.c;
        if (kdaVar == null || !kdaVar.l()) {
            return;
        }
        pf6.A(iz2Var, this.b);
    }

    @Override // defpackage.eca
    public final rd6 getContext() {
        return this.b;
    }
}
