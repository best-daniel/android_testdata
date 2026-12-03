package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cic {
    public u5c a;
    public u5c b;
    public int c;
    public Long d;
    public boolean e;

    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    public final void a(t3c t3cVar) {
        u5c u5cVar;
        t3c t3cVar2;
        this.e = false;
        u5c u5cVar2 = this.a;
        if (rg6.d(t3cVar, u5cVar2 != null ? (t3c) u5cVar2.c : null)) {
            return;
        }
        String str = t3cVar.a.b;
        u5c u5cVar3 = this.a;
        boolean zD = rg6.d(str, (u5cVar3 == null || (t3cVar2 = (t3c) u5cVar3.c) == null) ? null : t3cVar2.a.b);
        u5c u5cVar4 = this.a;
        if (zD) {
            if (u5cVar4 != null) {
                u5cVar4.c = t3cVar;
                return;
            }
            return;
        }
        this.a = new u5c(5, u5cVar4, t3cVar);
        this.b = null;
        int length = t3cVar.a.b.length() + this.c;
        this.c = length;
        if (length > 100000) {
            u5c u5cVar5 = this.a;
            if ((u5cVar5 != null ? (u5c) u5cVar5.b : null) == null) {
                return;
            }
            while (true) {
                if (u5cVar5 == null) {
                    u5cVar = null;
                } else {
                    u5c u5cVar6 = (u5c) u5cVar5.b;
                    if (u5cVar6 != null) {
                        u5cVar = (u5c) u5cVar6.b;
                    } else {
                        u5cVar = null;
                    }
                }
                if (u5cVar == null) {
                    break;
                } else {
                    u5cVar5 = (u5c) u5cVar5.b;
                }
            }
            if (u5cVar5 != null) {
                u5cVar5.b = null;
            }
        }
    }
}
