package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a57 extends c57 {
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a57(e57 e57Var, int i) {
        super(e57Var);
        this.f = i;
    }

    @Override // defpackage.c57, java.util.Iterator
    public Object next() {
        switch (this.f) {
            case 1:
                return a().f;
            default:
                return super.next();
        }
    }
}
