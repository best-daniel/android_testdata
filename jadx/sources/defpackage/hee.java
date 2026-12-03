package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.InvalidMarkException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hee extends v7e {
    public int a;
    public final int b;
    public final byte[] c;
    public int d = -1;

    public hee(byte[] bArr, int i, int i2) {
        crf.c("offset must be >= 0", i >= 0);
        crf.c("length must be >= 0", i2 >= 0);
        int i3 = i2 + i;
        crf.c("offset + length exceeds array boundary", i3 <= bArr.length);
        this.c = bArr;
        this.a = i;
        this.b = i3;
    }

    @Override // defpackage.v7e
    public final void c() {
        this.d = this.a;
    }

    @Override // defpackage.v7e
    public final void f() {
        int i = this.d;
        if (i == -1) {
            throw new InvalidMarkException();
        }
        this.a = i;
    }

    @Override // defpackage.v7e
    public final int i() {
        return this.b - this.a;
    }

    @Override // defpackage.v7e
    public final int l() {
        h(1);
        int i = this.a;
        this.a = i + 1;
        return this.c[i] & 255;
    }

    @Override // defpackage.v7e
    public final void p(int i) {
        h(i);
        this.a += i;
    }

    @Override // defpackage.v7e
    public final void s(byte[] bArr, int i, int i2) {
        System.arraycopy(this.c, this.a, bArr, i, i2);
        this.a += i2;
    }

    @Override // defpackage.v7e
    public final void t(OutputStream outputStream, int i) throws IOException {
        h(i);
        outputStream.write(this.c, this.a, i);
        this.a += i;
    }

    @Override // defpackage.v7e
    public final /* bridge */ /* synthetic */ v7e u(int i) {
        h(i);
        int i2 = this.a;
        this.a = i2 + i;
        return new hee(this.c, i2, i);
    }
}
