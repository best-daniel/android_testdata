package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga6 extends l99 {
    public int[] a;
    public int b;

    @Override // defpackage.l99
    public final Object a() {
        return Arrays.copyOf(this.a, this.b);
    }

    @Override // defpackage.l99
    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(iArr, i);
        }
    }

    @Override // defpackage.l99
    public final int d() {
        return this.b;
    }
}
