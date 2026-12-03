package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fh0 implements wg8 {
    public static final fh0 a = new fh0();
    public static final cy4 b = new cy4("eventsDroppedCount", ch0.r(ch0.p(le9.class, new u80(1))));
    public static final cy4 c = new cy4("reason", ch0.r(ch0.p(le9.class, new u80(3))));

    @Override // defpackage.ln4
    public final void a(Object obj, Object obj2) {
        ai7 ai7Var = (ai7) obj;
        xg8 xg8Var = (xg8) obj2;
        xg8Var.e(b, ai7Var.a);
        xg8Var.a(c, ai7Var.b);
    }
}
