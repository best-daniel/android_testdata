package defpackage;

import android.util.Size;
import androidx.camera.camera2.compat.quirk.PixelJpegRSupportedQuirk;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dnb extends o26 {
    public static boolean T() {
        return v34.a().b(PixelJpegRSupportedQuirk.class) != null;
    }

    @Override // defpackage.o26
    public final Integer[] t() {
        Integer[] numArrT = super.t();
        if (!T()) {
            return numArrT;
        }
        if (numArrT == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : numArrT) {
            if (num.intValue() != 4101) {
                arrayList.add(num);
            }
        }
        return (Integer[]) arrayList.toArray(new Integer[0]);
    }

    @Override // defpackage.o26
    public final long u(int i, Size size) {
        size.getClass();
        if (i == 4101 && T()) {
            return 0L;
        }
        return super.u(i, size);
    }

    @Override // defpackage.o26
    public final Size[] v(int i) {
        if (i == 4101 && T()) {
            return null;
        }
        return super.v(i);
    }
}
