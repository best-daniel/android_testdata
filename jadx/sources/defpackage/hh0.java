package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hh0 implements wg8 {
    public static final hh0 a = new hh0();
    public static final cy4 b = new cy4("projectNumber", ch0.r(ch0.p(le9.class, new u80(1))));
    public static final cy4 c = new cy4("messageId", ch0.r(ch0.p(le9.class, new u80(2))));
    public static final cy4 d = new cy4("instanceId", ch0.r(ch0.p(le9.class, new u80(3))));
    public static final cy4 e = new cy4("messageType", ch0.r(ch0.p(le9.class, new u80(4))));
    public static final cy4 f = new cy4("sdkPlatform", ch0.r(ch0.p(le9.class, new u80(5))));
    public static final cy4 g = new cy4("packageName", ch0.r(ch0.p(le9.class, new u80(6))));
    public static final cy4 h = new cy4("collapseKey", ch0.r(ch0.p(le9.class, new u80(7))));
    public static final cy4 i = new cy4("priority", ch0.r(ch0.p(le9.class, new u80(8))));
    public static final cy4 j = new cy4("ttl", ch0.r(ch0.p(le9.class, new u80(9))));
    public static final cy4 k = new cy4("topic", ch0.r(ch0.p(le9.class, new u80(10))));
    public static final cy4 l = new cy4("bulkId", ch0.r(ch0.p(le9.class, new u80(11))));
    public static final cy4 m = new cy4("event", ch0.r(ch0.p(le9.class, new u80(12))));
    public static final cy4 n = new cy4("analyticsLabel", ch0.r(ch0.p(le9.class, new u80(13))));
    public static final cy4 o = new cy4("campaignId", ch0.r(ch0.p(le9.class, new u80(14))));
    public static final cy4 p = new cy4("composerLabel", ch0.r(ch0.p(le9.class, new u80(15))));

    @Override // defpackage.ln4
    public final void a(Object obj, Object obj2) {
        vx7 vx7Var = (vx7) obj;
        xg8 xg8Var = (xg8) obj2;
        xg8Var.e(b, vx7Var.a);
        xg8Var.a(c, vx7Var.b);
        xg8Var.a(d, vx7Var.c);
        xg8Var.a(e, vx7Var.d);
        xg8Var.a(f, ux7.ANDROID);
        xg8Var.a(g, vx7Var.e);
        xg8Var.a(h, vx7Var.f);
        xg8Var.d(i, vx7Var.g);
        xg8Var.d(j, vx7Var.h);
        xg8Var.a(k, vx7Var.i);
        xg8Var.e(l, 0L);
        xg8Var.a(m, sx7.MESSAGE_DELIVERED);
        xg8Var.a(n, vx7Var.j);
        xg8Var.e(o, 0L);
        xg8Var.a(p, vx7Var.k);
    }
}
