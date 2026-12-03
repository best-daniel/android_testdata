package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a2b {
    public static final a2b A1;
    public static final /* synthetic */ a2b[] B1;
    public static final a2b X;
    public static final a2b Y;
    public static final a2b Z;
    public static final a2b a;
    public static final a2b b;
    public static final a2b c;
    public static final a2b d;
    public static final a2b e;
    public static final a2b f;
    public static final a2b g;
    public static final a2b y1;
    public static final a2b z1;

    static {
        a2b a2bVar = new a2b("PLAN", 0);
        a = a2bVar;
        a2b a2bVar2 = new a2b("PLANS", 1);
        b = a2bVar2;
        a2b a2bVar3 = new a2b("CONSUMABLES", 2);
        c = a2bVar3;
        a2b a2bVar4 = new a2b("CREDITS", 3);
        d = a2bVar4;
        a2b a2bVar5 = new a2b("CREDIT_TERMS", 4);
        e = a2bVar5;
        a2b a2bVar6 = new a2b("ENERGY", 5);
        f = a2bVar6;
        a2b a2bVar7 = new a2b("JELLY_COUNT", 6);
        g = a2bVar7;
        a2b a2bVar8 = new a2b("JELLY_REWARDS", 7);
        X = a2bVar8;
        a2b a2bVar9 = new a2b("CHARACTER_STATUS", 8);
        Y = a2bVar9;
        a2b a2bVar10 = new a2b("PROFILE", 9);
        Z = a2bVar10;
        a2b a2bVar11 = new a2b("CHARACTER", 10);
        y1 = a2bVar11;
        a2b a2bVar12 = new a2b("SEEN_FLAGS", 11);
        z1 = a2bVar12;
        a2b a2bVar13 = new a2b("MEMORY", 12);
        A1 = a2bVar13;
        B1 = new a2b[]{a2bVar, a2bVar2, a2bVar3, a2bVar4, a2bVar5, a2bVar6, a2bVar7, a2bVar8, a2bVar9, a2bVar10, a2bVar11, a2bVar12, a2bVar13};
    }

    public static a2b valueOf(String str) {
        return (a2b) Enum.valueOf(a2b.class, str);
    }

    public static a2b[] values() {
        return (a2b[]) B1.clone();
    }
}
