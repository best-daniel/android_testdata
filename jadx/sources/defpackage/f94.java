package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f94 extends mv6 implements ma5 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ s9a b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f94(boolean z, s9a s9aVar, String str) {
        super(0);
        this.a = z;
        this.b = s9aVar;
        this.c = str;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        if (this.a) {
            s9a s9aVar = this.b;
            String str = this.c;
            u9a u9aVar = s9aVar.a;
            synchronized (u9aVar.c) {
            }
        }
        return iic.a;
    }
}
