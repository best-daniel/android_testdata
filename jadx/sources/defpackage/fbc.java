package defpackage;

import android.text.TextUtils;
import androidx.media3.common.b;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fbc {
    public final int a;
    public final String b;
    public final int c;
    public final b[] d;
    public int e;

    static {
        mmc.C(0);
        mmc.C(1);
    }

    public fbc(String str, b... bVarArr) {
        crf.f(bVarArr.length > 0);
        this.b = str;
        this.d = bVarArr;
        this.a = bVarArr.length;
        String str2 = bVarArr[0].p;
        this.c = TextUtils.isEmpty(str2) ? vy7.g(bVarArr[0].o) : vy7.g(str2);
        String str3 = bVarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = bVarArr[0].f | 16384;
        for (int i2 = 1; i2 < bVarArr.length; i2++) {
            String str4 = bVarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                a(i2, "languages", bVarArr[0].d, bVarArr[i2].d);
                return;
            } else {
                if (i != (bVarArr[i2].f | 16384)) {
                    a(i2, "role flags", Integer.toBinaryString(bVarArr[0].f), Integer.toBinaryString(bVarArr[i2].f));
                    return;
                }
            }
        }
    }

    public static void a(int i, String str, String str2, String str3) {
        StringBuilder sbO = ch0.o("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbO.append(str3);
        sbO.append("' (track ");
        sbO.append(i);
        sbO.append(")");
        q8f.q("TrackGroup", "", new IllegalStateException(sbO.toString()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fbc.class == obj.getClass()) {
            fbc fbcVar = (fbc) obj;
            if (this.b.equals(fbcVar.b) && Arrays.equals(this.d, fbcVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.d) + ksb.h(527, 31, this.b);
        this.e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
