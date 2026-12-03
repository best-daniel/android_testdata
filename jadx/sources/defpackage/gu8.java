package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.os.Build;
import androidx.graphics.path.PathIteratorPreApi34Impl;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gu8 implements Iterator, yp6 {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public gu8(jx8 jx8Var) {
        fec[] fecVarArr = new fec[8];
        for (int i = 0; i < 8; i++) {
            fecVarArr[i] = new hec(this);
        }
        this.b = new kx8(jx8Var, fecVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((iu8) obj).a();
            case 1:
                return ((kx8) obj).c;
            default:
                return ((Iterator) obj).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        PointF[] pointFArr;
        PointF[] pointFArr2;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                iu8 iu8Var = (iu8) obj;
                float[] fArr = iu8Var.b;
                int iB = iu8Var.b(fArr);
                if (iB == 7) {
                    return ov8.a;
                }
                if (iB == 6) {
                    return ov8.b;
                }
                float f = iB == 4 ? fArr[6] : 0.0f;
                int iB2 = hh3.B(iB);
                if (iB2 == 0) {
                    pointFArr = new PointF[]{new PointF(fArr[0], fArr[1])};
                } else {
                    if (iB2 != 1) {
                        if (iB2 == 2 || iB2 == 3) {
                            pointFArr = new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr[2], fArr[3]), new PointF(fArr[4], fArr[5])};
                        } else {
                            pointFArr2 = iB2 != 4 ? new PointF[0] : new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr[2], fArr[3]), new PointF(fArr[4], fArr[5]), new PointF(fArr[6], fArr[7])};
                        }
                        return new kv8(iB, pointFArr2, f);
                    }
                    pointFArr = new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr[2], fArr[3])};
                }
                pointFArr2 = pointFArr;
                return new kv8(iB, pointFArr2, f);
            case 1:
                return (Map.Entry) ((kx8) obj).next();
            default:
                return (loc) ((Iterator) obj).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ((kx8) this.b).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public gu8(Path path, int i) {
        if (i != 0) {
            this.b = Build.VERSION.SDK_INT >= 34 ? new hu8(path, i) : new PathIteratorPreApi34Impl(path, i);
            return;
        }
        throw null;
    }

    public gu8(joc jocVar) {
        this.b = jocVar.Z.iterator();
    }
}
