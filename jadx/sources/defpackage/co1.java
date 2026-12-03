package defpackage;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class co1 extends sd {
    public static co1 i(fo1 fo1Var, z86 z86Var, Integer num) throws GeneralSecurityException {
        f51 f51Var = (f51) z86Var.a;
        fo1 fo1Var2 = fo1.e;
        if (fo1Var != fo1Var2 && num == null) {
            lb8.t("For given Variant ", fo1Var, " the value of idRequirement must be non-null");
            return null;
        }
        if (fo1Var == fo1Var2 && num != null) {
            s16.m("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (f51Var.a.length != 32) {
            throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + f51Var.a.length);
        }
        if (fo1Var == fo1Var2) {
            f51.a(new byte[0]);
        } else if (fo1Var == fo1.d) {
            f51.a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        } else {
            if (fo1Var != fo1.c) {
                lb8.y(fo1Var, "Unknown Variant: ");
                return null;
            }
            f51.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        return new co1();
    }
}
