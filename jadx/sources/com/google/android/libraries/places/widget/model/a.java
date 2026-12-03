package com.google.android.libraries.places.widget.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oq3;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 3;
        switch (this.a) {
            case 0:
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (string2 != null) {
                    if (string2.equals("UNSPECIFIED")) {
                        i = 1;
                    } else if (string2.equals("MOST_RELEVANT")) {
                        i = 2;
                    } else if (!string2.equals("NEWEST")) {
                        oq3.n("No enum constant com.google.android.libraries.places.widget.model.SearchMediaOptions.RankPreference.".concat(string2));
                    }
                    return new zzk(string, i);
                }
                s16.u("Name is null");
                i = 0;
                return new zzk(string, i);
            default:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                if (string4 != null) {
                    if (string4.equals("UNSPECIFIED")) {
                        i = 1;
                    } else if (string4.equals("MOST_RELEVANT")) {
                        i = 2;
                    } else if (!string4.equals("NEWEST")) {
                        if (string4.equals("HIGHEST_RATING")) {
                            i = 4;
                        } else if (string4.equals("LOWEST_RATING")) {
                            i = 5;
                        } else {
                            oq3.n("No enum constant com.google.android.libraries.places.widget.model.SearchReviewsOptions.RankPreference.".concat(string4));
                        }
                    }
                    return new zzm(string3, i);
                }
                s16.u("Name is null");
                i = 0;
                return new zzm(string3, i);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zzk[i];
            default:
                return new zzm[i];
        }
    }
}
