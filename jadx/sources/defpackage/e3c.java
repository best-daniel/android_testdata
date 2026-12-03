package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e3c implements tja {
    public final /* synthetic */ tja a;
    public final c34 b;
    public final c34 c;

    public e3c(tja tjaVar, final f3c f3cVar) {
        this.a = tjaVar;
        final int i = 0;
        this.b = vbb.b(new ma5() { // from class: d3c
            @Override // defpackage.ma5
            public final Object invoke() {
                int i2 = i;
                f3c f3cVar2 = f3cVar;
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(f3cVar2.a.k() < f3cVar2.b.k());
                    default:
                        return Boolean.valueOf(f3cVar2.a.k() > 0.0f);
                }
            }
        });
        final int i2 = 1;
        this.c = vbb.b(new ma5() { // from class: d3c
            @Override // defpackage.ma5
            public final Object invoke() {
                int i3 = i2;
                f3c f3cVar2 = f3cVar;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(f3cVar2.a.k() < f3cVar2.b.k());
                    default:
                        return Boolean.valueOf(f3cVar2.a.k() > 0.0f);
                }
            }
        });
    }

    @Override // defpackage.tja
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.tja
    public final boolean b() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.tja
    public final Object c(f78 f78Var, bb5 bb5Var, kf3 kf3Var) {
        return this.a.c(f78Var, bb5Var, kf3Var);
    }

    @Override // defpackage.tja
    public final boolean d() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.tja
    public final float e(float f) {
        return this.a.e(f);
    }
}
