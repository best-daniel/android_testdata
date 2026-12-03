package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ a0(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new zzfn(Long.valueOf(parcel.readLong()), parcel.readString(), Integer.valueOf(parcel.readInt()));
            case 1:
                String string = null;
                ContentBlock contentBlock = (ContentBlock) parcel.readParcelable(NeighborhoodSummary.class.getClassLoader());
                ContentBlock contentBlock2 = (ContentBlock) parcel.readParcelable(NeighborhoodSummary.class.getClassLoader());
                Uri uri = (Uri) parcel.readParcelable(NeighborhoodSummary.class.getClassLoader());
                String string2 = parcel.readInt() == 0 ? parcel.readString() : null;
                if (parcel.readInt() == 0) {
                    string = parcel.readString();
                }
                return new zzfp(contentBlock, contentBlock2, uri, string2, string);
            case 2:
                return new zzfx((TimeOfWeek) parcel.readParcelable(Period.class.getClassLoader()), (TimeOfWeek) parcel.readParcelable(Period.class.getClassLoader()));
            case 3:
                return new zzfz(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? parcel.readString() : null, (AuthorAttributions) parcel.readParcelable(PhotoMetadata.class.getClassLoader()), (Uri) parcel.readParcelable(PhotoMetadata.class.getClassLoader()), (Uri) parcel.readParcelable(PhotoMetadata.class.getClassLoader()));
            case 4:
                return new zzgd(parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
            case 5:
                String string3 = null;
                String string4 = parcel.readString();
                String string5 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string6 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string7 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string8 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string9 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string10 = parcel.readInt() == 0 ? parcel.readString() : null;
                ArrayList arrayList = parcel.readArrayList(PostalAddress.class.getClassLoader());
                ArrayList arrayList2 = parcel.readArrayList(PostalAddress.class.getClassLoader());
                if (parcel.readInt() == 0) {
                    string3 = parcel.readString();
                }
                return new zzgf(string4, string5, string6, string7, string8, string9, string10, arrayList, arrayList2, string3);
            case 6:
                return new zzgh((Money) parcel.readParcelable(PriceRange.class.getClassLoader()), (Money) parcel.readParcelable(PriceRange.class.getClassLoader()));
            case 7:
                return new zzgj((LatLng) parcel.readParcelable(RectangularBounds.class.getClassLoader()), (LatLng) parcel.readParcelable(RectangularBounds.class.getClassLoader()));
            case 8:
                return new zzgl(parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, Double.valueOf(parcel.readDouble()), (AuthorAttribution) parcel.readParcelable(Review.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? parcel.readString() : null, (Uri) parcel.readParcelable(Review.class.getClassLoader()), (LocalDate) parcel.readParcelable(Review.class.getClassLoader()), (Uri) parcel.readParcelable(Review.class.getClassLoader()));
            case 9:
                String string11 = null;
                String string12 = parcel.readString();
                zzcz zzczVar = (zzcz) parcel.readParcelable(zzhx.class.getClassLoader());
                Integer numValueOf = parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null;
                String string13 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string14 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string15 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string16 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string17 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string18 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string19 = parcel.readInt() == 0 ? parcel.readString() : null;
                if (parcel.readInt() == 0) {
                    string11 = parcel.readString();
                }
                return new zzgn(string12, zzczVar, numValueOf, string13, string14, string15, string16, string17, string18, string19, string11, (LocalDate) parcel.readParcelable(zzhx.class.getClassLoader()));
            case 10:
                return new zzgp((zzhx) parcel.readParcelable(zzhz.class.getClassLoader()), parcel.readArrayList(zzhz.class.getClassLoader()));
            case 11:
                return new zzgr(parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, (Uri) parcel.readParcelable(ReviewSummary.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, (Uri) parcel.readParcelable(ReviewSummary.class.getClassLoader()));
            case 12:
                return new zzgt(parcel.readInt() == 1, parcel.readInt() == 1, parcel.readInt() == 1, parcel.readInt() == 1);
            case 13:
                return new zzgx(parcel.readArrayList(RoutingSummary.class.getClassLoader()), (Uri) parcel.readParcelable(RoutingSummary.class.getClassLoader()));
            case 14:
                return new zzgz((Polyline) parcel.readParcelable(SearchAlongRouteParameters.class.getClassLoader()));
            case 15:
                return new zzhb((LocalDate) parcel.readParcelable(SpecialDay.class.getClassLoader()), parcel.readInt() == 1);
            case 16:
                return new zzhd(parcel.readString(), parcel.readString());
            default:
                return new zzhf((LocalDate) parcel.readParcelable(TimeOfWeek.class.getClassLoader()), (DayOfWeek) parcel.readParcelable(TimeOfWeek.class.getClassLoader()), (LocalTime) parcel.readParcelable(TimeOfWeek.class.getClassLoader()), parcel.readInt() == 1);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zzfn[i];
            case 1:
                return new zzfp[i];
            case 2:
                return new zzfx[i];
            case 3:
                return new zzfz[i];
            case 4:
                return new zzgd[i];
            case 5:
                return new zzgf[i];
            case 6:
                return new zzgh[i];
            case 7:
                return new zzgj[i];
            case 8:
                return new zzgl[i];
            case 9:
                return new zzgn[i];
            case 10:
                return new zzgp[i];
            case 11:
                return new zzgr[i];
            case 12:
                return new zzgt[i];
            case 13:
                return new zzgx[i];
            case 14:
                return new zzgz[i];
            case 15:
                return new zzhb[i];
            case 16:
                return new zzhd[i];
            default:
                return new zzhf[i];
        }
    }
}
