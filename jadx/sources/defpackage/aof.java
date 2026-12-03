package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.core.telecom.extensions.Capability;
import androidx.media3.common.DrmInitData;
import androidx.media3.exoplayer.offline.DownloadRequest;
import com.auth0.android.jwt.JWT;
import com.google.android.gms.auth.blockstore.restorecredential.ClearRestoreCredentialRequest;
import com.google.android.gms.auth.blockstore.restorecredential.CreateRestoreCredentialRequest;
import com.google.android.gms.auth.blockstore.restorecredential.CreateRestoreCredentialResponse;
import com.google.android.gms.auth.blockstore.restorecredential.GetRestoreCredentialRequest;
import com.google.android.gms.auth.blockstore.restorecredential.GetRestoreCredentialResponse;
import com.google.android.gms.common.api.ApiMetadata;
import com.google.android.gms.common.api.ComplianceOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.linecorp.linesdk.LineAccessToken;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.LineCredential;
import com.linecorp.linesdk.LineFriendProfile;
import com.linecorp.linesdk.LineGroup;
import com.linecorp.linesdk.LineIdToken;
import com.linecorp.linesdk.LineProfile;
import com.linecorp.linesdk.auth.LineAuthenticationConfig;
import com.linecorp.linesdk.auth.LineAuthenticationParams;
import com.linecorp.linesdk.auth.LineLoginResult;
import defpackage.aof;
import defpackage.ksb;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aof implements Parcelable.Creator {
    public static final aof b = new aof(1);
    public final /* synthetic */ int a;

    public /* synthetic */ aof(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Uri mediaUri;
        Bundle bundle;
        boolean zP = false;
        ComplianceOptions complianceOptions = null;
        Bundle bundleD = null;
        Bundle bundleD2 = null;
        Bundle bundleD3 = null;
        Bundle bundleD4 = null;
        Bundle bundleD5 = null;
        switch (this.a) {
            case 0:
                int iD = dmd.D(parcel);
                ArrayList arrayList = new ArrayList();
                float fT = 0.0f;
                float fT2 = 0.0f;
                int iW = 0;
                int iW2 = 0;
                boolean zP2 = false;
                boolean zP3 = false;
                boolean zP4 = false;
                int iW3 = 0;
                ArrayList arrayListM = null;
                ArrayList arrayListM2 = null;
                while (parcel.dataPosition() < iD) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case 2:
                            arrayListM = dmd.m(parcel, i, LatLng.CREATOR);
                            break;
                        case 3:
                            ClassLoader classLoader = aof.class.getClassLoader();
                            int iA = dmd.A(parcel, i);
                            int iDataPosition = parcel.dataPosition();
                            if (iA != 0) {
                                parcel.readList(arrayList, classLoader);
                                parcel.setDataPosition(iDataPosition + iA);
                            }
                            break;
                        case 4:
                            fT = dmd.t(parcel, i);
                            break;
                        case 5:
                            iW = dmd.w(parcel, i);
                            break;
                        case 6:
                            iW2 = dmd.w(parcel, i);
                            break;
                        case 7:
                            fT2 = dmd.t(parcel, i);
                            break;
                        case '\b':
                            zP2 = dmd.p(parcel, i);
                            break;
                        case '\t':
                            zP3 = dmd.p(parcel, i);
                            break;
                        case '\n':
                            zP4 = dmd.p(parcel, i);
                            break;
                        case 11:
                            iW3 = dmd.w(parcel, i);
                            break;
                        case '\f':
                            arrayListM2 = dmd.m(parcel, i, PatternItem.CREATOR);
                            break;
                        default:
                            dmd.B(parcel, i);
                            break;
                    }
                }
                dmd.n(parcel, iD);
                return new PolygonOptions(arrayListM, arrayList, fT, iW, iW2, fT2, zP2, zP3, zP4, iW3, arrayListM2);
            case 1:
                int iDataPosition2 = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition2 - 4);
                    return ApiMetadata.d;
                }
                int iD2 = dmd.D(parcel);
                while (parcel.dataPosition() < iD2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        complianceOptions = (ComplianceOptions) dmd.h(parcel, i2, ComplianceOptions.CREATOR);
                    } else if (c != 2) {
                        dmd.B(parcel, i2);
                    } else {
                        zP = dmd.p(parcel, i2);
                    }
                }
                dmd.n(parcel, iD2);
                return new ApiMetadata(complianceOptions, zP);
            case 2:
                parcel.getClass();
                return new ActivityResult(parcel.readInt(), parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null);
            case 3:
                BadgeState$State badgeState$State = new BadgeState$State();
                badgeState$State.Y = 255;
                badgeState$State.y1 = -2;
                badgeState$State.z1 = -2;
                badgeState$State.A1 = -2;
                badgeState$State.G1 = Boolean.TRUE;
                badgeState$State.a = parcel.readInt();
                badgeState$State.b = (Integer) parcel.readSerializable();
                badgeState$State.c = (Integer) parcel.readSerializable();
                badgeState$State.d = (Integer) parcel.readSerializable();
                badgeState$State.e = (Integer) parcel.readSerializable();
                badgeState$State.f = (Integer) parcel.readSerializable();
                badgeState$State.g = (Integer) parcel.readSerializable();
                badgeState$State.X = (Integer) parcel.readSerializable();
                badgeState$State.Y = parcel.readInt();
                badgeState$State.Z = parcel.readString();
                badgeState$State.y1 = parcel.readInt();
                badgeState$State.z1 = parcel.readInt();
                badgeState$State.A1 = parcel.readInt();
                badgeState$State.C1 = parcel.readString();
                badgeState$State.D1 = parcel.readString();
                badgeState$State.E1 = parcel.readInt();
                badgeState$State.F1 = (Integer) parcel.readSerializable();
                badgeState$State.H1 = (Integer) parcel.readSerializable();
                badgeState$State.I1 = (Integer) parcel.readSerializable();
                badgeState$State.J1 = (Integer) parcel.readSerializable();
                badgeState$State.K1 = (Integer) parcel.readSerializable();
                badgeState$State.L1 = (Integer) parcel.readSerializable();
                badgeState$State.M1 = (Integer) parcel.readSerializable();
                badgeState$State.P1 = (Integer) parcel.readSerializable();
                badgeState$State.N1 = (Integer) parcel.readSerializable();
                badgeState$State.O1 = (Integer) parcel.readSerializable();
                badgeState$State.G1 = (Boolean) parcel.readSerializable();
                badgeState$State.B1 = (Locale) parcel.readSerializable();
                badgeState$State.Q1 = (Boolean) parcel.readSerializable();
                return badgeState$State;
            case 4:
                Capability capability = new Capability();
                capability.a = 0;
                capability.b = 0;
                int iDataPosition3 = parcel.dataPosition();
                int i3 = parcel.readInt();
                try {
                    if (i3 < 4) {
                        throw new BadParcelableException("Parcelable too small");
                    }
                    if (parcel.dataPosition() - iDataPosition3 < i3) {
                        capability.a = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition3 < i3) {
                            capability.b = parcel.readInt();
                            if (parcel.dataPosition() - iDataPosition3 < i3) {
                                capability.c = parcel.createIntArray();
                                if (iDataPosition3 > Integer.MAX_VALUE - i3) {
                                    throw new BadParcelableException("Overflow in the size of parcelable");
                                }
                            } else if (iDataPosition3 > Integer.MAX_VALUE - i3) {
                                throw new BadParcelableException("Overflow in the size of parcelable");
                            }
                        } else if (iDataPosition3 > Integer.MAX_VALUE - i3) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                    } else if (iDataPosition3 > Integer.MAX_VALUE - i3) {
                        throw new BadParcelableException("Overflow in the size of parcelable");
                    }
                    parcel.setDataPosition(iDataPosition3 + i3);
                    return capability;
                } catch (Throwable th) {
                    if (iDataPosition3 > Integer.MAX_VALUE - i3) {
                        throw new BadParcelableException("Overflow in the size of parcelable");
                    }
                    parcel.setDataPosition(iDataPosition3 + i3);
                    throw th;
                }
            case 5:
                int iD3 = dmd.D(parcel);
                while (parcel.dataPosition() < iD3) {
                    int i4 = parcel.readInt();
                    if (((char) i4) != 1) {
                        dmd.B(parcel, i4);
                    } else {
                        bundleD5 = dmd.d(parcel, i4);
                    }
                }
                dmd.n(parcel, iD3);
                return new ClearRestoreCredentialRequest(bundleD5);
            case 6:
                int iD4 = dmd.D(parcel);
                while (parcel.dataPosition() < iD4) {
                    int i5 = parcel.readInt();
                    if (((char) i5) != 1) {
                        dmd.B(parcel, i5);
                    } else {
                        bundleD4 = dmd.d(parcel, i5);
                    }
                }
                dmd.n(parcel, iD4);
                return new CreateRestoreCredentialRequest(bundleD4);
            case 7:
                int iD5 = dmd.D(parcel);
                while (parcel.dataPosition() < iD5) {
                    int i6 = parcel.readInt();
                    if (((char) i6) != 1) {
                        dmd.B(parcel, i6);
                    } else {
                        bundleD3 = dmd.d(parcel, i6);
                    }
                }
                dmd.n(parcel, iD5);
                return new CreateRestoreCredentialResponse(bundleD3);
            case 8:
                return new DateValidatorPointBackward(parcel.readLong());
            case 9:
                return new DateValidatorPointForward(parcel.readLong());
            case 10:
                return new DownloadRequest(parcel);
            case 11:
                return new DrmInitData(parcel);
            case 12:
                int iD6 = dmd.D(parcel);
                while (parcel.dataPosition() < iD6) {
                    int i7 = parcel.readInt();
                    if (((char) i7) != 1) {
                        dmd.B(parcel, i7);
                    } else {
                        bundleD2 = dmd.d(parcel, i7);
                    }
                }
                dmd.n(parcel, iD6);
                return new GetRestoreCredentialRequest(bundleD2);
            case 13:
                int iD7 = dmd.D(parcel);
                while (parcel.dataPosition() < iD7) {
                    int i8 = parcel.readInt();
                    if (((char) i8) != 1) {
                        dmd.B(parcel, i8);
                    } else {
                        bundleD = dmd.d(parcel, i8);
                    }
                }
                dmd.n(parcel, iD7);
                return new GetRestoreCredentialResponse(bundleD);
            case 14:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new IntentSenderRequest((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 15:
                return new JWT(parcel.readString());
            case 16:
                return new LineAccessToken(parcel);
            case 17:
                return new LineApiError(parcel);
            case 18:
                return new LineAuthenticationConfig(parcel);
            case 19:
                return new LineAuthenticationParams(parcel);
            case 20:
                return new LineCredential(parcel);
            case 21:
                return new LineFriendProfile(parcel);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new LineGroup(parcel);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new LineIdToken(parcel);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new LineLoginResult(parcel);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new LineProfile(parcel);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new aof(26);
                    public final int a;
                    public final MediaDescriptionCompat b;

                    {
                        this.a = parcel.readInt();
                        this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.a + ", mDescription=" + this.b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i9) {
                        parcel2.writeInt(this.a);
                        this.b.writeToParcel(parcel2, i9);
                    }
                };
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle extras = mediaDescription.getExtras();
                if (extras != null) {
                    extras.setClassLoader(ju7.class.getClassLoader());
                    mediaUri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
                } else {
                    mediaUri = null;
                }
                if (mediaUri == null) {
                    bundle = extras;
                } else if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                    bundle = null;
                } else {
                    extras.remove("android.support.v4.media.description.MEDIA_URI");
                    extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = extras;
                }
                if (mediaUri == null) {
                    mediaUri = mediaDescription.getMediaUri();
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
                mediaDescriptionCompat.Y = objCreateFromParcel;
                return mediaDescriptionCompat;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new MediaMetadataCompat(parcel);
            default:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new aof(29);
                    public final MediaDescriptionCompat a;
                    public final long b;

                    {
                        this.a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.b = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb.append(this.a);
                        sb.append(", Id=");
                        return ksb.n(this.b, " }", sb);
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i9) {
                        this.a.writeToParcel(parcel2, i9);
                        parcel2.writeLong(this.b);
                    }
                };
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new PolygonOptions[i];
            case 1:
                return new ApiMetadata[i];
            case 2:
                return new ActivityResult[i];
            case 3:
                return new BadgeState$State[i];
            case 4:
                return new Capability[i];
            case 5:
                return new ClearRestoreCredentialRequest[i];
            case 6:
                return new CreateRestoreCredentialRequest[i];
            case 7:
                return new CreateRestoreCredentialResponse[i];
            case 8:
                return new DateValidatorPointBackward[i];
            case 9:
                return new DateValidatorPointForward[i];
            case 10:
                return new DownloadRequest[i];
            case 11:
                return new DrmInitData[i];
            case 12:
                return new GetRestoreCredentialRequest[i];
            case 13:
                return new GetRestoreCredentialResponse[i];
            case 14:
                return new IntentSenderRequest[i];
            case 15:
                return new JWT[i];
            case 16:
                return new LineAccessToken[i];
            case 17:
                return new LineApiError[i];
            case 18:
                return new LineAuthenticationConfig[i];
            case 19:
                return new LineAuthenticationParams[i];
            case 20:
                return new LineCredential[i];
            case 21:
                return new LineFriendProfile[i];
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new LineGroup[i];
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new LineIdToken[i];
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new LineLoginResult[i];
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new LineProfile[i];
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new MediaBrowserCompat$MediaItem[i];
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new MediaDescriptionCompat[i];
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new MediaMetadataCompat[i];
            default:
                return new MediaSessionCompat$QueueItem[i];
        }
    }
}
