package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bu {
    public static final bu a;
    public static final bu b;
    public static final /* synthetic */ bu[] c;

    static {
        bu buVar = new bu("BoundReached", 0);
        a = buVar;
        bu buVar2 = new bu("Finished", 1);
        b = buVar2;
        c = new bu[]{buVar, buVar2};
    }

    public static bu valueOf(String str) {
        return (bu) Enum.valueOf(bu.class, str);
    }

    public static bu[] values() {
        return (bu[]) c.clone();
    }
}
