package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ep implements rq6 {
    public final int b;
    public final rq6 c;

    public ep(int i, rq6 rq6Var) {
        this.b = i;
        this.c = rq6Var;
    }

    @Override // defpackage.rq6
    public final void b(MessageDigest messageDigest) {
        this.c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // defpackage.rq6
    public final boolean equals(Object obj) {
        if (!(obj instanceof ep)) {
            return false;
        }
        ep epVar = (ep) obj;
        return this.b == epVar.b && this.c.equals(epVar.c);
    }

    @Override // defpackage.rq6
    public final int hashCode() {
        return imc.o(this.b, this.c);
    }
}
