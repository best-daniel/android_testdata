package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.widget.FrameLayout;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dxc extends FrameLayout implements urb {
    public final ti1 a;
    public final bxc b;
    public List c;
    public vi1 d;
    public float e;
    public float f;

    public dxc(Context context) {
        super(context, null);
        this.c = Collections.EMPTY_LIST;
        this.d = vi1.g;
        this.e = 0.0533f;
        this.f = 0.08f;
        ti1 ti1Var = new ti1(context, 0);
        this.a = ti1Var;
        bxc bxcVar = new bxc(context, null);
        this.b = bxcVar;
        bxcVar.setBackgroundColor(0);
        bxcVar.getSettings().setAllowContentAccess(false);
        addView(ti1Var);
        addView(bxcVar);
    }

    @Override // defpackage.urb
    public final void a(List list, vi1 vi1Var, float f, float f2) {
        this.d = vi1Var;
        this.e = f;
        this.f = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            wk3 wk3Var = (wk3) list.get(i);
            if (wk3Var.d != null) {
                arrayList.add(wk3Var);
            } else {
                arrayList2.add(wk3Var);
            }
        }
        if (!this.c.isEmpty() || !arrayList2.isEmpty()) {
            this.c = arrayList2;
            c();
        }
        this.a.a(arrayList, vi1Var, f, f2);
        invalidate();
    }

    public final String b(int i, float f) {
        float fE = y5f.e(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (fE == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(fE / getContext().getResources().getDisplayMetrics().density)};
        String str = mmc.a;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0236  */
    /* JADX WARN: Code duplicated, block: B:104:0x0249  */
    /* JADX WARN: Code duplicated, block: B:106:0x024f  */
    /* JADX WARN: Code duplicated, block: B:107:0x025c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0278 A[LOOP:2: B:108:0x0276->B:109:0x0278, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x029b A[LOOP:3: B:111:0x0295->B:113:0x029b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:121:0x030c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0312  */
    /* JADX WARN: Code duplicated, block: B:124:0x032a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0330  */
    /* JADX WARN: Code duplicated, block: B:127:0x0346  */
    /* JADX WARN: Code duplicated, block: B:129:0x034c  */
    /* JADX WARN: Code duplicated, block: B:130:0x034f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0353  */
    /* JADX WARN: Code duplicated, block: B:134:0x035c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0362  */
    /* JADX WARN: Code duplicated, block: B:137:0x037c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0380  */
    /* JADX WARN: Code duplicated, block: B:140:0x039d  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:144:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:145:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:146:0x03be  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:152:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:156:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:157:0x03db  */
    /* JADX WARN: Code duplicated, block: B:158:0x03df  */
    /* JADX WARN: Code duplicated, block: B:160:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:162:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:164:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:167:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:168:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:169:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:170:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:172:0x0402  */
    /* JADX WARN: Code duplicated, block: B:173:0x0406  */
    /* JADX WARN: Code duplicated, block: B:175:0x040a  */
    /* JADX WARN: Code duplicated, block: B:177:0x041b  */
    /* JADX WARN: Code duplicated, block: B:180:0x041f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0425  */
    /* JADX WARN: Code duplicated, block: B:183:0x042d  */
    /* JADX WARN: Code duplicated, block: B:185:0x0430 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x0432  */
    /* JADX WARN: Code duplicated, block: B:188:0x0435  */
    /* JADX WARN: Code duplicated, block: B:189:0x0439  */
    /* JADX WARN: Code duplicated, block: B:190:0x043f  */
    /* JADX WARN: Code duplicated, block: B:191:0x0445  */
    /* JADX WARN: Code duplicated, block: B:192:0x044b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0459  */
    /* JADX WARN: Code duplicated, block: B:196:0x045c  */
    /* JADX WARN: Code duplicated, block: B:199:0x046f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0487  */
    /* JADX WARN: Code duplicated, block: B:241:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:243:0x0502  */
    /* JADX WARN: Code duplicated, block: B:246:0x0517  */
    /* JADX WARN: Code duplicated, block: B:252:0x0548  */
    /* JADX WARN: Code duplicated, block: B:254:0x0571 A[LOOP:6: B:253:0x056f->B:254:0x0571, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:257:0x0591 A[LOOP:7: B:256:0x058f->B:257:0x0591, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:263:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:265:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:269:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:273:0x0608  */
    /* JADX WARN: Code duplicated, block: B:275:0x060b  */
    /* JADX WARN: Code duplicated, block: B:279:0x0612  */
    /* JADX WARN: Code duplicated, block: B:282:0x062b  */
    /* JADX WARN: Code duplicated, block: B:285:0x0648  */
    /* JADX WARN: Code duplicated, block: B:287:0x0653  */
    /* JADX WARN: Code duplicated, block: B:289:0x0656  */
    /* JADX WARN: Code duplicated, block: B:290:0x0659  */
    /* JADX WARN: Code duplicated, block: B:291:0x065c  */
    /* JADX WARN: Code duplicated, block: B:293:0x067a  */
    /* JADX WARN: Code duplicated, block: B:311:0x0524 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0173  */
    /* JADX WARN: Code duplicated, block: B:57:0x0184  */
    /* JADX WARN: Code duplicated, block: B:60:0x0191  */
    /* JADX WARN: Code duplicated, block: B:62:0x0198  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01be  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x020b  */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x029b, please report this as an issue */
    public final void c() {
        String strConcat;
        String str;
        String str2;
        boolean z;
        float f;
        String str3;
        Layout.Alignment alignment;
        int i;
        Locale locale;
        int i2;
        Object obj;
        String str4;
        int i3;
        String str5;
        String str6;
        Object obj2;
        String str7;
        int i4;
        CharSequence charSequence;
        float f2;
        zp9 zp9Var;
        String str8;
        Spanned spanned;
        HashSet hashSet;
        BackgroundColorSpan[] backgroundColorSpanArr;
        int length;
        int i5;
        HashMap map;
        Iterator it;
        float f3;
        SparseArray sparseArray;
        Object[] spans;
        int length2;
        int i6;
        String str9;
        StringBuilder sb;
        int i7;
        int i8;
        yk4 yk4Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i9;
        int size2;
        int i10;
        Object obj3;
        boolean z2;
        boolean z3;
        int i11;
        l2c l2cVar;
        int i12;
        int i13;
        StringBuilder sb2;
        int i14;
        String str10;
        String strM;
        int i15;
        int style;
        String family;
        AbsoluteSizeSpan absoluteSizeSpan;
        float size3;
        String str11;
        int spanStart;
        int spanEnd;
        ohb ohbVar;
        ohb ohbVar2;
        float f4;
        String str12;
        Layout.Alignment alignment2;
        String str13;
        int i16;
        int i17;
        String str14;
        String str15;
        String str16;
        boolean z4;
        dxc dxcVar = this;
        Locale locale2 = Locale.US;
        StringBuilder sb3 = new StringBuilder();
        String strY = nwd.y(dxcVar.d.a);
        int i18 = 0;
        String strB = dxcVar.b(0, dxcVar.e);
        float f5 = 1.2f;
        Float fValueOf = Float.valueOf(1.2f);
        vi1 vi1Var = dxcVar.d;
        int i19 = vi1Var.d;
        int i20 = vi1Var.e;
        int i21 = 2;
        int i22 = 1;
        if (i19 == 1) {
            Object[] objArr = {nwd.y(i20)};
            String str17 = mmc.a;
            strConcat = String.format(locale2, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr);
        } else if (i19 == 2) {
            String strY2 = nwd.y(i20);
            String str18 = mmc.a;
            strConcat = "0.1em 0.12em 0.15em ".concat(strY2);
        } else if (i19 == 3) {
            String strY3 = nwd.y(i20);
            String str19 = mmc.a;
            strConcat = "0.06em 0.08em 0.15em ".concat(strY3);
        } else if (i19 != 4) {
            strConcat = "unset";
        } else {
            String strY4 = nwd.y(i20);
            String str20 = mmc.a;
            strConcat = "-0.05em -0.05em 0.15em ".concat(strY4);
        }
        Object[] objArr2 = {strY, strB, fValueOf, strConcat};
        String str21 = mmc.a;
        sb3.append(String.format(locale2, "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr2));
        HashMap map2 = new HashMap();
        String strY5 = nwd.y(dxcVar.d.b);
        String str22 = "background-color:";
        StringBuilder sb4 = new StringBuilder("background-color:");
        sb4.append(strY5);
        String str23 = ";";
        sb4.append(";");
        map2.put(".default_bg,.default_bg *", sb4.toString());
        int i23 = 0;
        while (i23 < dxcVar.c.size()) {
            wk3 wk3Var = (wk3) dxcVar.c.get(i23);
            float f6 = wk3Var.h;
            int i24 = wk3Var.p;
            float f7 = f6 != -3.4028235E38f ? f6 * 100.0f : 50.0f;
            float f8 = f5;
            int i25 = wk3Var.i;
            int i26 = -100;
            int i27 = i25 != i22 ? i25 != i21 ? i18 : -100 : -50;
            float f9 = wk3Var.e;
            if (f9 != -3.4028235E38f) {
                if (wk3Var.f != i22) {
                    str = String.format(Locale.US, "%.2f%%", Float.valueOf(f9 * 100.0f));
                    int i28 = wk3Var.g;
                    if (i24 == i22) {
                        i26 = -(i28 != i22 ? i28 != 2 ? 0 : -100 : -50);
                    } else {
                        i26 = i28 != i22 ? i28 != 2 ? 0 : -100 : -50;
                    }
                } else {
                    i27 = i27;
                    if (f9 >= 0.0f) {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(f9 * f8));
                        z = false;
                    } else {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f9) - 1.0f) * f8));
                        z = true;
                    }
                    i26 = 0;
                }
                f = wk3Var.j;
                if (f != -3.4028235E38f) {
                    str3 = String.format(locale2, "%.2f%%", Float.valueOf(f * 100.0f));
                } else {
                    str3 = "fit-content";
                }
                String str24 = str3;
                alignment = wk3Var.b;
                if (alignment == null) {
                    locale = locale2;
                    obj = "center";
                    i2 = 2;
                } else {
                    i = cxc.a[alignment.ordinal()];
                    locale = locale2;
                    if (i != 1) {
                        i2 = 2;
                        if (i != 2) {
                            obj = "center";
                        } else {
                            obj = "end";
                        }
                    } else {
                        i2 = 2;
                        obj = "start";
                    }
                }
                if (i24 != 1) {
                    str4 = "vertical-rl";
                } else if (i24 != i2) {
                    str4 = "horizontal-tb";
                } else {
                    str4 = "vertical-lr";
                }
                String str25 = str4;
                String strB2 = dxcVar.b(wk3Var.n, wk3Var.o);
                if (wk3Var.l) {
                    i3 = wk3Var.m;
                } else {
                    i3 = dxcVar.d.c;
                }
                String strY6 = nwd.y(i3);
                if (i24 != 1) {
                    if (z) {
                        str5 = "left";
                    } else {
                        str5 = "right";
                    }
                    str6 = str5;
                    obj2 = "top";
                } else if (i24 != 2) {
                    obj2 = "left";
                    str6 = z ? "bottom" : "top";
                } else {
                    if (z) {
                        str5 = "right";
                    } else {
                        str5 = "left";
                    }
                    str6 = str5;
                    obj2 = "top";
                }
                if (i24 != 2 || i24 == 1) {
                    str7 = "height";
                    i4 = i26;
                    i26 = i27;
                } else {
                    str7 = "width";
                    i4 = i27;
                }
                String str26 = str7;
                charSequence = wk3Var.a;
                f2 = dxcVar.getContext().getResources().getDisplayMetrics().density;
                Pattern pattern = phb.a;
                int i29 = i4;
                int i30 = i23;
                zp9Var = zp9.g;
                if (charSequence == null) {
                    yk4Var = new yk4("", zp9Var);
                    str8 = "";
                } else {
                    str8 = "";
                    if (charSequence instanceof Spanned) {
                        spanned = (Spanned) charSequence;
                        hashSet = new HashSet();
                        backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                        length = backgroundColorSpanArr.length;
                        i5 = 0;
                        while (i5 < length) {
                            hashSet.add(Integer.valueOf(backgroundColorSpanArr[i5].getBackgroundColor()));
                            i5++;
                            backgroundColorSpanArr = backgroundColorSpanArr;
                        }
                        map = new HashMap();
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Integer) it.next()).intValue();
                            String strJ = oe9.j(iIntValue, "bg_");
                            Iterator it2 = it;
                            String strJ2 = px3.j(".", strJ, ",.", strJ, " *");
                            String strY7 = nwd.y(iIntValue);
                            String str27 = mmc.a;
                            Locale locale3 = Locale.US;
                            map.put(strJ2, str22 + strY7 + str23);
                            it = it2;
                            f7 = f7;
                        }
                        f3 = f7;
                        sparseArray = new SparseArray();
                        spans = spanned.getSpans(0, spanned.length(), Object.class);
                        i6 = 0;
                        for (length2 = spans.length; i6 < length2; length2 = i11) {
                            String str28 = str23;
                            obj3 = spans[i6];
                            String str29 = str22;
                            z2 = obj3 instanceof StrikethroughSpan;
                            String str30 = null;
                            if (z2) {
                                z3 = z2;
                                strM = "<span style='text-decoration:line-through;'>";
                            } else {
                                z3 = z2;
                                if (obj3 instanceof ForegroundColorSpan) {
                                    String strY8 = nwd.y(((ForegroundColorSpan) obj3).getForegroundColor());
                                    String str31 = mmc.a;
                                    Locale locale4 = Locale.US;
                                    strM = oe9.m("<span style='color:", strY8, ";'>");
                                } else {
                                    spans = spans;
                                    if (obj3 instanceof BackgroundColorSpan) {
                                        int backgroundColor = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                        String str32 = mmc.a;
                                        Locale locale5 = Locale.US;
                                        i11 = length2;
                                        strM = qq6.f(backgroundColor, "<span class='bg_", "'>");
                                    } else {
                                        i11 = length2;
                                        if (obj3 instanceof fp5) {
                                            strM = "<span style='text-combine-upright:all;'>";
                                        } else if (obj3 instanceof AbsoluteSizeSpan) {
                                            absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                            if (absoluteSizeSpan.getDip()) {
                                                size3 = absoluteSizeSpan.getSize();
                                            } else {
                                                size3 = absoluteSizeSpan.getSize() / f2;
                                            }
                                            Object[] objArr3 = {Float.valueOf(size3)};
                                            String str33 = mmc.a;
                                            strM = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr3);
                                        } else if (obj3 instanceof RelativeSizeSpan) {
                                            Object[] objArr4 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                            String str34 = mmc.a;
                                            strM = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr4);
                                        } else if (obj3 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj3).getFamily();
                                            if (family != null) {
                                                String str35 = mmc.a;
                                                Locale locale6 = Locale.US;
                                                strM = oe9.m("<span style='font-family:\"", family, "\";'>");
                                            } else {
                                                strM = null;
                                            }
                                        } else if (obj3 instanceof StyleSpan) {
                                            style = ((StyleSpan) obj3).getStyle();
                                            if (style != 1) {
                                                strM = "<b>";
                                            } else if (style != 2) {
                                                strM = "<i>";
                                            } else if (style != 3) {
                                                strM = null;
                                            } else {
                                                strM = "<b><i>";
                                            }
                                        } else if (obj3 instanceof l3a) {
                                            i15 = ((l3a) obj3).b;
                                            if (i15 != -1) {
                                                strM = "<ruby style='ruby-position:unset;'>";
                                            } else if (i15 != 1) {
                                                strM = "<ruby style='ruby-position:over;'>";
                                            } else if (i15 != 2) {
                                                strM = null;
                                            } else {
                                                strM = "<ruby style='ruby-position:under;'>";
                                            }
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            strM = "<u>";
                                        } else if (obj3 instanceof l2c) {
                                            l2cVar = (l2c) obj3;
                                            i12 = l2cVar.a;
                                            i13 = l2cVar.b;
                                            sb2 = new StringBuilder();
                                            if (i13 != 1) {
                                                i14 = 2;
                                                if (i13 == 2) {
                                                    sb2.append("open ");
                                                }
                                            } else {
                                                i14 = 2;
                                                sb2.append("filled ");
                                            }
                                            if (i12 != 0) {
                                                sb2.append("none");
                                            } else if (i12 != 1) {
                                                sb2.append("circle");
                                            } else if (i12 != i14) {
                                                sb2.append("dot");
                                            } else if (i12 != 3) {
                                                sb2.append("unset");
                                            } else {
                                                sb2.append("sesame");
                                            }
                                            String string = sb2.toString();
                                            if (l2cVar.c != 2) {
                                                str10 = "over right";
                                            } else {
                                                str10 = "under left";
                                            }
                                            Object[] objArr5 = {string, str10};
                                            String str36 = mmc.a;
                                            strM = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr5);
                                        } else {
                                            strM = null;
                                        }
                                    }
                                }
                                if (z3 && !(obj3 instanceof ForegroundColorSpan) && !(obj3 instanceof BackgroundColorSpan) && !(obj3 instanceof fp5) && !(obj3 instanceof AbsoluteSizeSpan) && !(obj3 instanceof RelativeSizeSpan) && !(obj3 instanceof l2c)) {
                                    if (obj3 instanceof TypefaceSpan) {
                                        str11 = ((TypefaceSpan) obj3).getFamily() != null ? "</span>" : null;
                                    } else {
                                        if (obj3 instanceof StyleSpan) {
                                            int style2 = ((StyleSpan) obj3).getStyle();
                                            if (style2 == 1) {
                                                str30 = "</b>";
                                            } else if (style2 == 2) {
                                                str30 = "</i>";
                                            } else if (style2 == 3) {
                                                str30 = "</i></b>";
                                            }
                                        } else if (obj3 instanceof l3a) {
                                            str30 = "<rt>" + phb.a(((l3a) obj3).a) + "</rt></ruby>";
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            str30 = "</u>";
                                        }
                                        str11 = str30;
                                    }
                                }
                                spanStart = spanned.getSpanStart(obj3);
                                spanEnd = spanned.getSpanEnd(obj3);
                                if (strM != null) {
                                    str11.getClass();
                                    nhb nhbVar = new nhb(strM, spanStart, spanEnd, str11);
                                    ohbVar = (ohb) sparseArray.get(spanStart);
                                    if (ohbVar == null) {
                                        ohbVar = new ohb();
                                        sparseArray.put(spanStart, ohbVar);
                                    }
                                    ohbVar.a.add(nhbVar);
                                    ohbVar2 = (ohb) sparseArray.get(spanEnd);
                                    if (ohbVar2 == null) {
                                        ohbVar2 = new ohb();
                                        sparseArray.put(spanEnd, ohbVar2);
                                    }
                                    ohbVar2.b.add(nhbVar);
                                }
                                i6++;
                                spans = spans;
                                str23 = str28;
                                str22 = str29;
                            }
                            i11 = length2;
                            str11 = z3 ? "</span>" : "</span>";
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strM != null) {
                                str11.getClass();
                                nhb nhbVar2 = new nhb(strM, spanStart, spanEnd, str11);
                                ohbVar = (ohb) sparseArray.get(spanStart);
                                if (ohbVar == null) {
                                    ohbVar = new ohb();
                                    sparseArray.put(spanStart, ohbVar);
                                }
                                ohbVar.a.add(nhbVar2);
                                ohbVar2 = (ohb) sparseArray.get(spanEnd);
                                if (ohbVar2 == null) {
                                    ohbVar2 = new ohb();
                                    sparseArray.put(spanEnd, ohbVar2);
                                }
                                ohbVar2.b.add(nhbVar2);
                            }
                            i6++;
                            spans = spans;
                            str23 = str28;
                            str22 = str29;
                        }
                        str23 = str23;
                        str9 = str22;
                        sb = new StringBuilder(spanned.length());
                        i7 = 0;
                        i8 = 0;
                        while (i8 < sparseArray.size()) {
                            int iKeyAt = sparseArray.keyAt(i8);
                            sb.append(phb.a(spanned.subSequence(i7, iKeyAt)));
                            ohb ohbVar3 = (ohb) sparseArray.get(iKeyAt);
                            ArrayList arrayList3 = ohbVar3.b;
                            arrayList = ohbVar3.a;
                            SparseArray sparseArray2 = sparseArray;
                            Collections.sort(arrayList3, nhb.f);
                            arrayList2 = ohbVar3.b;
                            size = arrayList2.size();
                            i9 = 0;
                            while (i9 < size) {
                                Object obj4 = arrayList2.get(i9);
                                i9++;
                                sb.append(((nhb) obj4).d);
                                arrayList2 = arrayList2;
                            }
                            Collections.sort(arrayList, nhb.e);
                            size2 = arrayList.size();
                            i10 = 0;
                            while (i10 < size2) {
                                Object obj5 = arrayList.get(i10);
                                i10++;
                                sb.append(((nhb) obj5).c);
                            }
                            i8++;
                            i7 = iKeyAt;
                            sparseArray = sparseArray2;
                        }
                        sb.append(phb.a(spanned.subSequence(i7, spanned.length())));
                        yk4Var = new yk4(sb.toString(), map);
                    } else {
                        yk4Var = new yk4(phb.a(charSequence), zp9Var);
                    }
                    for (String str37 : map2.keySet()) {
                        str16 = (String) map2.put(str37, (String) map2.get(str37));
                        if (str16 != null || str16.equals(map2.get(str37))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        crf.q(z4);
                    }
                    Integer numValueOf = Integer.valueOf(i30);
                    Float fValueOf2 = Float.valueOf(f3);
                    Integer numValueOf2 = Integer.valueOf(i29);
                    Integer numValueOf3 = Integer.valueOf(i26);
                    f4 = wk3Var.q;
                    if (f4 != 0.0f) {
                        if (i24 != 2 || i24 == 1) {
                            str15 = "skewY";
                        } else {
                            str15 = "skewX";
                        }
                        Object[] objArr6 = {str15, Float.valueOf(f4)};
                        String str38 = mmc.a;
                        str12 = String.format(Locale.US, "%s(%.2fdeg)", objArr6);
                    } else {
                        str12 = str8;
                    }
                    sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf, obj2, fValueOf2, str6, str2, str26, str24, obj, str25, strB2, strY6, numValueOf2, numValueOf3, str12));
                    sb3.append("<span class='default_bg'>");
                    alignment2 = wk3Var.c;
                    str13 = yk4Var.a;
                    if (alignment2 != null) {
                        i17 = cxc.a[alignment2.ordinal()];
                        if (i17 != 1) {
                            i16 = 2;
                            if (i17 != 2) {
                                str14 = "center";
                            } else {
                                str14 = "end";
                            }
                        } else {
                            i16 = 2;
                            str14 = "start";
                        }
                        sb3.append("<span style='display:inline-block; text-align:" + str14 + ";'>");
                        sb3.append(str13);
                        sb3.append("</span>");
                    } else {
                        i16 = 2;
                        sb3.append(str13);
                    }
                    sb3.append("</span></div>");
                    i23 = i30 + 1;
                    i21 = i16;
                    locale2 = locale;
                    f5 = f8;
                    str23 = str23;
                    str22 = str9;
                    i18 = 0;
                    i22 = 1;
                    dxcVar = this;
                }
                str9 = str22;
                f3 = f7;
                while (r0.hasNext()) {
                    str16 = (String) map2.put(str37, (String) map2.get(str37));
                    if (str16 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    crf.q(z4);
                }
                Integer numValueOf4 = Integer.valueOf(i30);
                Float fValueOf3 = Float.valueOf(f3);
                Integer numValueOf5 = Integer.valueOf(i29);
                Integer numValueOf6 = Integer.valueOf(i26);
                f4 = wk3Var.q;
                if (f4 != 0.0f) {
                    if (i24 != 2) {
                        str15 = "skewY";
                    } else {
                        str15 = "skewY";
                    }
                    Object[] objArr7 = {str15, Float.valueOf(f4)};
                    String str39 = mmc.a;
                    str12 = String.format(Locale.US, "%s(%.2fdeg)", objArr7);
                } else {
                    str12 = str8;
                }
                sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf4, obj2, fValueOf3, str6, str2, str26, str24, obj, str25, strB2, strY6, numValueOf5, numValueOf6, str12));
                sb3.append("<span class='default_bg'>");
                alignment2 = wk3Var.c;
                str13 = yk4Var.a;
                if (alignment2 != null) {
                    i17 = cxc.a[alignment2.ordinal()];
                    if (i17 != 1) {
                        i16 = 2;
                        if (i17 != 2) {
                            str14 = "center";
                        } else {
                            str14 = "end";
                        }
                    } else {
                        i16 = 2;
                        str14 = "start";
                    }
                    sb3.append("<span style='display:inline-block; text-align:" + str14 + ";'>");
                    sb3.append(str13);
                    sb3.append("</span>");
                } else {
                    i16 = 2;
                    sb3.append(str13);
                }
                sb3.append("</span></div>");
                i23 = i30 + 1;
                i21 = i16;
                locale2 = locale;
                f5 = f8;
                str23 = str23;
                str22 = str9;
                i18 = 0;
                i22 = 1;
                dxcVar = this;
            } else {
                str = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - dxcVar.f) * 100.0f));
            }
            str2 = str;
            z = false;
            f = wk3Var.j;
            if (f != -3.4028235E38f) {
                str3 = String.format(locale2, "%.2f%%", Float.valueOf(f * 100.0f));
            } else {
                str3 = "fit-content";
            }
            String str210 = str3;
            alignment = wk3Var.b;
            if (alignment == null) {
                locale = locale2;
                obj = "center";
                i2 = 2;
            } else {
                i = cxc.a[alignment.ordinal()];
                locale = locale2;
                if (i != 1) {
                    i2 = 2;
                    if (i != 2) {
                        obj = "center";
                    } else {
                        obj = "end";
                    }
                } else {
                    i2 = 2;
                    obj = "start";
                }
            }
            if (i24 != 1) {
                str4 = "vertical-rl";
            } else if (i24 != i2) {
                str4 = "horizontal-tb";
            } else {
                str4 = "vertical-lr";
            }
            String str211 = str4;
            String strB3 = dxcVar.b(wk3Var.n, wk3Var.o);
            if (wk3Var.l) {
                i3 = wk3Var.m;
            } else {
                i3 = dxcVar.d.c;
            }
            String strY9 = nwd.y(i3);
            if (i24 != 1) {
                if (z) {
                    str5 = "left";
                } else {
                    str5 = "right";
                }
                str6 = str5;
                obj2 = "top";
            } else if (i24 != 2) {
                obj2 = "left";
                str6 = z ? "bottom" : "top";
            } else {
                if (z) {
                    str5 = "right";
                } else {
                    str5 = "left";
                }
                str6 = str5;
                obj2 = "top";
            }
            if (i24 != 2) {
                str7 = "height";
                i4 = i26;
                i26 = i27;
            } else {
                str7 = "height";
                i4 = i26;
                i26 = i27;
            }
            String str212 = str7;
            charSequence = wk3Var.a;
            f2 = dxcVar.getContext().getResources().getDisplayMetrics().density;
            Pattern pattern2 = phb.a;
            int i210 = i4;
            int i31 = i23;
            zp9Var = zp9.g;
            if (charSequence == null) {
                yk4Var = new yk4("", zp9Var);
                str8 = "";
            } else {
                str8 = "";
                if (charSequence instanceof Spanned) {
                    yk4Var = new yk4(phb.a(charSequence), zp9Var);
                } else {
                    spanned = (Spanned) charSequence;
                    hashSet = new HashSet();
                    backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                    length = backgroundColorSpanArr.length;
                    i5 = 0;
                    while (i5 < length) {
                        hashSet.add(Integer.valueOf(backgroundColorSpanArr[i5].getBackgroundColor()));
                        i5++;
                        backgroundColorSpanArr = backgroundColorSpanArr;
                    }
                    map = new HashMap();
                    it = hashSet.iterator();
                    while (it.hasNext()) {
                        int iIntValue2 = ((Integer) it.next()).intValue();
                        String strJ3 = oe9.j(iIntValue2, "bg_");
                        Iterator it3 = it;
                        String strJ4 = px3.j(".", strJ3, ",.", strJ3, " *");
                        String strY10 = nwd.y(iIntValue2);
                        String str213 = mmc.a;
                        Locale locale7 = Locale.US;
                        map.put(strJ4, str22 + strY10 + str23);
                        it = it3;
                        f7 = f7;
                    }
                    f3 = f7;
                    sparseArray = new SparseArray();
                    spans = spanned.getSpans(0, spanned.length(), Object.class);
                    i6 = 0;
                    while (i6 < length2) {
                        String str214 = str23;
                        obj3 = spans[i6];
                        String str215 = str22;
                        z2 = obj3 instanceof StrikethroughSpan;
                        String str310 = null;
                        if (z2) {
                            z3 = z2;
                            strM = "<span style='text-decoration:line-through;'>";
                        } else {
                            z3 = z2;
                            if (obj3 instanceof ForegroundColorSpan) {
                                String strY11 = nwd.y(((ForegroundColorSpan) obj3).getForegroundColor());
                                String str311 = mmc.a;
                                Locale locale8 = Locale.US;
                                strM = oe9.m("<span style='color:", strY11, ";'>");
                            } else {
                                spans = spans;
                                if (obj3 instanceof BackgroundColorSpan) {
                                    int backgroundColor2 = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                    String str312 = mmc.a;
                                    Locale locale9 = Locale.US;
                                    i11 = length2;
                                    strM = qq6.f(backgroundColor2, "<span class='bg_", "'>");
                                } else {
                                    i11 = length2;
                                    if (obj3 instanceof fp5) {
                                        strM = "<span style='text-combine-upright:all;'>";
                                    } else if (obj3 instanceof AbsoluteSizeSpan) {
                                        absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                        if (absoluteSizeSpan.getDip()) {
                                            size3 = absoluteSizeSpan.getSize();
                                        } else {
                                            size3 = absoluteSizeSpan.getSize() / f2;
                                        }
                                        Object[] objArr8 = {Float.valueOf(size3)};
                                        String str313 = mmc.a;
                                        strM = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr8);
                                    } else if (obj3 instanceof RelativeSizeSpan) {
                                        Object[] objArr9 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                        String str314 = mmc.a;
                                        strM = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr9);
                                    } else if (obj3 instanceof TypefaceSpan) {
                                        family = ((TypefaceSpan) obj3).getFamily();
                                        if (family != null) {
                                            String str315 = mmc.a;
                                            Locale locale10 = Locale.US;
                                            strM = oe9.m("<span style='font-family:\"", family, "\";'>");
                                        } else {
                                            strM = null;
                                        }
                                    } else if (obj3 instanceof StyleSpan) {
                                        style = ((StyleSpan) obj3).getStyle();
                                        if (style != 1) {
                                            strM = "<b>";
                                        } else if (style != 2) {
                                            strM = "<i>";
                                        } else if (style != 3) {
                                            strM = null;
                                        } else {
                                            strM = "<b><i>";
                                        }
                                    } else if (obj3 instanceof l3a) {
                                        i15 = ((l3a) obj3).b;
                                        if (i15 != -1) {
                                            strM = "<ruby style='ruby-position:unset;'>";
                                        } else if (i15 != 1) {
                                            strM = "<ruby style='ruby-position:over;'>";
                                        } else if (i15 != 2) {
                                            strM = null;
                                        } else {
                                            strM = "<ruby style='ruby-position:under;'>";
                                        }
                                    } else if (obj3 instanceof UnderlineSpan) {
                                        strM = "<u>";
                                    } else if (obj3 instanceof l2c) {
                                        l2cVar = (l2c) obj3;
                                        i12 = l2cVar.a;
                                        i13 = l2cVar.b;
                                        sb2 = new StringBuilder();
                                        if (i13 != 1) {
                                            i14 = 2;
                                            if (i13 == 2) {
                                                sb2.append("open ");
                                            }
                                        } else {
                                            i14 = 2;
                                            sb2.append("filled ");
                                        }
                                        if (i12 != 0) {
                                            sb2.append("none");
                                        } else if (i12 != 1) {
                                            sb2.append("circle");
                                        } else if (i12 != i14) {
                                            sb2.append("dot");
                                        } else if (i12 != 3) {
                                            sb2.append("unset");
                                        } else {
                                            sb2.append("sesame");
                                        }
                                        String string2 = sb2.toString();
                                        if (l2cVar.c != 2) {
                                            str10 = "over right";
                                        } else {
                                            str10 = "under left";
                                        }
                                        Object[] objArr10 = {string2, str10};
                                        String str316 = mmc.a;
                                        strM = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr10);
                                    } else {
                                        strM = null;
                                    }
                                }
                            }
                            if (z3) {
                            }
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strM != null) {
                                str11.getClass();
                                nhb nhbVar3 = new nhb(strM, spanStart, spanEnd, str11);
                                ohbVar = (ohb) sparseArray.get(spanStart);
                                if (ohbVar == null) {
                                    ohbVar = new ohb();
                                    sparseArray.put(spanStart, ohbVar);
                                }
                                ohbVar.a.add(nhbVar3);
                                ohbVar2 = (ohb) sparseArray.get(spanEnd);
                                if (ohbVar2 == null) {
                                    ohbVar2 = new ohb();
                                    sparseArray.put(spanEnd, ohbVar2);
                                }
                                ohbVar2.b.add(nhbVar3);
                            }
                            i6++;
                            spans = spans;
                            str23 = str214;
                            str22 = str215;
                        }
                        i11 = length2;
                        if (z3) {
                        }
                        spanStart = spanned.getSpanStart(obj3);
                        spanEnd = spanned.getSpanEnd(obj3);
                        if (strM != null) {
                            str11.getClass();
                            nhb nhbVar4 = new nhb(strM, spanStart, spanEnd, str11);
                            ohbVar = (ohb) sparseArray.get(spanStart);
                            if (ohbVar == null) {
                                ohbVar = new ohb();
                                sparseArray.put(spanStart, ohbVar);
                            }
                            ohbVar.a.add(nhbVar4);
                            ohbVar2 = (ohb) sparseArray.get(spanEnd);
                            if (ohbVar2 == null) {
                                ohbVar2 = new ohb();
                                sparseArray.put(spanEnd, ohbVar2);
                            }
                            ohbVar2.b.add(nhbVar4);
                        }
                        i6++;
                        spans = spans;
                        str23 = str214;
                        str22 = str215;
                    }
                    str23 = str23;
                    str9 = str22;
                    sb = new StringBuilder(spanned.length());
                    i7 = 0;
                    i8 = 0;
                    while (i8 < sparseArray.size()) {
                        int iKeyAt2 = sparseArray.keyAt(i8);
                        sb.append(phb.a(spanned.subSequence(i7, iKeyAt2)));
                        ohb ohbVar4 = (ohb) sparseArray.get(iKeyAt2);
                        ArrayList arrayList4 = ohbVar4.b;
                        arrayList = ohbVar4.a;
                        SparseArray sparseArray3 = sparseArray;
                        Collections.sort(arrayList4, nhb.f);
                        arrayList2 = ohbVar4.b;
                        size = arrayList2.size();
                        i9 = 0;
                        while (i9 < size) {
                            Object obj6 = arrayList2.get(i9);
                            i9++;
                            sb.append(((nhb) obj6).d);
                            arrayList2 = arrayList2;
                        }
                        Collections.sort(arrayList, nhb.e);
                        size2 = arrayList.size();
                        i10 = 0;
                        while (i10 < size2) {
                            Object obj7 = arrayList.get(i10);
                            i10++;
                            sb.append(((nhb) obj7).c);
                        }
                        i8++;
                        i7 = iKeyAt2;
                        sparseArray = sparseArray3;
                    }
                    sb.append(phb.a(spanned.subSequence(i7, spanned.length())));
                    yk4Var = new yk4(sb.toString(), map);
                }
                while (r0.hasNext()) {
                    str16 = (String) map2.put(str37, (String) map2.get(str37));
                    if (str16 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    crf.q(z4);
                }
                Integer numValueOf7 = Integer.valueOf(i31);
                Float fValueOf4 = Float.valueOf(f3);
                Integer numValueOf8 = Integer.valueOf(i210);
                Integer numValueOf9 = Integer.valueOf(i26);
                f4 = wk3Var.q;
                if (f4 != 0.0f) {
                    if (i24 != 2) {
                        str15 = "skewY";
                    } else {
                        str15 = "skewY";
                    }
                    Object[] objArr11 = {str15, Float.valueOf(f4)};
                    String str317 = mmc.a;
                    str12 = String.format(Locale.US, "%s(%.2fdeg)", objArr11);
                } else {
                    str12 = str8;
                }
                sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf7, obj2, fValueOf4, str6, str2, str212, str210, obj, str211, strB3, strY9, numValueOf8, numValueOf9, str12));
                sb3.append("<span class='default_bg'>");
                alignment2 = wk3Var.c;
                str13 = yk4Var.a;
                if (alignment2 != null) {
                    i17 = cxc.a[alignment2.ordinal()];
                    if (i17 != 1) {
                        i16 = 2;
                        if (i17 != 2) {
                            str14 = "center";
                        } else {
                            str14 = "end";
                        }
                    } else {
                        i16 = 2;
                        str14 = "start";
                    }
                    sb3.append("<span style='display:inline-block; text-align:" + str14 + ";'>");
                    sb3.append(str13);
                    sb3.append("</span>");
                } else {
                    i16 = 2;
                    sb3.append(str13);
                }
                sb3.append("</span></div>");
                i23 = i31 + 1;
                i21 = i16;
                locale2 = locale;
                f5 = f8;
                str23 = str23;
                str22 = str9;
                i18 = 0;
                i22 = 1;
                dxcVar = this;
            }
            str9 = str22;
            f3 = f7;
            while (r0.hasNext()) {
                str16 = (String) map2.put(str37, (String) map2.get(str37));
                if (str16 != null) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                crf.q(z4);
            }
            Integer numValueOf10 = Integer.valueOf(i31);
            Float fValueOf5 = Float.valueOf(f3);
            Integer numValueOf11 = Integer.valueOf(i210);
            Integer numValueOf12 = Integer.valueOf(i26);
            f4 = wk3Var.q;
            if (f4 != 0.0f) {
                if (i24 != 2) {
                    str15 = "skewY";
                } else {
                    str15 = "skewY";
                }
                Object[] objArr12 = {str15, Float.valueOf(f4)};
                String str318 = mmc.a;
                str12 = String.format(Locale.US, "%s(%.2fdeg)", objArr12);
            } else {
                str12 = str8;
            }
            sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf10, obj2, fValueOf5, str6, str2, str212, str210, obj, str211, strB3, strY9, numValueOf11, numValueOf12, str12));
            sb3.append("<span class='default_bg'>");
            alignment2 = wk3Var.c;
            str13 = yk4Var.a;
            if (alignment2 != null) {
                i17 = cxc.a[alignment2.ordinal()];
                if (i17 != 1) {
                    i16 = 2;
                    if (i17 != 2) {
                        str14 = "center";
                    } else {
                        str14 = "end";
                    }
                } else {
                    i16 = 2;
                    str14 = "start";
                }
                sb3.append("<span style='display:inline-block; text-align:" + str14 + ";'>");
                sb3.append(str13);
                sb3.append("</span>");
            } else {
                i16 = 2;
                sb3.append(str13);
            }
            sb3.append("</span></div>");
            i23 = i31 + 1;
            i21 = i16;
            locale2 = locale;
            f5 = f8;
            str23 = str23;
            str22 = str9;
            i18 = 0;
            i22 = 1;
            dxcVar = this;
        }
        sb3.append("</div></body></html>");
        StringBuilder sb5 = new StringBuilder();
        sb5.append("<html><head><style>");
        for (String str40 : map2.keySet()) {
            sb5.append(str40);
            sb5.append("{");
            sb5.append((String) map2.get(str40));
            sb5.append("}");
        }
        sb5.append("</style></head>");
        sb3.insert(0, (CharSequence) sb5);
        this.b.loadData(Base64.encodeToString(sb3.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", "base64");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.c.isEmpty()) {
            return;
        }
        c();
    }
}
