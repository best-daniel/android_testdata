package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ije {
    public static final ThreadLocal c = new ThreadLocal();
    public final jyd a;
    public final oxd b;

    public ije(oxd oxdVar) {
        crf.l(oxdVar, "defaultInstance cannot be null");
        this.b = oxdVar;
        this.a = (jyd) ((nyd) oxdVar).c(7, null);
    }
}
