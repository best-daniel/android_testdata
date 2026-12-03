package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bq implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fq b;
    public final /* synthetic */ r1c c;

    public /* synthetic */ bq(fq fqVar, r1c r1cVar, int i) {
        this.a = i;
        this.b = fqVar;
        this.c = r1cVar;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        int i2 = 2;
        r1c r1cVar = this.c;
        fq fqVar = this.b;
        switch (i) {
            case 0:
                aq aqVar = fqVar.f;
                b1 b1Var = new b1(r1cVar, 6);
                oo9 oo9Var = new oo9();
                fqVar.e.d("dataBuilder", aqVar, new m8(i2, oo9Var, b1Var));
                Object obj = oo9Var.a;
                if (obj != null) {
                    return (q1c) obj;
                }
                rg6.l("result");
                throw null;
            case 1:
                aq aqVar2 = fqVar.g;
                bq bqVar = new bq(fqVar, r1cVar, i2);
                oo9 oo9Var2 = new oo9();
                fqVar.e.d("positioner", aqVar2, new m8(i2, oo9Var2, bqVar));
                Object obj2 = oo9Var2.a;
                if (obj2 != null) {
                    return (fn9) obj2;
                }
                rg6.l("result");
                throw null;
            default:
                Object objInvoke = fqVar.c.invoke();
                uv6 uv6Var = (uv6) (((uv6) objInvoke).r() ? objInvoke : null);
                return uv6Var == null ? fn9.e : r1cVar.m(uv6Var).k(uv6Var.P(0L));
        }
    }
}
