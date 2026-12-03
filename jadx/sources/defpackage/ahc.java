package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ahc extends l99 {
    public short[] a;
    public int b;

    @Override // defpackage.l99
    public final Object a() {
        return new zgc(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.l99
    public final void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(sArr, i);
        }
    }

    @Override // defpackage.l99
    public final int d() {
        return this.b;
    }
}
