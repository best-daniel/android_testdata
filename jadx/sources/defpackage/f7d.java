package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f7d implements oo0 {
    public final /* synthetic */ ch5 a;

    public f7d(ch5 ch5Var) {
        this.a = ch5Var;
    }

    @Override // defpackage.oo0
    public final void a(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        q08 q08Var = this.a.B1;
        q08Var.sendMessage(q08Var.obtainMessage(1, boolValueOf));
    }
}
