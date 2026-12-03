package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gtf {
    public static final gtf a;
    public static final /* synthetic */ gtf[] b;

    static {
        gtf gtfVar = new gtf("PHOTO", 0);
        a = gtfVar;
        b = new gtf[]{gtfVar};
    }

    public static gtf valueOf(String str) {
        return (gtf) Enum.valueOf(gtf.class, str);
    }

    public static gtf[] values() {
        return (gtf[]) b.clone();
    }
}
