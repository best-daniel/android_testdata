package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.a;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdl;
import com.stytch.sdk.common.ConstantsKt;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gte implements pve {
    public static final int[] l = new int[0];
    public static final Unsafe m;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final xge e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final vm6 j;
    public final yk6 k;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new p2(6));
        } catch (Throwable unused) {
            unsafe = null;
        }
        m = unsafe;
    }

    public gte(int[] iArr, Object[] objArr, int i, int i2, xge xgeVar, int[] iArr2, int i3, int i4, vm6 vm6Var, yk6 yk6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z = false;
        if (yk6Var != null && (xgeVar instanceof voe)) {
            z = true;
        }
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = vm6Var;
        this.k = yk6Var;
        this.e = xgeVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof gpe) {
            return ((gpe) obj).j();
        }
        return true;
    }

    public static lxe p(Object obj) {
        gpe gpeVar = (gpe) obj;
        lxe lxeVar = gpeVar.zzc;
        if (lxeVar != lxe.f) {
            return lxeVar;
        }
        lxe lxeVarB = lxe.b();
        gpeVar.zzc = lxeVarB;
        return lxeVarB;
    }

    public static int q(Object obj, long j) {
        return ((Integer) cye.g(obj, j)).intValue();
    }

    public static int s(int i) {
        return (i >>> 20) & 255;
    }

    public static long u(Object obj, long j) {
        return ((Long) cye.g(obj, j)).longValue();
    }

    public static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbO = ch0.o("Field ", str, " for ", name, " not found. Known fields are ");
            sbO.append(string);
            throw new RuntimeException(sbO.toString());
        }
    }

    @Override // defpackage.pve
    public final boolean a(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.h) {
            int i6 = this.g[i4];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iT = t(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i3 = m.getInt(obj, i9);
                }
                i2 = i3;
                i = i9;
            } else {
                int i11 = i3;
                i = i5;
                i2 = i11;
            }
            if ((268435456 & iT) == 0 || l(obj, i6, i, i2, i10)) {
                int iS = s(iT);
                if (iS != 9 && iS != 17) {
                    if (iS != 27) {
                        if (iS == 60 || iS == 68) {
                            if (!n(i7, obj, i6) || w(i6).a(cye.g(obj, iT & 1048575))) {
                            }
                        } else if (iS != 49) {
                            if (iS == 50 && !((gse) cye.g(obj, iT & 1048575)).isEmpty()) {
                                int i12 = i6 / 3;
                                throw ch0.d(this.b[i12 + i12]);
                            }
                        }
                        i4++;
                        i5 = i;
                        i3 = i2;
                    }
                    List list = (List) cye.g(obj, iT & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        pve pveVarW = w(i6);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (pveVarW.a(list.get(i13))) {
                            }
                        }
                    }
                    i4++;
                    i5 = i;
                    i3 = i2;
                } else if (!l(obj, i6, i, i2, i10) || w(i6).a(cye.g(obj, iT & 1048575))) {
                    i4++;
                    i5 = i;
                    i3 = i2;
                }
            }
        }
        return !this.f || ((voe) obj).zzb.f();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v34 int) = (r1v10 int), (r1v35 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.pve
    public final int b(gpe gpeVar) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                int iHashCode = gpeVar.zzc.hashCode() + (i6 * 53);
                if (!this.f) {
                    return iHashCode;
                }
                return ((voe) gpeVar).zzb.a.hashCode() + (iHashCode * 53);
            }
            int iT = t(i5);
            int i7 = 1048575 & iT;
            int iS = s(iT);
            int i8 = iArr[i5];
            long j = i7;
            int i9 = 1237;
            int iHashCode2 = 37;
            switch (iS) {
                case 0:
                    i = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(cye.c.k(gpeVar, j));
                    Charset charset = bqe.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(cye.c.m(gpeVar, j));
                    i6 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    jDoubleToLongBits = cye.f(gpeVar, j);
                    Charset charset2 = bqe.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    jDoubleToLongBits = cye.f(gpeVar, j);
                    Charset charset3 = bqe.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    iFloatToIntBits = cye.e(gpeVar, j);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    jDoubleToLongBits = cye.f(gpeVar, j);
                    Charset charset4 = bqe.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    iFloatToIntBits = cye.e(gpeVar, j);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean z = cye.c.z(gpeVar, j);
                    Charset charset5 = bqe.a;
                    if (z) {
                        i9 = 1231;
                    }
                    i6 = i9 + i3;
                    break;
                case 8:
                    i2 = i6 * 53;
                    iFloatToIntBits = ((String) cye.g(gpeVar, j)).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objG = cye.g(gpeVar, j);
                    if (objG != null) {
                        iHashCode2 = objG.hashCode();
                    }
                    i6 = i4 + iHashCode2;
                    break;
                case 10:
                    i2 = i6 * 53;
                    iFloatToIntBits = cye.g(gpeVar, j).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iFloatToIntBits = cye.e(gpeVar, j);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iFloatToIntBits = cye.e(gpeVar, j);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iFloatToIntBits = cye.e(gpeVar, j);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    jDoubleToLongBits = cye.f(gpeVar, j);
                    Charset charset6 = bqe.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    iFloatToIntBits = cye.e(gpeVar, j);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    jDoubleToLongBits = cye.f(gpeVar, j);
                    Charset charset7 = bqe.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objG2 = cye.g(gpeVar, j);
                    if (objG2 != null) {
                        iHashCode2 = objG2.hashCode();
                    }
                    i6 = i4 + iHashCode2;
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
                    i2 = i6 * 53;
                    iFloatToIntBits = cye.g(gpeVar, j).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    iFloatToIntBits = cye.g(gpeVar, j).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (n(i8, gpeVar, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) cye.g(gpeVar, j)).doubleValue());
                        Charset charset8 = bqe.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) cye.g(gpeVar, j)).floatValue());
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (n(i8, gpeVar, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = u(gpeVar, j);
                        Charset charset9 = bqe.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (n(i8, gpeVar, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = u(gpeVar, j);
                        Charset charset10 = bqe.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = q(gpeVar, j);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 56:
                    if (n(i8, gpeVar, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = u(gpeVar, j);
                        Charset charset11 = bqe.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = q(gpeVar, j);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 58:
                    if (n(i8, gpeVar, i5)) {
                        i3 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) cye.g(gpeVar, j)).booleanValue();
                        Charset charset12 = bqe.a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i6 = i9 + i3;
                    }
                    break;
                case 59:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = ((String) cye.g(gpeVar, j)).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 60:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = cye.g(gpeVar, j).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = cye.g(gpeVar, j).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = q(gpeVar, j);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 63:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = q(gpeVar, j);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 64:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = q(gpeVar, j);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 65:
                    if (n(i8, gpeVar, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = u(gpeVar, j);
                        Charset charset13 = bqe.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = q(gpeVar, j);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 67:
                    if (n(i8, gpeVar, i5)) {
                        i = i6 * 53;
                        jDoubleToLongBits = u(gpeVar, j);
                        Charset charset14 = bqe.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (n(i8, gpeVar, i5)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = cye.g(gpeVar, j).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    @Override // defpackage.pve
    public final boolean c(gpe gpeVar, gpe gpeVar2) {
        boolean zE;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iT = t(i);
                long j = iT & 1048575;
                switch (s(iT)) {
                    case 0:
                        if (j(gpeVar, gpeVar2, i)) {
                            fjc fjcVar = cye.c;
                            if (Double.doubleToLongBits(fjcVar.k(gpeVar, j)) == Double.doubleToLongBits(fjcVar.k(gpeVar2, j))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 1:
                        if (j(gpeVar, gpeVar2, i)) {
                            fjc fjcVar2 = cye.c;
                            if (Float.floatToIntBits(fjcVar2.m(gpeVar, j)) == Float.floatToIntBits(fjcVar2.m(gpeVar2, j))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 2:
                        if (j(gpeVar, gpeVar2, i) && cye.f(gpeVar, j) == cye.f(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(gpeVar, gpeVar2, i) && cye.f(gpeVar, j) == cye.f(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(gpeVar, gpeVar2, i) && cye.e(gpeVar, j) == cye.e(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(gpeVar, gpeVar2, i) && cye.f(gpeVar, j) == cye.f(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(gpeVar, gpeVar2, i) && cye.e(gpeVar, j) == cye.e(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (j(gpeVar, gpeVar2, i)) {
                            fjc fjcVar3 = cye.c;
                            if (fjcVar3.z(gpeVar, j) == fjcVar3.z(gpeVar2, j)) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 8:
                        if (j(gpeVar, gpeVar2, i) && wve.e(cye.g(gpeVar, j), cye.g(gpeVar2, j))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(gpeVar, gpeVar2, i) && wve.e(cye.g(gpeVar, j), cye.g(gpeVar2, j))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(gpeVar, gpeVar2, i) && wve.e(cye.g(gpeVar, j), cye.g(gpeVar2, j))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(gpeVar, gpeVar2, i) && cye.e(gpeVar, j) == cye.e(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(gpeVar, gpeVar2, i) && cye.e(gpeVar, j) == cye.e(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(gpeVar, gpeVar2, i) && cye.e(gpeVar, j) == cye.e(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(gpeVar, gpeVar2, i) && cye.f(gpeVar, j) == cye.f(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(gpeVar, gpeVar2, i) && cye.e(gpeVar, j) == cye.e(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(gpeVar, gpeVar2, i) && cye.f(gpeVar, j) == cye.f(gpeVar2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(gpeVar, gpeVar2, i) && wve.e(cye.g(gpeVar, j), cye.g(gpeVar2, j))) {
                            continue;
                            i += 3;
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
                        zE = wve.e(cye.g(gpeVar, j), cye.g(gpeVar2, j));
                        break;
                    case 50:
                        zE = wve.e(cye.g(gpeVar, j), cye.g(gpeVar2, j));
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
                        if (cye.e(gpeVar, j2) == cye.e(gpeVar2, j2) && wve.e(cye.g(gpeVar, j), cye.g(gpeVar2, j))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        continue;
                        i += 3;
                        break;
                }
                if (zE) {
                    i += 3;
                }
            } else if (gpeVar.zzc.equals(gpeVar2.zzc)) {
                if (this.f) {
                    return ((voe) gpeVar).zzb.equals(((voe) gpeVar2).zzb);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pve
    public final void d(Object obj, byte[] bArr, int i, int i2, tpa tpaVar) {
        o(obj, bArr, i, i2, 0, tpaVar);
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0365  */
    /* JADX WARN: Code duplicated, block: B:190:0x0488  */
    /* JADX WARN: Code duplicated, block: B:223:0x057a  */
    /* JADX WARN: Code duplicated, block: B:226:0x0587  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    @Override // defpackage.pve
    public final int e(xge xgeVar) {
        int i;
        int iA;
        int iB;
        int iA2;
        int iH;
        int iA3;
        int iA4;
        int i2;
        int iA5;
        int i3;
        int iA6;
        int iH2;
        int iA7;
        int size;
        int iN;
        int iA8;
        int iA9;
        int iA10;
        int size2;
        int iA11;
        int iA12;
        int iA13;
        int iB2;
        int iA14;
        int iH3;
        int iQ;
        int iA15;
        gte gteVar = this;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int iD = 0;
        while (true) {
            int[] iArr = gteVar.a;
            if (i6 < iArr.length) {
                int iT = gteVar.t(i6);
                int iS = s(iT);
                int i8 = iArr[i6];
                int i9 = iArr[i6 + 2];
                int i10 = i9 & i4;
                Unsafe unsafe = m;
                if (iS <= 17) {
                    if (i10 != i5) {
                        i7 = i10 == i4 ? 0 : unsafe.getInt(xgeVar, i10);
                        i5 = i10;
                    }
                    i = 1 << (i9 >>> 20);
                } else {
                    i = 0;
                }
                int i11 = iT & i4;
                if (iS >= aoe.b.a) {
                    int i12 = aoe.c.a;
                }
                long j = i11;
                switch (iS) {
                    case 0:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            iD = dwd.d(i8 << 3, 8, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 1:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            iD = dwd.d(i8 << 3, 4, iD);
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 2:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            long j2 = unsafe.getLong(xgeVar, j);
                            iA = a.a(i8 << 3);
                            iB = a.b(j2);
                            iD += iB + iA;
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 3:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            long j3 = unsafe.getLong(xgeVar, j);
                            iA = a.a(i8 << 3);
                            iB = a.b(j3);
                            iD += iB + iA;
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 4:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            long j4 = unsafe.getInt(xgeVar, j);
                            iA = a.a(i8 << 3);
                            iB = a.b(j4);
                            iD += iB + iA;
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 5:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            iD = dwd.d(i8 << 3, 8, iD);
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 6:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            iD = dwd.d(i8 << 3, 4, iD);
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 7:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            iD = dwd.d(i8 << 3, 1, iD);
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 8:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            int i13 = i8 << 3;
                            Object object = unsafe.getObject(xgeVar, j);
                            if (object instanceof eme) {
                                iA2 = a.a(i13);
                                iH = ((eme) object).h();
                                iD = dwd.e(iH, iH, iA2, iD);
                            } else {
                                iA = a.a(i13);
                                iB = a.r((String) object);
                                iD += iB + iA;
                            }
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 9:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            Object object2 = unsafe.getObject(xgeVar, j);
                            pve pveVarW = gteVar.w(i6);
                            vm6 vm6Var = wve.a;
                            iA3 = a.a(i8 << 3);
                            iA4 = ((xge) object2).a(pveVarW);
                            iD = dwd.e(iA4, iA4, iA3, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 10:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            eme emeVar = (eme) unsafe.getObject(xgeVar, j);
                            iA2 = a.a(i8 << 3);
                            iH = emeVar.h();
                            iD = dwd.e(iH, iH, iA2, iD);
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 11:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            i2 = unsafe.getInt(xgeVar, j);
                            iA5 = a.a(i8 << 3);
                            iD = dwd.d(i2, iA5, iD);
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 12:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            long j5 = unsafe.getInt(xgeVar, j);
                            iA = a.a(i8 << 3);
                            iB = a.b(j5);
                            iD += iB + iA;
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 13:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            iD = dwd.d(i8 << 3, 4, iD);
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 14:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            iD = dwd.d(i8 << 3, 8, iD);
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 15:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            int i14 = unsafe.getInt(xgeVar, j);
                            iA5 = a.a(i8 << 3);
                            i2 = (i14 >> 31) ^ (i14 + i14);
                            iD = dwd.d(i2, iA5, iD);
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 16:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            long j6 = unsafe.getLong(xgeVar, j);
                            iA = a.a(i8 << 3);
                            iB = a.b((j6 >> 63) ^ (j6 + j6));
                            iD += iB + iA;
                        }
                        gteVar = this;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 17:
                        if (gteVar.l(xgeVar, i6, i5, i7, i)) {
                            xge xgeVar2 = (xge) unsafe.getObject(xgeVar, j);
                            pve pveVarW2 = gteVar.w(i6);
                            int iA16 = a.a(i8 << 3);
                            i3 = iA16 + iA16;
                            iA6 = xgeVar2.a(pveVarW2);
                            iH2 = iA6 + i3;
                            iD += iH2;
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 18:
                        iH2 = wve.h(i8, (List) unsafe.getObject(xgeVar, j));
                        iD += iH2;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 19:
                        iH2 = wve.g(i8, (List) unsafe.getObject(xgeVar, j));
                        iD += iH2;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var2 = wve.a;
                        if (list.size() == 0) {
                            iA7 = 0;
                        } else {
                            iA7 = (a.a(i8 << 3) * list.size()) + wve.j(list);
                        }
                        iD += iA7;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 21:
                        List list2 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var3 = wve.a;
                        size = list2.size();
                        if (size == 0) {
                            iA9 = 0;
                        } else {
                            iN = wve.n(list2);
                            iA8 = a.a(i8 << 3);
                            iA9 = (iA8 * size) + iN;
                        }
                        iD += iA9;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        List list3 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var4 = wve.a;
                        size = list3.size();
                        if (size == 0) {
                            iA9 = 0;
                        } else {
                            iN = wve.i(list3);
                            iA8 = a.a(i8 << 3);
                            iA9 = (iA8 * size) + iN;
                        }
                        iD += iA9;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        iH2 = wve.h(i8, (List) unsafe.getObject(xgeVar, j));
                        iD += iH2;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                        iH2 = wve.g(i8, (List) unsafe.getObject(xgeVar, j));
                        iD += iH2;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                        List list4 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var5 = wve.a;
                        int size3 = list4.size();
                        if (size3 == 0) {
                            iA7 = 0;
                        } else {
                            iA7 = (a.a(i8 << 3) + 1) * size3;
                        }
                        iD += iA7;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        List list5 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var6 = wve.a;
                        int size4 = list5.size();
                        if (size4 == 0) {
                            iA9 = 0;
                        } else {
                            iA9 = a.a(i8 << 3) * size4;
                            for (int i15 = 0; i15 < size4; i15++) {
                                Object obj = list5.get(i15);
                                if (obj instanceof eme) {
                                    int iH4 = ((eme) obj).h();
                                    iA9 = dwd.d(iH4, iH4, iA9);
                                } else {
                                    iA9 = a.r((String) obj) + iA9;
                                }
                            }
                        }
                        iD += iA9;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        List list6 = (List) unsafe.getObject(xgeVar, j);
                        pve pveVarW3 = gteVar.w(i6);
                        vm6 vm6Var7 = wve.a;
                        int size5 = list6.size();
                        if (size5 == 0) {
                            iA10 = 0;
                        } else {
                            iA10 = a.a(i8 << 3) * size5;
                            for (int i16 = 0; i16 < size5; i16++) {
                                int iA17 = ((xge) list6.get(i16)).a(pveVarW3);
                                iA10 = dwd.d(iA17, iA17, iA10);
                            }
                        }
                        iD += iA10;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        List list7 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var8 = wve.a;
                        int size6 = list7.size();
                        if (size6 == 0) {
                            iA9 = 0;
                        } else {
                            iA9 = a.a(i8 << 3) * size6;
                            for (int i17 = 0; i17 < list7.size(); i17++) {
                                int iH5 = ((eme) list7.get(i17)).h();
                                iA9 = dwd.d(iH5, iH5, iA9);
                            }
                        }
                        iD += iA9;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        List list8 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var9 = wve.a;
                        size = list8.size();
                        if (size == 0) {
                            iA9 = 0;
                        } else {
                            iN = wve.m(list8);
                            iA8 = a.a(i8 << 3);
                            iA9 = (iA8 * size) + iN;
                        }
                        iD += iA9;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 30:
                        List list9 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var10 = wve.a;
                        size = list9.size();
                        if (size == 0) {
                            iA9 = 0;
                        } else {
                            iN = wve.f(list9);
                            iA8 = a.a(i8 << 3);
                            iA9 = (iA8 * size) + iN;
                        }
                        iD += iA9;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 31:
                        iH2 = wve.g(i8, (List) unsafe.getObject(xgeVar, j));
                        iD += iH2;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        iH2 = wve.h(i8, (List) unsafe.getObject(xgeVar, j));
                        iD += iH2;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 33:
                        List list10 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var11 = wve.a;
                        size = list10.size();
                        if (size == 0) {
                            iA9 = 0;
                        } else {
                            iN = wve.k(list10);
                            iA8 = a.a(i8 << 3);
                            iA9 = (iA8 * size) + iN;
                        }
                        iD += iA9;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 34:
                        List list11 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var12 = wve.a;
                        size = list11.size();
                        if (size == 0) {
                            iA9 = 0;
                        } else {
                            iN = wve.l(list11);
                            iA8 = a.a(i8 << 3);
                            iA9 = (iA8 * size) + iN;
                        }
                        iD += iA9;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 35:
                        List list12 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var13 = wve.a;
                        size2 = list12.size() * 8;
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 36:
                        List list13 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var14 = wve.a;
                        size2 = list13.size() * 4;
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 37:
                        size2 = wve.j((List) unsafe.getObject(xgeVar, j));
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 38:
                        size2 = wve.n((List) unsafe.getObject(xgeVar, j));
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 39:
                        size2 = wve.i((List) unsafe.getObject(xgeVar, j));
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 40:
                        List list14 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var15 = wve.a;
                        size2 = list14.size() * 8;
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 41:
                        List list15 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var16 = wve.a;
                        size2 = list15.size() * 4;
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 42:
                        List list16 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var17 = wve.a;
                        size2 = list16.size();
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 43:
                        size2 = wve.m((List) unsafe.getObject(xgeVar, j));
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 44:
                        size2 = wve.f((List) unsafe.getObject(xgeVar, j));
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 45:
                        List list17 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var18 = wve.a;
                        size2 = list17.size() * 4;
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 46:
                        List list18 = (List) unsafe.getObject(xgeVar, j);
                        vm6 vm6Var19 = wve.a;
                        size2 = list18.size() * 8;
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 47:
                        size2 = wve.k((List) unsafe.getObject(xgeVar, j));
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 48:
                        size2 = wve.l((List) unsafe.getObject(xgeVar, j));
                        if (size2 > 0) {
                            iA11 = a.a(i8 << 3);
                            iD = dwd.e(size2, iA11, size2, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 49:
                        List list19 = (List) unsafe.getObject(xgeVar, j);
                        pve pveVarW4 = gteVar.w(i6);
                        vm6 vm6Var20 = wve.a;
                        int size7 = list19.size();
                        if (size7 == 0) {
                            iA12 = 0;
                        } else {
                            iA12 = 0;
                            for (int i18 = 0; i18 < size7; i18++) {
                                xge xgeVar3 = (xge) list19.get(i18);
                                int iA18 = a.a(i8 << 3);
                                iA12 += xgeVar3.a(pveVarW4) + iA18 + iA18;
                            }
                        }
                        iD += iA12;
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(xgeVar, j);
                        int i19 = i6 / 3;
                        gse gseVar = (gse) object3;
                        if (gteVar.b[i19 + i19] != null) {
                            lb8.a();
                            return 0;
                        }
                        if (gseVar.isEmpty()) {
                            continue;
                        } else {
                            Iterator it = gseVar.entrySet().iterator();
                            if (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                entry.getKey();
                                entry.getValue();
                                throw null;
                            }
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 51:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            iD = dwd.d(i8 << 3, 8, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 52:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            iD = dwd.d(i8 << 3, 4, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 53:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            long jU = u(xgeVar, j);
                            iA13 = a.a(i8 << 3);
                            iB2 = a.b(jU);
                            iD += iB2 + iA13;
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 54:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            long jU2 = u(xgeVar, j);
                            iA13 = a.a(i8 << 3);
                            iB2 = a.b(jU2);
                            iD += iB2 + iA13;
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 55:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            long jQ = q(xgeVar, j);
                            iA13 = a.a(i8 << 3);
                            iB2 = a.b(jQ);
                            iD += iB2 + iA13;
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 56:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            iD = dwd.d(i8 << 3, 8, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 57:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            iD = dwd.d(i8 << 3, 4, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 58:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            iD = dwd.d(i8 << 3, 1, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 59:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            int i20 = i8 << 3;
                            Object object4 = unsafe.getObject(xgeVar, j);
                            if (object4 instanceof eme) {
                                iA14 = a.a(i20);
                                iH3 = ((eme) object4).h();
                                iD = dwd.e(iH3, iH3, iA14, iD);
                            } else {
                                iA13 = a.a(i20);
                                iB2 = a.r((String) object4);
                                iD += iB2 + iA13;
                            }
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 60:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            Object object5 = unsafe.getObject(xgeVar, j);
                            pve pveVarW5 = gteVar.w(i6);
                            vm6 vm6Var21 = wve.a;
                            iA3 = a.a(i8 << 3);
                            iA4 = ((xge) object5).a(pveVarW5);
                            iD = dwd.e(iA4, iA4, iA3, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 61:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            eme emeVar2 = (eme) unsafe.getObject(xgeVar, j);
                            iA14 = a.a(i8 << 3);
                            iH3 = emeVar2.h();
                            iD = dwd.e(iH3, iH3, iA14, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 62:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            iQ = q(xgeVar, j);
                            iA15 = a.a(i8 << 3);
                            iD = dwd.d(iQ, iA15, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 63:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            long jQ2 = q(xgeVar, j);
                            iA13 = a.a(i8 << 3);
                            iB2 = a.b(jQ2);
                            iD += iB2 + iA13;
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 64:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            iD = dwd.d(i8 << 3, 4, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 65:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            iD = dwd.d(i8 << 3, 8, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 66:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            int iQ2 = q(xgeVar, j);
                            iA15 = a.a(i8 << 3);
                            iQ = (iQ2 >> 31) ^ (iQ2 + iQ2);
                            iD = dwd.d(iQ, iA15, iD);
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 67:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            long jU3 = u(xgeVar, j);
                            iA13 = a.a(i8 << 3);
                            iB2 = a.b((jU3 >> 63) ^ (jU3 + jU3));
                            iD += iB2 + iA13;
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    case 68:
                        if (gteVar.n(i8, xgeVar, i6)) {
                            xge xgeVar4 = (xge) unsafe.getObject(xgeVar, j);
                            pve pveVarW6 = gteVar.w(i6);
                            int iA19 = a.a(i8 << 3);
                            i3 = iA19 + iA19;
                            iA6 = xgeVar4.a(pveVarW6);
                            iH2 = iA6 + i3;
                            iD += iH2;
                        }
                        i6 += 3;
                        i4 = 1048575;
                        break;
                    default:
                        i6 += 3;
                        i4 = 1048575;
                        break;
                }
            } else {
                int iA20 = 0;
                int iA21 = ((gpe) xgeVar).zzc.a() + iD;
                if (!gteVar.f) {
                    return iA21;
                }
                xne xneVar = ((voe) xgeVar).zzb;
                int i21 = xneVar.a.b;
                int i22 = 0;
                while (true) {
                    awe aweVar = xneVar.a;
                    if (i22 >= i21) {
                        for (Map.Entry entry2 : aweVar.a()) {
                            iA20 = xne.a((zoe) entry2.getKey(), entry2.getValue()) + iA20;
                        }
                        return iA21 + iA20;
                    }
                    dwe dweVarC = aweVar.c(i22);
                    iA20 = xne.a((zoe) dweVarC.a, dweVarC.b) + iA20;
                    i22++;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0254 A[LOOP:2: B:98:0x024e->B:100:0x0254, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:101:0x025e  */
    /* JADX WARN: Code duplicated, block: B:102:0x026d  */
    /* JADX WARN: Code duplicated, block: B:103:0x027c  */
    /* JADX WARN: Code duplicated, block: B:104:0x028b  */
    /* JADX WARN: Code duplicated, block: B:105:0x029a  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:109:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:112:0x0303  */
    /* JADX WARN: Code duplicated, block: B:113:0x0312  */
    /* JADX WARN: Code duplicated, block: B:114:0x0321  */
    /* JADX WARN: Code duplicated, block: B:115:0x0330  */
    /* JADX WARN: Code duplicated, block: B:116:0x033e  */
    /* JADX WARN: Code duplicated, block: B:117:0x034c  */
    /* JADX WARN: Code duplicated, block: B:118:0x035a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0368  */
    /* JADX WARN: Code duplicated, block: B:120:0x0376  */
    /* JADX WARN: Code duplicated, block: B:121:0x0384  */
    /* JADX WARN: Code duplicated, block: B:128:0x03a0 A[LOOP:3: B:126:0x039a->B:128:0x03a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:136:0x03cd A[LOOP:4: B:134:0x03c7->B:136:0x03cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:144:0x03f3 A[LOOP:5: B:142:0x03ed->B:144:0x03f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0403  */
    /* JADX WARN: Code duplicated, block: B:146:0x0411  */
    /* JADX WARN: Code duplicated, block: B:147:0x041f  */
    /* JADX WARN: Code duplicated, block: B:148:0x042d  */
    /* JADX WARN: Code duplicated, block: B:149:0x043b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0449  */
    /* JADX WARN: Code duplicated, block: B:151:0x0457  */
    /* JADX WARN: Code duplicated, block: B:152:0x0465  */
    /* JADX WARN: Code duplicated, block: B:153:0x0473  */
    /* JADX WARN: Code duplicated, block: B:155:0x047a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0487  */
    /* JADX WARN: Code duplicated, block: B:158:0x048e  */
    /* JADX WARN: Code duplicated, block: B:159:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:161:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:162:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:164:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:165:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:167:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:168:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:170:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:171:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:173:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:174:0x0509  */
    /* JADX WARN: Code duplicated, block: B:176:0x0510  */
    /* JADX WARN: Code duplicated, block: B:177:0x051f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0526  */
    /* JADX WARN: Code duplicated, block: B:180:0x0533  */
    /* JADX WARN: Code duplicated, block: B:182:0x053a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0542  */
    /* JADX WARN: Code duplicated, block: B:185:0x054d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0558  */
    /* JADX WARN: Code duplicated, block: B:188:0x055f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0573  */
    /* JADX WARN: Code duplicated, block: B:191:0x057a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0587  */
    /* JADX WARN: Code duplicated, block: B:194:0x058e  */
    /* JADX WARN: Code duplicated, block: B:195:0x059a  */
    /* JADX WARN: Code duplicated, block: B:197:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:198:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:200:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:201:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:203:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:204:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:206:0x05da  */
    /* JADX WARN: Code duplicated, block: B:207:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:209:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:220:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0113  */
    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    /* JADX WARN: Code duplicated, block: B:54:0x0126  */
    /* JADX WARN: Code duplicated, block: B:55:0x0135  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0148  */
    /* JADX WARN: Code duplicated, block: B:60:0x014e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0156  */
    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:64:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    /* JADX WARN: Code duplicated, block: B:67:0x018a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0190  */
    /* JADX WARN: Code duplicated, block: B:70:0x019d  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:81:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x0206  */
    /* JADX WARN: Code duplicated, block: B:87:0x020c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0223  */
    /* JADX WARN: Code duplicated, block: B:93:0x0237  */
    @Override // defpackage.pve
    public final void f(Object obj, r0d r0dVar) throws zzdl {
        Map.Entry entry;
        Iterator it;
        int i;
        int i2;
        Map.Entry entry2;
        int i3;
        long j;
        Object object;
        int i4;
        List list;
        int i5;
        int i6;
        List list2;
        pve pveVarW;
        int i7;
        int i8;
        List list3;
        int i9;
        int i10;
        List list4;
        pve pveVarW2;
        int i11;
        Object object2;
        gte gteVar = this;
        if (gteVar.f) {
            xne xneVar = ((voe) obj).zzb;
            if (xneVar.a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itC = xneVar.c();
                entry = (Map.Entry) itC.next();
                it = itC;
            }
        } else {
            entry = null;
            it = null;
        }
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = gteVar.a;
            int length = iArr.length;
            yk6 yk6Var = gteVar.k;
            if (i13 >= length) {
                while (entry != null) {
                    yk6Var.getClass();
                    yk6.h(r0dVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                ((gpe) obj).zzc.d(r0dVar);
                return;
            }
            int iT = gteVar.t(i13);
            int iS = s(iT);
            int i15 = iArr[i13];
            Unsafe unsafe = m;
            if (iS <= 17) {
                int i16 = iArr[i13 + 2];
                Map.Entry entry3 = entry;
                int i17 = i16 & 1048575;
                if (i17 != i12) {
                    i14 = i17 == 1048575 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                int i18 = 1 << (i16 >>> 20);
                int i19 = i14;
                i3 = i18;
                i = i12;
                i2 = i19;
                entry2 = entry3;
            } else {
                Map.Entry entry4 = entry;
                i = i12;
                i2 = i14;
                entry2 = entry4;
                i3 = 0;
            }
            while (entry2 != null) {
                ((zoe) entry2.getKey()).getClass();
                if (i15 >= 0) {
                    yk6Var.getClass();
                    yk6.h(r0dVar, entry2);
                    entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                } else {
                    j = iT & 1048575;
                    switch (iS) {
                        case 0:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).h(i15, Double.doubleToRawLongBits(cye.c.k(obj, j)));
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 1:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).f(i15, Float.floatToRawIntBits(cye.c.m(obj, j)));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 2:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).p(i15, unsafe.getLong(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 3:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).p(i15, unsafe.getLong(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 4:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).j(i15, unsafe.getInt(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 5:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).h(i15, unsafe.getLong(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 6:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).f(i15, unsafe.getInt(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 7:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                boolean z = cye.c.z(obj, j);
                                a aVar = (a) r0dVar.b;
                                aVar.o(i15 << 3);
                                aVar.c(z ? (byte) 1 : (byte) 0);
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 8:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                object = unsafe.getObject(obj, j);
                                if (object instanceof String) {
                                    ((a) r0dVar.b).l(i15, (String) object);
                                } else {
                                    ((a) r0dVar.b).e(i15, (eme) object);
                                }
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 9:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                r0dVar.d(i15, unsafe.getObject(obj, j), gteVar.w(i13));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 10:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).e(i15, (eme) unsafe.getObject(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 11:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).n(i15, unsafe.getInt(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 12:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).j(i15, unsafe.getInt(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 13:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).f(i15, unsafe.getInt(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 14:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                ((a) r0dVar.b).h(i15, unsafe.getLong(obj, j));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 15:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                int i20 = unsafe.getInt(obj, j);
                                ((a) r0dVar.b).n(i15, (i20 >> 31) ^ (i20 + i20));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 16:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                long j2 = unsafe.getLong(obj, j);
                                ((a) r0dVar.b).p(i15, (j2 >> 63) ^ (j2 + j2));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 17:
                            if (gteVar.l(obj, i13, i, i2, i3)) {
                                r0dVar.c(i15, unsafe.getObject(obj, j), gteVar.w(i13));
                            } else {
                                continue;
                                continue;
                            }
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 18:
                            wve.r(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 19:
                            wve.v(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 20:
                            wve.x(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 21:
                            wve.d(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                            wve.w(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                            wve.u(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                            wve.t(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                            wve.q(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                            i4 = iArr[i13];
                            list = (List) unsafe.getObject(obj, j);
                            vm6 vm6Var = wve.a;
                            if (list != null && !list.isEmpty()) {
                                r0dVar.getClass();
                                for (i5 = 0; i5 < list.size(); i5++) {
                                    ((a) r0dVar.b).l(i4, (String) list.get(i5));
                                }
                            }
                            break;
                        case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                            i6 = iArr[i13];
                            list2 = (List) unsafe.getObject(obj, j);
                            pveVarW = gteVar.w(i13);
                            vm6 vm6Var2 = wve.a;
                            if (list2 != null && !list2.isEmpty()) {
                                for (i7 = 0; i7 < list2.size(); i7++) {
                                    r0dVar.d(i6, list2.get(i7), pveVarW);
                                }
                            }
                            break;
                        case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                            i8 = iArr[i13];
                            list3 = (List) unsafe.getObject(obj, j);
                            vm6 vm6Var3 = wve.a;
                            if (list3 != null && !list3.isEmpty()) {
                                r0dVar.getClass();
                                for (i9 = 0; i9 < list3.size(); i9++) {
                                    ((a) r0dVar.b).e(i8, (eme) list3.get(i9));
                                }
                            }
                            break;
                        case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                            wve.c(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 30:
                            wve.s(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 31:
                            wve.y(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                            wve.z(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 33:
                            wve.a(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 34:
                            wve.b(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                            continue;
                            continue;
                            i13 += 3;
                            gteVar = this;
                            i14 = i2;
                            i12 = i;
                            entry = entry2;
                            break;
                        case 35:
                            wve.r(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 36:
                            wve.v(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 37:
                            wve.x(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 38:
                            wve.d(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 39:
                            wve.w(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 40:
                            wve.u(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 41:
                            wve.t(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 42:
                            wve.q(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 43:
                            wve.c(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 44:
                            wve.s(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 45:
                            wve.y(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 46:
                            wve.z(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 47:
                            wve.a(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 48:
                            wve.b(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                            break;
                        case 49:
                            i10 = iArr[i13];
                            list4 = (List) unsafe.getObject(obj, j);
                            pveVarW2 = gteVar.w(i13);
                            vm6 vm6Var4 = wve.a;
                            if (list4 != null && !list4.isEmpty()) {
                                for (i11 = 0; i11 < list4.size(); i11++) {
                                    r0dVar.c(i10, list4.get(i11), pveVarW2);
                                }
                            }
                            break;
                        case 50:
                            if (unsafe.getObject(obj, j) != null) {
                                int i21 = i13 / 3;
                                throw ch0.d(gteVar.b[i21 + i21]);
                            }
                            break;
                        case 51:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).h(i15, Double.doubleToRawLongBits(((Double) cye.g(obj, j)).doubleValue()));
                            }
                            break;
                        case 52:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).f(i15, Float.floatToRawIntBits(((Float) cye.g(obj, j)).floatValue()));
                            }
                            break;
                        case 53:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).p(i15, u(obj, j));
                            }
                            break;
                        case 54:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).p(i15, u(obj, j));
                            }
                            break;
                        case 55:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).j(i15, q(obj, j));
                            }
                            break;
                        case 56:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).h(i15, u(obj, j));
                            }
                            break;
                        case 57:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).f(i15, q(obj, j));
                            }
                            break;
                        case 58:
                            if (gteVar.n(i15, obj, i13)) {
                                boolean zBooleanValue = ((Boolean) cye.g(obj, j)).booleanValue();
                                a aVar2 = (a) r0dVar.b;
                                aVar2.o(i15 << 3);
                                aVar2.c(zBooleanValue ? (byte) 1 : (byte) 0);
                            }
                            break;
                        case 59:
                            if (gteVar.n(i15, obj, i13)) {
                                object2 = unsafe.getObject(obj, j);
                                if (object2 instanceof String) {
                                    ((a) r0dVar.b).l(i15, (String) object2);
                                } else {
                                    ((a) r0dVar.b).e(i15, (eme) object2);
                                }
                            }
                            break;
                        case 60:
                            if (gteVar.n(i15, obj, i13)) {
                                r0dVar.d(i15, unsafe.getObject(obj, j), gteVar.w(i13));
                            }
                            break;
                        case 61:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).e(i15, (eme) unsafe.getObject(obj, j));
                            }
                            break;
                        case 62:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).n(i15, q(obj, j));
                            }
                            break;
                        case 63:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).j(i15, q(obj, j));
                            }
                            break;
                        case 64:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).f(i15, q(obj, j));
                            }
                            break;
                        case 65:
                            if (gteVar.n(i15, obj, i13)) {
                                ((a) r0dVar.b).h(i15, u(obj, j));
                            }
                            break;
                        case 66:
                            if (gteVar.n(i15, obj, i13)) {
                                int iQ = q(obj, j);
                                ((a) r0dVar.b).n(i15, (iQ >> 31) ^ (iQ + iQ));
                            }
                            break;
                        case 67:
                            if (gteVar.n(i15, obj, i13)) {
                                long jU = u(obj, j);
                                ((a) r0dVar.b).p(i15, (jU >> 63) ^ (jU + jU));
                            }
                            break;
                        case 68:
                            if (gteVar.n(i15, obj, i13)) {
                                r0dVar.c(i15, unsafe.getObject(obj, j), gteVar.w(i13));
                            }
                            break;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                }
            }
            j = iT & 1048575;
            switch (iS) {
                case 0:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).h(i15, Double.doubleToRawLongBits(cye.c.k(obj, j)));
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 1:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).f(i15, Float.floatToRawIntBits(cye.c.m(obj, j)));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 2:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).p(i15, unsafe.getLong(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 3:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).p(i15, unsafe.getLong(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 4:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).j(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 5:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).h(i15, unsafe.getLong(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 6:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).f(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 7:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        boolean z2 = cye.c.z(obj, j);
                        a aVar3 = (a) r0dVar.b;
                        aVar3.o(i15 << 3);
                        aVar3.c(z2 ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 8:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((a) r0dVar.b).l(i15, (String) object);
                        } else {
                            ((a) r0dVar.b).e(i15, (eme) object);
                        }
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 9:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        r0dVar.d(i15, unsafe.getObject(obj, j), gteVar.w(i13));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 10:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).e(i15, (eme) unsafe.getObject(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 11:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).n(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 12:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).j(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 13:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).f(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 14:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        ((a) r0dVar.b).h(i15, unsafe.getLong(obj, j));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 15:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        int i22 = unsafe.getInt(obj, j);
                        ((a) r0dVar.b).n(i15, (i22 >> 31) ^ (i22 + i22));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 16:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        long j3 = unsafe.getLong(obj, j);
                        ((a) r0dVar.b).p(i15, (j3 >> 63) ^ (j3 + j3));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 17:
                    if (gteVar.l(obj, i13, i, i2, i3)) {
                        r0dVar.c(i15, unsafe.getObject(obj, j), gteVar.w(i13));
                    } else {
                        continue;
                        continue;
                    }
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 18:
                    wve.r(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 19:
                    wve.v(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 20:
                    wve.x(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 21:
                    wve.d(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    wve.w(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    wve.u(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    wve.t(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    wve.q(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    i4 = iArr[i13];
                    list = (List) unsafe.getObject(obj, j);
                    vm6 vm6Var5 = wve.a;
                    if (list != null) {
                        r0dVar.getClass();
                        while (i5 < list.size()) {
                            ((a) r0dVar.b).l(i4, (String) list.get(i5));
                        }
                    }
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    i6 = iArr[i13];
                    list2 = (List) unsafe.getObject(obj, j);
                    pveVarW = gteVar.w(i13);
                    vm6 vm6Var6 = wve.a;
                    if (list2 != null) {
                        while (i7 < list2.size()) {
                            r0dVar.d(i6, list2.get(i7), pveVarW);
                        }
                    }
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    i8 = iArr[i13];
                    list3 = (List) unsafe.getObject(obj, j);
                    vm6 vm6Var7 = wve.a;
                    if (list3 != null) {
                        r0dVar.getClass();
                        while (i9 < list3.size()) {
                            ((a) r0dVar.b).e(i8, (eme) list3.get(i9));
                        }
                    }
                    break;
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    wve.c(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 30:
                    wve.s(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 31:
                    wve.y(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    wve.z(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 33:
                    wve.a(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 34:
                    wve.b(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, false);
                    continue;
                    continue;
                    i13 += 3;
                    gteVar = this;
                    i14 = i2;
                    i12 = i;
                    entry = entry2;
                    break;
                case 35:
                    wve.r(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 36:
                    wve.v(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 37:
                    wve.x(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 38:
                    wve.d(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 39:
                    wve.w(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 40:
                    wve.u(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 41:
                    wve.t(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 42:
                    wve.q(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 43:
                    wve.c(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 44:
                    wve.s(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 45:
                    wve.y(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 46:
                    wve.z(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 47:
                    wve.a(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 48:
                    wve.b(iArr[i13], (List) unsafe.getObject(obj, j), r0dVar, true);
                    break;
                case 49:
                    i10 = iArr[i13];
                    list4 = (List) unsafe.getObject(obj, j);
                    pveVarW2 = gteVar.w(i13);
                    vm6 vm6Var8 = wve.a;
                    if (list4 != null) {
                        while (i11 < list4.size()) {
                            r0dVar.c(i10, list4.get(i11), pveVarW2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        int i23 = i13 / 3;
                        throw ch0.d(gteVar.b[i23 + i23]);
                    }
                    break;
                case 51:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).h(i15, Double.doubleToRawLongBits(((Double) cye.g(obj, j)).doubleValue()));
                    }
                    break;
                case 52:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).f(i15, Float.floatToRawIntBits(((Float) cye.g(obj, j)).floatValue()));
                    }
                    break;
                case 53:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).p(i15, u(obj, j));
                    }
                    break;
                case 54:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).p(i15, u(obj, j));
                    }
                    break;
                case 55:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).j(i15, q(obj, j));
                    }
                    break;
                case 56:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).h(i15, u(obj, j));
                    }
                    break;
                case 57:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).f(i15, q(obj, j));
                    }
                    break;
                case 58:
                    if (gteVar.n(i15, obj, i13)) {
                        boolean zBooleanValue2 = ((Boolean) cye.g(obj, j)).booleanValue();
                        a aVar4 = (a) r0dVar.b;
                        aVar4.o(i15 << 3);
                        aVar4.c(zBooleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 59:
                    if (gteVar.n(i15, obj, i13)) {
                        object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            ((a) r0dVar.b).l(i15, (String) object2);
                        } else {
                            ((a) r0dVar.b).e(i15, (eme) object2);
                        }
                    }
                    break;
                case 60:
                    if (gteVar.n(i15, obj, i13)) {
                        r0dVar.d(i15, unsafe.getObject(obj, j), gteVar.w(i13));
                    }
                    break;
                case 61:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).e(i15, (eme) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).n(i15, q(obj, j));
                    }
                    break;
                case 63:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).j(i15, q(obj, j));
                    }
                    break;
                case 64:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).f(i15, q(obj, j));
                    }
                    break;
                case 65:
                    if (gteVar.n(i15, obj, i13)) {
                        ((a) r0dVar.b).h(i15, u(obj, j));
                    }
                    break;
                case 66:
                    if (gteVar.n(i15, obj, i13)) {
                        int iQ2 = q(obj, j);
                        ((a) r0dVar.b).n(i15, (iQ2 >> 31) ^ (iQ2 + iQ2));
                    }
                    break;
                case 67:
                    if (gteVar.n(i15, obj, i13)) {
                        long jU2 = u(obj, j);
                        ((a) r0dVar.b).p(i15, (jU2 >> 63) ^ (jU2 + jU2));
                    }
                    break;
                case 68:
                    if (gteVar.n(i15, obj, i13)) {
                        r0dVar.c(i15, unsafe.getObject(obj, j), gteVar.w(i13));
                    }
                    break;
            }
            i13 += 3;
            gteVar = this;
            i14 = i2;
            i12 = i;
            entry = entry2;
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (k(i, obj2)) {
            long jT = t(i) & 1048575;
            Unsafe unsafe = m;
            Object object = unsafe.getObject(obj2, jT);
            if (object == null) {
                omc.g(this.a[i], obj2);
                return;
            }
            pve pveVarW = w(i);
            if (!k(i, obj)) {
                if (m(object)) {
                    Object objZze = pveVarW.zze();
                    pveVarW.zzg(objZze, object);
                    unsafe.putObject(obj, jT, objZze);
                } else {
                    unsafe.putObject(obj, jT, object);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jT);
            if (!m(object2)) {
                Object objZze2 = pveVarW.zze();
                pveVarW.zzg(objZze2, object2);
                unsafe.putObject(obj, jT, objZze2);
                object2 = objZze2;
            }
            pveVarW.zzg(object2, object);
        }
    }

    public final void h(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (n(i2, obj2, i)) {
            long jT = t(i) & 1048575;
            Unsafe unsafe = m;
            Object object = unsafe.getObject(obj2, jT);
            if (object == null) {
                omc.g(iArr[i], obj2);
                return;
            }
            pve pveVarW = w(i);
            if (!n(i2, obj, i)) {
                if (m(object)) {
                    Object objZze = pveVarW.zze();
                    pveVarW.zzg(objZze, object);
                    unsafe.putObject(obj, jT, objZze);
                } else {
                    unsafe.putObject(obj, jT, object);
                }
                cye.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, jT);
            if (!m(object2)) {
                Object objZze2 = pveVarW.zze();
                pveVarW.zzg(objZze2, object2);
                unsafe.putObject(obj, jT, objZze2);
                object2 = objZze2;
            }
            pveVarW.zzg(object2, object);
        }
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        cye.h(obj, j, (1 << (i2 >>> 20)) | cye.e(obj, j));
    }

    public final boolean j(gpe gpeVar, gpe gpeVar2, int i) {
        return k(i, gpeVar) == k(i, gpeVar2);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    public final boolean k(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & cye.e(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iT = t(i);
        long j2 = iT & 1048575;
        switch (s(iT)) {
            case 0:
                if (Double.doubleToRawLongBits(cye.c.k(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(cye.c.m(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (cye.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (cye.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (cye.e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (cye.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (cye.e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return cye.c.z(obj, j2);
            case 8:
                Object objG = cye.g(obj, j2);
                if (objG instanceof String) {
                    if (((String) objG).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objG instanceof eme)) {
                    g8a.b();
                    return false;
                }
                if (eme.b.equals(objG)) {
                    return false;
                }
                return true;
            case 9:
                if (cye.g(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                if (eme.b.equals(cye.g(obj, j2))) {
                    return false;
                }
                return true;
            case 11:
                if (cye.e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (cye.e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (cye.e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (cye.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (cye.e(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (cye.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (cye.g(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                g8a.b();
                return false;
        }
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return k(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean n(int i, Object obj, int i2) {
        return cye.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 38601. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int o(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, defpackage.tpa r41) {
        /*
            Method dump skipped, instruction units count: 3860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gte.o(java.lang.Object, byte[], int, int, int, tpa):int");
    }

    public final int r(int i, int i2) {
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

    public final int t(int i) {
        return this.a[i + 1];
    }

    public final zbd v(int i) {
        int i2 = i / 3;
        return (zbd) this.b[i2 + i2 + 1];
    }

    public final pve w(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        pve pveVar = (pve) objArr[i3];
        if (pveVar != null) {
            return pveVar;
        }
        pve pveVarA = wte.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = pveVarA;
        return pveVarA;
    }

    public final Object x(int i, Object obj) {
        pve pveVarW = w(i);
        int iT = t(i) & 1048575;
        if (!k(i, obj)) {
            return pveVarW.zze();
        }
        Object object = m.getObject(obj, iT);
        if (m(object)) {
            return object;
        }
        Object objZze = pveVarW.zze();
        if (object != null) {
            pveVarW.zzg(objZze, object);
        }
        return objZze;
    }

    public final Object y(int i, Object obj, int i2) {
        pve pveVarW = w(i2);
        if (!n(i, obj, i2)) {
            return pveVarW.zze();
        }
        Object object = m.getObject(obj, t(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        Object objZze = pveVarW.zze();
        if (object != null) {
            pveVarW.zzg(objZze, object);
        }
        return objZze;
    }

    @Override // defpackage.pve
    public final Object zze() {
        return (gpe) ((gpe) this.e).l(4, null);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080 A[SYNTHETIC] */
    @Override // defpackage.pve
    public final void zzf(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof gpe) {
            gpe gpeVar = (gpe) obj;
            gpeVar.h();
            gpeVar.zza = 0;
            gpeVar.f();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.j.getClass();
                lxe lxeVar = ((gpe) obj).zzc;
                if (lxeVar.e) {
                    lxeVar.e = false;
                }
                if (this.f) {
                    this.k.getClass();
                    ((voe) obj).zzb.d();
                    return;
                }
                return;
            }
            int iT = t(i);
            int i2 = 1048575 & iT;
            int iS = s(iT);
            long j = i2;
            Unsafe unsafe = m;
            if (iS != 9) {
                if (iS != 60 && iS != 68) {
                    switch (iS) {
                        case 17:
                            if (k(i, obj)) {
                                w(i).zzf(unsafe.getObject(obj, j));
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
                            pie pieVar = (pie) ((ype) cye.g(obj, j));
                            if (pieVar.a) {
                                pieVar.a = false;
                            }
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((gse) object).a = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (n(iArr[i], obj, i)) {
                    w(i).zzf(unsafe.getObject(obj, j));
                }
            } else if (k(i, obj)) {
                w(i).zzf(unsafe.getObject(obj, j));
            }
            i += 3;
        }
    }

    @Override // defpackage.pve
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (!m(obj)) {
            oq3.n("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                Object obj4 = obj;
                wve.p(obj4, obj2);
                if (this.f) {
                    wve.o(obj4, obj2);
                    return;
                }
                return;
            }
            int iT = t(i);
            int i2 = iT & 1048575;
            int iS = s(iT);
            int i3 = iArr[i];
            long j = i2;
            switch (iS) {
                case 0:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        fjc fjcVar = cye.c;
                        fjcVar.u(obj3, j, fjcVar.k(obj2, j));
                        i(i, obj3);
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 1:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        fjc fjcVar2 = cye.c;
                        fjcVar2.x(obj3, j, fjcVar2.m(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 2:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.c.b.putLong(obj3, j, cye.f(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 3:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.c.b.putLong(obj3, j, cye.f(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 4:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.h(obj3, j, cye.e(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 5:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.c.b.putLong(obj3, j, cye.f(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 6:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.h(obj3, j, cye.e(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 7:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        fjc fjcVar3 = cye.c;
                        fjcVar3.p(obj3, j, fjcVar3.z(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 8:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.i(obj3, j, cye.g(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 9:
                    obj3 = obj;
                    g(i, obj3, obj2);
                    continue;
                    i += 3;
                    obj = obj3;
                    break;
                case 10:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.i(obj3, j, cye.g(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 11:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.h(obj3, j, cye.e(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 12:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.h(obj3, j, cye.e(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 13:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.h(obj3, j, cye.e(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 14:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.c.b.putLong(obj3, j, cye.f(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 15:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        cye.h(obj3, j, cye.e(obj2, j));
                        i(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 16:
                    if (k(i, obj2)) {
                        obj3 = obj;
                        cye.c.b.putLong(obj3, j, cye.f(obj2, j));
                        i(i, obj3);
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 17:
                    g(i, obj, obj2);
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
                    ype ypeVarZzd = (ype) cye.g(obj, j);
                    ype ypeVar = (ype) cye.g(obj2, j);
                    int size = ypeVarZzd.size();
                    int size2 = ypeVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!((pie) ypeVarZzd).a) {
                            ypeVarZzd = ypeVarZzd.zzd(size2 + size);
                        }
                        ypeVarZzd.addAll(ypeVar);
                    }
                    if (size > 0) {
                        ypeVar = ypeVarZzd;
                    }
                    cye.i(obj, j, ypeVar);
                    break;
                case 50:
                    vm6 vm6Var = wve.a;
                    cye.i(obj, j, qu6.o(cye.g(obj, j), cye.g(obj2, j)));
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
                    if (n(i3, obj2, i)) {
                        cye.i(obj, j, cye.g(obj2, j));
                        cye.h(obj, iArr[i + 2] & 1048575, i3);
                    }
                    break;
                case 60:
                    h(i, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (n(i3, obj2, i)) {
                        cye.i(obj, j, cye.g(obj2, j));
                        cye.h(obj, iArr[i + 2] & 1048575, i3);
                    }
                    break;
                case 68:
                    h(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }
}
