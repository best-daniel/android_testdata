package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e27 {
    public static g27 a(h27 h27Var) {
        h27Var.getClass();
        int iOrdinal = h27Var.ordinal();
        if (iOrdinal == 2) {
            return g27.ON_DESTROY;
        }
        if (iOrdinal == 3) {
            return g27.ON_STOP;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return g27.ON_PAUSE;
    }

    public static g27 b(h27 h27Var) {
        h27Var.getClass();
        int iOrdinal = h27Var.ordinal();
        if (iOrdinal == 1) {
            return g27.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return g27.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return g27.ON_RESUME;
    }

    public static g27 c(h27 h27Var) {
        h27Var.getClass();
        int iOrdinal = h27Var.ordinal();
        if (iOrdinal == 2) {
            return g27.ON_CREATE;
        }
        if (iOrdinal == 3) {
            return g27.ON_START;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return g27.ON_RESUME;
    }
}
