package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c78 extends aq0 {
    public final y68 b;
    public final y68 c;

    public c78(Object obj) {
        super(12);
        this.b = j.f(obj);
        this.c = j.f(obj);
    }

    public final boolean A0() {
        return rg6.d(((tbb) this.b).getValue(), ((tbb) this.c).getValue()) && !((Boolean) ((tbb) ((y68) this.a)).getValue()).booleanValue();
    }

    public final void B0(Object obj) {
        ((tbb) this.c).setValue(obj);
    }

    @Override // defpackage.aq0
    public final Object D() {
        return ((tbb) this.c).getValue();
    }

    @Override // defpackage.aq0
    public final void Y(Object obj) {
        ((tbb) this.b).setValue(obj);
    }

    @Override // defpackage.aq0
    public final Object u() {
        return ((tbb) this.b).getValue();
    }

    @Override // defpackage.aq0
    public final void b0() {
    }

    @Override // defpackage.aq0
    public final void a0(fdc fdcVar) {
    }
}
