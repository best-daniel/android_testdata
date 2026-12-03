package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ho5 {
    public static final gs8 a;
    public static final fs8 b;
    public static final nr6 c;
    public static final lr6 d;

    static {
        f51 f51VarB = kmc.b("type.googleapis.com/google.crypto.tink.HmacKey");
        a = new gs8(eo5.class);
        b = new fs8(f51VarB);
        c = new nr6(bo5.class);
        d = new lr6(f51VarB, new ms4(25));
    }

    public static wf a(zl5 zl5Var) throws GeneralSecurityException {
        int iOrdinal = zl5Var.ordinal();
        if (iOrdinal == 1) {
            return wf.X;
        }
        if (iOrdinal == 2) {
            return wf.y1;
        }
        if (iOrdinal == 3) {
            return wf.Z;
        }
        if (iOrdinal == 4) {
            return wf.z1;
        }
        if (iOrdinal == 5) {
            return wf.Y;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + zl5Var.b());
    }

    public static fo1 b(io8 io8Var) throws GeneralSecurityException {
        int iOrdinal = io8Var.ordinal();
        if (iOrdinal == 1) {
            return fo1.Z;
        }
        if (iOrdinal == 2) {
            return fo1.z1;
        }
        if (iOrdinal == 3) {
            return fo1.A1;
        }
        if (iOrdinal == 4) {
            return fo1.y1;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + io8Var.b());
    }
}
