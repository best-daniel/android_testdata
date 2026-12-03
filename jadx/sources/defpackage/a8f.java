package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a8f extends zwe {
    private static final a8f zzb;

    static {
        a8f a8fVar = new a8f();
        zzb = a8fVar;
        zwe.f(a8f.class, a8fVar);
    }

    public static a8f q() {
        return zzb;
    }

    @Override // defpackage.zwe
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new b2f(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new a8f();
        }
        if (i2 == 4) {
            return new roe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
