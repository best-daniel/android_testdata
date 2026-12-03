package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import defpackage.bp6;
import defpackage.brf;
import defpackage.dmd;
import defpackage.g8a;
import defpackage.hh3;
import defpackage.m7d;
import defpackage.oq3;
import defpackage.paf;
import defpackage.px3;
import defpackage.tmd;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new m7d(16);
    public final int a;
    public final Parcel b;
    public final zan c;
    public final String d;

    public SafeParcelResponse(int i, Parcel parcel, zan zanVar) {
        this.a = i;
        brf.h(parcel);
        this.b = parcel;
        this.c = zanVar;
        this.d = zanVar == null ? null : zanVar.c;
    }

    public static void j(StringBuilder sb, Map map, Parcel parcel) {
        BigInteger bigInteger;
        Parcel parcelObtain;
        BigInteger[] bigIntegerArr;
        long[] jArrCreateLongArray;
        double[] dArrCreateDoubleArray;
        BigDecimal[] bigDecimalArr;
        boolean[] zArrCreateBooleanArray;
        Parcel[] parcelArr;
        BigInteger bigInteger2;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse$Field) entry.getValue()).g, entry);
        }
        sb.append('{');
        int iD = dmd.D(parcel);
        boolean z = false;
        while (parcel.dataPosition() < iD) {
            int i = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) i);
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse$Field fastJsonResponse$Field = (FastJsonResponse$Field) entry2.getValue();
                hh3.A(sb, "\"", str, "\":");
                StringToIntConverter stringToIntConverter = fastJsonResponse$Field.y1;
                String str2 = fastJsonResponse$Field.Y;
                int i2 = fastJsonResponse$Field.d;
                if (stringToIntConverter != null) {
                    switch (i2) {
                        case 0:
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, Integer.valueOf(dmd.w(parcel, i))));
                            break;
                        case 1:
                            int iA = dmd.A(parcel, i);
                            int iDataPosition = parcel.dataPosition();
                            if (iA == 0) {
                                bigInteger2 = null;
                            } else {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition + iA);
                                bigInteger2 = new BigInteger(bArrCreateByteArray);
                            }
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, bigInteger2));
                            break;
                        case 2:
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, Long.valueOf(dmd.y(parcel, i))));
                            break;
                        case 3:
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, Float.valueOf(dmd.t(parcel, i))));
                            break;
                        case 4:
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, Double.valueOf(dmd.r(parcel, i))));
                            break;
                        case 5:
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, dmd.c(parcel, i)));
                            break;
                        case 6:
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, Boolean.valueOf(dmd.p(parcel, i))));
                            break;
                        case 7:
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, dmd.i(parcel, i)));
                            break;
                        case 8:
                        case 9:
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, dmd.e(parcel, i)));
                            break;
                        case 10:
                            Bundle bundleD = dmd.d(parcel, i);
                            HashMap map2 = new HashMap();
                            for (String str3 : bundleD.keySet()) {
                                String string = bundleD.getString(str3);
                                brf.h(string);
                                map2.put(str3, string);
                            }
                            l(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.f(fastJsonResponse$Field, map2));
                            break;
                        case 11:
                            oq3.n("Method does not accept concrete type.");
                            return;
                        default:
                            oq3.n(px3.g(i2, "Unknown field out type = ", new StringBuilder(String.valueOf(i2).length() + 25)));
                            return;
                    }
                } else if (fastJsonResponse$Field.e) {
                    sb.append("[");
                    switch (i2) {
                        case 0:
                            int[] iArrG = dmd.g(parcel, i);
                            int length = iArrG.length;
                            for (int i3 = 0; i3 < length; i3++) {
                                if (i3 != 0) {
                                    sb.append(",");
                                }
                                sb.append(iArrG[i3]);
                            }
                            break;
                        case 1:
                            int iA2 = dmd.A(parcel, i);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iA2 == 0) {
                                bigIntegerArr = null;
                            } else {
                                int i4 = parcel.readInt();
                                bigIntegerArr = new BigInteger[i4];
                                for (int i5 = 0; i5 < i4; i5++) {
                                    bigIntegerArr[i5] = new BigInteger(parcel.createByteArray());
                                }
                                parcel.setDataPosition(iDataPosition2 + iA2);
                            }
                            int length2 = bigIntegerArr.length;
                            for (int i6 = 0; i6 < length2; i6++) {
                                if (i6 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigIntegerArr[i6]);
                            }
                            break;
                        case 2:
                            int iA3 = dmd.A(parcel, i);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iA3 == 0) {
                                jArrCreateLongArray = null;
                            } else {
                                jArrCreateLongArray = parcel.createLongArray();
                                parcel.setDataPosition(iDataPosition3 + iA3);
                            }
                            int length3 = jArrCreateLongArray.length;
                            for (int i7 = 0; i7 < length3; i7++) {
                                if (i7 != 0) {
                                    sb.append(",");
                                }
                                sb.append(jArrCreateLongArray[i7]);
                            }
                            break;
                        case 3:
                            float[] fArrF = dmd.f(parcel, i);
                            int length4 = fArrF.length;
                            for (int i8 = 0; i8 < length4; i8++) {
                                if (i8 != 0) {
                                    sb.append(",");
                                }
                                sb.append(fArrF[i8]);
                            }
                            break;
                        case 4:
                            int iA4 = dmd.A(parcel, i);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iA4 == 0) {
                                dArrCreateDoubleArray = null;
                            } else {
                                dArrCreateDoubleArray = parcel.createDoubleArray();
                                parcel.setDataPosition(iDataPosition4 + iA4);
                            }
                            int length5 = dArrCreateDoubleArray.length;
                            for (int i9 = 0; i9 < length5; i9++) {
                                if (i9 != 0) {
                                    sb.append(",");
                                }
                                sb.append(dArrCreateDoubleArray[i9]);
                            }
                            break;
                        case 5:
                            int iA5 = dmd.A(parcel, i);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iA5 == 0) {
                                bigDecimalArr = null;
                            } else {
                                int i10 = parcel.readInt();
                                bigDecimalArr = new BigDecimal[i10];
                                for (int i11 = 0; i11 < i10; i11++) {
                                    bigDecimalArr[i11] = new BigDecimal(new BigInteger(parcel.createByteArray()), parcel.readInt());
                                }
                                parcel.setDataPosition(iDataPosition5 + iA5);
                            }
                            int length6 = bigDecimalArr.length;
                            for (int i12 = 0; i12 < length6; i12++) {
                                if (i12 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigDecimalArr[i12]);
                            }
                            break;
                        case 6:
                            int iA6 = dmd.A(parcel, i);
                            int iDataPosition6 = parcel.dataPosition();
                            if (iA6 == 0) {
                                zArrCreateBooleanArray = null;
                            } else {
                                zArrCreateBooleanArray = parcel.createBooleanArray();
                                parcel.setDataPosition(iDataPosition6 + iA6);
                            }
                            int length7 = zArrCreateBooleanArray.length;
                            for (int i13 = 0; i13 < length7; i13++) {
                                if (i13 != 0) {
                                    sb.append(",");
                                }
                                sb.append(zArrCreateBooleanArray[i13]);
                            }
                            break;
                        case 7:
                            String[] strArrJ = dmd.j(parcel, i);
                            int length8 = strArrJ.length;
                            for (int i14 = 0; i14 < length8; i14++) {
                                if (i14 != 0) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(strArrJ[i14]);
                                sb.append("\"");
                            }
                            break;
                        case 8:
                        case 9:
                        case 10:
                            g8a.r("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            return;
                        case 11:
                            int iA7 = dmd.A(parcel, i);
                            int iDataPosition7 = parcel.dataPosition();
                            if (iA7 == 0) {
                                parcelArr = null;
                            } else {
                                int i15 = parcel.readInt();
                                Parcel[] parcelArr2 = new Parcel[i15];
                                for (int i16 = 0; i16 < i15; i16++) {
                                    int i17 = parcel.readInt();
                                    if (i17 != 0) {
                                        int iDataPosition8 = parcel.dataPosition();
                                        Parcel parcelObtain2 = Parcel.obtain();
                                        parcelObtain2.appendFrom(parcel, iDataPosition8, i17);
                                        parcelArr2[i16] = parcelObtain2;
                                        parcel.setDataPosition(iDataPosition8 + i17);
                                    } else {
                                        parcelArr2[i16] = null;
                                    }
                                }
                                parcel.setDataPosition(iDataPosition7 + iA7);
                                parcelArr = parcelArr2;
                            }
                            int length9 = parcelArr.length;
                            for (int i18 = 0; i18 < length9; i18++) {
                                if (i18 > 0) {
                                    sb.append(",");
                                }
                                parcelArr[i18].setDataPosition(0);
                                brf.h(str2);
                                brf.h(fastJsonResponse$Field.Z);
                                Map map3 = (Map) fastJsonResponse$Field.Z.b.get(str2);
                                brf.h(map3);
                                j(sb, map3, parcelArr[i18]);
                            }
                            break;
                        default:
                            oq3.j("Unknown field type out.");
                            return;
                    }
                    sb.append("]");
                } else {
                    switch (i2) {
                        case 0:
                            sb.append(dmd.w(parcel, i));
                            break;
                        case 1:
                            int iA8 = dmd.A(parcel, i);
                            int iDataPosition9 = parcel.dataPosition();
                            if (iA8 == 0) {
                                bigInteger = null;
                            } else {
                                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition9 + iA8);
                                bigInteger = new BigInteger(bArrCreateByteArray2);
                            }
                            sb.append(bigInteger);
                            break;
                        case 2:
                            sb.append(dmd.y(parcel, i));
                            break;
                        case 3:
                            sb.append(dmd.t(parcel, i));
                            break;
                        case 4:
                            sb.append(dmd.r(parcel, i));
                            break;
                        case 5:
                            sb.append(dmd.c(parcel, i));
                            break;
                        case 6:
                            sb.append(dmd.p(parcel, i));
                            break;
                        case 7:
                            String strI = dmd.i(parcel, i);
                            sb.append("\"");
                            sb.append(bp6.a(strI));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] bArrE = dmd.e(parcel, i);
                            sb.append("\"");
                            sb.append(bArrE == null ? null : Base64.encodeToString(bArrE, 0));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] bArrE2 = dmd.e(parcel, i);
                            sb.append("\"");
                            sb.append(bArrE2 == null ? null : Base64.encodeToString(bArrE2, 10));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle bundleD2 = dmd.d(parcel, i);
                            Set<String> setKeySet = bundleD2.keySet();
                            sb.append("{");
                            boolean z2 = true;
                            for (String str4 : setKeySet) {
                                if (!z2) {
                                    sb.append(",");
                                }
                                hh3.A(sb, "\"", str4, "\":\"");
                                sb.append(bp6.a(bundleD2.getString(str4)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            int iA9 = dmd.A(parcel, i);
                            int iDataPosition10 = parcel.dataPosition();
                            if (iA9 == 0) {
                                parcelObtain = null;
                            } else {
                                parcelObtain = Parcel.obtain();
                                parcelObtain.appendFrom(parcel, iDataPosition10, iA9);
                                parcel.setDataPosition(iDataPosition10 + iA9);
                            }
                            parcelObtain.setDataPosition(0);
                            brf.h(str2);
                            brf.h(fastJsonResponse$Field.Z);
                            Map map4 = (Map) fastJsonResponse$Field.Z.b.get(str2);
                            brf.h(map4);
                            j(sb, map4, parcelObtain);
                            break;
                        default:
                            oq3.j("Unknown field type out");
                            return;
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() != iD) {
            throw new SafeParcelReader$ParseException(px3.g(iD, "Overread allowed size end=", new StringBuilder(String.valueOf(iD).length() + 26)), parcel);
        }
        sb.append('}');
    }

    public static final void k(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                break;
            case 7:
                sb.append("\"");
                brf.h(obj);
                sb.append(bp6.a(obj.toString()));
                sb.append("\"");
                break;
            case 8:
                sb.append("\"");
                byte[] bArr = (byte[]) obj;
                sb.append(bArr != null ? Base64.encodeToString(bArr, 0) : null);
                sb.append("\"");
                break;
            case 9:
                sb.append("\"");
                byte[] bArr2 = (byte[]) obj;
                sb.append(bArr2 != null ? Base64.encodeToString(bArr2, 10) : null);
                sb.append("\"");
                break;
            case 10:
                brf.h(obj);
                paf.h(sb, (HashMap) obj);
                break;
            case 11:
                oq3.n("Method does not accept concrete type.");
                break;
            default:
                oq3.n(px3.g(i, "Unknown type = ", new StringBuilder(String.valueOf(i).length() + 15)));
                break;
        }
    }

    public static final void l(StringBuilder sb, FastJsonResponse$Field fastJsonResponse$Field, Object obj) {
        boolean z = fastJsonResponse$Field.c;
        int i = fastJsonResponse$Field.b;
        if (!z) {
            k(sb, i, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != 0) {
                sb.append(",");
            }
            k(sb, i, arrayList.get(i2));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Map a() {
        zan zanVar = this.c;
        if (zanVar == null) {
            return null;
        }
        String str = this.d;
        brf.h(str);
        return (Map) zanVar.b.get(str);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Object c() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final boolean e() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final String toString() {
        zan zanVar = this.c;
        brf.i(zanVar, "Cannot convert to JSON on client side.");
        Parcel parcel = this.b;
        parcel.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        String str = this.d;
        brf.h(str);
        Map map = (Map) zanVar.b.get(str);
        brf.h(map);
        j(sb, map, parcel);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        Parcel parcel2 = this.b;
        if (parcel2 != null) {
            int iS2 = tmd.s(parcel, 2);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            tmd.t(parcel, iS2);
        }
        tmd.k(parcel, 3, this.c, i, false);
        tmd.t(parcel, iS);
    }
}
