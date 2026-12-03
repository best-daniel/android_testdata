package defpackage;

import java.util.Arrays;
import kotlin.UByteArray;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fgc extends l99 {
    public byte[] a;
    public int b;

    @Override // defpackage.l99
    public final Object a() {
        return new UByteArray(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.l99
    public final void b(int i) {
        byte[] bArr = this.a;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(bArr, i);
        }
    }

    @Override // defpackage.l99
    public final int d() {
        return this.b;
    }
}
