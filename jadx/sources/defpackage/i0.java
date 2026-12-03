package defpackage;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i0 implements a0, hn4 {
    @Override // defpackage.a0
    public abstract q0 c();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            return c().r(((a0) obj).c());
        }
        return false;
    }

    @Override // defpackage.hn4
    public final byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        q0 q0VarC = c();
        q0VarC.getClass();
        new pm7(byteArrayOutputStream).i0(q0VarC);
        return byteArrayOutputStream.toByteArray();
    }

    public int hashCode() {
        return c().hashCode();
    }

    public final byte[] j() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        c().p(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
