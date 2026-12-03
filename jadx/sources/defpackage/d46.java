package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d46 implements g46 {
    public final /* synthetic */ int a = 0;
    public final ByteBuffer b;
    public final int c;

    public d46(int i, ByteBuffer byteBuffer) {
        this.c = i;
        this.b = byteBuffer;
    }

    @Override // defpackage.g46
    public final ByteBuffer b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.g46
    public final int e() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c;
    }

    @Override // defpackage.g46
    public final int g() {
        switch (this.a) {
            case 0:
                return 1;
            default:
                return 2;
        }
    }

    public d46(ByteBuffer byteBuffer, int i) {
        this.b = byteBuffer;
        this.c = i;
    }
}
