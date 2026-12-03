package com.google.android.libraries.places.api.model;

import android.os.ParcelUuid;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzv extends AutocompleteSessionToken {
    public final ParcelUuid a;

    public zzv(ParcelUuid parcelUuid) {
        if (parcelUuid != null) {
            this.a = parcelUuid;
        } else {
            s16.u("Null UUID");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.AutocompleteSessionToken
    public final ParcelUuid b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AutocompleteSessionToken) {
            return this.a.equals(((AutocompleteSessionToken) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }
}
