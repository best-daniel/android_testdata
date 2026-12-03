package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzm;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxv;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxx;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxy;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxz;
import com.google.android.gms.internal.mlkit_vision_barcode.zzya;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyu;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaLink;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class btf implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i;
        int iW = 0;
        String strI = null;
        String strI2 = null;
        StreetViewPanoramaLink[] streetViewPanoramaLinkArr = null;
        String strI3 = null;
        String strI4 = null;
        String strI5 = null;
        String strI6 = null;
        switch (this.a) {
            case 0:
                int iD = dmd.D(parcel);
                String strI7 = null;
                String strI8 = null;
                String strI9 = null;
                String strI10 = null;
                String strI11 = null;
                String strI12 = null;
                String strI13 = null;
                String strI14 = null;
                String strI15 = null;
                String strI16 = null;
                String strI17 = null;
                String strI18 = null;
                String strI19 = null;
                String strI20 = null;
                while (parcel.dataPosition() < iD) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 1:
                            strI7 = dmd.i(parcel, i2);
                            break;
                        case 2:
                            strI8 = dmd.i(parcel, i2);
                            break;
                        case 3:
                            strI9 = dmd.i(parcel, i2);
                            break;
                        case 4:
                            strI10 = dmd.i(parcel, i2);
                            break;
                        case 5:
                            strI11 = dmd.i(parcel, i2);
                            break;
                        case 6:
                            strI12 = dmd.i(parcel, i2);
                            break;
                        case 7:
                            strI13 = dmd.i(parcel, i2);
                            break;
                        case '\b':
                            strI14 = dmd.i(parcel, i2);
                            break;
                        case '\t':
                            strI15 = dmd.i(parcel, i2);
                            break;
                        case '\n':
                            strI16 = dmd.i(parcel, i2);
                            break;
                        case 11:
                            strI17 = dmd.i(parcel, i2);
                            break;
                        case '\f':
                            strI18 = dmd.i(parcel, i2);
                            break;
                        case '\r':
                            strI19 = dmd.i(parcel, i2);
                            break;
                        case 14:
                            strI20 = dmd.i(parcel, i2);
                            break;
                        default:
                            dmd.B(parcel, i2);
                            break;
                    }
                }
                dmd.n(parcel, iD);
                return new zzxt(strI7, strI8, strI9, strI10, strI11, strI12, strI13, strI14, strI15, strI16, strI17, strI18, strI19, strI20);
            case 1:
                int iD2 = dmd.D(parcel);
                String strI21 = null;
                String strI22 = null;
                while (parcel.dataPosition() < iD2) {
                    int i3 = parcel.readInt();
                    char c = (char) i3;
                    if (c == 1) {
                        iW = dmd.w(parcel, i3);
                    } else if (c == 2) {
                        strI = dmd.i(parcel, i3);
                    } else if (c == 3) {
                        strI21 = dmd.i(parcel, i3);
                    } else if (c != 4) {
                        dmd.B(parcel, i3);
                    } else {
                        strI22 = dmd.i(parcel, i3);
                    }
                }
                dmd.n(parcel, iD2);
                return new zzxu(iW, strI, strI21, strI22);
            case 2:
                int iD3 = dmd.D(parcel);
                double dR = 0.0d;
                double dR2 = 0.0d;
                while (parcel.dataPosition() < iD3) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 1) {
                        dR = dmd.r(parcel, i4);
                    } else if (c2 != 2) {
                        dmd.B(parcel, i4);
                    } else {
                        dR2 = dmd.r(parcel, i4);
                    }
                }
                dmd.n(parcel, iD3);
                return new zzxv(dR, dR2);
            case 3:
                int iD4 = dmd.D(parcel);
                String strI23 = null;
                String strI24 = null;
                String strI25 = null;
                String strI26 = null;
                String strI27 = null;
                String strI28 = null;
                String strI29 = null;
                while (parcel.dataPosition() < iD4) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 1:
                            strI23 = dmd.i(parcel, i5);
                            break;
                        case 2:
                            strI24 = dmd.i(parcel, i5);
                            break;
                        case 3:
                            strI25 = dmd.i(parcel, i5);
                            break;
                        case 4:
                            strI26 = dmd.i(parcel, i5);
                            break;
                        case 5:
                            strI27 = dmd.i(parcel, i5);
                            break;
                        case 6:
                            strI28 = dmd.i(parcel, i5);
                            break;
                        case 7:
                            strI29 = dmd.i(parcel, i5);
                            break;
                        default:
                            dmd.B(parcel, i5);
                            break;
                    }
                }
                dmd.n(parcel, iD4);
                return new zzxw(strI23, strI24, strI25, strI26, strI27, strI28, strI29);
            case 4:
                int iD5 = dmd.D(parcel);
                while (parcel.dataPosition() < iD5) {
                    int i6 = parcel.readInt();
                    char c3 = (char) i6;
                    if (c3 == 1) {
                        iW = dmd.w(parcel, i6);
                    } else if (c3 != 2) {
                        dmd.B(parcel, i6);
                    } else {
                        strI6 = dmd.i(parcel, i6);
                    }
                }
                dmd.n(parcel, iD5);
                return new zzxx(iW, strI6);
            case 5:
                int iD6 = dmd.D(parcel);
                String strI30 = null;
                while (parcel.dataPosition() < iD6) {
                    int i7 = parcel.readInt();
                    char c4 = (char) i7;
                    if (c4 == 1) {
                        strI5 = dmd.i(parcel, i7);
                    } else if (c4 != 2) {
                        dmd.B(parcel, i7);
                    } else {
                        strI30 = dmd.i(parcel, i7);
                    }
                }
                dmd.n(parcel, iD6);
                return new zzxy(strI5, strI30);
            case 6:
                int iD7 = dmd.D(parcel);
                String strI31 = null;
                while (parcel.dataPosition() < iD7) {
                    int i8 = parcel.readInt();
                    char c5 = (char) i8;
                    if (c5 == 1) {
                        strI4 = dmd.i(parcel, i8);
                    } else if (c5 != 2) {
                        dmd.B(parcel, i8);
                    } else {
                        strI31 = dmd.i(parcel, i8);
                    }
                }
                dmd.n(parcel, iD7);
                return new zzxz(strI4, strI31);
            case 7:
                int iD8 = dmd.D(parcel);
                String strI32 = null;
                while (parcel.dataPosition() < iD8) {
                    int i9 = parcel.readInt();
                    char c6 = (char) i9;
                    if (c6 == 1) {
                        strI3 = dmd.i(parcel, i9);
                    } else if (c6 == 2) {
                        strI32 = dmd.i(parcel, i9);
                    } else if (c6 != 3) {
                        dmd.B(parcel, i9);
                    } else {
                        iW = dmd.w(parcel, i9);
                    }
                }
                dmd.n(parcel, iD8);
                return new zzya(strI3, strI32, iW);
            case 8:
                int iD9 = dmd.D(parcel);
                long jY = 0;
                int iW2 = 0;
                int iW3 = 0;
                int iW4 = 0;
                int iW5 = 0;
                while (true) {
                    long j = jY;
                    while (true) {
                        if (parcel.dataPosition() >= iD9) {
                            dmd.n(parcel, iD9);
                            return new zzyu(iW2, iW3, iW4, iW5, j);
                        }
                        i = parcel.readInt();
                        char c7 = (char) i;
                        if (c7 == 1) {
                            iW2 = dmd.w(parcel, i);
                        } else if (c7 == 2) {
                            iW3 = dmd.w(parcel, i);
                        } else if (c7 == 3) {
                            iW4 = dmd.w(parcel, i);
                        } else if (c7 == 4) {
                            iW5 = dmd.w(parcel, i);
                        } else if (c7 != 5) {
                            dmd.B(parcel, i);
                        }
                    }
                    jY = dmd.y(parcel, i);
                }
                break;
            case 9:
                int iD10 = dmd.D(parcel);
                LatLng latLng = null;
                String strI33 = null;
                while (parcel.dataPosition() < iD10) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 2) {
                        streetViewPanoramaLinkArr = (StreetViewPanoramaLink[]) dmd.l(parcel, i10, StreetViewPanoramaLink.CREATOR);
                    } else if (c8 == 3) {
                        latLng = (LatLng) dmd.h(parcel, i10, LatLng.CREATOR);
                    } else if (c8 != 4) {
                        dmd.B(parcel, i10);
                    } else {
                        strI33 = dmd.i(parcel, i10);
                    }
                }
                dmd.n(parcel, iD10);
                return new StreetViewPanoramaLocation(streetViewPanoramaLinkArr, latLng, strI33);
            case 10:
                int iD11 = dmd.D(parcel);
                String strI34 = null;
                String strI35 = null;
                String strI36 = null;
                String strI37 = null;
                String strI38 = null;
                String strI39 = null;
                String strI40 = null;
                String strI41 = null;
                String strI42 = null;
                String strI43 = null;
                String strI44 = null;
                String strI45 = null;
                String strI46 = null;
                while (parcel.dataPosition() < iD11) {
                    int i11 = parcel.readInt();
                    String str = strI45;
                    switch ((char) i11) {
                        case 2:
                            strI2 = dmd.i(parcel, i11);
                            break;
                        case 3:
                            strI34 = dmd.i(parcel, i11);
                            break;
                        case 4:
                            strI35 = dmd.i(parcel, i11);
                            break;
                        case 5:
                            strI36 = dmd.i(parcel, i11);
                            break;
                        case 6:
                            strI37 = dmd.i(parcel, i11);
                            break;
                        case 7:
                            strI38 = dmd.i(parcel, i11);
                            break;
                        case '\b':
                            strI39 = dmd.i(parcel, i11);
                            break;
                        case '\t':
                            strI40 = dmd.i(parcel, i11);
                            break;
                        case '\n':
                            strI41 = dmd.i(parcel, i11);
                            break;
                        case 11:
                            strI42 = dmd.i(parcel, i11);
                            break;
                        case '\f':
                            strI43 = dmd.i(parcel, i11);
                            break;
                        case '\r':
                            strI44 = dmd.i(parcel, i11);
                            break;
                        case 14:
                            strI45 = dmd.i(parcel, i11);
                            continue;
                        case 15:
                            strI46 = dmd.i(parcel, i11);
                            break;
                        default:
                            dmd.B(parcel, i11);
                            break;
                    }
                    strI45 = str;
                }
                dmd.n(parcel, iD11);
                zzm zzmVar = new zzm();
                zzmVar.a = strI2;
                zzmVar.b = strI34;
                zzmVar.c = strI35;
                zzmVar.d = strI36;
                zzmVar.e = strI37;
                zzmVar.f = strI38;
                zzmVar.g = strI39;
                zzmVar.X = strI40;
                zzmVar.Y = strI41;
                zzmVar.Z = strI42;
                zzmVar.y1 = strI43;
                zzmVar.z1 = strI44;
                zzmVar.A1 = strI45;
                zzmVar.B1 = strI46;
                return zzmVar;
            default:
                int iD12 = dmd.D(parcel);
                int iW6 = 0;
                boolean zP = false;
                zzd zzdVar = null;
                long jY2 = Long.MAX_VALUE;
                while (parcel.dataPosition() < iD12) {
                    int i12 = parcel.readInt();
                    char c9 = (char) i12;
                    if (c9 == 1) {
                        jY2 = dmd.y(parcel, i12);
                    } else if (c9 == 2) {
                        iW6 = dmd.w(parcel, i12);
                    } else if (c9 == 3) {
                        zP = dmd.p(parcel, i12);
                    } else if (c9 != 5) {
                        dmd.B(parcel, i12);
                    } else {
                        zzdVar = (zzd) dmd.h(parcel, i12, zzd.CREATOR);
                    }
                }
                dmd.n(parcel, iD12);
                return new LastLocationRequest(jY2, iW6, zP, zzdVar);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zzxt[i];
            case 1:
                return new zzxu[i];
            case 2:
                return new zzxv[i];
            case 3:
                return new zzxw[i];
            case 4:
                return new zzxx[i];
            case 5:
                return new zzxy[i];
            case 6:
                return new zzxz[i];
            case 7:
                return new zzya[i];
            case 8:
                return new zzyu[i];
            case 9:
                return new StreetViewPanoramaLocation[i];
            case 10:
                return new zzm[i];
            default:
                return new LastLocationRequest[i];
        }
    }
}
