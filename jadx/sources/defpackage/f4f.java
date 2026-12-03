package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f4f extends fjc {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f4f(Unsafe unsafe, int i) {
        super(unsafe, 5);
        this.c = i;
    }

    @Override // defpackage.fjc
    public final double k(Object obj, long j) {
        int i = this.c;
        Unsafe unsafe = this.b;
        switch (i) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // defpackage.fjc
    public final float m(Object obj, long j) {
        int i = this.c;
        Unsafe unsafe = this.b;
        switch (i) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // defpackage.fjc
    public final void p(Object obj, long j, boolean z) {
        switch (this.c) {
            case 0:
                if (!n4f.e) {
                    n4f.f(obj, j, z);
                } else {
                    n4f.e(obj, j, z);
                }
                break;
            default:
                if (!n4f.e) {
                    n4f.f(obj, j, z);
                } else {
                    n4f.e(obj, j, z);
                }
                break;
        }
    }

    @Override // defpackage.fjc
    public final void r(Object obj, long j, double d) {
        switch (this.c) {
            case 0:
                this.b.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.b.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.fjc
    public final void v(Object obj, long j, float f) {
        int i = this.c;
        Unsafe unsafe = this.b;
        switch (i) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.fjc
    public final boolean y(Object obj, long j) {
        switch (this.c) {
            case 0:
                return n4f.e ? n4f.i(obj, j) : n4f.j(obj, j);
            default:
                return n4f.e ? n4f.i(obj, j) : n4f.j(obj, j);
        }
    }
}
