package defpackage;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a8e extends e5e {
    public final v4e f;
    public e5e g;
    public g5e h;
    public final /* synthetic */ b8e i;

    public a8e(b8e b8eVar, v4e v4eVar) {
        Objects.requireNonNull(b8eVar);
        this.i = b8eVar;
        this.f = v4eVar;
        g5e g5eVar = b8eVar.c;
        this.h = g5eVar;
        this.g = g5eVar.a(v4eVar);
    }

    @Override // defpackage.e5e
    public final f7e a(a5e a5eVar) {
        vfe vfeVar = (vfe) a5eVar.c;
        if (vfeVar == null) {
            vfeVar = new vfe(this.i.c, null);
        }
        g5e g5eVar = vfeVar.a;
        g5e g5eVar2 = this.h;
        v4e v4eVar = this.f;
        if (g5eVar2 == null || !g5eVar.b().equals(this.h.b())) {
            v4eVar.b(l2e.a, new u4e(x4e.f));
            this.g.c();
            this.h = g5eVar;
            e5e e5eVar = this.g;
            this.g = g5eVar.a(v4eVar);
            ((jce) v4eVar).b.M.b(2, "Load balancer changed from {0} to {1}", e5eVar.getClass().getSimpleName(), this.g.getClass().getSimpleName());
        }
        Object obj = vfeVar.b;
        if (obj != null) {
            ((jce) v4eVar).b.M.b(1, "Load-balancing config: {0}", obj);
        }
        e5e e5eVar2 = this.g;
        z4e z4eVar = new z4e();
        List list = a5eVar.a;
        z4eVar.a = list;
        r1e r1eVar = a5eVar.b;
        z4eVar.b = obj;
        return e5eVar2.a(new a5e(list, r1eVar, obj));
    }

    @Override // defpackage.e5e
    public final void b(f7e f7eVar) {
        this.g.b(f7eVar);
    }

    @Override // defpackage.e5e
    public final void c() {
        this.g.c();
        this.g = null;
    }

    @Override // defpackage.e5e
    public final void d() {
        this.g.d();
    }
}
