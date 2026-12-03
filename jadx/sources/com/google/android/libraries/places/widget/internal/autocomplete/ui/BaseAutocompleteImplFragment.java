package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.internal.zzse;
import com.google.android.libraries.places.internal.zzsy;
import com.google.android.libraries.places.internal.zzto;
import com.google.android.libraries.places.widget.BasicPlaceAutocompleteActivity;
import com.google.android.libraries.places.widget.PlaceAutocompleteActivity;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import com.pickle.client.R;
import defpackage.b66;
import defpackage.c44;
import defpackage.cmf;
import defpackage.d44;
import defpackage.dnf;
import defpackage.eo0;
import defpackage.f45;
import defpackage.fy0;
import defpackage.he0;
import defpackage.hx4;
import defpackage.hzc;
import defpackage.kpf;
import defpackage.kw;
import defpackage.lu6;
import defpackage.ms2;
import defpackage.ny7;
import defpackage.ol;
import defpackage.otc;
import defpackage.pgf;
import defpackage.qnd;
import defpackage.r0d;
import defpackage.rue;
import defpackage.si3;
import defpackage.smf;
import defpackage.t58;
import defpackage.up9;
import defpackage.yjf;
import defpackage.yo9;
import defpackage.z85;
import defpackage.zmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class BaseAutocompleteImplFragment extends Fragment {
    public final zzse k2;
    public String l2;
    public dnf m2;
    public BasicPlaceAutocompleteActivity n2;
    public PlaceAutocompleteActivity o2;
    public EditText p2;
    public RecyclerView q2;
    public View r2;
    public View s2;
    public LinearLayout t2;
    public LinearLayout u2;
    public TextView v2;
    public zmd w2;
    public final lu6 x2;
    public boolean y2;
    public final int z2;

    public BaseAutocompleteImplFragment(int i, zzse zzseVar, int i2) {
        this.g2 = i;
        this.x2 = new lu6(this, 1);
        this.y2 = false;
        this.k2 = zzseVar;
        this.z2 = i2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void B() {
        this.R1 = true;
        this.m2.h();
    }

    @Override // androidx.fragment.app.Fragment
    public final void C() {
        this.R1 = true;
        this.m2.g();
    }

    @Override // androidx.fragment.app.Fragment
    public final void D(Bundle bundle) {
        bundle.putBoolean("arg-show-legal-disclosures", this.y2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void G(final View view, Bundle bundle) {
        hzc hzcVarI;
        try {
            g gVarJ = J();
            Window window = gVarJ.getWindow();
            int i = 1;
            if ((gVarJ instanceof kw) && (hzcVarI = ((kw) gVarJ).i()) != null && !hzcVarI.p) {
                hzcVarI.p = true;
                hzcVarI.f(false);
            }
            int i2 = this.z2;
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(gVarJ, i2);
            TypedValue typedValue = new TypedValue();
            if (contextThemeWrapper.getTheme().resolveAttribute(R.attr.placesColorSurface, typedValue, true)) {
                window.setBackgroundDrawable(new ColorDrawable(typedValue.data));
            }
            this.p2 = (EditText) view.findViewById(R.id.autocomplete_search_bar_edit_text);
            this.q2 = (RecyclerView) view.findViewById(R.id.autocomplete_prediction_list);
            this.r2 = view.findViewById(R.id.autocomplete_back_image_button);
            this.s2 = view.findViewById(R.id.autocomplete_clear_image_button);
            this.t2 = (LinearLayout) view.findViewById(R.id.autocomplete_google_maps_attribution_image_container);
            this.u2 = (LinearLayout) view.findViewById(R.id.autocomplete_message_container);
            this.v2 = (TextView) view.findViewById(R.id.autocomplete_message_text_view);
            ((ImageButton) view.findViewById(R.id.autocomplete_disclosure_icon)).setOnClickListener(new rue(this, 0));
            this.l2 = ol.h(L(), R.string.autocomplete_no_matching_results_for_query);
            this.p2.addTextChangedListener(this.x2);
            this.p2.setOnFocusChangeListener(new yjf());
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: t1f
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final /* synthetic */ WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    View view3 = view;
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMargins(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
                        view3.setLayoutParams(marginLayoutParams);
                    }
                    return windowInsets;
                }
            });
            this.r2.setOnClickListener(new rue(this, 1));
            this.s2.setOnClickListener(new rue(this, 2));
            r0d r0dVar = new r0d(this, 12);
            zzse zzseVar = this.k2;
            this.w2 = new zmd(r0dVar, zzseVar, i2);
            RecyclerView recyclerView = this.q2;
            L();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            this.q2.setItemAnimator(new cmf(l()));
            this.q2.setAdapter(this.w2);
            this.q2.h(new hx4(this, 1));
            AutocompleteUiCustomization autocompleteUiCustomizationL = zzseVar.l();
            if (autocompleteUiCustomizationL != null) {
                String strH = autocompleteUiCustomizationL.d;
                if (strH == null) {
                    strH = ol.h(L(), R.string.autocomplete_search_hint);
                }
                this.p2.setHint(strH);
                String str = autocompleteUiCustomizationL.b;
                if (str != null) {
                    this.l2 = str;
                }
            }
            Context contextI = i();
            if (contextI != null) {
                int iF = he0.f(contextI, i2);
                ((ImageView) M().findViewById(R.id.autocomplete_google_maps_attribution_image)).setColorFilter(iF);
                ((ImageButton) M().findViewById(R.id.autocomplete_disclosure_icon)).setColorFilter(iF);
            }
            t58 t58VarA = this.m2.a();
            z85 z85Var = this.c2;
            if (z85Var == null) {
                throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
            }
            t58VarA.e(z85Var, new d44(i, this));
            if (bundle != null) {
                boolean z = bundle.getBoolean("arg-show-legal-disclosures");
                this.y2 = z;
                if (z) {
                    R();
                }
            }
            this.m2.j();
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    public final void R() {
        this.y2 = true;
        Context contextL = L();
        f45 f45Var = b66.b;
        kpf kpfVar = new kpf(contextL, this.z2, up9.e);
        kpfVar.setOnDismissListener(new c44(1, this));
        kpfVar.show();
    }

    @Override // androidx.fragment.app.Fragment
    public final void v(Bundle bundle) {
        super.v(bundle);
        try {
            qnd qndVarL = fy0.l(L(), this.z2);
            zzsy zzsyVar = new zzsy(qndVarL.p(), qndVarL.q(), qndVarL.r(), qndVarL.s(), qndVarL.t());
            zzse zzseVar = this.k2;
            int i = 4;
            smf smfVar = new smf(J().getApplication(), zzseVar, zzsyVar, zzseVar.a() == zzto.a ? 4 : 5);
            otc viewModelStore = getViewModelStore();
            si3 defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
            defaultViewModelCreationExtras.getClass();
            ny7 ny7Var = new ny7(viewModelStore, smfVar, defaultViewModelCreationExtras);
            ms2 ms2VarA = yo9.a(dnf.class);
            String strF = ms2VarA.f();
            if (strF == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            dnf dnfVar = (dnf) ny7Var.x(ms2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strF));
            this.m2 = dnfVar;
            dnfVar.b(bundle);
            J().getOnBackPressedDispatcher().a(this, new eo0(this, false, i));
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    public /* synthetic */ BaseAutocompleteImplFragment(int i, zzse zzseVar, int i2, byte[] bArr) {
        this(i, zzseVar, i2);
    }
}
