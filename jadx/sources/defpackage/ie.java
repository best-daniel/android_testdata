package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ie {
    public static final gs8 a;
    public static final fs8 b;
    public static final nr6 c;
    public static final lr6 d;

    static {
        f51 f51VarB = kmc.b("type.googleapis.com/google.crypto.tink.AesCmacKey");
        a = new gs8(fe.class);
        b = new fs8(f51VarB);
        c = new nr6(yd.class);
        d = new lr6(f51VarB, new oq3(8));
    }

    public static ee a(io8 io8Var) throws GeneralSecurityException {
        int iOrdinal = io8Var.ordinal();
        if (iOrdinal == 1) {
            return ee.c;
        }
        if (iOrdinal == 2) {
            return ee.e;
        }
        if (iOrdinal == 3) {
            return ee.f;
        }
        if (iOrdinal == 4) {
            return ee.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + io8Var.b());
    }
}
