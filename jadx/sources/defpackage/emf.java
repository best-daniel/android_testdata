package defpackage;

import com.google.android.gms.internal.play_billing.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class emf extends qhf {
    public final /* synthetic */ ynf X;

    public emf(ynf ynfVar) {
        this.X = ynfVar;
    }

    @Override // defpackage.qhf
    public final String c() {
        e eVar = (e) this.X.a.get();
        return eVar == null ? "Completer object has been garbage collected, future will fail soon" : oe9.m("tag=[", String.valueOf(eVar.a), "]");
    }
}
