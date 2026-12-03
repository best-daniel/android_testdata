package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e46 extends p75 {
    public final g46[] d;
    public final int e;
    public final int f;

    public e46(h46 h46Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2) {
        super(h46Var);
        this.d = new g46[]{new d46(i, byteBuffer), new d46(byteBuffer2, i), new d46(byteBuffer3, i)};
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.p75, defpackage.h46
    public final g46[] g() {
        return this.d;
    }

    @Override // defpackage.p75, defpackage.h46
    public final int getHeight() {
        return this.f;
    }

    @Override // defpackage.p75, defpackage.h46
    public final int getWidth() {
        return this.e;
    }
}
