package defpackage;

import com.google.android.libraries.places.internal.zzccy;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fqd extends x1e {
    public final /* synthetic */ int a = 0;
    public boolean b = false;
    public final Object c;
    public Object d;

    public fqd(iqd iqdVar, oqd oqdVar) {
        this.d = iqdVar;
        this.c = oqdVar;
    }

    @Override // defpackage.x1e
    public final void a(y5e y5eVar) {
        switch (this.a) {
            case 0:
                ((iqd) this.d).d.execute(new ub5(23, this, y5eVar));
                break;
        }
    }

    @Override // defpackage.x1e
    public final void b(Object obj) {
        switch (this.a) {
            case 0:
                ((iqd) this.d).d.execute(new zle(17, this, obj));
                return;
            default:
                if (this.b) {
                    throw new zzccy(f7e.l.e("More than one value received for unary call"));
                }
                this.d = obj;
                this.b = true;
                return;
        }
    }

    @Override // defpackage.x1e
    public final void c(f7e f7eVar, y5e y5eVar) {
        switch (this.a) {
            case 0:
                ((iqd) this.d).d.execute(new fm5(this, f7eVar, y5eVar, false, 6));
                break;
            default:
                oje ojeVar = (oje) this.c;
                if (!f7eVar.g()) {
                    ojeVar.n(new zzccy(f7eVar));
                } else {
                    if (!this.b) {
                        ojeVar.n(new zzccy(f7e.l.e("No value received for unary call")));
                    }
                    ojeVar.m(this.d);
                }
                break;
        }
    }

    @Override // defpackage.x1e
    public void d() {
        switch (this.a) {
            case 0:
                ((iqd) this.d).d.execute(new o9d(this, 3));
                break;
        }
    }

    public fqd(oje ojeVar) {
        this.c = ojeVar;
    }

    private final void e(y5e y5eVar) {
    }
}
