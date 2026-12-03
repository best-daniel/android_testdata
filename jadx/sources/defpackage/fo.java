package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fo {
    public final jo a;
    public final int b;
    public final long c;
    public final d5c d;
    public final CharSequence e;
    public final List f;

    /* JADX WARN: Code duplicated, block: B:104:0x0159  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:138:0x0213  */
    /* JADX WARN: Code duplicated, block: B:139:0x0216  */
    /* JADX WARN: Code duplicated, block: B:141:0x0230  */
    /* JADX WARN: Code duplicated, block: B:143:0x024a  */
    /* JADX WARN: Code duplicated, block: B:145:0x024e A[LOOP:1: B:144:0x024c->B:145:0x024e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x027b  */
    /* JADX WARN: Code duplicated, block: B:149:0x027f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0297  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:154:0x02af  */
    /* JADX WARN: Code duplicated, block: B:160:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:164:0x02da  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:191:0x0343  */
    /* JADX WARN: Code duplicated, block: B:193:0x0359  */
    /* JADX WARN: Code duplicated, block: B:195:0x036c  */
    /* JADX WARN: Code duplicated, block: B:196:0x0378  */
    /* JADX WARN: Code duplicated, block: B:197:0x038b  */
    /* JADX WARN: Code duplicated, block: B:198:0x0394  */
    /* JADX WARN: Code duplicated, block: B:199:0x0399  */
    /* JADX WARN: Code duplicated, block: B:210:0x033d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x024a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:149:0x027f, please report this as an issue */
    public fo(jo joVar, int i, int i2, long j) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TextUtils.TruncateAt truncateAt;
        char c;
        TextUtils.TruncateAt truncateAt2;
        d5c d5cVarA;
        int i9;
        fo foVar;
        int i10;
        Layout layout;
        Spanned spanned;
        t2b[] t2bVarArr;
        CharSequence charSequence;
        Spanned spanned2;
        ArrayList arrayList;
        int i11;
        List list;
        int spanEnd;
        int iG;
        boolean z;
        boolean z2;
        boolean z3;
        fn9 fn9Var;
        float fJ;
        int iC;
        float fI;
        int iC2;
        d5c d5cVar;
        float fD;
        int iB;
        float fH;
        float fB;
        float fD2;
        int i12;
        int i13;
        CharSequence charSequence2 = joVar.X;
        this.a = joVar;
        this.b = i;
        this.c = j;
        if (bd3.i(j) != 0 || bd3.j(j) != 0) {
            p86.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            p86.a("maxLines should be greater than 0");
        }
        i6c i6cVar = joVar.b;
        if (i2 == 2) {
            i3 = 0;
            if (!k6c.a(i6cVar.a.h, paf.e(0)) && !k6c.a(i6cVar.a.h, k6c.c) && (i13 = i6cVar.b.a) != 0 && i13 != 5 && i13 != 4 && charSequence2.length() != 0) {
                Spannable spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : null;
                spannableString = spannableString == null ? new SpannableString(charSequence2) : spannableString;
                if (!a2f.d(spannableString, f76.class)) {
                    spannableString.setSpan(new f76(), spannableString.length() - 1, spannableString.length() - 1, 33);
                }
                charSequence2 = spannableString;
            }
        } else {
            i3 = 0;
        }
        CharSequence charSequence3 = charSequence2;
        this.e = charSequence3;
        tr8 tr8Var = i6cVar.b;
        jhb jhbVar = i6cVar.a;
        int i14 = tr8Var.a;
        int i15 = i14 == 1 ? 3 : i14 == 2 ? 4 : i14 == 3 ? 2 : (i14 != 5 && i14 == 6) ? 1 : i3;
        int i16 = i14 == 4 ? 1 : i3;
        int i17 = tr8Var.h == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : i3;
        int i18 = tr8Var.g;
        int i19 = i18 & 255;
        if (i19 == 1) {
            i4 = i3;
        } else if (i19 == 2) {
            i4 = 1;
        } else if (i19 == 3) {
            i4 = 2;
        } else {
            i4 = i3;
        }
        int i20 = (i18 >> 8) & 255;
        if (i20 == 1) {
            i5 = i3;
        } else if (i20 == 2) {
            i5 = 1;
        } else if (i20 == 3) {
            i5 = 2;
        } else if (i20 == 4) {
            i5 = 3;
        } else {
            i5 = i3;
        }
        int i21 = (i18 >> 16) & 255;
        if (i21 == 1) {
            i7 = i3;
            i6 = 2;
        } else {
            i6 = 2;
            i7 = i21 == 2 ? 1 : i3;
        }
        if (i2 != i6) {
            if (i2 == 5) {
                truncateAt2 = TextUtils.TruncateAt.MIDDLE;
            } else if (i2 == 4) {
                i8 = i17;
                truncateAt = TextUtils.TruncateAt.START;
                c = ' ';
            } else {
                i8 = i17;
                jhbVar = jhbVar;
                truncateAt = null;
                c = ' ';
            }
            d5cVarA = a(i15, i16, truncateAt, i, i8, i4, i5, i7, charSequence3);
            Layout layout2 = d5cVarA.f;
            if (Build.VERSION.SDK_INT < 35 || joVar.g.getLetterSpacing() == 0.0f || (!(i2 == 4 || i2 == 5) || layout2.getEllipsisCount(0) <= 0)) {
                i9 = 2;
                foVar = this;
                i10 = i;
            } else {
                int ellipsisStart = layout2.getEllipsisStart(0);
                int ellipsisCount = layout2.getEllipsisCount(0) + ellipsisStart;
                i9 = 2;
                CharSequence[] charSequenceArr = {charSequence3.subSequence(0, ellipsisStart), "…", charSequence3.subSequence(ellipsisCount, charSequence3.length())};
                foVar = this;
                i10 = i;
                d5cVarA = foVar.a(i15, i16, truncateAt, i10, i8, i4, i5, i7, TextUtils.concat(charSequenceArr));
            }
            int i22 = d5cVarA.g;
            if (i2 == i9 || d5cVarA.a() <= bd3.g(j) || i10 <= 1) {
                foVar.d = d5cVarA;
            } else {
                int iG2 = bd3.g(j);
                for (int i23 = 0; i23 < i22; i23++) {
                    if (d5cVarA.e(i23) > iG2) {
                        i22 = i23;
                        break;
                    }
                }
                if (i22 >= 0 && i22 != foVar.b) {
                    d5cVarA = foVar.a(i15, i16, truncateAt, i22 < 1 ? 1 : i22, i8, i4, i5, i7, foVar.e);
                }
                foVar.d = d5cVarA;
            }
            jhb jhbVar2 = jhbVar;
            foVar.a.g.c(jhbVar2.a.b(), (((long) Float.floatToRawIntBits(foVar.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(foVar.d())) << c), jhbVar2.a.c());
            layout = d5cVarA.f;
            if (layout.getText() instanceof Spanned) {
                CharSequence text = layout.getText();
                text.getClass();
                spanned = (Spanned) text;
                if (spanned.nextSpanTransition(-1, spanned.length(), t2b.class) != spanned.length()) {
                    CharSequence text2 = layout.getText();
                    text2.getClass();
                    t2bVarArr = (t2b[]) ((Spanned) text2).getSpans(0, layout.getText().length(), t2b.class);
                } else {
                    t2bVarArr = null;
                }
            } else {
                t2bVarArr = null;
            }
            if (t2bVarArr != null) {
                for (t2b t2bVar : t2bVarArr) {
                    ((tbb) t2bVar.c).setValue(new d8b((((long) Float.floatToRawIntBits(foVar.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(foVar.d())) << c)));
                }
            }
            charSequence = foVar.e;
            if (charSequence instanceof Spanned) {
                spanned2 = (Spanned) charSequence;
                Object[] spans = spanned2.getSpans(0, charSequence.length(), u09.class);
                arrayList = new ArrayList(spans.length);
                for (Object obj : spans) {
                    u09 u09Var = (u09) obj;
                    int spanStart = spanned2.getSpanStart(u09Var);
                    spanEnd = spanned2.getSpanEnd(u09Var);
                    iG = foVar.d.g(spanStart);
                    if (iG >= foVar.b) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (foVar.d.f.getEllipsisCount(iG) > 0 || spanEnd <= foVar.d.f.getEllipsisStart(iG) + foVar.d.f.getLineStart(iG)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (spanEnd > foVar.d.f(iG)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2 && !z3 && !z) {
                        boolean z4 = foVar.d.f.getParagraphDirection(iG) == 1;
                        boolean zIsRtlCharAt = foVar.d.f.isRtlCharAt(spanStart);
                        if (!z4 || zIsRtlCharAt) {
                            if (z4 && zIsRtlCharAt) {
                                fI = foVar.d.j(spanStart, false);
                                iC2 = u09Var.c();
                            } else {
                                d5c d5cVar2 = foVar.d;
                                if (zIsRtlCharAt) {
                                    fI = d5cVar2.i(spanStart, false);
                                    iC2 = u09Var.c();
                                } else {
                                    fJ = d5cVar2.j(spanStart, false);
                                    iC = u09Var.c();
                                }
                            }
                            fJ = fI - iC2;
                            d5cVar = foVar.d;
                            switch (u09Var.g) {
                                case 0:
                                    fD = d5cVar.d(iG);
                                    iB = u09Var.b();
                                    fH = fD - iB;
                                    fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                    break;
                                case 1:
                                    fH = d5cVar.h(iG);
                                    fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                    break;
                                case 2:
                                    fD = d5cVar.e(iG);
                                    iB = u09Var.b();
                                    fH = fD - iB;
                                    fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                    break;
                                case 3:
                                    fH = ((d5cVar.e(iG) + d5cVar.h(iG)) - u09Var.b()) / 2.0f;
                                    fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                    break;
                                case 4:
                                    fB = u09Var.a().ascent;
                                    fD2 = d5cVar.d(iG);
                                    fH = fD2 + fB;
                                    fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                    break;
                                case 5:
                                    fD = d5cVar.d(iG) + u09Var.a().descent;
                                    iB = u09Var.b();
                                    fH = fD - iB;
                                    fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                    break;
                                case 6:
                                    Paint.FontMetricsInt fontMetricsIntA = u09Var.a();
                                    fB = ((fontMetricsIntA.ascent + fontMetricsIntA.descent) - u09Var.b()) / i9;
                                    fD2 = d5cVar.d(iG);
                                    fH = fD2 + fB;
                                    fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                    break;
                                default:
                                    oq3.j("unexpected verticalAlignment");
                                    throw null;
                            }
                        } else {
                            fJ = foVar.d.i(spanStart, false);
                            iC = u09Var.c();
                        }
                        fI = iC + fJ;
                        d5cVar = foVar.d;
                        switch (u09Var.g) {
                            case 0:
                                fD = d5cVar.d(iG);
                                iB = u09Var.b();
                                fH = fD - iB;
                                fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                break;
                            case 1:
                                fH = d5cVar.h(iG);
                                fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                break;
                            case 2:
                                fD = d5cVar.e(iG);
                                iB = u09Var.b();
                                fH = fD - iB;
                                fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                break;
                            case 3:
                                fH = ((d5cVar.e(iG) + d5cVar.h(iG)) - u09Var.b()) / 2.0f;
                                fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                break;
                            case 4:
                                fB = u09Var.a().ascent;
                                fD2 = d5cVar.d(iG);
                                fH = fD2 + fB;
                                fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                break;
                            case 5:
                                fD = d5cVar.d(iG) + u09Var.a().descent;
                                iB = u09Var.b();
                                fH = fD - iB;
                                fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                break;
                            case 6:
                                Paint.FontMetricsInt fontMetricsIntA2 = u09Var.a();
                                fB = ((fontMetricsIntA2.ascent + fontMetricsIntA2.descent) - u09Var.b()) / i9;
                                fD2 = d5cVar.d(iG);
                                fH = fD2 + fB;
                                fn9Var = new fn9(fJ, fH, fI, u09Var.b() + fH);
                                break;
                            default:
                                oq3.j("unexpected verticalAlignment");
                                throw null;
                        }
                    }
                    arrayList.add(fn9Var);
                }
                list = arrayList;
            } else {
                list = bn4.a;
            }
            foVar.f = list;
        }
        truncateAt2 = TextUtils.TruncateAt.END;
        i8 = i17;
        truncateAt = truncateAt2;
        c = ' ';
        d5cVarA = a(i15, i16, truncateAt, i, i8, i4, i5, i7, charSequence3);
        Layout layout3 = d5cVarA.f;
        if (Build.VERSION.SDK_INT < 35) {
            i9 = 2;
            foVar = this;
            i10 = i;
        } else {
            i9 = 2;
            foVar = this;
            i10 = i;
        }
        int i24 = d5cVarA.g;
        if (i2 == i9) {
            foVar.d = d5cVarA;
        } else {
            foVar.d = d5cVarA;
        }
        jhb jhbVar3 = jhbVar;
        foVar.a.g.c(jhbVar3.a.b(), (((long) Float.floatToRawIntBits(foVar.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(foVar.d())) << c), jhbVar3.a.c());
        layout = d5cVarA.f;
        if (layout.getText() instanceof Spanned) {
            t2bVarArr = null;
        } else {
            CharSequence text3 = layout.getText();
            text3.getClass();
            spanned = (Spanned) text3;
            if (spanned.nextSpanTransition(-1, spanned.length(), t2b.class) != spanned.length()) {
                CharSequence text4 = layout.getText();
                text4.getClass();
                t2bVarArr = (t2b[]) ((Spanned) text4).getSpans(0, layout.getText().length(), t2b.class);
            } else {
                t2bVarArr = null;
            }
        }
        if (t2bVarArr != null) {
            while (i12 < r2) {
                ((tbb) t2bVar.c).setValue(new d8b((((long) Float.floatToRawIntBits(foVar.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(foVar.d())) << c)));
            }
        }
        charSequence = foVar.e;
        if (charSequence instanceof Spanned) {
            list = bn4.a;
        } else {
            spanned2 = (Spanned) charSequence;
            Object[] spans2 = spanned2.getSpans(0, charSequence.length(), u09.class);
            arrayList = new ArrayList(spans2.length);
            while (i11 < r4) {
                u09 u09Var2 = (u09) obj;
                int spanStart2 = spanned2.getSpanStart(u09Var2);
                spanEnd = spanned2.getSpanEnd(u09Var2);
                iG = foVar.d.g(spanStart2);
                if (iG >= foVar.b) {
                    z = true;
                } else {
                    z = false;
                }
                if (foVar.d.f.getEllipsisCount(iG) > 0) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (spanEnd > foVar.d.f(iG)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fn9Var = z2 ? null : null;
                arrayList.add(fn9Var);
            }
            list = arrayList;
        }
        foVar.f = list;
    }

    public final d5c a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        j19 j19Var;
        float fD = d();
        jo joVar = this.a;
        kq kqVar = joVar.g;
        int i8 = joVar.z1;
        aw6 aw6Var = joVar.Y;
        i6c i6cVar = joVar.b;
        go goVar = ho.a;
        w19 w19Var = i6cVar.c;
        return new d5c(charSequence, fD, kqVar, i, truncateAt, i8, (w19Var == null || (j19Var = w19Var.b) == null) ? false : j19Var.a, i3, i5, i6, i7, i4, i2, aw6Var);
    }

    public final float b() {
        return this.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    public final long c(fn9 fn9Var, int i, g8a g8aVar) {
        int i2;
        int[] iArrG;
        RectF rectFE = to3.e(fn9Var);
        int i3 = 0;
        int i4 = (i != 0 && i == 1) ? 1 : 0;
        eo eoVar = new eo(g8aVar, i3);
        d5c d5cVar = this.d;
        Layout layout = d5cVar.f;
        if (Build.VERSION.SDK_INT >= 34) {
            iArrG = z4.g(d5cVar, rectFE, i4, eoVar);
        } else {
            v7 v7VarC = d5cVar.c();
            hra u5cVar = i4 == 1 ? new u5c(16, layout.getText(), d5cVar.k()) : new b85(6, layout.getText(), d5cVar.a);
            int lineForVertical = layout.getLineForVertical((int) rectFE.top);
            if (rectFE.top <= d5cVar.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < d5cVar.g) {
                int i5 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFE.bottom);
                if (lineForVertical2 != 0 || rectFE.bottom >= d5cVar.h(0)) {
                    int iL = s9f.l(d5cVar, layout, v7VarC, i5, rectFE, u5cVar, eoVar, true);
                    while (true) {
                        i2 = i5;
                        if (iL != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i5 = i2 + 1;
                        iL = s9f.l(d5cVar, layout, v7VarC, i5, rectFE, u5cVar, eoVar, true);
                    }
                    if (iL == -1) {
                        iArrG = null;
                    } else {
                        int i6 = lineForVertical2;
                        int iL2 = s9f.l(d5cVar, layout, v7VarC, i6, rectFE, u5cVar, eoVar, false);
                        while (iL2 == -1 && i2 < i6) {
                            i6--;
                            iL2 = s9f.l(d5cVar, layout, v7VarC, i6, rectFE, u5cVar, eoVar, false);
                        }
                        if (iL2 == -1) {
                            iArrG = null;
                        } else {
                            iArrG = new int[]{u5cVar.h(iL + 1), u5cVar.i(iL2 - 1)};
                        }
                    }
                } else {
                    iArrG = null;
                }
            } else {
                iArrG = null;
            }
        }
        return iArrG == null ? p5c.b : faf.d(iArrG[0], iArrG[1]);
    }

    public final float d() {
        return bd3.h(this.c);
    }

    public final void e(qi1 qi1Var) {
        Canvas canvasA = dk.a(qi1Var);
        d5c d5cVar = this.d;
        if (d5cVar.d) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, d(), b());
        }
        int i = d5cVar.h;
        if (canvasA.getClipBounds(d5cVar.o)) {
            if (i != 0) {
                canvasA.translate(0.0f, i);
            }
            ThreadLocal threadLocal = h5c.a;
            Object e1cVar = threadLocal.get();
            if (e1cVar == null) {
                e1cVar = new e1c();
                threadLocal.set(e1cVar);
            }
            e1c e1cVar2 = (e1c) e1cVar;
            e1cVar2.a = canvasA;
            try {
                d5cVar.f.draw(e1cVar2);
                e1cVar2.a = null;
                if (i != 0) {
                    canvasA.translate(0.0f, (-1.0f) * i);
                }
            } catch (Throwable th) {
                e1cVar2.a = null;
                throw th;
            }
        }
        if (d5cVar.d) {
            canvasA.restore();
        }
    }

    public final void f(qi1 qi1Var, long j, b3b b3bVar, g2c g2cVar, qc4 qc4Var) {
        kq kqVar = this.a.g;
        int i = kqVar.c;
        kqVar.d(j);
        kqVar.f(b3bVar);
        kqVar.g(g2cVar);
        kqVar.e(qc4Var);
        kqVar.b(3);
        e(qi1Var);
        kqVar.b(i);
    }

    public final void g(qi1 qi1Var, f11 f11Var, float f, b3b b3bVar, g2c g2cVar, qc4 qc4Var) {
        kq kqVar = this.a.g;
        int i = kqVar.c;
        float fD = d();
        kqVar.c(f11Var, (((long) Float.floatToRawIntBits(b())) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32), f);
        kqVar.f(b3bVar);
        kqVar.g(g2cVar);
        kqVar.e(qc4Var);
        kqVar.b(3);
        e(qi1Var);
        kqVar.b(i);
    }
}
