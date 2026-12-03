package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class SubDestination implements Parcelable {
    public static SubDestination c(String str, String str2) {
        if (str == null) {
            s16.u("Null id");
            return null;
        }
        if (str2 != null) {
            return new zzhd(str, str2);
        }
        s16.u("Null name");
        return null;
    }

    public abstract String a();

    public abstract String b();
}
