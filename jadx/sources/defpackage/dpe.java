package defpackage;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.zzf;
import com.google.android.gms.fido.fido2.api.common.zzh;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;
import com.google.android.gms.fido.u2f.api.common.KeyHandle;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.RegisterResponseData;
import com.google.android.gms.fido.u2f.api.common.RegisteredKey;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.internal.location.zzef;
import com.google.android.gms.internal.location.zzeh;
import com.google.android.gms.internal.location.zzej;
import com.google.android.gms.internal.location.zzel;
import com.google.android.gms.internal.location.zzg;
import com.google.android.gms.internal.mlkit_vision_barcode.zzi;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionEvent;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.ActivityTransitionResult;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.FeatureLayerOptions;
import com.google.android.gms.maps.model.FeatureStyle;
import com.google.android.gms.recaptchabase.InitRequest;
import com.google.android.gms.recaptchabase.InitResult;
import com.google.android.libraries.places.api.model.DayOfWeek;
import com.google.android.libraries.places.api.model.EVConnectorType;
import com.google.android.libraries.places.widget.zzk;
import com.google.mlkit.vision.common.internal.VisionImageMetadataParcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dpe implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ dpe(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long jY = 0;
        int iW = 0;
        int iW2 = 0;
        boolean zP = false;
        int iW3 = 0;
        int iW4 = 0;
        ArrayList arrayListK = null;
        byte[] bArrE = null;
        Bundle bundleD = null;
        zzg zzgVar = null;
        KeyHandle keyHandle = null;
        ArrayList arrayListM = null;
        byte[] bArrE2 = null;
        Integer numX = null;
        String[] strArrJ = null;
        ArrayList arrayListM2 = null;
        String strI = null;
        String strI2 = null;
        switch (this.a) {
            case 0:
                int iD = dmd.D(parcel);
                long jY2 = Long.MAX_VALUE;
                boolean zP2 = false;
                boolean zP3 = false;
                boolean zP4 = false;
                boolean zP5 = false;
                LocationRequest locationRequest = null;
                ArrayList arrayListM3 = null;
                while (parcel.dataPosition() < iD) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        locationRequest = (LocationRequest) dmd.h(parcel, i, LocationRequest.CREATOR);
                    } else if (c == 5) {
                        arrayListM3 = dmd.m(parcel, i, ClientIdentity.CREATOR);
                    } else if (c == '\b') {
                        zP2 = dmd.p(parcel, i);
                    } else if (c != '\t') {
                        switch (c) {
                            case 11:
                                zP4 = dmd.p(parcel, i);
                                break;
                            case '\f':
                                zP5 = dmd.p(parcel, i);
                                break;
                            case '\r':
                                dmd.i(parcel, i);
                                break;
                            case 14:
                                jY2 = dmd.y(parcel, i);
                                break;
                            default:
                                dmd.B(parcel, i);
                                break;
                        }
                    } else {
                        zP3 = dmd.p(parcel, i);
                    }
                }
                dmd.n(parcel, iD);
                return new zzef(locationRequest, arrayListM3, zP2, zP3, zP4, zP5, jY2);
            case 1:
                int iD2 = dmd.D(parcel);
                int iW5 = 1;
                zzef zzefVar = null;
                IBinder iBinderV = null;
                IBinder iBinderV2 = null;
                PendingIntent pendingIntent = null;
                IBinder iBinderV3 = null;
                String strI3 = null;
                while (parcel.dataPosition() < iD2) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 1:
                            iW5 = dmd.w(parcel, i2);
                            break;
                        case 2:
                            zzefVar = (zzef) dmd.h(parcel, i2, zzef.CREATOR);
                            break;
                        case 3:
                            iBinderV = dmd.v(parcel, i2);
                            break;
                        case 4:
                            pendingIntent = (PendingIntent) dmd.h(parcel, i2, PendingIntent.CREATOR);
                            break;
                        case 5:
                            iBinderV2 = dmd.v(parcel, i2);
                            break;
                        case 6:
                            iBinderV3 = dmd.v(parcel, i2);
                            break;
                        case 7:
                        default:
                            dmd.B(parcel, i2);
                            break;
                        case '\b':
                            strI3 = dmd.i(parcel, i2);
                            break;
                    }
                }
                dmd.n(parcel, iD2);
                return new zzeh(iW5, zzefVar, iBinderV, iBinderV2, pendingIntent, iBinderV3, strI3);
            case 2:
                int iD3 = dmd.D(parcel);
                int iW6 = -1;
                float fT = 0.0f;
                long jY3 = 0;
                int iW7 = 0;
                short s = 0;
                int iW8 = 0;
                double dR = 0.0d;
                double dR2 = 0.0d;
                String strI4 = null;
                while (parcel.dataPosition() < iD3) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 1:
                            strI4 = dmd.i(parcel, i3);
                            break;
                        case 2:
                            jY3 = dmd.y(parcel, i3);
                            break;
                        case 3:
                            dmd.E(parcel, i3, 4);
                            s = (short) parcel.readInt();
                            break;
                        case 4:
                            dR = dmd.r(parcel, i3);
                            break;
                        case 5:
                            dR2 = dmd.r(parcel, i3);
                            break;
                        case 6:
                            fT = dmd.t(parcel, i3);
                            break;
                        case 7:
                            iW7 = dmd.w(parcel, i3);
                            break;
                        case '\b':
                            iW8 = dmd.w(parcel, i3);
                            break;
                        case '\t':
                            iW6 = dmd.w(parcel, i3);
                            break;
                        default:
                            dmd.B(parcel, i3);
                            break;
                    }
                }
                dmd.n(parcel, iD3);
                return new zzej(strI4, iW7, s, dR, dR2, fT, jY3, iW8, iW6);
            case 3:
                int iD4 = dmd.D(parcel);
                String strI5 = "";
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iD4) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 1) {
                        arrayListK = dmd.k(parcel, i4);
                    } else if (c2 == 2) {
                        pendingIntent2 = (PendingIntent) dmd.h(parcel, i4, PendingIntent.CREATOR);
                    } else if (c2 != 3) {
                        dmd.B(parcel, i4);
                    } else {
                        strI5 = dmd.i(parcel, i4);
                    }
                }
                dmd.n(parcel, iD4);
                return new zzel(arrayListK, pendingIntent2, strI5);
            case 4:
                int iD5 = dmd.D(parcel);
                int iW9 = 0;
                while (parcel.dataPosition() < iD5) {
                    int i5 = parcel.readInt();
                    char c3 = (char) i5;
                    if (c3 == 1) {
                        iW = dmd.w(parcel, i5);
                    } else if (c3 == 2) {
                        iW9 = dmd.w(parcel, i5);
                    } else if (c3 != 3) {
                        dmd.B(parcel, i5);
                    } else {
                        jY = dmd.y(parcel, i5);
                    }
                }
                dmd.n(parcel, iD5);
                return new ActivityTransitionEvent(iW, jY, iW9);
            case 5:
                int iD6 = dmd.D(parcel);
                while (parcel.dataPosition() < iD6) {
                    dmd.B(parcel, parcel.readInt());
                }
                dmd.n(parcel, iD6);
                return new InitRequest();
            case 6:
                int iD7 = dmd.D(parcel);
                String strI6 = null;
                while (parcel.dataPosition() < iD7) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 1) {
                        strI2 = dmd.i(parcel, i6);
                    } else if (c4 != 2) {
                        dmd.B(parcel, i6);
                    } else {
                        strI6 = dmd.i(parcel, i6);
                    }
                }
                dmd.n(parcel, iD7);
                return new FeatureLayerOptions(strI2, strI6);
            case 7:
                int iD8 = dmd.D(parcel);
                while (parcel.dataPosition() < iD8) {
                    dmd.B(parcel, parcel.readInt());
                }
                dmd.n(parcel, iD8);
                return new InitResult();
            case 8:
                int iD9 = dmd.D(parcel);
                long jY4 = 0;
                int iW10 = 0;
                int iW11 = 0;
                int iW12 = 0;
                int iW13 = 0;
                while (parcel.dataPosition() < iD9) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 1) {
                        iW10 = dmd.w(parcel, i7);
                    } else if (c5 == 2) {
                        iW11 = dmd.w(parcel, i7);
                    } else if (c5 == 3) {
                        iW12 = dmd.w(parcel, i7);
                    } else if (c5 == 4) {
                        jY4 = dmd.y(parcel, i7);
                    } else if (c5 != 5) {
                        dmd.B(parcel, i7);
                    } else {
                        iW13 = dmd.w(parcel, i7);
                    }
                }
                dmd.n(parcel, iD9);
                return new VisionImageMetadataParcel(iW10, iW11, iW12, iW13, jY4);
            case 9:
                int iD10 = dmd.D(parcel);
                byte[] bArrE3 = null;
                byte[] bArrE4 = null;
                while (parcel.dataPosition() < iD10) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        bArrE3 = dmd.e(parcel, i8);
                    } else if (c6 != 2) {
                        dmd.B(parcel, i8);
                    } else {
                        bArrE4 = dmd.e(parcel, i8);
                    }
                }
                dmd.n(parcel, iD10);
                return new zzf(bArrE3 == null ? null : sxe.n(bArrE3, bArrE3.length), bArrE4 != null ? sxe.n(bArrE4, bArrE4.length) : null);
            case 10:
                int iD11 = dmd.D(parcel);
                byte[] bArrE5 = null;
                String strI7 = null;
                while (parcel.dataPosition() < iD11) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iW4 = dmd.w(parcel, i9);
                    } else if (c7 == 2) {
                        strI = dmd.i(parcel, i9);
                    } else if (c7 == 3) {
                        bArrE5 = dmd.e(parcel, i9);
                    } else if (c7 != 4) {
                        dmd.B(parcel, i9);
                    } else {
                        strI7 = dmd.i(parcel, i9);
                    }
                }
                dmd.n(parcel, iD11);
                return new RegisterRequest(iW4, strI, strI7, bArrE5);
            case 11:
                int iD12 = dmd.D(parcel);
                String strI8 = null;
                ArrayList arrayListM4 = null;
                String strI9 = null;
                while (parcel.dataPosition() < iD12) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 1) {
                        arrayListM2 = dmd.m(parcel, i10, ActivityTransition.CREATOR);
                    } else if (c8 == 2) {
                        strI8 = dmd.i(parcel, i10);
                    } else if (c8 == 3) {
                        arrayListM4 = dmd.m(parcel, i10, ClientIdentity.CREATOR);
                    } else if (c8 != 4) {
                        dmd.B(parcel, i10);
                    } else {
                        strI9 = dmd.i(parcel, i10);
                    }
                }
                dmd.n(parcel, iD12);
                return new ActivityTransitionRequest(arrayListM2, strI8, arrayListM4, strI9);
            case 12:
                return new BinderWrapper(parcel);
            case 13:
                int iD13 = dmd.D(parcel);
                Integer numX2 = null;
                Double dS = null;
                Uri uri = null;
                ArrayList arrayListM5 = null;
                ArrayList arrayListM6 = null;
                ChannelIdValue channelIdValue = null;
                String strI10 = null;
                while (parcel.dataPosition() < iD13) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 2:
                            numX2 = dmd.x(parcel, i11);
                            break;
                        case 3:
                            dS = dmd.s(parcel, i11);
                            break;
                        case 4:
                            uri = (Uri) dmd.h(parcel, i11, Uri.CREATOR);
                            break;
                        case 5:
                            arrayListM5 = dmd.m(parcel, i11, RegisterRequest.CREATOR);
                            break;
                        case 6:
                            arrayListM6 = dmd.m(parcel, i11, RegisteredKey.CREATOR);
                            break;
                        case 7:
                            channelIdValue = (ChannelIdValue) dmd.h(parcel, i11, ChannelIdValue.CREATOR);
                            break;
                        case '\b':
                            strI10 = dmd.i(parcel, i11);
                            break;
                        default:
                            dmd.B(parcel, i11);
                            break;
                    }
                }
                dmd.n(parcel, iD13);
                return new RegisterRequestParams(numX2, dS, uri, arrayListM5, arrayListM6, channelIdValue, strI10);
            case 14:
                int iD14 = dmd.D(parcel);
                DeviceOrientationRequest deviceOrientationRequest = zzg.b;
                while (parcel.dataPosition() < iD14) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        dmd.B(parcel, i12);
                    } else {
                        deviceOrientationRequest = (DeviceOrientationRequest) dmd.h(parcel, i12, DeviceOrientationRequest.CREATOR);
                    }
                }
                dmd.n(parcel, iD14);
                return new zzg(deviceOrientationRequest);
            case 15:
                int iD15 = dmd.D(parcel);
                while (parcel.dataPosition() < iD15) {
                    int i13 = parcel.readInt();
                    char c9 = (char) i13;
                    if (c9 == 2) {
                        iW3 = dmd.w(parcel, i13);
                    } else if (c9 != 3) {
                        dmd.B(parcel, i13);
                    } else {
                        strArrJ = dmd.j(parcel, i13);
                    }
                }
                dmd.n(parcel, iD15);
                zzi zziVar = new zzi();
                zziVar.a = iW3;
                zziVar.b = strArrJ;
                return zziVar;
            case 16:
                String string = parcel.readString();
                string.getClass();
                return DayOfWeek.valueOf(string);
            case 17:
                String string2 = parcel.readString();
                string2.getClass();
                return EVConnectorType.valueOf(string2);
            case 18:
                int iD16 = dmd.D(parcel);
                Integer numX3 = null;
                Float fU = null;
                Float fU2 = null;
                while (parcel.dataPosition() < iD16) {
                    int i14 = parcel.readInt();
                    char c10 = (char) i14;
                    if (c10 == 1) {
                        numX = dmd.x(parcel, i14);
                    } else if (c10 == 2) {
                        numX3 = dmd.x(parcel, i14);
                    } else if (c10 == 3) {
                        fU = dmd.u(parcel, i14);
                    } else if (c10 != 4) {
                        dmd.B(parcel, i14);
                    } else {
                        fU2 = dmd.u(parcel, i14);
                    }
                }
                dmd.n(parcel, iD16);
                return new FeatureStyle(numX, numX3, fU, fU2);
            case 19:
                int iD17 = dmd.D(parcel);
                byte[] bArrE6 = null;
                while (parcel.dataPosition() < iD17) {
                    int i15 = parcel.readInt();
                    char c11 = (char) i15;
                    if (c11 == 1) {
                        zP = dmd.p(parcel, i15);
                    } else if (c11 != 2) {
                        dmd.B(parcel, i15);
                    } else {
                        bArrE6 = dmd.e(parcel, i15);
                    }
                }
                dmd.n(parcel, iD17);
                return new zzh(zP, bArrE6 != null ? sxe.n(bArrE6, bArrE6.length) : null);
            case 20:
                int iD18 = dmd.D(parcel);
                String strI11 = null;
                String strI12 = null;
                while (parcel.dataPosition() < iD18) {
                    int i16 = parcel.readInt();
                    char c12 = (char) i16;
                    if (c12 == 2) {
                        bArrE2 = dmd.e(parcel, i16);
                    } else if (c12 == 3) {
                        strI11 = dmd.i(parcel, i16);
                    } else if (c12 != 4) {
                        dmd.B(parcel, i16);
                    } else {
                        strI12 = dmd.i(parcel, i16);
                    }
                }
                dmd.n(parcel, iD18);
                return new RegisterResponseData(bArrE2, strI11, strI12);
            case 21:
                int iD19 = dmd.D(parcel);
                Bundle bundleD2 = null;
                while (parcel.dataPosition() < iD19) {
                    int i17 = parcel.readInt();
                    char c13 = (char) i17;
                    if (c13 == 1) {
                        arrayListM = dmd.m(parcel, i17, ActivityTransitionEvent.CREATOR);
                    } else if (c13 != 2) {
                        dmd.B(parcel, i17);
                    } else {
                        bundleD2 = dmd.d(parcel, i17);
                    }
                }
                dmd.n(parcel, iD19);
                return new ActivityTransitionResult(bundleD2, arrayListM);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                parcel.getClass();
                int i18 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i18);
                for (int i19 = 0; i19 != i18; i19++) {
                    arrayList.add(jd.valueOf(parcel.readString()));
                }
                return new zzk(arrayList);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                int iD20 = dmd.D(parcel);
                byte[] bArrE7 = null;
                byte[] bArrE8 = null;
                byte[] bArrE9 = null;
                byte[] bArrE10 = null;
                byte[] bArrE11 = null;
                while (parcel.dataPosition() < iD20) {
                    int i20 = parcel.readInt();
                    char c14 = (char) i20;
                    if (c14 == 2) {
                        bArrE7 = dmd.e(parcel, i20);
                    } else if (c14 == 3) {
                        bArrE8 = dmd.e(parcel, i20);
                    } else if (c14 == 4) {
                        bArrE9 = dmd.e(parcel, i20);
                    } else if (c14 == 5) {
                        bArrE10 = dmd.e(parcel, i20);
                    } else if (c14 != 6) {
                        dmd.B(parcel, i20);
                    } else {
                        bArrE11 = dmd.e(parcel, i20);
                    }
                }
                dmd.n(parcel, iD20);
                return new AuthenticatorAssertionResponse(bArrE7, bArrE8, bArrE9, bArrE10, bArrE11);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                int iD21 = dmd.D(parcel);
                String strI13 = null;
                String strI14 = null;
                while (parcel.dataPosition() < iD21) {
                    int i21 = parcel.readInt();
                    char c15 = (char) i21;
                    if (c15 == 2) {
                        keyHandle = (KeyHandle) dmd.h(parcel, i21, KeyHandle.CREATOR);
                    } else if (c15 == 3) {
                        strI13 = dmd.i(parcel, i21);
                    } else if (c15 != 4) {
                        dmd.B(parcel, i21);
                    } else {
                        strI14 = dmd.i(parcel, i21);
                    }
                }
                dmd.n(parcel, iD21);
                return new RegisteredKey(keyHandle, strI13, strI14);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                int iD22 = dmd.D(parcel);
                int iW14 = 1;
                IBinder iBinderV4 = null;
                IBinder iBinderV5 = null;
                while (parcel.dataPosition() < iD22) {
                    int i22 = parcel.readInt();
                    char c16 = (char) i22;
                    if (c16 == 1) {
                        iW14 = dmd.w(parcel, i22);
                    } else if (c16 == 2) {
                        zzgVar = (zzg) dmd.h(parcel, i22, zzg.CREATOR);
                    } else if (c16 == 3) {
                        iBinderV4 = dmd.v(parcel, i22);
                    } else if (c16 != 4) {
                        dmd.B(parcel, i22);
                    } else {
                        iBinderV5 = dmd.v(parcel, i22);
                    }
                }
                dmd.n(parcel, iD22);
                return new com.google.android.gms.internal.location.zzi(iW14, zzgVar, iBinderV4, iBinderV5);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                int iD23 = dmd.D(parcel);
                long jY5 = Long.MAX_VALUE;
                long jY6 = Long.MAX_VALUE;
                WorkSource workSource = new WorkSource();
                int iW15 = 102;
                int iW16 = 0;
                boolean zP6 = false;
                int iW17 = 0;
                zzd zzdVar = null;
                while (parcel.dataPosition() < iD23) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 1:
                            jY5 = dmd.y(parcel, i23);
                            break;
                        case 2:
                            iW16 = dmd.w(parcel, i23);
                            break;
                        case 3:
                            iW15 = dmd.w(parcel, i23);
                            break;
                        case 4:
                            jY6 = dmd.y(parcel, i23);
                            break;
                        case 5:
                            zP6 = dmd.p(parcel, i23);
                            break;
                        case 6:
                            workSource = (WorkSource) dmd.h(parcel, i23, WorkSource.CREATOR);
                            break;
                        case 7:
                            iW17 = dmd.w(parcel, i23);
                            break;
                        case '\b':
                        default:
                            dmd.B(parcel, i23);
                            break;
                        case '\t':
                            zzdVar = (zzd) dmd.h(parcel, i23, zzd.CREATOR);
                            break;
                    }
                }
                dmd.n(parcel, iD23);
                return new CurrentLocationRequest(jY5, iW16, iW15, jY6, zP6, iW17, workSource, zzdVar);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                int iD24 = dmd.D(parcel);
                Feature[] featureArr = null;
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
                while (parcel.dataPosition() < iD24) {
                    int i24 = parcel.readInt();
                    char c17 = (char) i24;
                    if (c17 == 1) {
                        bundleD = dmd.d(parcel, i24);
                    } else if (c17 == 2) {
                        featureArr = (Feature[]) dmd.l(parcel, i24, Feature.CREATOR);
                    } else if (c17 == 3) {
                        iW2 = dmd.w(parcel, i24);
                    } else if (c17 != 4) {
                        dmd.B(parcel, i24);
                    } else {
                        connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) dmd.h(parcel, i24, ConnectionTelemetryConfiguration.CREATOR);
                    }
                }
                dmd.n(parcel, iD24);
                zzj zzjVar = new zzj();
                zzjVar.a = bundleD;
                zzjVar.b = featureArr;
                zzjVar.c = iW2;
                zzjVar.d = connectionTelemetryConfiguration;
                return zzjVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                int iD25 = dmd.D(parcel);
                byte[] bArrE12 = null;
                byte[] bArrE13 = null;
                String[] strArrJ2 = null;
                while (parcel.dataPosition() < iD25) {
                    int i25 = parcel.readInt();
                    char c18 = (char) i25;
                    if (c18 == 2) {
                        bArrE = dmd.e(parcel, i25);
                    } else if (c18 == 3) {
                        bArrE12 = dmd.e(parcel, i25);
                    } else if (c18 == 4) {
                        bArrE13 = dmd.e(parcel, i25);
                    } else if (c18 != 5) {
                        dmd.B(parcel, i25);
                    } else {
                        strArrJ2 = dmd.j(parcel, i25);
                    }
                }
                dmd.n(parcel, iD25);
                return new AuthenticatorAttestationResponse(bArrE, bArrE12, bArrE13, strArrJ2);
            default:
                int iD26 = dmd.D(parcel);
                Integer numX4 = null;
                Double dS2 = null;
                Uri uri2 = null;
                byte[] bArrE14 = null;
                ArrayList arrayListM7 = null;
                ChannelIdValue channelIdValue2 = null;
                String strI15 = null;
                while (parcel.dataPosition() < iD26) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 2:
                            numX4 = dmd.x(parcel, i26);
                            break;
                        case 3:
                            dS2 = dmd.s(parcel, i26);
                            break;
                        case 4:
                            uri2 = (Uri) dmd.h(parcel, i26, Uri.CREATOR);
                            break;
                        case 5:
                            bArrE14 = dmd.e(parcel, i26);
                            break;
                        case 6:
                            arrayListM7 = dmd.m(parcel, i26, RegisteredKey.CREATOR);
                            break;
                        case 7:
                            channelIdValue2 = (ChannelIdValue) dmd.h(parcel, i26, ChannelIdValue.CREATOR);
                            break;
                        case '\b':
                            strI15 = dmd.i(parcel, i26);
                            break;
                        default:
                            dmd.B(parcel, i26);
                            break;
                    }
                }
                dmd.n(parcel, iD26);
                return new SignRequestParams(numX4, dS2, uri2, bArrE14, arrayListM7, channelIdValue2, strI15);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zzef[i];
            case 1:
                return new zzeh[i];
            case 2:
                return new zzej[i];
            case 3:
                return new zzel[i];
            case 4:
                return new ActivityTransitionEvent[i];
            case 5:
                return new InitRequest[i];
            case 6:
                return new FeatureLayerOptions[i];
            case 7:
                return new InitResult[i];
            case 8:
                return new VisionImageMetadataParcel[i];
            case 9:
                return new zzf[i];
            case 10:
                return new RegisterRequest[i];
            case 11:
                return new ActivityTransitionRequest[i];
            case 12:
                return new BinderWrapper[i];
            case 13:
                return new RegisterRequestParams[i];
            case 14:
                return new zzg[i];
            case 15:
                return new zzi[i];
            case 16:
                return new DayOfWeek[i];
            case 17:
                return new EVConnectorType[i];
            case 18:
                return new FeatureStyle[i];
            case 19:
                return new zzh[i];
            case 20:
                return new RegisterResponseData[i];
            case 21:
                return new ActivityTransitionResult[i];
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new zzk[i];
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new AuthenticatorAssertionResponse[i];
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new RegisteredKey[i];
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new com.google.android.gms.internal.location.zzi[i];
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new CurrentLocationRequest[i];
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new zzj[i];
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new AuthenticatorAttestationResponse[i];
            default:
                return new SignRequestParams[i];
        }
    }
}
