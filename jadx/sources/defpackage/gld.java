package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.graphics.Point;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.auth.blockstore.DeleteBytesRequest;
import com.google.android.gms.cloudmessaging.zzd;
import com.google.android.gms.common.Feature;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension;
import com.google.android.gms.fido.fido2.api.common.UserVerificationRequirement;
import com.google.android.gms.fido.fido2.api.common.UvmEntries;
import com.google.android.gms.fido.fido2.api.common.UvmEntry;
import com.google.android.gms.fido.fido2.api.common.zzaw;
import com.google.android.gms.fido.fido2.api.common.zzbc;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;
import com.google.android.gms.internal.auth.zzax;
import com.google.android.gms.internal.auth.zzaz;
import com.google.android.gms.internal.auth.zzbb;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzam;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzao;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzap;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaq;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzar;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzas;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzau;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzav;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzay;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzba;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbe;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbr;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbt;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbv;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.recaptchabase.ExecuteRequest;
import com.google.android.libraries.places.widget.zzbf;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gld implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ gld(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iW = 0;
        int iW2 = 0;
        int iW3 = 0;
        boolean zP = false;
        int iW4 = 0;
        boolean zP2 = false;
        boolean zP3 = false;
        int iW5 = 0;
        int iW6 = 0;
        String strI = null;
        String strI2 = null;
        zzbr zzbrVar = null;
        zzbt zzbtVar = null;
        ArrayList arrayListM = null;
        String strI3 = null;
        String strI4 = null;
        ArrayList arrayListK = null;
        String strI5 = null;
        String strI6 = null;
        String strI7 = null;
        String strI8 = null;
        String strI9 = null;
        switch (this.a) {
            case 0:
                int iD = dmd.D(parcel);
                while (parcel.dataPosition() < iD) {
                    int i = parcel.readInt();
                    if (((char) i) != 1) {
                        dmd.B(parcel, i);
                    } else {
                        strI = dmd.i(parcel, i);
                    }
                }
                dmd.n(parcel, iD);
                return new zzaw(strI);
            case 1:
                int iD2 = dmd.D(parcel);
                while (parcel.dataPosition() < iD2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        dmd.w(parcel, i2);
                    } else if (c != 2) {
                        dmd.B(parcel, i2);
                    } else {
                        strI9 = dmd.i(parcel, i2);
                    }
                }
                dmd.n(parcel, iD2);
                return new zzax(strI9);
            case 2:
                int iD3 = dmd.D(parcel);
                int iW7 = 0;
                int iW8 = 0;
                String strI10 = null;
                String strI11 = null;
                byte[] bArrE = null;
                Point[] pointArr = null;
                zzar zzarVar = null;
                zzau zzauVar = null;
                zzav zzavVar = null;
                com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzax zzaxVar = null;
                com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw zzawVar = null;
                zzas zzasVar = null;
                zzao zzaoVar = null;
                zzap zzapVar = null;
                zzaq zzaqVar = null;
                while (parcel.dataPosition() < iD3) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 1:
                            iW7 = dmd.w(parcel, i3);
                            break;
                        case 2:
                            strI10 = dmd.i(parcel, i3);
                            break;
                        case 3:
                            strI11 = dmd.i(parcel, i3);
                            break;
                        case 4:
                            bArrE = dmd.e(parcel, i3);
                            break;
                        case 5:
                            pointArr = (Point[]) dmd.l(parcel, i3, Point.CREATOR);
                            break;
                        case 6:
                            iW8 = dmd.w(parcel, i3);
                            break;
                        case 7:
                            zzarVar = (zzar) dmd.h(parcel, i3, zzar.CREATOR);
                            break;
                        case '\b':
                            zzauVar = (zzau) dmd.h(parcel, i3, zzau.CREATOR);
                            break;
                        case '\t':
                            zzavVar = (zzav) dmd.h(parcel, i3, zzav.CREATOR);
                            break;
                        case '\n':
                            zzaxVar = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzax) dmd.h(parcel, i3, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzax.CREATOR);
                            break;
                        case 11:
                            zzawVar = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw) dmd.h(parcel, i3, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw.CREATOR);
                            break;
                        case '\f':
                            zzasVar = (zzas) dmd.h(parcel, i3, zzas.CREATOR);
                            break;
                        case '\r':
                            zzaoVar = (zzao) dmd.h(parcel, i3, zzao.CREATOR);
                            break;
                        case 14:
                            zzapVar = (zzap) dmd.h(parcel, i3, zzap.CREATOR);
                            break;
                        case 15:
                            zzaqVar = (zzaq) dmd.h(parcel, i3, zzaq.CREATOR);
                            break;
                        default:
                            dmd.B(parcel, i3);
                            break;
                    }
                }
                dmd.n(parcel, iD3);
                return new zzay(iW7, strI10, strI11, bArrE, pointArr, iW8, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar);
            case 3:
                int iD4 = dmd.D(parcel);
                String strI12 = null;
                while (parcel.dataPosition() < iD4) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 2) {
                        strI8 = dmd.i(parcel, i4);
                    } else if (c2 != 3) {
                        dmd.B(parcel, i4);
                    } else {
                        strI12 = dmd.i(parcel, i4);
                    }
                }
                dmd.n(parcel, iD4);
                return new TokenBinding(strI8, strI12);
            case 4:
                int iD5 = dmd.D(parcel);
                String strI13 = null;
                while (parcel.dataPosition() < iD5) {
                    int i5 = parcel.readInt();
                    char c3 = (char) i5;
                    if (c3 == 2) {
                        iW = dmd.w(parcel, i5);
                    } else if (c3 == 3) {
                        strI7 = dmd.i(parcel, i5);
                    } else if (c3 != 4) {
                        dmd.B(parcel, i5);
                    } else {
                        strI13 = dmd.i(parcel, i5);
                    }
                }
                dmd.n(parcel, iD5);
                return new ChannelIdValue(iW, strI7, strI13);
            case 5:
                int iD6 = dmd.D(parcel);
                int iW9 = 0;
                Account account = null;
                while (parcel.dataPosition() < iD6) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 1) {
                        iW6 = dmd.w(parcel, i6);
                    } else if (c4 == 2) {
                        iW9 = dmd.w(parcel, i6);
                    } else if (c4 == 3) {
                        strI6 = dmd.i(parcel, i6);
                    } else if (c4 != 4) {
                        dmd.B(parcel, i6);
                    } else {
                        account = (Account) dmd.h(parcel, i6, Account.CREATOR);
                    }
                }
                dmd.n(parcel, iD6);
                return new AccountChangeEventsRequest(iW6, iW9, strI6, account);
            case 6:
                int iD7 = dmd.D(parcel);
                IBinder iBinderV = null;
                Float fU = null;
                while (parcel.dataPosition() < iD7) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 2) {
                        iW5 = dmd.w(parcel, i7);
                    } else if (c5 == 3) {
                        iBinderV = dmd.v(parcel, i7);
                    } else if (c5 != 4) {
                        dmd.B(parcel, i7);
                    } else {
                        fU = dmd.u(parcel, i7);
                    }
                }
                dmd.n(parcel, iD7);
                return new Cap(iW5, iBinderV != null ? new yn7(dh8.o(iBinderV)) : null, fU);
            case 7:
                int iD8 = dmd.D(parcel);
                String strI14 = null;
                while (parcel.dataPosition() < iD8) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        strI5 = dmd.i(parcel, i8);
                    } else if (c6 != 2) {
                        dmd.B(parcel, i8);
                    } else {
                        strI14 = dmd.i(parcel, i8);
                    }
                }
                dmd.n(parcel, iD8);
                ExecuteRequest executeRequest = new ExecuteRequest();
                executeRequest.a = strI5;
                executeRequest.b = strI14;
                return executeRequest;
            case 8:
                int iD9 = dmd.D(parcel);
                int iW10 = 0;
                int iW11 = 0;
                int iW12 = 0;
                PendingIntent pendingIntent = null;
                Bundle bundleD = null;
                byte[] bArrE2 = null;
                while (parcel.dataPosition() < iD9) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iW11 = dmd.w(parcel, i9);
                    } else if (c7 == 2) {
                        pendingIntent = (PendingIntent) dmd.h(parcel, i9, PendingIntent.CREATOR);
                    } else if (c7 == 3) {
                        iW12 = dmd.w(parcel, i9);
                    } else if (c7 == 4) {
                        bundleD = dmd.d(parcel, i9);
                    } else if (c7 == 5) {
                        bArrE2 = dmd.e(parcel, i9);
                    } else if (c7 != 1000) {
                        dmd.B(parcel, i9);
                    } else {
                        iW10 = dmd.w(parcel, i9);
                    }
                }
                dmd.n(parcel, iD9);
                return new ProxyResponse(iW10, iW11, pendingIntent, iW12, bundleD, bArrE2);
            case 9:
                int iD10 = dmd.D(parcel);
                while (parcel.dataPosition() < iD10) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 1) {
                        arrayListK = dmd.k(parcel, i10);
                    } else if (c8 != 2) {
                        dmd.B(parcel, i10);
                    } else {
                        zP3 = dmd.p(parcel, i10);
                    }
                }
                dmd.n(parcel, iD10);
                return new DeleteBytesRequest(arrayListK, zP3);
            case 10:
                return new zzd(parcel.readStrongBinder());
            case 11:
                int iD11 = dmd.D(parcel);
                int iW13 = 0;
                boolean zP4 = false;
                String strI15 = null;
                long jY = -1;
                while (parcel.dataPosition() < iD11) {
                    int i11 = parcel.readInt();
                    char c9 = (char) i11;
                    if (c9 == 1) {
                        strI15 = dmd.i(parcel, i11);
                    } else if (c9 == 2) {
                        iW13 = dmd.w(parcel, i11);
                    } else if (c9 == 3) {
                        jY = dmd.y(parcel, i11);
                    } else if (c9 != 4) {
                        dmd.B(parcel, i11);
                    } else {
                        zP4 = dmd.p(parcel, i11);
                    }
                }
                dmd.n(parcel, iD11);
                return new Feature(strI15, iW13, jY, zP4);
            case 12:
                int iD12 = dmd.D(parcel);
                byte[] bArrE3 = null;
                while (parcel.dataPosition() < iD12) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 1) {
                        dmd.w(parcel, i12);
                    } else if (c10 == 2) {
                        strI4 = dmd.i(parcel, i12);
                    } else if (c10 != 3) {
                        dmd.B(parcel, i12);
                    } else {
                        bArrE3 = dmd.e(parcel, i12);
                    }
                }
                dmd.n(parcel, iD12);
                return new zzaz(bArrE3, strI4);
            case 13:
                int iD13 = dmd.D(parcel);
                while (parcel.dataPosition() < iD13) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 1) {
                        dmd.B(parcel, i13);
                    } else {
                        zP2 = dmd.p(parcel, i13);
                    }
                }
                dmd.n(parcel, iD13);
                return new UserVerificationMethodExtension(zP2);
            case 14:
                try {
                    return UserVerificationRequirement.a(parcel.readString());
                } catch (zzbc e) {
                    ms4.l(e);
                    return null;
                }
            case 15:
                int iD14 = dmd.D(parcel);
                boolean zP5 = false;
                while (parcel.dataPosition() < iD14) {
                    int i14 = parcel.readInt();
                    char c11 = (char) i14;
                    if (c11 == 1) {
                        iW4 = dmd.w(parcel, i14);
                    } else if (c11 != 2) {
                        dmd.B(parcel, i14);
                    } else {
                        zP5 = dmd.p(parcel, i14);
                    }
                }
                dmd.n(parcel, iD14);
                return new zzba(iW4, zP5);
            case 16:
                parcel.getClass();
                int i15 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList.add(b09.valueOf(parcel.readString()));
                }
                return new com.google.android.libraries.places.widget.zzbc(arrayList);
            case 17:
                int iD15 = dmd.D(parcel);
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iD15) {
                    int i17 = parcel.readInt();
                    char c12 = (char) i17;
                    if (c12 == 1) {
                        dmd.w(parcel, i17);
                    } else if (c12 == 2) {
                        strI3 = dmd.i(parcel, i17);
                    } else if (c12 != 3) {
                        dmd.B(parcel, i17);
                    } else {
                        pendingIntent2 = (PendingIntent) dmd.h(parcel, i17, PendingIntent.CREATOR);
                    }
                }
                dmd.n(parcel, iD15);
                return new zzbb(strI3, pendingIntent2);
            case 18:
                int iD16 = dmd.D(parcel);
                while (parcel.dataPosition() < iD16) {
                    int i18 = parcel.readInt();
                    if (((char) i18) != 1) {
                        dmd.B(parcel, i18);
                    } else {
                        arrayListM = dmd.m(parcel, i18, UvmEntry.CREATOR);
                    }
                }
                dmd.n(parcel, iD16);
                return new UvmEntries(arrayListM);
            case 19:
                int iD17 = dmd.D(parcel);
                zzbv zzbvVar = null;
                while (parcel.dataPosition() < iD17) {
                    int i19 = parcel.readInt();
                    char c13 = (char) i19;
                    if (c13 == 1) {
                        zzbtVar = (zzbt) dmd.h(parcel, i19, zzbt.CREATOR);
                    } else if (c13 == 2) {
                        zzbvVar = (zzbv) dmd.h(parcel, i19, zzbv.CREATOR);
                    } else if (c13 == 3) {
                        dmd.p(parcel, i19);
                    } else if (c13 != 4) {
                        dmd.B(parcel, i19);
                    } else {
                        zP = dmd.p(parcel, i19);
                    }
                }
                dmd.n(parcel, iD17);
                return new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbc(zzbtVar, zzbvVar, zP);
            case 20:
                parcel.getClass();
                int i20 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i20);
                for (int i21 = 0; i21 != i20; i21++) {
                    arrayList2.add(h09.valueOf(parcel.readString()));
                }
                return new zzbf(arrayList2);
            case 21:
                int iD18 = dmd.D(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < iD18) {
                    int i22 = parcel.readInt();
                    char c14 = (char) i22;
                    if (c14 == 1) {
                        iW3 = dmd.w(parcel, i22);
                    } else if (c14 == 2) {
                        dmd.E(parcel, i22, 4);
                        s = (short) parcel.readInt();
                    } else if (c14 != 3) {
                        dmd.B(parcel, i22);
                    } else {
                        dmd.E(parcel, i22, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                dmd.n(parcel, iD18);
                return new UvmEntry(iW3, s, s2);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                int iD19 = dmd.D(parcel);
                while (parcel.dataPosition() < iD19) {
                    int i23 = parcel.readInt();
                    if (((char) i23) != 1) {
                        dmd.B(parcel, i23);
                    } else {
                        zzbrVar = (zzbr) dmd.h(parcel, i23, zzbr.CREATOR);
                    }
                }
                dmd.n(parcel, iD19);
                return new zzbe(zzbrVar);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                int iD20 = dmd.D(parcel);
                int iW14 = 0;
                int iW15 = 0;
                int iW16 = 0;
                int iW17 = 0;
                int iW18 = 0;
                int iW19 = 0;
                boolean zP6 = false;
                String strI16 = null;
                while (parcel.dataPosition() < iD20) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 1:
                            iW14 = dmd.w(parcel, i24);
                            break;
                        case 2:
                            iW15 = dmd.w(parcel, i24);
                            break;
                        case 3:
                            iW16 = dmd.w(parcel, i24);
                            break;
                        case 4:
                            iW17 = dmd.w(parcel, i24);
                            break;
                        case 5:
                            iW18 = dmd.w(parcel, i24);
                            break;
                        case 6:
                            iW19 = dmd.w(parcel, i24);
                            break;
                        case 7:
                            zP6 = dmd.p(parcel, i24);
                            break;
                        case '\b':
                            strI16 = dmd.i(parcel, i24);
                            break;
                        default:
                            dmd.B(parcel, i24);
                            break;
                    }
                }
                dmd.n(parcel, iD20);
                return new zzan(iW14, iW15, iW16, iW17, iW18, iW19, zP6, strI16);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                int iD21 = dmd.D(parcel);
                String strI17 = null;
                String strI18 = null;
                String strI19 = null;
                String strI20 = null;
                String strI21 = null;
                zzan zzanVar = null;
                zzan zzanVar2 = null;
                while (parcel.dataPosition() < iD21) {
                    int i25 = parcel.readInt();
                    switch ((char) i25) {
                        case 1:
                            strI17 = dmd.i(parcel, i25);
                            break;
                        case 2:
                            strI18 = dmd.i(parcel, i25);
                            break;
                        case 3:
                            strI19 = dmd.i(parcel, i25);
                            break;
                        case 4:
                            strI20 = dmd.i(parcel, i25);
                            break;
                        case 5:
                            strI21 = dmd.i(parcel, i25);
                            break;
                        case 6:
                            zzanVar = (zzan) dmd.h(parcel, i25, zzan.CREATOR);
                            break;
                        case 7:
                            zzanVar2 = (zzan) dmd.h(parcel, i25, zzan.CREATOR);
                            break;
                        default:
                            dmd.B(parcel, i25);
                            break;
                    }
                }
                dmd.n(parcel, iD21);
                return new zzao(strI17, strI18, strI19, strI20, strI21, zzanVar, zzanVar2);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                int iD22 = dmd.D(parcel);
                zzat zzatVar = null;
                String strI22 = null;
                String strI23 = null;
                zzau[] zzauVarArr = null;
                zzar[] zzarVarArr = null;
                String[] strArrJ = null;
                zzam[] zzamVarArr = null;
                while (parcel.dataPosition() < iD22) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 1:
                            zzatVar = (zzat) dmd.h(parcel, i26, zzat.CREATOR);
                            break;
                        case 2:
                            strI22 = dmd.i(parcel, i26);
                            break;
                        case 3:
                            strI23 = dmd.i(parcel, i26);
                            break;
                        case 4:
                            zzauVarArr = (zzau[]) dmd.l(parcel, i26, zzau.CREATOR);
                            break;
                        case 5:
                            zzarVarArr = (zzar[]) dmd.l(parcel, i26, zzar.CREATOR);
                            break;
                        case 6:
                            strArrJ = dmd.j(parcel, i26);
                            break;
                        case 7:
                            zzamVarArr = (zzam[]) dmd.l(parcel, i26, zzam.CREATOR);
                            break;
                        default:
                            dmd.B(parcel, i26);
                            break;
                    }
                }
                dmd.n(parcel, iD22);
                return new zzap(zzatVar, strI22, strI23, zzauVarArr, zzarVarArr, strArrJ, zzamVarArr);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                int iD23 = dmd.D(parcel);
                String strI24 = null;
                String strI25 = null;
                String strI26 = null;
                String strI27 = null;
                String strI28 = null;
                String strI29 = null;
                String strI30 = null;
                String strI31 = null;
                String strI32 = null;
                String strI33 = null;
                String strI34 = null;
                String strI35 = null;
                String strI36 = null;
                String strI37 = null;
                while (parcel.dataPosition() < iD23) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 1:
                            strI24 = dmd.i(parcel, i27);
                            break;
                        case 2:
                            strI25 = dmd.i(parcel, i27);
                            break;
                        case 3:
                            strI26 = dmd.i(parcel, i27);
                            break;
                        case 4:
                            strI27 = dmd.i(parcel, i27);
                            break;
                        case 5:
                            strI28 = dmd.i(parcel, i27);
                            break;
                        case 6:
                            strI29 = dmd.i(parcel, i27);
                            break;
                        case 7:
                            strI30 = dmd.i(parcel, i27);
                            break;
                        case '\b':
                            strI31 = dmd.i(parcel, i27);
                            break;
                        case '\t':
                            strI32 = dmd.i(parcel, i27);
                            break;
                        case '\n':
                            strI33 = dmd.i(parcel, i27);
                            break;
                        case 11:
                            strI34 = dmd.i(parcel, i27);
                            break;
                        case '\f':
                            strI35 = dmd.i(parcel, i27);
                            break;
                        case '\r':
                            strI36 = dmd.i(parcel, i27);
                            break;
                        case 14:
                            strI37 = dmd.i(parcel, i27);
                            break;
                        default:
                            dmd.B(parcel, i27);
                            break;
                    }
                }
                dmd.n(parcel, iD23);
                return new zzaq(strI24, strI25, strI26, strI27, strI28, strI29, strI30, strI31, strI32, strI33, strI34, strI35, strI36, strI37);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                int iD24 = dmd.D(parcel);
                String strI38 = null;
                String strI39 = null;
                while (parcel.dataPosition() < iD24) {
                    int i28 = parcel.readInt();
                    char c15 = (char) i28;
                    if (c15 == 1) {
                        iW2 = dmd.w(parcel, i28);
                    } else if (c15 == 2) {
                        strI2 = dmd.i(parcel, i28);
                    } else if (c15 == 3) {
                        strI38 = dmd.i(parcel, i28);
                    } else if (c15 != 4) {
                        dmd.B(parcel, i28);
                    } else {
                        strI39 = dmd.i(parcel, i28);
                    }
                }
                dmd.n(parcel, iD24);
                return new zzar(iW2, strI2, strI38, strI39);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                int iD25 = dmd.D(parcel);
                double dR = 0.0d;
                double dR2 = 0.0d;
                while (parcel.dataPosition() < iD25) {
                    int i29 = parcel.readInt();
                    char c16 = (char) i29;
                    if (c16 == 1) {
                        dR = dmd.r(parcel, i29);
                    } else if (c16 != 2) {
                        dmd.B(parcel, i29);
                    } else {
                        dR2 = dmd.r(parcel, i29);
                    }
                }
                dmd.n(parcel, iD25);
                return new zzas(dR, dR2);
            default:
                int iD26 = dmd.D(parcel);
                boolean zP7 = false;
                boolean zP8 = false;
                boolean zP9 = false;
                byte[] bArrE4 = null;
                float fT = 0.0f;
                while (parcel.dataPosition() < iD26) {
                    int i30 = parcel.readInt();
                    char c17 = (char) i30;
                    if (c17 == 1) {
                        zP7 = dmd.p(parcel, i30);
                    } else if (c17 == 2) {
                        bArrE4 = dmd.e(parcel, i30);
                    } else if (c17 == 3) {
                        zP8 = dmd.p(parcel, i30);
                    } else if (c17 == 4) {
                        fT = dmd.t(parcel, i30);
                    } else if (c17 != 5) {
                        dmd.B(parcel, i30);
                    } else {
                        zP9 = dmd.p(parcel, i30);
                    }
                }
                dmd.n(parcel, iD26);
                return new zzbr(zP7, bArrE4, zP8, fT, zP9);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zzaw[i];
            case 1:
                return new zzax[i];
            case 2:
                return new zzay[i];
            case 3:
                return new TokenBinding[i];
            case 4:
                return new ChannelIdValue[i];
            case 5:
                return new AccountChangeEventsRequest[i];
            case 6:
                return new Cap[i];
            case 7:
                return new ExecuteRequest[i];
            case 8:
                return new ProxyResponse[i];
            case 9:
                return new DeleteBytesRequest[i];
            case 10:
                return new zzd[i];
            case 11:
                return new Feature[i];
            case 12:
                return new zzaz[i];
            case 13:
                return new UserVerificationMethodExtension[i];
            case 14:
                return new UserVerificationRequirement[i];
            case 15:
                return new zzba[i];
            case 16:
                return new com.google.android.libraries.places.widget.zzbc[i];
            case 17:
                return new zzbb[i];
            case 18:
                return new UvmEntries[i];
            case 19:
                return new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbc[i];
            case 20:
                return new zzbf[i];
            case 21:
                return new UvmEntry[i];
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new zzbe[i];
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new zzan[i];
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new zzao[i];
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new zzap[i];
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new zzaq[i];
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new zzar[i];
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new zzas[i];
            default:
                return new zzbr[i];
        }
    }
}
