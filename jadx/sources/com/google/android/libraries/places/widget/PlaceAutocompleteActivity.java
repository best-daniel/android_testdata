package com.google.android.libraries.places.widget;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.widget.internal.autocomplete.ui.BaseAutocompleteImplFragment;
import defpackage.ylf;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaceAutocompleteActivity extends ylf {
    public Status e;

    public final void m(Status status) {
        status.getClass();
        if (status.a != 16) {
            this.e = status;
            l(status);
            return;
        }
        Status status2 = this.e;
        if (status2 == null) {
            k(0, null, null, status);
        } else {
            k(2, null, null, status2);
            this.e = null;
        }
    }

    @Override // defpackage.ylf, androidx.fragment.app.g, defpackage.g23, defpackage.f23, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BaseAutocompleteImplFragment baseAutocompleteImplFragment = this.d;
        if (baseAutocompleteImplFragment != null) {
            baseAutocompleteImplFragment.o2 = this;
        }
    }
}
