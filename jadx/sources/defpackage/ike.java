package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Base64;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import com.pickle.client.R;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ike implements kh3, uqb, dy0, a69, tcc, bf5, vg8, oy3, ga4, af9, uu9 {
    public static List d;
    public static LinkedHashMap e;
    public final /* synthetic */ int a;
    public static final ike b = new ike(1);
    public static final ike c = new ike(2);
    public static final ike f = new ike(3);
    public static final ike g = new ike(4);
    public static final /* synthetic */ ike X = new ike(6);
    public static final ike Y = new ike(7);
    public static final ike Z = new ike(8);
    public static final ike y1 = new ike(9);
    public static final ike z1 = new ike(10);
    public static final ike A1 = new ike(11);
    public static final /* synthetic */ ike B1 = new ike(12);

    public /* synthetic */ ike(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    public static Integer j(jp6 jp6Var) {
        Long lValueOf;
        gp6 gp6Var = jp6Var instanceof gp6 ? (gp6) jp6Var : null;
        if (gp6Var != null) {
            double d2 = gp6Var.a;
            if (Math.abs(d2) > Double.MAX_VALUE || d2 != Math.rint(d2) || Math.abs(d2) > 9.007199254740991E15d) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf((long) d2);
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (0 > jLongValue || jLongValue >= 256) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                return Integer.valueOf((int) lValueOf.longValue());
            }
        }
        return null;
    }

    public static fq5 n(jp6 jp6Var) {
        List list;
        Integer numJ;
        cp6 cp6Var = jp6Var instanceof cp6 ? (cp6) jp6Var : null;
        if (cp6Var == null || (list = cp6Var.a) == null || list.size() != 3 || (numJ = j((jp6) list.get(0))) == null) {
            return null;
        }
        int iIntValue = numJ.intValue();
        Integer numJ2 = j((jp6) list.get(1));
        if (numJ2 == null) {
            return null;
        }
        int iIntValue2 = numJ2.intValue();
        Integer numJ3 = j((jp6) list.get(2));
        if (numJ3 != null) {
            return new fq5(iIntValue, iIntValue2, numJ3.intValue());
        }
        return null;
    }

    public static ByteArrayInputStream p(String str) {
        if (!str.startsWith("data:image")) {
            oq3.n("Not a valid image data URL.");
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            oq3.n("Missing comma in data URL.");
            return null;
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        oq3.n("Not a base64 image data URL.");
        return null;
    }

    public static byte[] r(long j, String str) {
        if (str == null || (((long) str.length()) / 4) * 3 > 2 + j) {
            return null;
        }
        try {
            byte[] bArrDecode = java.util.Base64.getDecoder().decode(str);
            if (bArrDecode.length <= j) {
                return bArrDecode;
            }
            return null;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static n47 t(List list, float f2) {
        return new n47(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
    }

    public static n47 v(List list, float f2, float f3, int i) {
        return new n47(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f2)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f3)) & 4294967295L));
    }

    public static n47 w(lr8[] lr8VarArr, float f2, float f3, int i) {
        float f4 = (i & 2) != 0 ? 0.0f : f2;
        float f5 = (i & 4) != 0 ? Float.POSITIVE_INFINITY : f3;
        lr8[] lr8VarArr2 = (lr8[]) Arrays.copyOf(lr8VarArr, lr8VarArr.length);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
        ArrayList arrayList = new ArrayList(lr8VarArr2.length);
        for (lr8 lr8Var : lr8VarArr2) {
            qv2 qv2Var = (qv2) lr8Var.b;
            long j = qv2Var.a;
            arrayList.add(qv2Var);
        }
        ArrayList arrayList2 = new ArrayList(lr8VarArr2.length);
        for (lr8 lr8Var2 : lr8VarArr2) {
            arrayList2.add(Float.valueOf(((Number) lr8Var2.a).floatValue()));
        }
        return new n47(arrayList, arrayList2, jFloatToRawIntBits, jFloatToRawIntBits2);
    }

    @Override // defpackage.uqb
    public void a(tqb tqbVar) {
        tqbVar.clear();
    }

    @Override // defpackage.tcc
    public Object apply(Object obj) throws Throwable {
        UnsupportedOperationException unsupportedOperationException;
        Throwable th;
        Bitmap bitmapCreateBitmap;
        switch (this.a) {
            case 12:
                return (byte[]) obj;
            default:
                hj0 hj0Var = (hj0) obj;
                int i = hj0Var.c;
                Object obj2 = hj0Var.a;
                int i2 = hj0Var.f;
                q34 q34Var = null;
                try {
                    try {
                        if (i == 35) {
                            h46 h46Var = (h46) obj2;
                            boolean z = i2 % 180 != 0;
                            q34 q34Var2 = new q34(fte.b(z ? h46Var.getHeight() : h46Var.getWidth(), z ? h46Var.getWidth() : h46Var.getHeight(), 1, 2));
                            try {
                                t26 t26VarD = ImageProcessingUtil.d(h46Var, q34Var2, ByteBuffer.allocateDirect(h46Var.getWidth() * h46Var.getHeight() * 4), i2, false);
                                h46Var.close();
                                if (t26VarD == null) {
                                    throw new ImageCaptureException(0, "Can't covert YUV to RGB", null);
                                }
                                bitmapCreateBitmap = fue.a(t26VarD);
                                t26VarD.close();
                                q34Var = q34Var2;
                            } catch (UnsupportedOperationException e2) {
                                unsupportedOperationException = e2;
                                throw new ImageCaptureException(0, "Can't convert " + (i == 35 ? "YUV" : "JPEG") + " to bitmap", unsupportedOperationException);
                            } catch (Throwable th2) {
                                th = th2;
                                q34Var = q34Var2;
                                if (q34Var == null) {
                                    throw th;
                                }
                                q34Var.close();
                                throw th;
                            }
                        } else {
                            if (i != 256 && i != 4101) {
                                throw new IllegalArgumentException("Invalid postview image format : " + i);
                            }
                            h46 h46Var2 = (h46) obj2;
                            Bitmap bitmapA = fue.a(h46Var2);
                            h46Var2.close();
                            Matrix matrix = new Matrix();
                            matrix.postRotate(i2);
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
                        }
                        if (q34Var != null) {
                            q34Var.close();
                        }
                        return bitmapCreateBitmap;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (UnsupportedOperationException e3) {
                    unsupportedOperationException = e3;
                }
                break;
        }
    }

    @Override // defpackage.oy3
    public List b(String str) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null) {
            return bn4.a;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                arrayList.add(file);
            }
        }
        ArrayList arrayList2 = new ArrayList(kv2.d(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((File) obj).getName());
        }
        return jv2.l0(arrayList2);
    }

    @Override // defpackage.uqb
    public boolean c(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.oy3
    public List d(String str) {
        File file = new File(str);
        if (!file.isDirectory()) {
            return bn4.a;
        }
        return zua.g(new pv2(new syb(new xz4(new pz4(file, qz4.a), true, new bg3(10)), new s04(file, 0), 1), 4));
    }

    @Override // defpackage.oy3
    public byte[] f(String str) {
        str.getClass();
        File file = new File(str);
        if (!file.isFile()) {
            return null;
        }
        try {
            return sz4.k(file);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // defpackage.oy3
    public boolean g(String str) {
        return new File(str).exists();
    }

    @Override // defpackage.ze9
    public Object get() {
        return new dn5(Executors.newSingleThreadExecutor(), 3);
    }

    @Override // defpackage.uu9
    public fu9 h(fu9 fu9Var, tm8 tm8Var) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((oe5) ((ie5) fu9Var.get()).a.b).a.d.asReadOnlyBuffer();
        AtomicReference atomicReference = k41.a;
        unc uncVar = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new unc(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (uncVar != null && uncVar.b == 0 && uncVar.c == uncVar.a.length) {
            bArrArray = byteBufferAsReadOnlyBuffer.array();
        } else {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        }
        return new ft(bArrArray);
    }

    @Override // defpackage.dy0
    public long i(csa csaVar, int i) {
        return csaVar.f.k(i);
    }

    @Override // defpackage.a69
    public long l(ta6 ta6Var, long j, vv6 vv6Var, long j2) {
        ta6Var.getClass();
        vv6Var.getClass();
        return (((long) ((((int) (j >> 32)) - ((int) (j2 >> 32))) / 2)) << 32) | (((long) (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    @Override // defpackage.vg8
    public Object s() {
        return new i57(true);
    }

    public String toString() {
        switch (this.a) {
            case 19:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(Context context, kf3 kf3Var) {
        z21 z21Var;
        TypedArray typedArray;
        if (kf3Var instanceof z21) {
            z21Var = (z21) kf3Var;
            int i = z21Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                z21Var.d = i - Integer.MIN_VALUE;
            } else {
                z21Var = new z21(this, kf3Var);
            }
        } else {
            z21Var = new z21(this, kf3Var);
        }
        Object objD = z21Var.b;
        zh3 zh3Var = zh3.a;
        int i2 = z21Var.d;
        int i3 = 0;
        if (i2 == 0) {
            mwc.g(objD);
            String[] stringArray = context.getResources().getStringArray(R.array.category_names);
            stringArray.getClass();
            TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(R.array.emoji_categories_icons);
            typedArrayObtainTypedArray.getClass();
            int length = typedArrayObtainTypedArray.length();
            int[] iArr = new int[length];
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = typedArrayObtainTypedArray.getResourceId(i4, 0);
            }
            typedArrayObtainTypedArray.recycle();
            int i5 = eic.a("🥱") ? R.array.emoji_by_category_raw_resources_gender_inclusive : R.array.emoji_by_category_raw_resources;
            gj4 gj4Var = b20.f;
            b20 b20Var = b20.g;
            if (b20Var == null) {
                synchronized (gj4Var) {
                    b20Var = b20.g;
                    if (b20Var == null) {
                        b20Var = new b20(context, 1);
                        b20.g = b20Var;
                    }
                }
            }
            b20 b20Var2 = b20Var;
            TypedArray typedArrayObtainTypedArray2 = context.getResources().obtainTypedArray(i5);
            typedArrayObtainTypedArray2.getClass();
            z21Var.a = typedArrayObtainTypedArray2;
            z21Var.d = 1;
            objD = qkf.d(new zr(typedArrayObtainTypedArray2, b20Var2, context, iArr, stringArray, null, 3), z21Var);
            if (objD == zh3Var) {
                return zh3Var;
            }
            typedArray = typedArrayObtainTypedArray2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            typedArray = z21Var.a;
            mwc.g(objD);
        }
        List list = (List) objD;
        typedArray.recycle();
        d = list;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ov2.A(arrayList, ((y21) it.next()).c);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            if (!((um4) obj).b.isEmpty()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayList2.get(i7);
            i7++;
            um4 um4Var = (um4) obj2;
            List list2 = um4Var.b;
            ArrayList arrayList4 = new ArrayList(kv2.d(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new um4((String) it2.next(), um4Var.b));
            }
            ov2.A(arrayList3, arrayList4);
        }
        int iD = kq7.d(kv2.d(arrayList3, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            um4 um4Var2 = (um4) obj3;
            linkedHashMap.put(um4Var2.a, um4Var2.b);
        }
        e = linkedHashMap;
        return iic.a;
    }

    @Override // defpackage.ga4
    public void e() {
    }

    @Override // defpackage.ga4
    public void q(ou0 ou0Var, Bitmap bitmap) {
    }
}
