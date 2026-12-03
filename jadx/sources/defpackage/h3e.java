package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h3e {
    public String a;
    public i3e b;
    public Long c;
    public sbe d;

    public final j3e a() {
        crf.l(this.a, "description");
        crf.l(this.b, "severity");
        crf.l(this.c, "timestampNanos");
        return new j3e(this.a, this.b, this.c.longValue(), this.d);
    }
}
