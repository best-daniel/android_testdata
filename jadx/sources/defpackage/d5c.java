package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d5c {
    public final TextPaint a;
    public final TextUtils.TruncateAt b;
    public final boolean c;
    public final boolean d;
    public w0 e;
    public final Layout f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final Paint.FontMetricsInt l;
    public final int m;
    public final j47[] n;
    public final Rect o = new Rect();
    public v7 p;

    /* JADX WARN: Code duplicated, block: B:120:0x0214  */
    /* JADX WARN: Code duplicated, block: B:121:0x0216  */
    /* JADX WARN: Code duplicated, block: B:123:0x021b  */
    /* JADX WARN: Code duplicated, block: B:124:0x021d  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r26v1, types: [boolean] */
    public d5c(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, aw6 aw6Var) {
        int i9;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutB;
        boolean z2;
        int i10;
        j47[] j47VarArr;
        int i11;
        int i12;
        int i13;
        long jA;
        int i14;
        long j;
        char c;
        int i15;
        long jA2;
        int i16;
        int i17;
        long jA3;
        ?? r13;
        boolean zIsFallbackLineSpacingEnabled;
        int topPadding;
        boolean zIsFallbackLineSpacingEnabled2;
        int i18;
        Paint.FontMetricsInt fontMetricsInt;
        boolean z3;
        ?? r15;
        int i19;
        this.a = textPaint;
        this.b = truncateAt;
        this.c = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicB = h5c.b(i2);
        Layout.Alignment alignment = d1c.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : d1c.b : d1c.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, nq0.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = aw6Var.a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metricsA == null || aw6Var.c() > f || z4) {
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
                layoutB = f3f.b(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i9, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7);
                z2 = false;
            } else {
                if (iCeil < 0) {
                    p86.a("negative width");
                }
                if (iCeil < 0) {
                    p86.a("negative ellipsized width");
                }
                layoutB = Build.VERSION.SDK_INT >= 33 ? dd0.n(charSequence, textPaint, iCeil, alignment2, metricsA, z, truncateAt, iCeil) : new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, truncateAt, iCeil);
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
                z2 = true;
            }
            this.f = layoutB;
            Trace.endSection();
            int iMin = Math.min(layoutB.getLineCount(), i9);
            this.g = iMin;
            int i20 = iMin - 1;
            this.d = iMin >= i9 && (layoutB.getEllipsisCount(i20) > 0 || layoutB.getLineEnd(i20) != charSequence.length());
            if (layoutB.getText() instanceof Spanned) {
                CharSequence text = layoutB.getText();
                text.getClass();
                if (a2f.d((Spanned) text, j47.class) || layoutB.getText().length() <= 0) {
                    CharSequence text2 = layoutB.getText();
                    text2.getClass();
                    i10 = 0;
                    j47VarArr = (j47[]) ((Spanned) text2).getSpans(0, layoutB.getText().length(), j47.class);
                } else {
                    j47VarArr = null;
                    i10 = 0;
                }
            } else {
                j47VarArr = null;
                i10 = 0;
            }
            this.n = j47VarArr;
            if (j47VarArr == null) {
                i11 = 2;
                i12 = i10;
            } else {
                j47 j47Var = j47VarArr.length == 0 ? null : j47VarArr[i10];
                if (j47Var != null) {
                    if (j47Var.c) {
                        i11 = 2;
                        i19 = j47Var.f == 2 ? 1 : i19;
                        i12 = i19;
                    } else {
                        i11 = 2;
                    }
                    i19 = i10;
                    i12 = i19;
                } else {
                    i11 = 2;
                    i12 = i10;
                }
            }
            if (j47VarArr == null) {
                i13 = i10;
            } else {
                j47 j47Var2 = j47VarArr.length == 0 ? null : j47VarArr[i10];
                if (j47Var2 != null && j47Var2.d && j47Var2.f == i11) {
                    i13 = 1;
                } else {
                    i13 = i10;
                }
            }
            if (i12 == 0 || i13 == 0) {
                jA = h5c.b;
                if (z) {
                    i14 = 33;
                } else {
                    if (z2) {
                        BoringLayout boringLayout = (BoringLayout) layoutB;
                        i14 = 33;
                        if (Build.VERSION.SDK_INT >= 33) {
                            zIsFallbackLineSpacingEnabled2 = boringLayout.isFallbackLineSpacingEnabled();
                        } else {
                            r13 = i10;
                        }
                    } else {
                        i14 = 33;
                        StaticLayout staticLayout = (StaticLayout) layoutB;
                        if (Build.VERSION.SDK_INT >= 33) {
                            zIsFallbackLineSpacingEnabled = staticLayout.isFallbackLineSpacingEnabled();
                        } else {
                            r13 = 1;
                        }
                    }
                    if (r13 == 0) {
                        r13 = zIsFallbackLineSpacingEnabled;
                        TextPaint paint = layoutB.getPaint();
                        CharSequence text3 = layoutB.getText();
                        c = ' ';
                        Rect rectA = oof.a(paint, text3, layoutB.getLineStart(i10), layoutB.getLineEnd(i10));
                        int lineAscent = layoutB.getLineAscent(i10);
                        j = 4294967295L;
                        int i21 = rectA.top;
                        if (i21 < lineAscent) {
                            r13 = zIsFallbackLineSpacingEnabled2;
                            topPadding = lineAscent - i21;
                        } else {
                            r13 = zIsFallbackLineSpacingEnabled2;
                            topPadding = layoutB.getTopPadding();
                        }
                        i15 = 1;
                        rectA = iMin != 1 ? oof.a(paint, text3, layoutB.getLineStart(i20), layoutB.getLineEnd(i20)) : rectA;
                        int lineDescent = layoutB.getLineDescent(i20);
                        int i22 = rectA.bottom;
                        int bottomPadding = i22 > lineDescent ? i22 - lineDescent : layoutB.getBottomPadding();
                        jA2 = (topPadding == 0 && bottomPadding == 0) ? jA2 : h5c.a(topPadding, bottomPadding);
                        if (i12 != 0) {
                            i16 = i10;
                        } else {
                            i16 = (int) (jA2 >> c);
                        }
                        if (i13 != 0) {
                            i17 = i10;
                        } else {
                            i17 = (int) (jA2 & j);
                        }
                        jA3 = h5c.a(i16, i17);
                    }
                    jA2 = jA;
                    if (i12 != 0) {
                        i16 = i10;
                    } else {
                        i16 = (int) (jA2 >> c);
                    }
                    if (i13 != 0) {
                        i17 = i10;
                    } else {
                        i17 = (int) (jA2 & j);
                    }
                    jA3 = h5c.a(i16, i17);
                }
                r13 = zIsFallbackLineSpacingEnabled;
                r13 = zIsFallbackLineSpacingEnabled2;
                c = ' ';
                j = 4294967295L;
                i15 = 1;
                jA2 = jA;
                if (i12 != 0) {
                    i16 = i10;
                } else {
                    i16 = (int) (jA2 >> c);
                }
                if (i13 != 0) {
                    i17 = i10;
                } else {
                    i17 = (int) (jA2 & j);
                }
                jA3 = h5c.a(i16, i17);
            } else {
                jA3 = h5c.b;
                jA = jA3;
                c = ' ';
                j = 4294967295L;
                i15 = 1;
                i14 = 33;
            }
            if (j47VarArr != null) {
                int length2 = j47VarArr.length;
                int iMax = i10;
                int iMax2 = iMax;
                for (int i23 = iMax2; i23 < length2; i23++) {
                    j47 j47Var3 = j47VarArr[i23];
                    int i24 = j47Var3.y1;
                    iMax = i24 < 0 ? Math.max(iMax, Math.abs(i24)) : iMax;
                    int i25 = j47Var3.z1;
                    if (i25 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i25));
                    }
                }
                jA = (iMax == 0 && iMax2 == 0) ? h5c.b : h5c.a(iMax, iMax2);
            }
            this.h = Math.max((int) (jA3 >> c), (int) (jA >> c));
            this.i = Math.max((int) (jA3 & j), (int) (jA & j));
            TextPaint textPaint2 = this.a;
            j47[] j47VarArr2 = this.n;
            int i26 = this.g - i15;
            Layout layout = this.f;
            if (layout.getLineStart(i26) != layout.getLineEnd(i26) || j47VarArr2 == null || j47VarArr2.length == 0) {
                i18 = i10;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                j47 j47Var4 = (j47) x40.w(j47VarArr2);
                int length3 = spannableString.length();
                if (i26 == 0 || !(z3 = j47Var4.d)) {
                    boolean z5 = j47Var4.d;
                    z3 = z5 ? 1 : 0;
                    r15 = z5;
                } else {
                    r15 = i10;
                }
                spannableString.setSpan(new j47(j47Var4.a, length3, r15, z3, j47Var4.e, j47Var4.f), i10, spannableString.length(), i14);
                i18 = i10;
                StaticLayout staticLayoutB = f3f.b(spannableString, textPaint2, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, tv6.a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.c, 0, 0, 0, 0);
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutB.getLineAscent(i18);
                fontMetricsInt.descent = staticLayoutB.getLineDescent(i18);
                fontMetricsInt.top = staticLayoutB.getLineTop(i18);
                fontMetricsInt.bottom = staticLayoutB.getLineBottom(i18);
            }
            this.m = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i20) - h(i20))) : i18;
            this.l = fontMetricsInt;
            Layout layout2 = this.f;
            this.j = mue.d(layout2, i20, layout2.getPaint());
            Layout layout3 = this.f;
            this.k = mue.e(layout3, i20, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z = this.d;
        Layout layout = this.f;
        return (z ? layout.getLineBottom(this.g - 1) : layout.getHeight()) + this.h + this.i + this.m;
    }

    public final float b(int i) {
        if (i == this.g - 1) {
            return this.j + this.k;
        }
        return 0.0f;
    }

    public final v7 c() {
        v7 v7Var = this.p;
        if (v7Var != null) {
            return v7Var;
        }
        v7 v7Var2 = new v7(this.f);
        this.p = v7Var2;
        return v7Var2;
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.h + ((i != this.g + (-1) || (fontMetricsInt = this.l) == null) ? this.f.getLineBaseline(i) : h(i) - fontMetricsInt.ascent);
    }

    public final float e(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.g;
        int i3 = i2 - 1;
        Layout layout = this.f;
        if (i != i3 || (fontMetricsInt = this.l) == null) {
            return this.h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i) {
        ThreadLocal threadLocal = h5c.a;
        Layout layout = this.f;
        return (layout.getEllipsisCount(i) <= 0 || this.b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final int g(int i) {
        int i2 = this.g;
        if (i2 <= 0) {
            return 0;
        }
        int lineForOffset = this.f.getLineForOffset(i);
        int i3 = i2 - 1;
        return lineForOffset > i3 ? i3 : lineForOffset;
    }

    public final float h(int i) {
        return this.f.getLineTop(i) + (i == 0 ? 0 : this.h);
    }

    public final float i(int i, boolean z) {
        return b(g(i)) + c().B(i, true, z);
    }

    public final float j(int i, boolean z) {
        return b(g(i)) + c().B(i, false, z);
    }

    public final w0 k() {
        w0 w0Var = this.e;
        if (w0Var != null) {
            return w0Var;
        }
        Layout layout = this.f;
        w0 w0Var2 = new w0(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.e = w0Var2;
        return w0Var2;
    }
}
