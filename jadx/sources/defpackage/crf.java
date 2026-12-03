package defpackage;

import android.content.Context;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.pickle.client.R;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class crf {
    public static final int[] a = {R.attr.placesColorSurface, R.attr.placesColorOutlineDecorative, R.attr.placesColorPrimary, R.attr.placesColorOnSurface, R.attr.placesColorOnSurfaceVariant, R.attr.placesColorSecondaryContainer, R.attr.placesColorOnSecondaryContainer, R.attr.placesColorNeutralContainer, R.attr.placesColorOnNeutralContainer, R.attr.placesColorOnNeutralContainerVariant, R.attr.placesColorPositiveContainer, R.attr.placesColorOnPositiveContainer, R.attr.placesColorPositive, R.attr.placesColorNegative, R.attr.placesColorInfo, R.attr.placesColorButtonBorder, R.attr.placesColorButtonPrimaryBorder, R.attr.placesColorPrimaryContainer, R.attr.placesColorOnPrimaryContainer, R.attr.placesColorStarRating, R.attr.placesColorDisabledSurface};
    public static final int[] b = {R.attr.placesTextAppearanceBodySmall, R.attr.placesTextAppearanceBodyMedium, R.attr.placesTextAppearanceLabelMedium, R.attr.placesTextAppearanceLabelLarge, R.attr.placesTextAppearanceHeadlineMedium, R.attr.placesTextAppearanceDisplaySmall, R.attr.placesTextAppearanceTitleSmall, R.attr.placesTextAppearanceTitleMedium, R.attr.placesTextAppearanceTitleLarge};
    public static final int[] c = {R.attr.placesSpacingExtraSmall, R.attr.placesSpacingSmall, R.attr.placesSpacingMedium, R.attr.placesSpacingLarge, R.attr.placesSpacingExtraLarge, R.attr.placesSpacingTwoExtraLarge};
    public static final int[] d = {R.attr.placesBorderWidth, R.attr.placesBorderWidthButton, R.attr.placesBorderWidthButtonPrimary};
    public static final int[] e = {R.attr.placesCornerRadius, R.attr.placesCornerRadiusButton, R.attr.placesCornerRadiusButtonPrimary, R.attr.placesCornerRadiusThumbnail, R.attr.placesCornerRadiusCollageOuter, R.attr.placesCornerRadiusCard, R.attr.placesCornerRadiusDialog};
    public static final int[] f = {R.attr.placesColorAttributionLightTheme, R.attr.placesColorAttributionDarkTheme};

    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return l5f.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return l5f.c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        oq3.n(oe9.j(i2, "negative size: "));
        return null;
    }

    public static void b(long j, String str, boolean z) {
        if (z) {
            return;
        }
        oq3.n(l5f.c(str, Long.valueOf(j)));
    }

    public static void c(Object obj, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void d(String str, int i, boolean z) {
        if (z) {
            return;
        }
        oq3.n(l5f.c(str, Integer.valueOf(i)));
    }

    public static void e(String str, int i, boolean z, int i2) {
        if (z) {
            return;
        }
        oq3.n(l5f.c(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void f(boolean z) {
        if (z) {
            return;
        }
        g8a.b();
    }

    public static void g(boolean z, String str, Number number, Number number2, Number number3) {
        if (z) {
            return;
        }
        oq3.n(l5f.c(str, number, number2, number3));
    }

    public static void h(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        oq3.n(l5f.c(str, obj));
    }

    public static void i(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        oq3.n(l5f.c(str, obj, obj2));
    }

    public static void j(int i, int i2) {
        String strC;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strC = l5f.c("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    oq3.n(oe9.j(i2, "negative size: "));
                    return;
                }
                strC = l5f.c("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static void k(Object obj) {
        obj.getClass();
    }

    public static void l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        s16.u(str);
    }

    public static void m(int i, int i2) {
        if (i < 0 || i > i2) {
            rr3.g(a(i, i2, "index"));
        }
    }

    public static void n(int i, int i2, int i3) {
        String strA;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strA = a(i, i3, "start index");
            } else {
                strA = (i2 < 0 || i2 > i3) ? a(i2, i3, "end index") : l5f.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void o(Object obj, boolean z) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void p(String str, int i, boolean z) {
        if (z) {
            return;
        }
        oq3.j(l5f.c(str, Integer.valueOf(i)));
    }

    public static void q(boolean z) {
        if (z) {
            return;
        }
        g8a.p();
    }

    public static void r(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        oq3.j(l5f.c(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void s(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        oq3.j(l5f.c(str, obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] t(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static boolean u(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i = 0; i < bArr2.length; i++) {
                if (bArr[i] == bArr2[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public static byte[] v(byte[]... bArr) {
        int i = 0;
        int length = 0;
        while (true) {
            if (i >= bArr.length) {
                break;
            }
            length += bArr[i].length;
            i++;
        }
        byte[] bArr2 = new byte[length];
        int i2 = 0;
        for (byte[] bArr3 : bArr) {
            int length2 = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i2, length2);
            i2 += length2;
        }
        return bArr2;
    }

    public static final boolean w(Context context, int i, int[] iArr) {
        if (i != R.style.PlacesMaterialTheme) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.PlacesMaterialTheme);
            ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(context, i);
            TypedValue typedValue = new TypedValue();
            TypedValue typedValue2 = new TypedValue();
            for (int i2 : iArr) {
                contextThemeWrapper.getTheme().resolveAttribute(i2, typedValue, true);
                if (!contextThemeWrapper2.getTheme().resolveAttribute(i2, typedValue2, true)) {
                    break;
                }
                if (typedValue.data != typedValue2.data) {
                    return true;
                }
            }
        }
        return false;
    }
}
