package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class im4 implements hm4 {
    public final int a;
    public int b = -1;
    public int c = -1;

    public im4(int i) {
        this.a = i;
    }

    @Override // defpackage.hm4
    public final boolean q(CharSequence charSequence, int i, int i2, ofc ofcVar) {
        int i3 = this.a;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.b = i;
        this.c = i2;
        return false;
    }

    @Override // defpackage.hm4
    public final Object l() {
        return this;
    }
}
