package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bta {
    public static final bta a;
    public static final bta b;
    public static final bta c;
    public static final /* synthetic */ bta[] d;

    static {
        bta btaVar = new bta("Left", 0);
        a = btaVar;
        bta btaVar2 = new bta("Middle", 1);
        b = btaVar2;
        bta btaVar3 = new bta("Right", 2);
        c = btaVar3;
        d = new bta[]{btaVar, btaVar2, btaVar3};
    }

    public static bta valueOf(String str) {
        return (bta) Enum.valueOf(bta.class, str);
    }

    public static bta[] values() {
        return (bta[]) d.clone();
    }
}
