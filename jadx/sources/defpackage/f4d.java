package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class f4d implements Serializable {
    public final int a;
    public final byte[] b;

    public f4d(byte[] bArr, int i) {
        this.a = i;
        this.b = bArr;
    }

    public final f4d a() {
        return new f4d(this.b, this.a + 1);
    }
}
