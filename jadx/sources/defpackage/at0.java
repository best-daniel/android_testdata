package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class at0 {
    public static final kp9 a = new kp9("(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");
    public static final kp9 b = new kp9("0[xX]([0-9a-fA-F]+\\.?[0-9a-fA-F]*|\\.[0-9a-fA-F]+)([pP][+-]?\\d+)?");

    public final String a() {
        if (this instanceof zs0) {
            return ((zs0) this).c;
        }
        if (this instanceof ys0) {
            return hwe.d(((ys0) this).c);
        }
        if (this instanceof xs0) {
            return null;
        }
        x21.d();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    public final Double b() {
        Double dValueOf;
        double d;
        double d2;
        if (this instanceof ys0) {
            double d3 = ((ys0) this).c;
            d = d3 >= 0.0d ? d3 : 0.0d;
            return Double.valueOf(d < 100.0d ? d : 100.0d);
        }
        if (!(this instanceof zs0)) {
            if (this instanceof xs0) {
                return null;
            }
            x21.d();
            return null;
        }
        String strConcat = ((zs0) this).c;
        boolean zT = zob.t(strConcat, "-", false);
        String strSubstring = (zT || zob.t(strConcat, "+", false)) ? strConcat.substring(1) : strConcat;
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 104417) {
            if (iHashCode != 108827) {
                if (iHashCode == 173173288 && lowerCase.equals("infinity")) {
                    if (zT) {
                        d2 = Double.NEGATIVE_INFINITY;
                    } else {
                        d2 = Double.POSITIVE_INFINITY;
                    }
                    dValueOf = Double.valueOf(d2);
                }
            } else if (lowerCase.equals("nan")) {
                dValueOf = Double.valueOf(Double.NaN);
            }
            if (a.e(strSubstring)) {
                dValueOf = Double.valueOf(Double.parseDouble(strConcat));
            } else if (b.e(strSubstring)) {
                if (!sob.A(strSubstring, 'p') && !sob.A(strSubstring, 'P')) {
                    strConcat = strConcat.concat("p0");
                }
                dValueOf = Double.valueOf(Double.parseDouble(strConcat));
            } else {
                dValueOf = null;
            }
        } else if (lowerCase.equals("inf")) {
            if (zT) {
                d2 = Double.NEGATIVE_INFINITY;
            } else {
                d2 = Double.POSITIVE_INFINITY;
            }
            dValueOf = Double.valueOf(d2);
        } else if (a.e(strSubstring)) {
            dValueOf = Double.valueOf(Double.parseDouble(strConcat));
        } else if (b.e(strSubstring)) {
            if (!sob.A(strSubstring, 'p')) {
                strConcat = strConcat.concat("p0");
            }
            dValueOf = Double.valueOf(Double.parseDouble(strConcat));
        } else {
            dValueOf = null;
        }
        if (dValueOf == null) {
            return null;
        }
        double dDoubleValue = dValueOf.doubleValue();
        d = dDoubleValue >= 0.0d ? dDoubleValue : 0.0d;
        return Double.valueOf(d < 100.0d ? d : 100.0d);
    }
}
