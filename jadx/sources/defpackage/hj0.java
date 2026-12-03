package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hj0 {
    public final Object a;
    public final ns4 b;
    public final int c;
    public final Size d;
    public final Rect e;
    public final int f;
    public final Matrix g;
    public final qc1 h;

    public hj0(Object obj, ns4 ns4Var, int i, Size size, Rect rect, int i2, Matrix matrix, qc1 qc1Var) {
        if (obj == null) {
            s16.u("Null data");
            throw null;
        }
        this.a = obj;
        this.b = ns4Var;
        this.c = i;
        this.d = size;
        this.e = rect;
        this.f = i2;
        this.g = matrix;
        if (qc1Var != null) {
            this.h = qc1Var;
        } else {
            s16.u("Null cameraCaptureResult");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hj0) {
            hj0 hj0Var = (hj0) obj;
            if (this.a.equals(hj0Var.a)) {
                ns4 ns4Var = hj0Var.b;
                ns4 ns4Var2 = this.b;
                if (ns4Var2 == null) {
                    if (ns4Var == null) {
                    }
                } else if (ns4Var2 != ns4Var) {
                    return false;
                }
                if (this.c == hj0Var.c && this.d.equals(hj0Var.d) && this.e.equals(hj0Var.e) && this.f == hj0Var.f && this.g.equals(hj0Var.g) && this.h.equals(hj0Var.h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        ns4 ns4Var = this.b;
        return this.h.hashCode() ^ ((((((((((((iHashCode ^ (ns4Var == null ? 0 : ns4Var.hashCode())) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Packet{data=" + this.a + ", exif=" + this.b + ", format=" + this.c + ", size=" + this.d + ", cropRect=" + this.e + ", rotationDegrees=" + this.f + ", sensorToBufferTransform=" + this.g + ", cameraCaptureResult=" + this.h + "}";
    }
}
