package defpackage;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0e {
    public static final ne a;

    static {
        Logger.getLogger(d0e.class.getName());
        tzd tzdVarR = uzd.r();
        tzdVarR.i();
        ((uzd) tzdVarR.b).t(-62135596800L);
        tzdVarR.i();
        ((uzd) tzdVarR.b).u(0);
        tzd tzdVarR2 = uzd.r();
        tzdVarR2.i();
        ((uzd) tzdVarR2.b).t(253402300799L);
        tzdVarR2.i();
        ((uzd) tzdVarR2.b).u(999999999);
        tzd tzdVarR3 = uzd.r();
        tzdVarR3.i();
        ((uzd) tzdVarR3.b).t(0L);
        tzdVarR3.i();
        ((uzd) tzdVarR3.b).u(0);
        a = new ne(15);
        try {
            Class.forName("java.time.Instant").getMethod("now", null);
        } catch (Exception unused) {
        }
        try {
            Class.forName("java.time.Instant").getMethod("getEpochSecond", null);
        } catch (Exception unused2) {
        }
        try {
            Class.forName("java.time.Instant").getMethod("getNano", null);
        } catch (Exception unused3) {
        }
    }
}
