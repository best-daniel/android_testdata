package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fk0 {
    public final String a;
    public final byte[] b;
    public final ba9 c;

    public fk0(String str, byte[] bArr, ba9 ba9Var) {
        this.a = str;
        this.b = bArr;
        this.c = ba9Var;
    }

    public static b20 a() {
        b20 b20Var = new b20();
        b20Var.c = ba9.a;
        return b20Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fk0) {
            fk0 fk0Var = (fk0) obj;
            if (this.a.equals(fk0Var.a) && Arrays.equals(this.b, fk0Var.b) && this.c.equals(fk0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return ch0.l(sb, strEncodeToString, ")");
    }
}
