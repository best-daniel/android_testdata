package defpackage;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hje extends InputStream implements q4e {
    public oxd a;
    public final jyd b;
    public ByteArrayInputStream c;

    public hje(oxd oxdVar, jyd jydVar) {
        this.a = oxdVar;
        this.b = jydVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        oxd oxdVar = this.a;
        if (oxdVar != null) {
            return ((nyd) oxdVar).b(null);
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        oxd oxdVar = this.a;
        if (oxdVar != null) {
            int iB = ((nyd) oxdVar).b(null);
            if (iB == 0) {
                this.a = null;
                this.c = null;
                return -1;
            }
            if (i2 >= iB) {
                zxd zxdVar = new zxd(bArr, i, iB);
                ((nyd) this.a).l(zxdVar);
                zxdVar.c0();
                this.a = null;
                this.c = null;
                return iB;
            }
            this.c = new ByteArrayInputStream(this.a.a());
            this.a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read() {
        oxd oxdVar = this.a;
        if (oxdVar != null) {
            this.c = new ByteArrayInputStream(oxdVar.a());
            this.a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }
}
