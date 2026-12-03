package defpackage;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzse;
import com.google.android.libraries.places.widget.BasicPlaceAutocompleteActivity;
import com.google.android.libraries.places.widget.PlaceAutocompleteActivity;
import com.google.android.libraries.places.widget.internal.autocomplete.ui.BaseAutocompleteImplFragment;
import com.pickle.client.R;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d44 implements hh8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ d44(int i, Fragment fragment) {
        this.a = i;
        this.b = fragment;
    }

    @Override // defpackage.hh8
    public final void a(Object obj) {
        int i = this.a;
        Fragment fragment = this.b;
        switch (i) {
            case 0:
                f44 f44Var = (f44) fragment;
                if (((a37) obj) == null || !f44Var.r2) {
                    return;
                }
                View viewM = f44Var.M();
                if (viewM.getParent() != null) {
                    oq3.j("DialogFragment can not be attached to a container view");
                    return;
                }
                if (f44Var.v2 != null) {
                    if (j.I(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + f44Var.v2);
                    }
                    f44Var.v2.setContentView(viewM);
                    return;
                }
                return;
            default:
                BaseAutocompleteImplFragment baseAutocompleteImplFragment = (BaseAutocompleteImplFragment) fragment;
                imf imfVar = (imf) obj;
                try {
                    baseAutocompleteImplFragment.s2.setVisibility(0);
                    baseAutocompleteImplFragment.u2.setVisibility(8);
                    int i2 = imfVar.g;
                    Status status = imfVar.f;
                    int i3 = i2 - 1;
                    if (i3 == 0) {
                        zzse zzseVar = baseAutocompleteImplFragment.k2;
                        if (TextUtils.isEmpty(zzseVar.c())) {
                            baseAutocompleteImplFragment.s2.setVisibility(8);
                            baseAutocompleteImplFragment.t2.setVisibility(8);
                        }
                        baseAutocompleteImplFragment.p2.requestFocus();
                        baseAutocompleteImplFragment.p2.setText(zzseVar.c());
                        EditText editText = baseAutocompleteImplFragment.p2;
                        editText.setSelection(editText.getText().length());
                        return;
                    }
                    if (i3 == 1) {
                        baseAutocompleteImplFragment.w2.k(null);
                        baseAutocompleteImplFragment.s2.setVisibility(8);
                        baseAutocompleteImplFragment.p2.getText().clear();
                        baseAutocompleteImplFragment.t2.setVisibility(8);
                        return;
                    }
                    switch (i3) {
                        case 4:
                            b66 b66Var = imfVar.b;
                            baseAutocompleteImplFragment.w2.k(b66Var);
                            baseAutocompleteImplFragment.t2.setVisibility(0);
                            if (b66Var == null || b66Var.isEmpty()) {
                                return;
                            }
                            baseAutocompleteImplFragment.q2.announceForAccessibility(baseAutocompleteImplFragment.l().getQuantityString(R.plurals.places_autocomplete_predictions_available, b66Var.size(), Integer.valueOf(b66Var.size())));
                            return;
                        case 5:
                            baseAutocompleteImplFragment.w2.k(null);
                            baseAutocompleteImplFragment.v2.setText(baseAutocompleteImplFragment.l2);
                            baseAutocompleteImplFragment.u2.setVisibility(0);
                            baseAutocompleteImplFragment.t2.setVisibility(0);
                            return;
                        case 6:
                            baseAutocompleteImplFragment.w2.k(null);
                            BasicPlaceAutocompleteActivity basicPlaceAutocompleteActivity = baseAutocompleteImplFragment.n2;
                            if (basicPlaceAutocompleteActivity != null) {
                                status.getClass();
                                basicPlaceAutocompleteActivity.m(status);
                            }
                            PlaceAutocompleteActivity placeAutocompleteActivity = baseAutocompleteImplFragment.o2;
                            if (placeAutocompleteActivity != null) {
                                status.getClass();
                                placeAutocompleteActivity.m(status);
                            }
                            baseAutocompleteImplFragment.v2.setText(ol.h(baseAutocompleteImplFragment.L(), R.string.autocomplete_error_loading_results_message));
                            baseAutocompleteImplFragment.u2.setVisibility(0);
                            baseAutocompleteImplFragment.t2.setVisibility(8);
                            return;
                        case 7:
                            BasicPlaceAutocompleteActivity basicPlaceAutocompleteActivity2 = baseAutocompleteImplFragment.n2;
                            Status status2 = Status.e;
                            if (basicPlaceAutocompleteActivity2 != null) {
                                Place place = imfVar.c;
                                place.getClass();
                                basicPlaceAutocompleteActivity2.j(-1, place, status2);
                            }
                            PlaceAutocompleteActivity placeAutocompleteActivity2 = baseAutocompleteImplFragment.o2;
                            if (placeAutocompleteActivity2 != null) {
                                AutocompletePrediction autocompletePrediction = imfVar.d;
                                autocompletePrediction.getClass();
                                AutocompleteSessionToken autocompleteSessionToken = imfVar.e;
                                autocompleteSessionToken.getClass();
                                placeAutocompleteActivity2.k(-1, autocompletePrediction, autocompleteSessionToken, status2);
                                return;
                            }
                            return;
                        case 8:
                            BasicPlaceAutocompleteActivity basicPlaceAutocompleteActivity3 = baseAutocompleteImplFragment.n2;
                            if (basicPlaceAutocompleteActivity3 != null) {
                                status.getClass();
                                basicPlaceAutocompleteActivity3.m(status);
                            }
                            PlaceAutocompleteActivity placeAutocompleteActivity3 = baseAutocompleteImplFragment.o2;
                            if (placeAutocompleteActivity3 != null) {
                                status.getClass();
                                placeAutocompleteActivity3.m(status);
                            }
                            if (status != null && !status.equals(Status.Y)) {
                                baseAutocompleteImplFragment.v2.setText(ol.h(baseAutocompleteImplFragment.L(), R.string.autocomplete_error_loading_results_message));
                                baseAutocompleteImplFragment.u2.setVisibility(0);
                            }
                            baseAutocompleteImplFragment.t2.setVisibility(8);
                            return;
                        default:
                            return;
                    }
                } catch (Error | RuntimeException e) {
                    pgf.b(e);
                    throw e;
                }
        }
    }
}
