package defpackage;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.dokar.quickjs.QuickJsException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f3f {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static final Object a(Object obj, hfc hfcVar, Function1 function1) {
        if (obj == null) {
            return null;
        }
        ms2 ms2Var = hfcVar.a;
        if (ms2Var.h(obj)) {
            return obj;
        }
        Class clsB = r0f.b(ms2Var);
        if (clsB.equals(Boolean.TYPE)) {
            if (obj instanceof Boolean) {
                return Boolean.valueOf(obj.equals(Boolean.TRUE));
            }
        } else if (clsB.equals(Long.TYPE)) {
            if (obj instanceof Long) {
                return obj;
            }
        } else if (clsB.equals(Byte.TYPE)) {
            if (obj instanceof Long) {
                long jLongValue = ((Number) obj).longValue();
                if (jLongValue < -128 || jLongValue > 127) {
                    throw new QuickJsException(qq6.g(jLongValue, "Cannot cast Long(", ") to Byte: value out of range."));
                }
                return Byte.valueOf((byte) jLongValue);
            }
        } else if (clsB.equals(Short.TYPE)) {
            if (obj instanceof Long) {
                long jLongValue2 = ((Number) obj).longValue();
                if (jLongValue2 < -32768 || jLongValue2 > 32767) {
                    throw new QuickJsException(qq6.g(jLongValue2, "Cannot cast Long(", ") to Short: value out of range."));
                }
                return Short.valueOf((short) jLongValue2);
            }
        } else if (clsB.equals(Integer.class) || clsB.equals(Integer.TYPE)) {
            if (obj instanceof Long) {
                long jLongValue3 = ((Number) obj).longValue();
                if (jLongValue3 < -2147483648L || jLongValue3 > 2147483647L) {
                    throw new QuickJsException(qq6.g(jLongValue3, "Cannot cast Long(", ") to Int: value out of range."));
                }
                return Integer.valueOf((int) jLongValue3);
            }
            if (obj instanceof Integer) {
                return obj;
            }
        } else if (clsB.equals(Float.class) || clsB.equals(Float.TYPE)) {
            if (obj instanceof Double) {
                double dDoubleValue = ((Number) obj).doubleValue();
                if (dDoubleValue >= 1.401298464324817E-45d && dDoubleValue <= 3.4028234663852886E38d) {
                    return Float.valueOf((float) dDoubleValue);
                }
                throw new QuickJsException("Cannot cast Double(" + dDoubleValue + ") to Float: value out of range.");
            }
            if (obj instanceof Float) {
                return obj;
            }
            if (obj instanceof Long) {
                return Float.valueOf(((Number) obj).longValue());
            }
        } else if (clsB.equals(Double.class) || clsB.equals(Double.TYPE)) {
            if (obj instanceof Double) {
                return obj;
            }
            if (obj instanceof Long) {
                return Double.valueOf(((Number) obj).longValue());
            }
        }
        return function1.invoke(obj);
    }

    public static StaticLayout b(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
        if (i2 < 0) {
            p86.a("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            p86.a("invalid end value");
        }
        if (i3 < 0) {
            p86.a("invalid maxLines value");
        }
        if (i < 0) {
            p86.a("invalid width value");
        }
        if (i4 < 0) {
            p86.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i3);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i4);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(z);
        builderObtain.setBreakStrategy(i6);
        builderObtain.setHyphenationFrequency(i9);
        builderObtain.setIndents(null, null);
        builderObtain.setJustificationMode(i5);
        builderObtain.setUseLineSpacingFromFallbacks(true);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            k5.n(builderObtain, i7, i8);
        }
        if (i10 >= 35) {
            builderObtain.setUseBoundsForWidth(false);
        }
        return builderObtain.build();
    }

    public static final int c(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i || lineEnd == i) {
            if (lineStart == i) {
                if (z) {
                    return lineForOffset - 1;
                }
            } else if (!z) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }
}
