package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bpa {
    public static final bpa a;
    public static final bpa b;
    public static final /* synthetic */ bpa[] c;

    static {
        bpa bpaVar = new bpa("Inherit", 0);
        a = bpaVar;
        bpa bpaVar2 = new bpa("SecureOn", 1);
        b = bpaVar2;
        c = new bpa[]{bpaVar, bpaVar2, new bpa("SecureOff", 2)};
    }

    public static bpa valueOf(String str) {
        return (bpa) Enum.valueOf(bpa.class, str);
    }

    public static bpa[] values() {
        return (bpa[]) c.clone();
    }
}
