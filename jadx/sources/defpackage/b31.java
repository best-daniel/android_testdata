package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b31 implements xa5 {
    public final /* synthetic */ int a;

    public /* synthetic */ b31(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x034a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0352  */
    /* JADX WARN: Code duplicated, block: B:104:0x035f  */
    /* JADX WARN: Code duplicated, block: B:107:0x036b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0372  */
    /* JADX WARN: Code duplicated, block: B:111:0x037c  */
    /* JADX WARN: Code duplicated, block: B:114:0x038a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0392  */
    /* JADX WARN: Code duplicated, block: B:119:0x039e  */
    /* JADX WARN: Code duplicated, block: B:120:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:126:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:128:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:131:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x030b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0317  */
    /* JADX WARN: Code duplicated, block: B:90:0x031e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0328  */
    /* JADX WARN: Code duplicated, block: B:94:0x032f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0339  */
    /* JADX WARN: Code duplicated, block: B:98:0x0340  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v31, types: [android.text.Spannable, android.text.SpannableString] */
    @Override // defpackage.xa5
    public final Object apply(Object obj) {
        ?? r17;
        Bitmap bitmapDecodeByteArray;
        String str;
        float f;
        int i;
        String str2;
        int i2;
        String str3;
        float f2;
        String str4;
        int i3;
        String str5;
        float f3;
        int i4;
        String str6;
        float f4;
        String str7;
        int i5;
        boolean z;
        boolean z2;
        String str8;
        float f5;
        String str9;
        String str10;
        int i6 = 3;
        int i7 = 2;
        int i8 = 1;
        switch (this.a) {
            case 0:
                iw4 iw4Var = (iw4) obj;
                iw4Var.getClass();
                return iw4Var.getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence = bundle.getCharSequence(wk3.s);
                if (charSequence != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(wk3.t);
                    if (parcelableArrayList != null) {
                        charSequence = SpannableString.valueOf(charSequence);
                        int size = parcelableArrayList.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj2 = parcelableArrayList.get(i9);
                            i9++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i10 = bundle2.getInt(zl3.a);
                            int i11 = bundle2.getInt(zl3.b);
                            int i12 = bundle2.getInt(zl3.c);
                            int i13 = bundle2.getInt(zl3.d, -1);
                            Bundle bundle3 = bundle2.getBundle(zl3.e);
                            if (i13 == i8) {
                                bundle3.getClass();
                                String string = bundle3.getString(l3a.c);
                                string.getClass();
                                charSequence.setSpan(new l3a(string, bundle3.getInt(l3a.d)), i10, i11, i12);
                            } else if (i13 == i7) {
                                bundle3.getClass();
                                charSequence.setSpan(new l2c(bundle3.getInt(l2c.d), bundle3.getInt(l2c.e), bundle3.getInt(l2c.f)), i10, i11, i12);
                            } else if (i13 == i6) {
                                charSequence.setSpan(new fp5(), i10, i11, i12);
                            } else if (i13 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(jvc.b);
                                string2.getClass();
                                charSequence.setSpan(new jvc(string2), i10, i11, i12);
                            }
                            i6 = 3;
                            i7 = 2;
                            i8 = 1;
                        }
                    }
                } else {
                    charSequence = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(wk3.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(wk3.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle.getParcelable(wk3.w);
                if (bitmap == null) {
                    byte[] byteArray = bundle.getByteArray(wk3.x);
                    if (byteArray != null) {
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                    } else {
                        r17 = charSequence;
                        bitmapDecodeByteArray = null;
                    }
                    str = wk3.y;
                    if (bundle.containsKey(str)) {
                        str10 = wk3.z;
                        if (bundle.containsKey(str10)) {
                            f = bundle.getFloat(str);
                            i = bundle.getInt(str10);
                        } else {
                            f = -3.4028235E38f;
                            i = Integer.MIN_VALUE;
                        }
                    } else {
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                    }
                    str2 = wk3.A;
                    if (bundle.containsKey(str2)) {
                        i2 = bundle.getInt(str2);
                    } else {
                        i2 = Integer.MIN_VALUE;
                    }
                    str3 = wk3.B;
                    if (bundle.containsKey(str3)) {
                        f2 = bundle.getFloat(str3);
                    } else {
                        f2 = -3.4028235E38f;
                    }
                    str4 = wk3.C;
                    if (bundle.containsKey(str4)) {
                        i3 = bundle.getInt(str4);
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                    str5 = wk3.E;
                    if (bundle.containsKey(str5)) {
                        str9 = wk3.D;
                        if (bundle.containsKey(str9)) {
                            f3 = bundle.getFloat(str5);
                            i4 = bundle.getInt(str9);
                        } else {
                            f3 = -3.4028235E38f;
                            i4 = Integer.MIN_VALUE;
                        }
                    } else {
                        f3 = -3.4028235E38f;
                        i4 = Integer.MIN_VALUE;
                    }
                    str6 = wk3.F;
                    if (bundle.containsKey(str6)) {
                        f4 = bundle.getFloat(str6);
                    } else {
                        f4 = -3.4028235E38f;
                    }
                    String str11 = wk3.G;
                    float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                    str7 = wk3.H;
                    if (bundle.containsKey(str7)) {
                        i5 = bundle.getInt(str7);
                        z = true;
                    } else {
                        i5 = -16777216;
                        z = false;
                    }
                    int i14 = i5;
                    if (bundle.getBoolean(wk3.I, false)) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    String str12 = wk3.J;
                    int i15 = bundle.containsKey(str12) ? bundle.getInt(str12) : Integer.MIN_VALUE;
                    str8 = wk3.K;
                    if (bundle.containsKey(str8)) {
                        f5 = bundle.getFloat(str8);
                    } else {
                        f5 = 0.0f;
                    }
                    float f7 = f5;
                    String str13 = wk3.L;
                    return new wk3(r17, alignment2, alignment4, bitmapDecodeByteArray, f, i, i2, f2, i3, i4, f3, f4, f6, z2, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                }
                bitmapDecodeByteArray = bitmap;
                r17 = 0;
                str = wk3.y;
                if (bundle.containsKey(str)) {
                    str10 = wk3.z;
                    if (bundle.containsKey(str10)) {
                        f = bundle.getFloat(str);
                        i = bundle.getInt(str10);
                    } else {
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                    }
                } else {
                    f = -3.4028235E38f;
                    i = Integer.MIN_VALUE;
                }
                str2 = wk3.A;
                if (bundle.containsKey(str2)) {
                    i2 = bundle.getInt(str2);
                } else {
                    i2 = Integer.MIN_VALUE;
                }
                str3 = wk3.B;
                if (bundle.containsKey(str3)) {
                    f2 = bundle.getFloat(str3);
                } else {
                    f2 = -3.4028235E38f;
                }
                str4 = wk3.C;
                if (bundle.containsKey(str4)) {
                    i3 = bundle.getInt(str4);
                } else {
                    i3 = Integer.MIN_VALUE;
                }
                str5 = wk3.E;
                if (bundle.containsKey(str5)) {
                    str9 = wk3.D;
                    if (bundle.containsKey(str9)) {
                        f3 = bundle.getFloat(str5);
                        i4 = bundle.getInt(str9);
                    } else {
                        f3 = -3.4028235E38f;
                        i4 = Integer.MIN_VALUE;
                    }
                } else {
                    f3 = -3.4028235E38f;
                    i4 = Integer.MIN_VALUE;
                }
                str6 = wk3.F;
                if (bundle.containsKey(str6)) {
                    f4 = bundle.getFloat(str6);
                } else {
                    f4 = -3.4028235E38f;
                }
                String str14 = wk3.G;
                float f8 = bundle.containsKey(str14) ? bundle.getFloat(str14) : -3.4028235E38f;
                str7 = wk3.H;
                if (bundle.containsKey(str7)) {
                    i5 = bundle.getInt(str7);
                    z = true;
                } else {
                    i5 = -16777216;
                    z = false;
                }
                int i16 = i5;
                if (bundle.getBoolean(wk3.I, false)) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                String str15 = wk3.J;
                int i17 = bundle.containsKey(str15) ? bundle.getInt(str15) : Integer.MIN_VALUE;
                str8 = wk3.K;
                if (bundle.containsKey(str8)) {
                    f5 = bundle.getFloat(str8);
                } else {
                    f5 = 0.0f;
                }
                float f9 = f5;
                String str16 = wk3.L;
                return new wk3(r17, alignment2, alignment4, bitmapDecodeByteArray, f, i, i2, f2, i3, i4, f3, f4, f8, z2, i16, i17, f9, bundle.containsKey(str16) ? bundle.getInt(str16) : 0);
            case 2:
                wk3 wk3Var = (wk3) obj;
                Bitmap bitmap2 = wk3Var.d;
                Bundle bundle4 = new Bundle();
                CharSequence charSequence2 = wk3Var.a;
                if (charSequence2 != null) {
                    bundle4.putCharSequence(wk3.s, charSequence2);
                    if (charSequence2 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence2;
                        String str17 = zl3.a;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        for (l3a l3aVar : (l3a[]) spanned.getSpans(0, spanned.length(), l3a.class)) {
                            l3aVar.getClass();
                            Bundle bundle5 = new Bundle();
                            bundle5.putString(l3a.c, l3aVar.a);
                            bundle5.putInt(l3a.d, l3aVar.b);
                            arrayList.add(zl3.a(spanned, l3aVar, 1, bundle5));
                        }
                        for (l2c l2cVar : (l2c[]) spanned.getSpans(0, spanned.length(), l2c.class)) {
                            l2cVar.getClass();
                            Bundle bundle6 = new Bundle();
                            bundle6.putInt(l2c.d, l2cVar.a);
                            bundle6.putInt(l2c.e, l2cVar.b);
                            bundle6.putInt(l2c.f, l2cVar.c);
                            arrayList.add(zl3.a(spanned, l2cVar, 2, bundle6));
                        }
                        for (fp5 fp5Var : (fp5[]) spanned.getSpans(0, spanned.length(), fp5.class)) {
                            arrayList.add(zl3.a(spanned, fp5Var, 3, null));
                        }
                        for (jvc jvcVar : (jvc[]) spanned.getSpans(0, spanned.length(), jvc.class)) {
                            jvcVar.getClass();
                            Bundle bundle7 = new Bundle();
                            bundle7.putString(jvc.b, jvcVar.a);
                            arrayList.add(zl3.a(spanned, jvcVar, 4, bundle7));
                        }
                        if (!arrayList.isEmpty()) {
                            bundle4.putParcelableArrayList(wk3.t, arrayList);
                        }
                    }
                }
                bundle4.putSerializable(wk3.u, wk3Var.b);
                bundle4.putSerializable(wk3.v, wk3Var.c);
                bundle4.putFloat(wk3.y, wk3Var.e);
                bundle4.putInt(wk3.z, wk3Var.f);
                bundle4.putInt(wk3.A, wk3Var.g);
                bundle4.putFloat(wk3.B, wk3Var.h);
                bundle4.putInt(wk3.C, wk3Var.i);
                bundle4.putInt(wk3.D, wk3Var.n);
                bundle4.putFloat(wk3.E, wk3Var.o);
                bundle4.putFloat(wk3.F, wk3Var.j);
                bundle4.putFloat(wk3.G, wk3Var.k);
                bundle4.putBoolean(wk3.I, wk3Var.l);
                bundle4.putInt(wk3.H, wk3Var.m);
                bundle4.putInt(wk3.J, wk3Var.p);
                bundle4.putFloat(wk3.K, wk3Var.q);
                bundle4.putInt(wk3.L, wk3Var.r);
                if (bitmap2 != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    crf.q(bitmap2.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                    bundle4.putByteArray(wk3.x, byteArrayOutputStream.toByteArray());
                }
                return bundle4;
            case 3:
                return Integer.valueOf(((wk3) obj).r);
            case 4:
                long j = ((zk3) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 5:
                return new ur3((dxb) obj);
            case 6:
                kv6 kv6Var = (kv6) obj;
                return kv6Var.a + ": " + kv6Var.b;
            case 7:
                return Long.valueOf(((zk3) obj).b);
            case 8:
                return Long.valueOf(((zk3) obj).c);
            case 9:
                return b66.q(q8f.z(((eu7) obj).o().b, new b31(10)));
            default:
                return Integer.valueOf(((fbc) obj).c);
        }
    }
}
