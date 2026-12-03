package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e5e {
    public static final nf a;
    public static final t1e b = new t1e("internal:health-check-consumer-listener", 1, null);
    public static final t1e c = new t1e("internal:disable-subchannel-reconnect", 1, Boolean.FALSE);
    public static final nf d;
    public static final nf e;

    static {
        int i = 8;
        a = new nf("internal:health-checking-config", i);
        d = new nf("internal:has-health-check-producer-listener", i);
        e = new nf("io.grpc.IS_PETIOLE_POLICY", i);
    }

    public f7e a(a5e a5eVar) {
        throw null;
    }

    public abstract void b(f7e f7eVar);

    public abstract void c();

    public void d() {
    }
}
