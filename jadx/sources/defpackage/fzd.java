package defpackage;

import com.google.android.libraries.places.internal.a;
import com.google.android.libraries.places.internal.zzbtb;
import com.google.android.libraries.places.internal.zzbtc;
import com.stytch.sdk.common.ConstantsKt;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fzd implements ozd {
    public static final int[] l = new int[0];
    public static final Unsafe m = xzd.g();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final oxd e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final jr6 k;

    public fzd(int[] iArr, Object[] objArr, int i, int i2, oxd oxdVar, int[] iArr2, int i3, int i4, jr6 jr6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = oxdVar instanceof nyd;
        boolean z = false;
        if (jr6Var != null && (oxdVar instanceof kyd)) {
            z = true;
        }
        this.f = z;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = jr6Var;
        this.e = oxdVar;
    }

    public static boolean j(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof nyd) {
            return ((nyd) obj).m();
        }
        return true;
    }

    public static void k(Object obj) {
        if (j(obj)) {
            return;
        }
        oq3.n("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    public static int l(Object obj, long j) {
        return ((Integer) xzd.e(obj, j)).intValue();
    }

    public static long m(Object obj, long j) {
        return ((Long) xzd.e(obj, j)).longValue();
    }

    public static final int u(byte[] bArr, int i, int i2, b0e b0eVar, Class cls, tpa tpaVar) throws zzbtc {
        b0e b0eVar2 = b0e.c;
        switch (b0eVar.ordinal()) {
            case 0:
                int i3 = i + 8;
                tpaVar.d = Double.valueOf(Double.longBitsToDouble(nof.j(bArr, i)));
                return i3;
            case 1:
                int i4 = i + 4;
                tpaVar.d = Float.valueOf(Float.intBitsToFloat(nof.i(bArr, i)));
                return i4;
            case 2:
            case 3:
                int iH = nof.h(bArr, i, tpaVar);
                tpaVar.d = Long.valueOf(tpaVar.b);
                return iH;
            case 4:
            case 12:
            case 13:
                int iE = nof.e(bArr, i, tpaVar);
                tpaVar.d = Integer.valueOf(tpaVar.a);
                return iE;
            case 5:
            case 15:
                int i5 = i + 8;
                tpaVar.d = Long.valueOf(nof.j(bArr, i));
                return i5;
            case 6:
            case 14:
                int i6 = i + 4;
                tpaVar.d = Integer.valueOf(nof.i(bArr, i));
                return i6;
            case 7:
                int iH2 = nof.h(bArr, i, tpaVar);
                tpaVar.d = Boolean.valueOf(tpaVar.b != 0);
                return iH2;
            case 8:
                int iG = nof.g(i, bArr.length, tpaVar, bArr);
                int i7 = tpaVar.a;
                if (i7 == 0) {
                    tpaVar.d = "";
                    return iG;
                }
                tpaVar.d = a.d(bArr, iG, i7);
                return iG + i7;
            case 9:
            default:
                ms4.h("unsupported field type.");
                return 0;
            case 10:
                return nof.l(izd.b.a(cls), bArr, i, i2, tpaVar);
            case 11:
                return nof.k(bArr, i, tpaVar);
            case 16:
                int iE2 = nof.e(bArr, i, tpaVar);
                int i8 = tpaVar.a;
                tpaVar.d = Integer.valueOf((-(i8 & 1)) ^ (i8 >>> 1));
                return iE2;
            case 17:
                int iH3 = nof.h(bArr, i, tpaVar);
                long j = tpaVar.b;
                tpaVar.d = Long.valueOf((-(j & 1)) ^ (j >>> 1));
                return iH3;
        }
    }

    public static vzd v(Object obj) {
        nyd nydVar = (nyd) obj;
        vzd vzdVar = nydVar.zzc;
        if (vzdVar != vzd.f) {
            return vzdVar;
        }
        vzd vzdVarA = vzd.a();
        nydVar.zzc = vzdVarA;
        return vzdVarA;
    }

    public static Field x(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            qq6.o(sb, "Field ", str, " for ", name);
            lb8.p(ch0.l(sb, " not found. Known fields are ", string), e);
            return null;
        }
    }

    public final ozd A(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        ozd ozdVar = (ozd) objArr[i3];
        if (ozdVar != null) {
            return ozdVar;
        }
        ozd ozdVarA = izd.b.a((Class) objArr[i3 + 1]);
        objArr[i3] = ozdVarA;
        return ozdVarA;
    }

    public final Object B(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    public final qyd C(int i) {
        int i2 = i / 3;
        return (qyd) this.b[i2 + i2 + 1];
    }

    public final Object D(int i, Object obj) {
        ozd ozdVarA = A(i);
        int i2 = i(i) & 1048575;
        if (!p(i, obj)) {
            return ozdVarA.zza();
        }
        Object object = m.getObject(obj, i2);
        if (j(object)) {
            return object;
        }
        Object objZza = ozdVarA.zza();
        if (object != null) {
            ozdVarA.c(objZza, object);
        }
        return objZza;
    }

    public final void E(int i, Object obj, Object obj2) {
        m.putObject(obj, i(i) & 1048575, obj2);
        q(i, obj);
    }

    public final Object F(int i, Object obj, int i2) {
        ozd ozdVarA = A(i2);
        if (!r(i, obj, i2)) {
            return ozdVarA.zza();
        }
        Object object = m.getObject(obj, i(i2) & 1048575);
        if (j(object)) {
            return object;
        }
        Object objZza = ozdVarA.zza();
        if (object != null) {
            ozdVarA.c(objZza, object);
        }
        return objZza;
    }

    public final void G(int i, Object obj, Object obj2, int i2) {
        m.putObject(obj, i(i2) & 1048575, obj2);
        s(i, obj, i2);
    }

    public final Object H(int i, Object obj, Object obj2, Object obj3) {
        qyd qydVarC;
        int i2 = this.a[i];
        Object objE = xzd.e(obj, i(i) & 1048575);
        if (objE == null || (qydVarC = C(i)) == null) {
            return obj2;
        }
        u5c u5cVar = ((czd) B(i)).a;
        b0e b0eVar = (b0e) u5cVar.c;
        b0e b0eVar2 = (b0e) u5cVar.b;
        Iterator it = ((dzd) objE).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!qydVarC.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = mnf.y(obj3);
                }
                int iF = gyd.f(b0eVar, 2, entry.getValue()) + gyd.f(b0eVar2, 1, entry.getKey());
                vxd vxdVar = wxd.b;
                byte[] bArr = new byte[iF];
                zxd zxdVar = new zxd(bArr, 0, iF);
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    gyd.e(zxdVar, b0eVar2, 1, key);
                    gyd.e(zxdVar, b0eVar, 2, value);
                    zxdVar.c0();
                    ((vzd) obj2).d((i2 << 3) | 2, new vxd(bArr));
                    it.remove();
                } catch (IOException e) {
                    ms4.l(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    public final void I(int i, c62 c62Var, Object obj) throws zzbtb {
        fo7 fo7Var = (fo7) c62Var.e;
        long j = i & 1048575;
        if ((536870912 & i) != 0) {
            c62Var.D(2);
            xzd.f(obj, j, fo7Var.w());
        } else if (!this.g) {
            xzd.f(obj, j, c62Var.M());
        } else {
            c62Var.D(2);
            xzd.f(obj, j, fo7Var.v());
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083 A[SYNTHETIC] */
    @Override // defpackage.ozd
    public final void a(Object obj) {
        if (!j(obj)) {
            return;
        }
        if (obj instanceof nyd) {
            nyd nydVar = (nyd) obj;
            nydVar.f(Integer.MAX_VALUE);
            nydVar.zza = 0;
            nydVar.n();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                vzd vzdVar = ((nyd) obj).zzc;
                if (vzdVar.e) {
                    vzdVar.e = false;
                }
                if (this.f) {
                    ((kyd) obj).zzb.a();
                    return;
                }
                return;
            }
            int i2 = i(i);
            int i3 = 1048575 & i2;
            int i4 = (i2 >>> 20) & 255;
            long j = i3;
            Unsafe unsafe = m;
            if (i4 != 9) {
                if (i4 != 60 && i4 != 68) {
                    switch (i4) {
                        case 17:
                            if (p(i, obj)) {
                                A(i).a(unsafe.getObject(obj, j));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                        case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                        case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        case 30:
                        case 31:
                        case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            pxd pxdVar = (pxd) ((tyd) xzd.e(obj, j));
                            if (pxdVar.a) {
                                pxdVar.a = false;
                            }
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((dzd) object).a = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (r(iArr[i], obj, i)) {
                    A(i).a(unsafe.getObject(obj, j));
                }
            } else if (p(i, obj)) {
                A(i).a(unsafe.getObject(obj, j));
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x074d, code lost:
    
        if (r0.o(r1, r2, r3, r4, r5) != false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x074f, code lost:
    
        r0 = r11 << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x082b, code lost:
    
        if (r0.o(r1, r2, r3, r4, r5) != false) goto L229;
     */
    @Override // defpackage.ozd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(defpackage.nyd r19) {
        /*
            Method dump skipped, instruction units count: 2400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fzd.b(nyd):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // defpackage.ozd
    public final void c(Object obj, Object obj2) {
        Object obj3;
        k(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                Object obj4 = obj;
                xpf.h(obj4, obj2);
                if (this.f) {
                    xpf.g(obj4, obj2);
                    return;
                }
                return;
            }
            int i2 = i(i);
            int i3 = iArr[i];
            long j = 1048575 & i2;
            switch ((i2 >>> 20) & 255) {
                case 0:
                    if (!p(i, obj2)) {
                        obj3 = obj;
                    } else {
                        fjc fjcVar = xzd.c;
                        obj3 = obj;
                        fjcVar.w(obj3, j, fjcVar.t(obj2, j));
                        q(i, obj3);
                    }
                    break;
                case 1:
                    if (p(i, obj2)) {
                        fjc fjcVar2 = xzd.c;
                        fjcVar2.s(obj, j, fjcVar2.o(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (p(i, obj2)) {
                        xzd.d(j, xzd.c(obj2, j), obj);
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (p(i, obj2)) {
                        xzd.d(j, xzd.c(obj2, j), obj);
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (p(i, obj2)) {
                        xzd.b(j, obj, xzd.a(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (p(i, obj2)) {
                        xzd.d(j, xzd.c(obj2, j), obj);
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (p(i, obj2)) {
                        xzd.b(j, obj, xzd.a(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (p(i, obj2)) {
                        fjc fjcVar3 = xzd.c;
                        fjcVar3.n(obj, j, fjcVar3.l(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (p(i, obj2)) {
                        xzd.f(obj, j, xzd.e(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    y(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (p(i, obj2)) {
                        xzd.f(obj, j, xzd.e(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (p(i, obj2)) {
                        xzd.b(j, obj, xzd.a(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (p(i, obj2)) {
                        xzd.b(j, obj, xzd.a(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (p(i, obj2)) {
                        xzd.b(j, obj, xzd.a(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (p(i, obj2)) {
                        xzd.d(j, xzd.c(obj2, j), obj);
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (p(i, obj2)) {
                        xzd.b(j, obj, xzd.a(obj2, j));
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (p(i, obj2)) {
                        xzd.d(j, xzd.c(obj2, j), obj);
                        q(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    y(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                case 30:
                case 31:
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    tyd tydVarZzg = (tyd) xzd.e(obj, j);
                    tyd tydVar = (tyd) xzd.e(obj2, j);
                    int size = tydVarZzg.size();
                    int size2 = tydVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!((pxd) tydVarZzg).a) {
                            tydVarZzg = tydVarZzg.zzg(size2 + size);
                        }
                        tydVarZzg.addAll(tydVar);
                    }
                    if (size > 0) {
                        tydVar = tydVarZzg;
                    }
                    xzd.f(obj, j, tydVar);
                    obj3 = obj;
                    break;
                case 50:
                    xzd.f(obj, j, pof.e(xzd.e(obj, j), xzd.e(obj2, j)));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (r(i3, obj2, i)) {
                        xzd.f(obj, j, xzd.e(obj2, j));
                        s(i3, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    z(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (r(i3, obj2, i)) {
                        xzd.f(obj, j, xzd.e(obj2, j));
                        s(i3, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    z(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    @Override // defpackage.ozd
    public final int d(nyd nydVar) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int iHashCode = 0;
        for (int i5 = 0; i5 < this.a.length; i5 += 3) {
            int i6 = i(i5);
            int i7 = (i6 >>> 20) & 255;
            if (i7 <= 50 || i7 >= 69) {
                long j = i6 & 1048575;
                int iHashCode2 = 37;
                switch (i7) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(xzd.c.t(nydVar, j));
                        byte[] bArr = uyd.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 1:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(xzd.c.o(nydVar, j));
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = xzd.c(nydVar, j);
                        byte[] bArr2 = uyd.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = xzd.c(nydVar, j);
                        byte[] bArr3 = uyd.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 4:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = xzd.a(nydVar, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = xzd.c(nydVar, j);
                        byte[] bArr4 = uyd.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 6:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = xzd.a(nydVar, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        boolean zL = xzd.c.l(nydVar, j);
                        byte[] bArr5 = uyd.a;
                        i3 = zL ? 1231 : 1237;
                        iHashCode = i + i3;
                        break;
                    case 8:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = ((String) xzd.e(nydVar, j)).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 9:
                        i4 = iHashCode * 53;
                        Object objE = xzd.e(nydVar, j);
                        if (objE != null) {
                            iHashCode2 = objE.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
                        break;
                    case 10:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = xzd.e(nydVar, j).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 11:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = xzd.a(nydVar, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 12:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = xzd.a(nydVar, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 13:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = xzd.a(nydVar, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        jDoubleToLongBits = xzd.c(nydVar, j);
                        byte[] bArr6 = uyd.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 15:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = xzd.a(nydVar, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = xzd.c(nydVar, j);
                        byte[] bArr7 = uyd.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 17:
                        i4 = iHashCode * 53;
                        Object objE2 = xzd.e(nydVar, j);
                        if (objE2 != null) {
                            iHashCode2 = objE2.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    case 30:
                    case 31:
                    case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = xzd.e(nydVar, j).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 50:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = xzd.e(nydVar, j).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i8 = this.j;
        while (true) {
            int[] iArr = this.h;
            if (i8 >= iArr.length) {
                int iHashCode3 = nydVar.zzc.hashCode() + (iHashCode * 53);
                if (this.f) {
                    return ((kyd) nydVar).zzb.a.hashCode() + (iHashCode3 * 53);
                }
                return iHashCode3;
            }
            int i9 = iArr[i8];
            if (!r(0, nydVar, i9)) {
                iHashCode = xzd.e(nydVar, i(i9) & 1048575).hashCode() + (iHashCode * 53);
            }
            i8++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    @Override // defpackage.ozd
    public final void e(Object obj, wtc wtcVar) {
        Map.Entry entry;
        int i;
        boolean z;
        fzd fzdVar = this;
        aq0 aq0Var = (aq0) wtcVar.b;
        if (fzdVar.f) {
            gyd gydVar = ((kyd) obj).zzb;
            if (gydVar.a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) gydVar.c().next();
            }
        } else {
            entry = null;
        }
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = fzdVar.a;
            int length = iArr.length;
            jr6 jr6Var = fzdVar.k;
            if (i4 >= length) {
                Map.Entry entry2 = entry;
                if (entry2 == null) {
                    ((nyd) obj).zzc.b(wtcVar);
                    return;
                }
                jr6Var.getClass();
                b0e b0eVar = b0e.c;
                throw null;
            }
            int i6 = fzdVar.i(i4);
            int i7 = iArr[i4];
            int i8 = (i6 >>> 20) & 255;
            int i9 = 1;
            Unsafe unsafe = m;
            if (i8 <= 17) {
                int i10 = iArr[i4 + 2];
                int i11 = i5;
                int i12 = i10 & i2;
                if (i12 != i3) {
                    i5 = i12 == i2 ? 0 : unsafe.getInt(obj, i12);
                    i3 = i12;
                } else {
                    i10 = i10;
                    entry = entry;
                    i5 = i11;
                }
                i = 1 << (i10 >>> 20);
            } else {
                entry = entry;
                i = 0;
            }
            if (entry != null) {
                if (i7 >= 525004180) {
                    jr6Var.getClass();
                    b0e b0eVar2 = b0e.c;
                    throw null;
                }
            }
            long j = i6 & i2;
            switch (i8) {
                case 0:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.j0(i7, Double.doubleToRawLongBits(xzd.c.t(obj, j)));
                    }
                    break;
                case 1:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.h0(i7, Float.floatToRawIntBits(xzd.c.o(obj, j)));
                    }
                    break;
                case 2:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.i0(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.i0(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.f0(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.j0(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.h0(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.k0(i7, xzd.c.l(obj, j));
                    }
                    break;
                case 8:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            aq0Var.l0(i7, (String) object);
                        } else {
                            aq0Var.m0(i7, (wxd) object);
                        }
                    }
                    break;
                case 9:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        wtcVar.i(i7, unsafe.getObject(obj, j), fzdVar.A(i4));
                    }
                    break;
                case 10:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.m0(i7, (wxd) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.g0(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.f0(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.h0(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        aq0Var.j0(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        int i13 = unsafe.getInt(obj, j);
                        aq0Var.g0(i7, (i13 >> 31) ^ (i13 + i13));
                    }
                    break;
                case 16:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        aq0Var.i0(i7, (j2 >> 63) ^ (j2 + j2));
                    }
                    break;
                case 17:
                    if (fzdVar.o(obj, i4, i3, i5, i)) {
                        wtcVar.l(i7, unsafe.getObject(obj, j), fzdVar.A(i4));
                    }
                    break;
                case 18:
                    xpf.l(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case 19:
                    xpf.m(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case 20:
                    xpf.n(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case 21:
                    xpf.o(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    xpf.s(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    xpf.q(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    xpf.v(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    xpf.y(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    int i14 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    if (list != null && !list.isEmpty()) {
                        for (int i15 = 0; i15 < list.size(); i15++) {
                            aq0Var.l0(i14, (String) list.get(i15));
                        }
                    }
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    int i16 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    ozd ozdVarA = fzdVar.A(i4);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            wtcVar.i(i16, list2.get(i17), ozdVarA);
                        }
                    }
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    int i18 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            aq0Var.m0(i18, (wxd) list3.get(i19));
                        }
                    }
                    break;
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    z = false;
                    xpf.t(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case 30:
                    z = false;
                    xpf.x(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case 31:
                    z = false;
                    xpf.w(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    z = false;
                    xpf.r(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case 33:
                    z = false;
                    xpf.u(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case 34:
                    z = false;
                    xpf.p(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, false);
                    break;
                case 35:
                    xpf.l(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 36:
                    xpf.m(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 37:
                    xpf.n(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 38:
                    xpf.o(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 39:
                    xpf.s(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 40:
                    xpf.q(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 41:
                    xpf.v(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 42:
                    xpf.y(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 43:
                    xpf.t(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 44:
                    xpf.x(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 45:
                    xpf.w(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 46:
                    xpf.r(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 47:
                    xpf.u(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 48:
                    xpf.p(iArr[i4], (List) unsafe.getObject(obj, j), wtcVar, true);
                    break;
                case 49:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    ozd ozdVarA2 = fzdVar.A(i4);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            wtcVar.l(i20, list4.get(i21), ozdVarA2);
                        }
                    }
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        u5c u5cVar = ((czd) fzdVar.B(i4)).a;
                        b0e b0eVar3 = (b0e) u5cVar.c;
                        b0e b0eVar4 = (b0e) u5cVar.b;
                        for (Map.Entry entry3 : ((dzd) object2).entrySet()) {
                            aq0Var.e0(i7, 2);
                            int i22 = i9;
                            aq0Var.u0(gyd.f(b0eVar3, 2, entry3.getValue()) + gyd.f(b0eVar4, i22, entry3.getKey()));
                            Object key = entry3.getKey();
                            Object value = entry3.getValue();
                            gyd.e(aq0Var, b0eVar4, i22, key);
                            gyd.e(aq0Var, b0eVar3, 2, value);
                            i9 = 1;
                        }
                    }
                    break;
                case 51:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.j0(i7, Double.doubleToRawLongBits(((Double) xzd.e(obj, j)).doubleValue()));
                    }
                    break;
                case 52:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.h0(i7, Float.floatToRawIntBits(((Float) xzd.e(obj, j)).floatValue()));
                    }
                    break;
                case 53:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.i0(i7, m(obj, j));
                    }
                    break;
                case 54:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.i0(i7, m(obj, j));
                    }
                    break;
                case 55:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.f0(i7, l(obj, j));
                    }
                    break;
                case 56:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.j0(i7, m(obj, j));
                    }
                    break;
                case 57:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.h0(i7, l(obj, j));
                    }
                    break;
                case 58:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.k0(i7, ((Boolean) xzd.e(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (fzdVar.r(i7, obj, i4)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            aq0Var.l0(i7, (String) object3);
                        } else {
                            aq0Var.m0(i7, (wxd) object3);
                        }
                    }
                    break;
                case 60:
                    if (fzdVar.r(i7, obj, i4)) {
                        wtcVar.i(i7, unsafe.getObject(obj, j), fzdVar.A(i4));
                    }
                    break;
                case 61:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.m0(i7, (wxd) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.g0(i7, l(obj, j));
                    }
                    break;
                case 63:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.f0(i7, l(obj, j));
                    }
                    break;
                case 64:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.h0(i7, l(obj, j));
                    }
                    break;
                case 65:
                    if (fzdVar.r(i7, obj, i4)) {
                        aq0Var.j0(i7, m(obj, j));
                    }
                    break;
                case 66:
                    if (fzdVar.r(i7, obj, i4)) {
                        int iL = l(obj, j);
                        aq0Var.g0(i7, (iL >> 31) ^ (iL + iL));
                    }
                    break;
                case 67:
                    if (fzdVar.r(i7, obj, i4)) {
                        long jM = m(obj, j);
                        aq0Var.i0(i7, (jM >> 63) ^ (jM + jM));
                    }
                    break;
                case 68:
                    if (fzdVar.r(i7, obj, i4)) {
                        wtcVar.l(i7, unsafe.getObject(obj, j), fzdVar.A(i4));
                    }
                    break;
                default:
                    break;
            }
            i4 += 3;
            fzdVar = this;
            entry = entry;
            i2 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0577 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:315:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.ozd
    public final void f(Object obj, c62 c62Var, dyd dydVar) {
        fo7 fo7Var = (fo7) c62Var.e;
        int[] iArr = this.h;
        int i = this.j;
        int i2 = this.i;
        dydVar.getClass();
        k(obj);
        Object objH = null;
        while (true) {
            try {
                int iK = c62Var.K();
                int iT = (iK < this.c || iK > this.d) ? -1 : t(iK, 0);
                if (iT >= 0) {
                    int i3 = i(iT);
                    switch ((i3 >>> 20) & 255) {
                        case 0:
                            c62Var.D(1);
                            xzd.c.w(obj, i3 & 1048575, fo7Var.n());
                            q(iT, obj);
                            break;
                        case 1:
                            c62Var.D(5);
                            xzd.c.s(obj, i3 & 1048575, fo7Var.o());
                            q(iT, obj);
                            break;
                        case 2:
                            c62Var.D(0);
                            xzd.d(i3 & 1048575, fo7Var.q(), obj);
                            q(iT, obj);
                            break;
                        case 3:
                            c62Var.D(0);
                            xzd.d(i3 & 1048575, fo7Var.p(), obj);
                            q(iT, obj);
                            break;
                        case 4:
                            c62Var.D(0);
                            xzd.b(i3 & 1048575, obj, fo7Var.r());
                            q(iT, obj);
                            break;
                        case 5:
                            c62Var.D(1);
                            xzd.d(i3 & 1048575, fo7Var.s(), obj);
                            q(iT, obj);
                            break;
                        case 6:
                            c62Var.D(5);
                            xzd.b(i3 & 1048575, obj, fo7Var.t());
                            q(iT, obj);
                            break;
                        case 7:
                            c62Var.D(0);
                            xzd.c.n(obj, i3 & 1048575, fo7Var.u());
                            q(iT, obj);
                            break;
                        case 8:
                            I(i3, c62Var, obj);
                            q(iT, obj);
                            break;
                        case 9:
                            oxd oxdVar = (oxd) D(iT, obj);
                            ozd ozdVarA = A(iT);
                            c62Var.D(2);
                            c62Var.E(oxdVar, ozdVarA, dydVar);
                            E(iT, obj, oxdVar);
                            break;
                        case 10:
                            xzd.f(obj, i3 & 1048575, c62Var.M());
                            q(iT, obj);
                            break;
                        case 11:
                            c62Var.D(0);
                            xzd.b(i3 & 1048575, obj, fo7Var.y());
                            q(iT, obj);
                            break;
                        case 12:
                            c62Var.D(0);
                            int iZ = fo7Var.z();
                            qyd qydVarC = C(iT);
                            if (qydVarC == null || qydVarC.zza(iZ)) {
                                xzd.b(i3 & 1048575, obj, iZ);
                                q(iT, obj);
                            } else {
                                objH = xpf.j(iK, obj, objH, iZ);
                            }
                            break;
                        case 13:
                            c62Var.D(5);
                            xzd.b(i3 & 1048575, obj, fo7Var.A());
                            q(iT, obj);
                            break;
                        case 14:
                            c62Var.D(1);
                            xzd.d(i3 & 1048575, fo7Var.B(), obj);
                            q(iT, obj);
                            break;
                        case 15:
                            c62Var.D(0);
                            xzd.b(i3 & 1048575, obj, fo7Var.C());
                            q(iT, obj);
                            break;
                        case 16:
                            c62Var.D(0);
                            xzd.d(i3 & 1048575, fo7Var.D(), obj);
                            q(iT, obj);
                            break;
                        case 17:
                            oxd oxdVar2 = (oxd) D(iT, obj);
                            ozd ozdVarA2 = A(iT);
                            c62Var.D(3);
                            c62Var.F(oxdVar2, ozdVarA2, dydVar);
                            E(iT, obj, oxdVar2);
                            break;
                        case 18:
                            c62Var.k(oof.c(obj, i3 & 1048575));
                            break;
                        case 19:
                            c62Var.l(oof.c(obj, i3 & 1048575));
                            break;
                        case 20:
                            c62Var.n(oof.c(obj, i3 & 1048575));
                            break;
                        case 21:
                            c62Var.m(oof.c(obj, i3 & 1048575));
                            break;
                        case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                            c62Var.o(oof.c(obj, i3 & 1048575));
                            break;
                        case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                            c62Var.p(oof.c(obj, i3 & 1048575));
                            break;
                        case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                            c62Var.q(oof.c(obj, i3 & 1048575));
                            break;
                        case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                            c62Var.r(oof.c(obj, i3 & 1048575));
                            break;
                        case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                            if ((536870912 & i3) != 0) {
                                c62Var.s(oof.c(obj, i3 & 1048575), true);
                            } else {
                                c62Var.s(oof.c(obj, i3 & 1048575), false);
                            }
                            break;
                        case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                            c62Var.t(oof.c(obj, i3 & 1048575), A(iT), dydVar);
                            break;
                        case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                            c62Var.v(oof.c(obj, i3 & 1048575));
                            break;
                        case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                            c62Var.w(oof.c(obj, i3 & 1048575));
                            break;
                        case 30:
                            tyd tydVarC = oof.c(obj, i3 & 1048575);
                            c62Var.x(tydVarC);
                            objH = xpf.i(obj, iK, tydVarC, C(iT), objH);
                            break;
                        case 31:
                            c62Var.y(oof.c(obj, i3 & 1048575));
                            break;
                        case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                            c62Var.z(oof.c(obj, i3 & 1048575));
                            break;
                        case 33:
                            c62Var.A(oof.c(obj, i3 & 1048575));
                            break;
                        case 34:
                            c62Var.B(oof.c(obj, i3 & 1048575));
                            break;
                        case 35:
                            c62Var.k(oof.c(obj, i3 & 1048575));
                            break;
                        case 36:
                            c62Var.l(oof.c(obj, i3 & 1048575));
                            break;
                        case 37:
                            c62Var.n(oof.c(obj, i3 & 1048575));
                            break;
                        case 38:
                            c62Var.m(oof.c(obj, i3 & 1048575));
                            break;
                        case 39:
                            c62Var.o(oof.c(obj, i3 & 1048575));
                            break;
                        case 40:
                            c62Var.p(oof.c(obj, i3 & 1048575));
                            break;
                        case 41:
                            c62Var.q(oof.c(obj, i3 & 1048575));
                            break;
                        case 42:
                            c62Var.r(oof.c(obj, i3 & 1048575));
                            break;
                        case 43:
                            c62Var.w(oof.c(obj, i3 & 1048575));
                            break;
                        case 44:
                            tyd tydVarC2 = oof.c(obj, i3 & 1048575);
                            c62Var.x(tydVarC2);
                            objH = xpf.i(obj, iK, tydVarC2, C(iT), objH);
                            break;
                        case 45:
                            c62Var.y(oof.c(obj, i3 & 1048575));
                            break;
                        case 46:
                            c62Var.z(oof.c(obj, i3 & 1048575));
                            break;
                        case 47:
                            c62Var.A(oof.c(obj, i3 & 1048575));
                            break;
                        case 48:
                            c62Var.B(oof.c(obj, i3 & 1048575));
                            break;
                        case 49:
                            c62Var.u(oof.c(obj, i3 & 1048575), A(iT), dydVar);
                            break;
                        case 50:
                            Object objB = B(iT);
                            long jI = i(iT) & 1048575;
                            Object objE = xzd.e(obj, jI);
                            if (objE == null) {
                                objE = dzd.b.b();
                                xzd.f(obj, jI, objE);
                            } else if (!((dzd) objE).a) {
                                Object objB2 = dzd.b.b();
                                pof.e(objB2, objE);
                                xzd.f(obj, jI, objB2);
                                objE = objB2;
                            }
                            c62Var.C((dzd) objE, ((czd) objB).a, dydVar);
                            break;
                        case 51:
                            c62Var.D(1);
                            xzd.f(obj, i3 & 1048575, Double.valueOf(fo7Var.n()));
                            s(iK, obj, iT);
                            break;
                        case 52:
                            c62Var.D(5);
                            xzd.f(obj, i3 & 1048575, Float.valueOf(fo7Var.o()));
                            s(iK, obj, iT);
                            break;
                        case 53:
                            c62Var.D(0);
                            xzd.f(obj, i3 & 1048575, Long.valueOf(fo7Var.q()));
                            s(iK, obj, iT);
                            break;
                        case 54:
                            c62Var.D(0);
                            xzd.f(obj, i3 & 1048575, Long.valueOf(fo7Var.p()));
                            s(iK, obj, iT);
                            break;
                        case 55:
                            c62Var.D(0);
                            xzd.f(obj, i3 & 1048575, Integer.valueOf(fo7Var.r()));
                            s(iK, obj, iT);
                            break;
                        case 56:
                            c62Var.D(1);
                            xzd.f(obj, i3 & 1048575, Long.valueOf(fo7Var.s()));
                            s(iK, obj, iT);
                            break;
                        case 57:
                            c62Var.D(5);
                            xzd.f(obj, i3 & 1048575, Integer.valueOf(fo7Var.t()));
                            s(iK, obj, iT);
                            break;
                        case 58:
                            c62Var.D(0);
                            xzd.f(obj, i3 & 1048575, Boolean.valueOf(fo7Var.u()));
                            s(iK, obj, iT);
                            break;
                        case 59:
                            I(i3, c62Var, obj);
                            s(iK, obj, iT);
                            break;
                        case 60:
                            oxd oxdVar3 = (oxd) F(iK, obj, iT);
                            ozd ozdVarA3 = A(iT);
                            c62Var.D(2);
                            c62Var.E(oxdVar3, ozdVarA3, dydVar);
                            G(iK, obj, oxdVar3, iT);
                            break;
                        case 61:
                            xzd.f(obj, i3 & 1048575, c62Var.M());
                            s(iK, obj, iT);
                            break;
                        case 62:
                            c62Var.D(0);
                            xzd.f(obj, i3 & 1048575, Integer.valueOf(fo7Var.y()));
                            s(iK, obj, iT);
                            break;
                        case 63:
                            c62Var.D(0);
                            int iZ2 = fo7Var.z();
                            qyd qydVarC2 = C(iT);
                            if (qydVarC2 == null || qydVarC2.zza(iZ2)) {
                                xzd.f(obj, i3 & 1048575, Integer.valueOf(iZ2));
                                s(iK, obj, iT);
                            } else {
                                objH = xpf.j(iK, obj, objH, iZ2);
                            }
                            break;
                        case 64:
                            c62Var.D(5);
                            xzd.f(obj, i3 & 1048575, Integer.valueOf(fo7Var.A()));
                            s(iK, obj, iT);
                            break;
                        case 65:
                            c62Var.D(1);
                            xzd.f(obj, i3 & 1048575, Long.valueOf(fo7Var.B()));
                            s(iK, obj, iT);
                            break;
                        case 66:
                            c62Var.D(0);
                            xzd.f(obj, i3 & 1048575, Integer.valueOf(fo7Var.C()));
                            s(iK, obj, iT);
                            break;
                        case 67:
                            c62Var.D(0);
                            xzd.f(obj, i3 & 1048575, Long.valueOf(fo7Var.D()));
                            s(iK, obj, iT);
                            break;
                        case 68:
                            oxd oxdVar4 = (oxd) F(iK, obj, iT);
                            ozd ozdVarA4 = A(iT);
                            c62Var.D(3);
                            c62Var.F(oxdVar4, ozdVarA4, dydVar);
                            G(iK, obj, oxdVar4, iT);
                            break;
                        default:
                            if (objH == null) {
                                objH = mnf.y(obj);
                            }
                            if (!mnf.x(0, c62Var, objH)) {
                                while (i2 < i) {
                                    objH = H(iArr[i2], obj, objH, obj);
                                    i2++;
                                }
                            }
                            break;
                    }
                } else if (iK == Integer.MAX_VALUE) {
                    while (i2 < i) {
                        objH = H(iArr[i2], obj, objH, obj);
                        i2++;
                    }
                } else {
                    if (this.f) {
                        dydVar.a(iK, this.e);
                    }
                    if (objH == null) {
                        objH = mnf.y(obj);
                    }
                    if (!mnf.x(0, c62Var, objH)) {
                        while (i2 < i) {
                            objH = H(iArr[i2], obj, objH, obj);
                            i2++;
                        }
                    }
                }
            } catch (zzbtb unused) {
                if (objH == null) {
                    objH = mnf.y(obj);
                }
                if (!mnf.x(0, c62Var, objH)) {
                    while (i2 < i) {
                        objH = H(iArr[i2], obj, objH, obj);
                        i2++;
                    }
                }
            } finally {
                while (i2 < i) {
                    objH = H(iArr[i2], obj, objH, obj);
                    i2++;
                }
                if (objH != null) {
                    ((nyd) obj).zzc = (vzd) objH;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x01d1 A[SYNTHETIC] */
    @Override // defpackage.ozd
    public final boolean g(nyd nydVar, nyd nydVar2) {
        boolean zJ;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int i2 = i(i);
                int i3 = (i2 >>> 20) & 255;
                if (i3 <= 50 || i3 >= 69) {
                    long j = i2 & 1048575;
                    switch (i3) {
                        case 0:
                            if (n(nydVar, nydVar2, i)) {
                                fjc fjcVar = xzd.c;
                                if (Double.doubleToLongBits(fjcVar.t(nydVar, j)) != Double.doubleToLongBits(fjcVar.t(nydVar2, j))) {
                                }
                            }
                            break;
                        case 1:
                            if (n(nydVar, nydVar2, i)) {
                                fjc fjcVar2 = xzd.c;
                                if (Float.floatToIntBits(fjcVar2.o(nydVar, j)) != Float.floatToIntBits(fjcVar2.o(nydVar2, j))) {
                                }
                            }
                            break;
                        case 2:
                            if (!n(nydVar, nydVar2, i) || xzd.c(nydVar, j) != xzd.c(nydVar2, j)) {
                            }
                            break;
                        case 3:
                            if (!n(nydVar, nydVar2, i) || xzd.c(nydVar, j) != xzd.c(nydVar2, j)) {
                            }
                            break;
                        case 4:
                            if (!n(nydVar, nydVar2, i) || xzd.a(nydVar, j) != xzd.a(nydVar2, j)) {
                            }
                            break;
                        case 5:
                            if (!n(nydVar, nydVar2, i) || xzd.c(nydVar, j) != xzd.c(nydVar2, j)) {
                            }
                            break;
                        case 6:
                            if (!n(nydVar, nydVar2, i) || xzd.a(nydVar, j) != xzd.a(nydVar2, j)) {
                            }
                            break;
                        case 7:
                            if (n(nydVar, nydVar2, i)) {
                                fjc fjcVar3 = xzd.c;
                                if (fjcVar3.l(nydVar, j) != fjcVar3.l(nydVar2, j)) {
                                }
                            }
                            break;
                        case 8:
                            if (!n(nydVar, nydVar2, i) || !xpf.J(xzd.e(nydVar, j), xzd.e(nydVar2, j))) {
                            }
                            break;
                        case 9:
                            if (!n(nydVar, nydVar2, i) || !xpf.J(xzd.e(nydVar, j), xzd.e(nydVar2, j))) {
                            }
                            break;
                        case 10:
                            if (!n(nydVar, nydVar2, i) || !xpf.J(xzd.e(nydVar, j), xzd.e(nydVar2, j))) {
                            }
                            break;
                        case 11:
                            if (!n(nydVar, nydVar2, i) || xzd.a(nydVar, j) != xzd.a(nydVar2, j)) {
                            }
                            break;
                        case 12:
                            if (!n(nydVar, nydVar2, i) || xzd.a(nydVar, j) != xzd.a(nydVar2, j)) {
                            }
                            break;
                        case 13:
                            if (!n(nydVar, nydVar2, i) || xzd.a(nydVar, j) != xzd.a(nydVar2, j)) {
                            }
                            break;
                        case 14:
                            if (!n(nydVar, nydVar2, i) || xzd.c(nydVar, j) != xzd.c(nydVar2, j)) {
                            }
                            break;
                        case 15:
                            if (!n(nydVar, nydVar2, i) || xzd.a(nydVar, j) != xzd.a(nydVar2, j)) {
                            }
                            break;
                        case 16:
                            if (!n(nydVar, nydVar2, i) || xzd.c(nydVar, j) != xzd.c(nydVar2, j)) {
                            }
                            break;
                        case 17:
                            if (!n(nydVar, nydVar2, i) || !xpf.J(xzd.e(nydVar, j), xzd.e(nydVar2, j))) {
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                        case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                        case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        case 30:
                        case 31:
                        case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            zJ = xpf.J(xzd.e(nydVar, j), xzd.e(nydVar2, j));
                            if (zJ) {
                            }
                            break;
                        case 50:
                            zJ = xpf.J(xzd.e(nydVar, j), xzd.e(nydVar2, j));
                            if (zJ) {
                            }
                            break;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                            long j2 = iArr[i + 2] & 1048575;
                            if (xzd.a(nydVar, j2) == xzd.a(nydVar2, j2) && xpf.J(xzd.e(nydVar, j), xzd.e(nydVar2, j))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i += 3;
            } else {
                int i4 = this.j;
                while (true) {
                    int[] iArr2 = this.h;
                    if (i4 < iArr2.length) {
                        int i5 = iArr2[i4];
                        long j3 = iArr[i5 + 2] & 1048575;
                        if (xzd.a(nydVar, j3) != xzd.a(nydVar2, j3)) {
                            return false;
                        }
                        if (!r(0, nydVar, i5)) {
                            long jI = i(i5) & 1048575;
                            if (!xpf.J(xzd.e(nydVar, jI), xzd.e(nydVar2, jI))) {
                            }
                        }
                        i4++;
                    } else if (nydVar.zzc.equals(nydVar2.zzc)) {
                        if (this.f) {
                            return ((kyd) nydVar).zzb.equals(((kyd) nydVar2).zzb);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.ozd
    public final void h(Object obj, byte[] bArr, int i, int i2, tpa tpaVar) {
        w(obj, bArr, i, i2, 0, tpaVar);
    }

    public final int i(int i) {
        return this.a[i + 1];
    }

    public final boolean n(nyd nydVar, nyd nydVar2, int i) {
        return p(i, nydVar) == p(i, nydVar2);
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return p(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    public final boolean p(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & xzd.a(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int i3 = i(i);
        long j2 = i3 & 1048575;
        switch ((i3 >>> 20) & 255) {
            case 0:
                if (Double.doubleToRawLongBits(xzd.c.t(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(xzd.c.o(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (xzd.c(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (xzd.c(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (xzd.a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (xzd.c(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (xzd.a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return xzd.c.l(obj, j2);
            case 8:
                Object objE = xzd.e(obj, j2);
                if (objE instanceof String) {
                    if (((String) objE).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objE instanceof wxd)) {
                    g8a.b();
                    return false;
                }
                if (wxd.b.equals(objE)) {
                    return false;
                }
                return true;
            case 9:
                if (xzd.e(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                if (wxd.b.equals(xzd.e(obj, j2))) {
                    return false;
                }
                return true;
            case 11:
                if (xzd.a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (xzd.a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (xzd.a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (xzd.c(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (xzd.a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (xzd.c(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (xzd.e(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                g8a.b();
                return false;
        }
    }

    public final void q(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        xzd.b(j, obj, (1 << (i2 >>> 20)) | xzd.a(obj, j));
    }

    public final boolean r(int i, Object obj, int i2) {
        return xzd.a(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final void s(int i, Object obj, int i2) {
        xzd.b(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int t(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 37561. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int w(java.lang.Object r39, byte[] r40, int r41, int r42, int r43, defpackage.tpa r44) {
        /*
            Method dump skipped, instruction units count: 3756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fzd.w(java.lang.Object, byte[], int, int, int, tpa):int");
    }

    public final void y(int i, Object obj, Object obj2) {
        if (p(i, obj2)) {
            long jI = i(i) & 1048575;
            Unsafe unsafe = m;
            Object object = unsafe.getObject(obj2, jI);
            if (object == null) {
                int i2 = this.a[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            ozd ozdVarA = A(i);
            if (!p(i, obj)) {
                if (j(object)) {
                    Object objZza = ozdVarA.zza();
                    ozdVarA.c(objZza, object);
                    unsafe.putObject(obj, jI, objZza);
                } else {
                    unsafe.putObject(obj, jI, object);
                }
                q(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jI);
            if (!j(object2)) {
                Object objZza2 = ozdVarA.zza();
                ozdVarA.c(objZza2, object2);
                unsafe.putObject(obj, jI, objZza2);
                object2 = objZza2;
            }
            ozdVarA.c(object2, object);
        }
    }

    public final void z(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (r(i2, obj2, i)) {
            long jI = i(i) & 1048575;
            Unsafe unsafe = m;
            Object object = unsafe.getObject(obj2, jI);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            ozd ozdVarA = A(i);
            if (!r(i2, obj, i)) {
                if (j(object)) {
                    Object objZza = ozdVarA.zza();
                    ozdVarA.c(objZza, object);
                    unsafe.putObject(obj, jI, objZza);
                } else {
                    unsafe.putObject(obj, jI, object);
                }
                s(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jI);
            if (!j(object2)) {
                Object objZza2 = ozdVarA.zza();
                ozdVarA.c(objZza2, object2);
                unsafe.putObject(obj, jI, objZza2);
                object2 = objZza2;
            }
            ozdVarA.c(object2, object);
        }
    }

    @Override // defpackage.ozd
    public final Object zza() {
        return ((nyd) this.e).d();
    }

    @Override // defpackage.ozd
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.i) {
            int i6 = this.h[i3];
            int i7 = this.i(i6);
            int[] iArr = this.a;
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i4 = m.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i5;
                i2 = i4;
            }
            fzd fzdVar = this;
            Object obj2 = obj;
            if ((268435456 & i7) == 0 || fzdVar.o(obj2, i6, i, i2, i10)) {
                int i11 = (i7 >>> 20) & 255;
                if (i11 != 9 && i11 != 17) {
                    if (i11 != 27) {
                        if (i11 == 60 || i11 == 68) {
                            if (!fzdVar.r(iArr[i6], obj2, i6) || fzdVar.A(i6).zzl(xzd.e(obj2, i7 & 1048575))) {
                                i3++;
                                this = fzdVar;
                                obj = obj2;
                                i5 = i;
                                i4 = i2;
                            }
                        } else if (i11 != 49) {
                            if (i11 != 50) {
                                continue;
                            } else {
                                dzd dzdVar = (dzd) xzd.e(obj2, i7 & 1048575);
                                if (!dzdVar.isEmpty() && ((b0e) ((czd) fzdVar.B(i6)).a.c).a == c0e.Y) {
                                    ozd ozdVarA = null;
                                    for (Object obj3 : dzdVar.values()) {
                                        if (ozdVarA == null) {
                                            ozdVarA = izd.b.a(((nyd) obj3).getClass());
                                        }
                                        if (!ozdVarA.zzl(obj3)) {
                                        }
                                    }
                                }
                            }
                            i3++;
                            this = fzdVar;
                            obj = obj2;
                            i5 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) xzd.e(obj2, i7 & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ozd ozdVarA2 = fzdVar.A(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (ozdVarA2.zzl(list.get(i12))) {
                            }
                        }
                    }
                    i3++;
                    this = fzdVar;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                } else if (!fzdVar.o(obj2, i6, i, i2, i10) || fzdVar.A(i6).zzl(xzd.e(obj2, i7 & 1048575))) {
                    i3++;
                    this = fzdVar;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        Object obj4 = obj;
        if (this.f) {
            ((kyd) obj4).zzb.d();
        }
        return true;
    }
}
