package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a7e {
    public static final a7e a;
    public static final a7e b;
    public static final /* synthetic */ a7e[] c;

    static {
        a7e a7eVar = new a7e("NONE", 0);
        a = a7eVar;
        a7e a7eVar2 = new a7e("INTEGRITY", 1);
        a7e a7eVar3 = new a7e("PRIVACY_AND_INTEGRITY", 2);
        b = a7eVar3;
        c = new a7e[]{a7eVar, a7eVar2, a7eVar3};
    }

    public static a7e[] values() {
        return (a7e[]) c.clone();
    }
}
