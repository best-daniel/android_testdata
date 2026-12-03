package defpackage;

import android.graphics.Path;
import android.graphics.PathIterator;
import androidx.graphics.path.ConicConverter;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hu8 extends iu8 {
    public final PathIterator c;
    public final ConicConverter d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu8(Path path, int i) {
        super(path, i);
        if (i == 0) {
            throw null;
        }
        PathIterator pathIterator = path.getPathIterator();
        pathIterator.getClass();
        this.c = pathIterator;
        ConicConverter conicConverter = new ConicConverter();
        conicConverter.c = new float[130];
        this.d = conicConverter;
    }

    @Override // defpackage.iu8
    public final boolean a() {
        return this.c.hasNext();
    }

    @Override // defpackage.iu8
    public final int b(float[] fArr) {
        int i;
        ConicConverter conicConverter = this.d;
        if (conicConverter.b < conicConverter.a) {
            conicConverter.b(fArr);
            return 3;
        }
        int next = this.c.next(fArr, 0);
        int[] iArr = ju8.a;
        switch (next) {
            case 0:
                i = 1;
                break;
            case 1:
                i = 2;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 7;
                break;
            default:
                oq3.n(oe9.j(next, "Unknown path segment type "));
                return 0;
        }
        if (i != 4 || this.a != 2) {
            return i;
        }
        conicConverter.a(fArr, fArr[6]);
        if (conicConverter.a > 0) {
            conicConverter.b(fArr);
        }
        return 3;
    }
}
