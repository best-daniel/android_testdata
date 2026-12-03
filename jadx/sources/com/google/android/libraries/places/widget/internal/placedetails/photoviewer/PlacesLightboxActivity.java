package com.google.android.libraries.places.widget.internal.placedetails.photoviewer;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.fragment.app.j;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.a;
import com.google.android.libraries.places.internal.zzum;
import com.google.android.libraries.places.widget.internal.placedetails.photoviewer.PlacesLightboxActivity;
import com.google.android.libraries.places.widget.internal.placedetails.photoviewer.zze;
import com.pickle.client.R;
import defpackage.aj4;
import defpackage.b84;
import defpackage.bn4;
import defpackage.bs2;
import defpackage.bxb;
import defpackage.c4e;
import defpackage.cxb;
import defpackage.d26;
import defpackage.eqf;
import defpackage.fa4;
import defpackage.fq0;
import defpackage.fq6;
import defpackage.hgf;
import defpackage.hi8;
import defpackage.hzc;
import defpackage.j27;
import defpackage.jgf;
import defpackage.jt9;
import defpackage.jv2;
import defpackage.k91;
import defpackage.kn9;
import defpackage.ksc;
import defpackage.kw;
import defpackage.lb8;
import defpackage.n68;
import defpackage.ppf;
import defpackage.pt9;
import defpackage.q53;
import defpackage.qu6;
import defpackage.rg6;
import defpackage.ro0;
import defpackage.rsc;
import defpackage.the;
import defpackage.vff;
import defpackage.vof;
import defpackage.wi9;
import defpackage.ys9;
import defpackage.zrf;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class PlacesLightboxActivity extends kw {
    public static final /* synthetic */ fq6[] y1 = {new n68(PlacesLightboxActivity.class, "themeResId", "getThemeResId()I", 0)};
    public int X = -1;
    public final d26 Y = new d26((char) 0, 12);
    public the Z;
    public ViewPager2 b;
    public ImageView c;
    public TextView d;
    public ArrayList e;
    public zzum f;
    public int g;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        zzum zzumVar = this.f;
        if (zzumVar != null) {
            zzumVar.h(this.g, this);
        }
    }

    public final int j() {
        Object obj = y1[0];
        d26 d26Var = this.Y;
        d26Var.getClass();
        obj.getClass();
        Integer num = (Integer) d26Var.b;
        if (num == null) {
            lb8.m("Property ", ((k91) obj).getName(), " should be initialized before get.");
            num = null;
        }
        return num.intValue();
    }

    public final void k(String str) {
        Uri uri = Uri.parse(str);
        uri.getClass();
        try {
            startActivity(new Intent("android.intent.action.VIEW", uri));
        } catch (ActivityNotFoundException unused) {
            new ppf(this, j()).show();
        }
    }

    public final void l(int i) {
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            rg6.l("pageDataList");
            throw null;
        }
        zze zzeVar = (zze) jv2.Q(i, arrayList);
        if (zzeVar != null) {
            TextView textView = this.d;
            if (textView == null) {
                rg6.l("userName");
                throw null;
            }
            textView.setText(zzeVar.d);
            jt9 jt9VarD = a.a(this).e.d(this);
            String str = zzeVar.e;
            jt9VarD.getClass();
            ys9 ys9VarF = new ys9(jt9VarD.a, jt9VarD, Drawable.class, jt9VarD.b).F(str);
            ys9VarF.getClass();
            fa4 fa4Var = fa4.b;
            ys9 ys9Var = (ys9) ys9VarF.u(new bs2());
            fq0 fq0VarG = new pt9().g(b84.b);
            fq0VarG.getClass();
            ys9 ys9VarZ = ys9Var.b((pt9) fq0VarG);
            ImageView imageView = this.c;
            if (imageView != null) {
                ys9VarZ.D(imageView);
            } else {
                rg6.l("userProfileImageView");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.g, defpackage.g23, defpackage.f23, android.app.Activity
    public final void onCreate(Bundle bundle) {
        kn9 adapter;
        Bundle extras = getIntent().getExtras();
        if (extras == null || !extras.containsKey("extra-theme-res-id") || !extras.containsKey("extra-photo-page-data-list") || !extras.containsKey("extra-analytics-reporter") || !extras.containsKey("extra-start-index")) {
            Log.e("PlacesLightboxActivity", "The activity was started without required extras. Finishing.");
            super.onCreate(bundle);
            finish();
            return;
        }
        final int i = 0;
        this.g = bundle != null ? bundle.getInt("extra-number-of-photos-shown-in-gallery") : 0;
        this.X = bundle != null ? bundle.getInt("extra-previous-photo-index") : -1;
        int i2 = extras.getInt("extra-theme-res-id");
        fq6 fq6Var = y1[0];
        Integer numValueOf = Integer.valueOf(i2);
        d26 d26Var = this.Y;
        d26Var.getClass();
        fq6Var.getClass();
        d26Var.b = numValueOf;
        setTheme(j());
        super.onCreate(bundle);
        setContentView(R.layout.places_lightbox_activity);
        this.Z = new the(this, j(), 23);
        hzc hzcVarI = i();
        final int i3 = 1;
        if (hzcVarI != null && !hzcVarI.p) {
            hzcVarI.p = true;
            hzcVarI.f(false);
        }
        aj4.a(this, new cxb(0, 0, 0, new bxb(i)), new cxb(aj4.a, aj4.b, 0, new bxb(i)));
        View viewFindViewById = findViewById(R.id.photo_pager);
        viewFindViewById.getClass();
        this.b = (ViewPager2) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.profile_image);
        viewFindViewById2.getClass();
        this.c = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.user_name);
        viewFindViewById3.getClass();
        this.d = (TextView) viewFindViewById3;
        PageSelectionIndicator pageSelectionIndicator = (PageSelectionIndicator) findViewById(R.id.selection_indicator);
        View viewFindViewById4 = findViewById(R.id.close_button);
        View viewFindViewById5 = findViewById(R.id.more_button);
        View viewFindViewById6 = findViewById(R.id.user_profile_container);
        View viewFindViewById7 = findViewById(R.id.top_ui_container);
        zzum zzumVar = (zzum) ro0.k(extras, "extra-analytics-reporter", zzum.class);
        this.f = zzumVar;
        if (zzumVar.zzb() == null) {
            hgf hgfVarA = jgf.a(getApplicationContext());
            hgfVarA.c = 4;
            jgf jgfVarA = hgfVarA.a();
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            zzum zzumVar2 = this.f;
            if (zzumVar2 == null) {
                rg6.l("analyticsReporter");
                throw null;
            }
            c4e c4eVarG = zrf.g(applicationContext, jgfVarA, zzumVar2.zza());
            zzum zzumVar3 = this.f;
            if (zzumVar3 == null) {
                rg6.l("analyticsReporter");
                throw null;
            }
            zzumVar3.B((eqf) ((c4e) vof.c(c4eVarG, c4e.class)).b.zzb());
        }
        final int i4 = 2;
        viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: alf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                int i5 = i4;
                final PlacesLightboxActivity placesLightboxActivity = this;
                switch (i5) {
                    case 0:
                        fq6[] fq6VarArr = PlacesLightboxActivity.y1;
                        view.getClass();
                        PopupMenu popupMenu = new PopupMenu(placesLightboxActivity, view);
                        popupMenu.getMenuInflater().inflate(R.menu.photo_more_menu, popupMenu.getMenu());
                        ArrayList arrayList = placesLightboxActivity.e;
                        if (arrayList == null) {
                            rg6.l("pageDataList");
                            throw null;
                        }
                        ViewPager2 viewPager2 = placesLightboxActivity.b;
                        if (viewPager2 == null) {
                            rg6.l("viewPager");
                            throw null;
                        }
                        final zze zzeVar = (zze) jv2.Q(viewPager2.getCurrentItem(), arrayList);
                        String str2 = zzeVar != null ? zzeVar.g : null;
                        if (str2 == null || str2.length() == 0) {
                            popupMenu.getMenu().removeItem(R.id.open_photo_in_maps);
                        }
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: tnf
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                String str3;
                                String str4;
                                fq6[] fq6VarArr2 = PlacesLightboxActivity.y1;
                                menuItem.getClass();
                                int itemId = menuItem.getItemId();
                                zze zzeVar2 = zzeVar;
                                PlacesLightboxActivity placesLightboxActivity2 = placesLightboxActivity;
                                if (itemId == R.id.report_a_photo) {
                                    if (zzeVar2 != null && (str4 = zzeVar2.c) != null) {
                                        zzum zzumVar4 = placesLightboxActivity2.f;
                                        if (zzumVar4 == null) {
                                            rg6.l("analyticsReporter");
                                            throw null;
                                        }
                                        zzumVar4.i(placesLightboxActivity2);
                                        zzum zzumVar5 = placesLightboxActivity2.f;
                                        if (zzumVar5 == null) {
                                            rg6.l("analyticsReporter");
                                            throw null;
                                        }
                                        zzumVar5.z(placesLightboxActivity2);
                                        placesLightboxActivity2.k(str4);
                                        return true;
                                    }
                                } else {
                                    if (itemId != R.id.open_photo_in_maps) {
                                        return false;
                                    }
                                    zzum zzumVar6 = placesLightboxActivity2.f;
                                    if (zzumVar6 == null) {
                                        rg6.l("analyticsReporter");
                                        throw null;
                                    }
                                    zzumVar6.u(placesLightboxActivity2);
                                    if (zzeVar2 != null && (str3 = zzeVar2.g) != null) {
                                        placesLightboxActivity2.k(str3);
                                    }
                                }
                                return true;
                            }
                        });
                        popupMenu.show();
                        return;
                    case 1:
                        ArrayList arrayList2 = placesLightboxActivity.e;
                        if (arrayList2 == null) {
                            rg6.l("pageDataList");
                            throw null;
                        }
                        ViewPager2 viewPager3 = placesLightboxActivity.b;
                        if (viewPager3 == null) {
                            rg6.l("viewPager");
                            throw null;
                        }
                        zze zzeVar2 = (zze) jv2.Q(viewPager3.getCurrentItem(), arrayList2);
                        if (zzeVar2 != null && (str = zzeVar2.f) != null) {
                            placesLightboxActivity.k(str);
                        }
                        zzum zzumVar4 = placesLightboxActivity.f;
                        if (zzumVar4 != null) {
                            zzumVar4.t(placesLightboxActivity);
                            return;
                        } else {
                            rg6.l("analyticsReporter");
                            throw null;
                        }
                    default:
                        zzum zzumVar5 = placesLightboxActivity.f;
                        if (zzumVar5 == null) {
                            rg6.l("analyticsReporter");
                            throw null;
                        }
                        zzumVar5.C(placesLightboxActivity);
                        placesLightboxActivity.finish();
                        return;
                }
            }
        });
        viewFindViewById5.setOnClickListener(new View.OnClickListener() { // from class: alf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                int i5 = i;
                final PlacesLightboxActivity placesLightboxActivity = this;
                switch (i5) {
                    case 0:
                        fq6[] fq6VarArr = PlacesLightboxActivity.y1;
                        view.getClass();
                        PopupMenu popupMenu = new PopupMenu(placesLightboxActivity, view);
                        popupMenu.getMenuInflater().inflate(R.menu.photo_more_menu, popupMenu.getMenu());
                        ArrayList arrayList = placesLightboxActivity.e;
                        if (arrayList == null) {
                            rg6.l("pageDataList");
                            throw null;
                        }
                        ViewPager2 viewPager2 = placesLightboxActivity.b;
                        if (viewPager2 == null) {
                            rg6.l("viewPager");
                            throw null;
                        }
                        final zze zzeVar = (zze) jv2.Q(viewPager2.getCurrentItem(), arrayList);
                        String str2 = zzeVar != null ? zzeVar.g : null;
                        if (str2 == null || str2.length() == 0) {
                            popupMenu.getMenu().removeItem(R.id.open_photo_in_maps);
                        }
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: tnf
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                String str3;
                                String str4;
                                fq6[] fq6VarArr2 = PlacesLightboxActivity.y1;
                                menuItem.getClass();
                                int itemId = menuItem.getItemId();
                                zze zzeVar2 = zzeVar;
                                PlacesLightboxActivity placesLightboxActivity2 = placesLightboxActivity;
                                if (itemId == R.id.report_a_photo) {
                                    if (zzeVar2 != null && (str4 = zzeVar2.c) != null) {
                                        zzum zzumVar4 = placesLightboxActivity2.f;
                                        if (zzumVar4 == null) {
                                            rg6.l("analyticsReporter");
                                            throw null;
                                        }
                                        zzumVar4.i(placesLightboxActivity2);
                                        zzum zzumVar5 = placesLightboxActivity2.f;
                                        if (zzumVar5 == null) {
                                            rg6.l("analyticsReporter");
                                            throw null;
                                        }
                                        zzumVar5.z(placesLightboxActivity2);
                                        placesLightboxActivity2.k(str4);
                                        return true;
                                    }
                                } else {
                                    if (itemId != R.id.open_photo_in_maps) {
                                        return false;
                                    }
                                    zzum zzumVar6 = placesLightboxActivity2.f;
                                    if (zzumVar6 == null) {
                                        rg6.l("analyticsReporter");
                                        throw null;
                                    }
                                    zzumVar6.u(placesLightboxActivity2);
                                    if (zzeVar2 != null && (str3 = zzeVar2.g) != null) {
                                        placesLightboxActivity2.k(str3);
                                    }
                                }
                                return true;
                            }
                        });
                        popupMenu.show();
                        return;
                    case 1:
                        ArrayList arrayList2 = placesLightboxActivity.e;
                        if (arrayList2 == null) {
                            rg6.l("pageDataList");
                            throw null;
                        }
                        ViewPager2 viewPager3 = placesLightboxActivity.b;
                        if (viewPager3 == null) {
                            rg6.l("viewPager");
                            throw null;
                        }
                        zze zzeVar2 = (zze) jv2.Q(viewPager3.getCurrentItem(), arrayList2);
                        if (zzeVar2 != null && (str = zzeVar2.f) != null) {
                            placesLightboxActivity.k(str);
                        }
                        zzum zzumVar4 = placesLightboxActivity.f;
                        if (zzumVar4 != null) {
                            zzumVar4.t(placesLightboxActivity);
                            return;
                        } else {
                            rg6.l("analyticsReporter");
                            throw null;
                        }
                    default:
                        zzum zzumVar5 = placesLightboxActivity.f;
                        if (zzumVar5 == null) {
                            rg6.l("analyticsReporter");
                            throw null;
                        }
                        zzumVar5.C(placesLightboxActivity);
                        placesLightboxActivity.finish();
                        return;
                }
            }
        });
        viewFindViewById6.setOnClickListener(new View.OnClickListener() { // from class: alf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                int i5 = i3;
                final PlacesLightboxActivity placesLightboxActivity = this;
                switch (i5) {
                    case 0:
                        fq6[] fq6VarArr = PlacesLightboxActivity.y1;
                        view.getClass();
                        PopupMenu popupMenu = new PopupMenu(placesLightboxActivity, view);
                        popupMenu.getMenuInflater().inflate(R.menu.photo_more_menu, popupMenu.getMenu());
                        ArrayList arrayList = placesLightboxActivity.e;
                        if (arrayList == null) {
                            rg6.l("pageDataList");
                            throw null;
                        }
                        ViewPager2 viewPager2 = placesLightboxActivity.b;
                        if (viewPager2 == null) {
                            rg6.l("viewPager");
                            throw null;
                        }
                        final zze zzeVar = (zze) jv2.Q(viewPager2.getCurrentItem(), arrayList);
                        String str2 = zzeVar != null ? zzeVar.g : null;
                        if (str2 == null || str2.length() == 0) {
                            popupMenu.getMenu().removeItem(R.id.open_photo_in_maps);
                        }
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: tnf
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                String str3;
                                String str4;
                                fq6[] fq6VarArr2 = PlacesLightboxActivity.y1;
                                menuItem.getClass();
                                int itemId = menuItem.getItemId();
                                zze zzeVar2 = zzeVar;
                                PlacesLightboxActivity placesLightboxActivity2 = placesLightboxActivity;
                                if (itemId == R.id.report_a_photo) {
                                    if (zzeVar2 != null && (str4 = zzeVar2.c) != null) {
                                        zzum zzumVar4 = placesLightboxActivity2.f;
                                        if (zzumVar4 == null) {
                                            rg6.l("analyticsReporter");
                                            throw null;
                                        }
                                        zzumVar4.i(placesLightboxActivity2);
                                        zzum zzumVar5 = placesLightboxActivity2.f;
                                        if (zzumVar5 == null) {
                                            rg6.l("analyticsReporter");
                                            throw null;
                                        }
                                        zzumVar5.z(placesLightboxActivity2);
                                        placesLightboxActivity2.k(str4);
                                        return true;
                                    }
                                } else {
                                    if (itemId != R.id.open_photo_in_maps) {
                                        return false;
                                    }
                                    zzum zzumVar6 = placesLightboxActivity2.f;
                                    if (zzumVar6 == null) {
                                        rg6.l("analyticsReporter");
                                        throw null;
                                    }
                                    zzumVar6.u(placesLightboxActivity2);
                                    if (zzeVar2 != null && (str3 = zzeVar2.g) != null) {
                                        placesLightboxActivity2.k(str3);
                                    }
                                }
                                return true;
                            }
                        });
                        popupMenu.show();
                        return;
                    case 1:
                        ArrayList arrayList2 = placesLightboxActivity.e;
                        if (arrayList2 == null) {
                            rg6.l("pageDataList");
                            throw null;
                        }
                        ViewPager2 viewPager3 = placesLightboxActivity.b;
                        if (viewPager3 == null) {
                            rg6.l("viewPager");
                            throw null;
                        }
                        zze zzeVar2 = (zze) jv2.Q(viewPager3.getCurrentItem(), arrayList2);
                        if (zzeVar2 != null && (str = zzeVar2.f) != null) {
                            placesLightboxActivity.k(str);
                        }
                        zzum zzumVar4 = placesLightboxActivity.f;
                        if (zzumVar4 != null) {
                            zzumVar4.t(placesLightboxActivity);
                            return;
                        } else {
                            rg6.l("analyticsReporter");
                            throw null;
                        }
                    default:
                        zzum zzumVar5 = placesLightboxActivity.f;
                        if (zzumVar5 == null) {
                            rg6.l("analyticsReporter");
                            throw null;
                        }
                        zzumVar5.C(placesLightboxActivity);
                        placesLightboxActivity.finish();
                        return;
                }
            }
        });
        viewFindViewById7.getClass();
        qu6 qu6Var = qu6.d;
        WeakHashMap weakHashMap = rsc.a;
        ksc.c(viewFindViewById7, qu6Var);
        pageSelectionIndicator.getClass();
        the theVar = this.Z;
        if (theVar == null) {
            rg6.l("themeDimensionHelper");
            throw null;
        }
        final float fU = theVar.u(36, R.dimen.gmp_sys_measurement_spacing_medium);
        ksc.c(pageSelectionIndicator, new hi8(this) { // from class: qqf
            @Override // defpackage.hi8
            public final n0d A(View view, n0d n0dVar) {
                int i5 = i4;
                float f = fU;
                switch (i5) {
                    case 0:
                        fq6[] fq6VarArr = PlacesLightboxActivity.y1;
                        view.getClass();
                        r96 r96VarI = n0dVar.a.i(519);
                        r96VarI.getClass();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            s16.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return null;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMarginStart((view.getLayoutDirection() == 1 ? r96VarI.c : r96VarI.a) + ((int) f));
                        view.setLayoutParams(marginLayoutParams);
                        return n0dVar;
                    case 1:
                        fq6[] fq6VarArr2 = PlacesLightboxActivity.y1;
                        view.getClass();
                        r96 r96VarI2 = n0dVar.a.i(519);
                        r96VarI2.getClass();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        if (layoutParams2 == null) {
                            s16.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return null;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.setMarginEnd((view.getLayoutDirection() == 1 ? r96VarI2.a : r96VarI2.c) + ((int) f));
                        view.setLayoutParams(marginLayoutParams2);
                        return n0dVar;
                    default:
                        fq6[] fq6VarArr3 = PlacesLightboxActivity.y1;
                        view.getClass();
                        r96 r96VarI3 = n0dVar.a.i(519);
                        r96VarI3.getClass();
                        int i6 = r96VarI3.a;
                        int i7 = r96VarI3.c;
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if (layoutParams3 == null) {
                            s16.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return null;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        int i8 = (int) f;
                        marginLayoutParams3.setMarginStart((view.getLayoutDirection() == 1 ? i7 : i6) + i8);
                        if (view.getLayoutDirection() != 1) {
                            i6 = i7;
                        }
                        marginLayoutParams3.setMarginEnd(i6 + i8);
                        view.setLayoutParams(marginLayoutParams3);
                        return n0dVar;
                }
            }
        });
        the theVar2 = this.Z;
        if (theVar2 == null) {
            rg6.l("themeDimensionHelper");
            throw null;
        }
        final float fU2 = theVar2.u(36, R.dimen.gmp_sys_measurement_spacing_medium);
        ksc.c(viewFindViewById4, new hi8(this) { // from class: qqf
            @Override // defpackage.hi8
            public final n0d A(View view, n0d n0dVar) {
                int i5 = i3;
                float f = fU2;
                switch (i5) {
                    case 0:
                        fq6[] fq6VarArr = PlacesLightboxActivity.y1;
                        view.getClass();
                        r96 r96VarI = n0dVar.a.i(519);
                        r96VarI.getClass();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            s16.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return null;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMarginStart((view.getLayoutDirection() == 1 ? r96VarI.c : r96VarI.a) + ((int) f));
                        view.setLayoutParams(marginLayoutParams);
                        return n0dVar;
                    case 1:
                        fq6[] fq6VarArr2 = PlacesLightboxActivity.y1;
                        view.getClass();
                        r96 r96VarI2 = n0dVar.a.i(519);
                        r96VarI2.getClass();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        if (layoutParams2 == null) {
                            s16.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return null;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.setMarginEnd((view.getLayoutDirection() == 1 ? r96VarI2.a : r96VarI2.c) + ((int) f));
                        view.setLayoutParams(marginLayoutParams2);
                        return n0dVar;
                    default:
                        fq6[] fq6VarArr3 = PlacesLightboxActivity.y1;
                        view.getClass();
                        r96 r96VarI3 = n0dVar.a.i(519);
                        r96VarI3.getClass();
                        int i6 = r96VarI3.a;
                        int i7 = r96VarI3.c;
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if (layoutParams3 == null) {
                            s16.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return null;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        int i8 = (int) f;
                        marginLayoutParams3.setMarginStart((view.getLayoutDirection() == 1 ? i7 : i6) + i8);
                        if (view.getLayoutDirection() != 1) {
                            i6 = i7;
                        }
                        marginLayoutParams3.setMarginEnd(i6 + i8);
                        view.setLayoutParams(marginLayoutParams3);
                        return n0dVar;
                }
            }
        });
        the theVar3 = this.Z;
        if (theVar3 == null) {
            rg6.l("themeDimensionHelper");
            throw null;
        }
        final float fU3 = theVar3.u(36, R.dimen.gmp_sys_measurement_spacing_medium);
        ksc.c(viewFindViewById6, new hi8(this) { // from class: qqf
            @Override // defpackage.hi8
            public final n0d A(View view, n0d n0dVar) {
                int i5 = i;
                float f = fU3;
                switch (i5) {
                    case 0:
                        fq6[] fq6VarArr = PlacesLightboxActivity.y1;
                        view.getClass();
                        r96 r96VarI = n0dVar.a.i(519);
                        r96VarI.getClass();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            s16.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return null;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMarginStart((view.getLayoutDirection() == 1 ? r96VarI.c : r96VarI.a) + ((int) f));
                        view.setLayoutParams(marginLayoutParams);
                        return n0dVar;
                    case 1:
                        fq6[] fq6VarArr2 = PlacesLightboxActivity.y1;
                        view.getClass();
                        r96 r96VarI2 = n0dVar.a.i(519);
                        r96VarI2.getClass();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        if (layoutParams2 == null) {
                            s16.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return null;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.setMarginEnd((view.getLayoutDirection() == 1 ? r96VarI2.a : r96VarI2.c) + ((int) f));
                        view.setLayoutParams(marginLayoutParams2);
                        return n0dVar;
                    default:
                        fq6[] fq6VarArr3 = PlacesLightboxActivity.y1;
                        view.getClass();
                        r96 r96VarI3 = n0dVar.a.i(519);
                        r96VarI3.getClass();
                        int i6 = r96VarI3.a;
                        int i7 = r96VarI3.c;
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if (layoutParams3 == null) {
                            s16.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            return null;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        int i8 = (int) f;
                        marginLayoutParams3.setMarginStart((view.getLayoutDirection() == 1 ? i7 : i6) + i8);
                        if (view.getLayoutDirection() != 1) {
                            i6 = i7;
                        }
                        marginLayoutParams3.setMarginEnd(i6 + i8);
                        view.setLayoutParams(marginLayoutParams3);
                        return n0dVar;
                }
            }
        });
        final View viewFindViewById8 = findViewById(R.id.google_maps_logo);
        viewFindViewById8.getClass();
        TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes(j(), wi9.a);
        the theVar4 = this.Z;
        if (theVar4 == null) {
            rg6.l("themeDimensionHelper");
            throw null;
        }
        final float fU4 = theVar4.u(35, R.dimen.gmp_sys_measurement_spacing_large);
        ksc.c(viewFindViewById8, new hi8() { // from class: jpf
            @Override // defpackage.hi8
            public final n0d A(View view, n0d n0dVar) {
                fq6[] fq6VarArr = PlacesLightboxActivity.y1;
                view.getClass();
                ViewGroup.LayoutParams layoutParams = viewFindViewById8.getLayoutParams();
                layoutParams.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, n0dVar.a.i(519).d + ((int) fU4));
                return n0dVar;
            }
        });
        typedArrayObtainStyledAttributes.recycle();
        ViewPager2 viewPager2 = this.b;
        if (viewPager2 == null) {
            rg6.l("viewPager");
            throw null;
        }
        viewPager2.setOffscreenPageLimit(4);
        ViewPager2 viewPager3 = this.b;
        if (viewPager3 == null) {
            rg6.l("viewPager");
            throw null;
        }
        ((ArrayList) viewPager3.c.b).add(new q53(this, i4));
        ViewPager2 viewPager4 = this.b;
        if (viewPager4 == null) {
            rg6.l("viewPager");
            throw null;
        }
        j supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        j27 lifecycle = getLifecycle();
        lifecycle.getClass();
        vff vffVar = new vff(supportFragmentManager, lifecycle);
        vffVar.l = bn4.a;
        viewPager4.setAdapter(vffVar);
        int i5 = extras.getInt("extra-start-index", 0);
        int i6 = this.X;
        if (i6 != -1) {
            i5 = i6;
        }
        ArrayList arrayList = ((zzq) ro0.k(extras, "extra-photo-page-data-list", zzq.class)).a;
        this.e = arrayList;
        ViewPager2 viewPager5 = (ViewPager2) findViewById(R.id.photo_pager);
        if (viewPager5 != null && (adapter = viewPager5.getAdapter()) != null && (adapter instanceof vff)) {
            vff vffVar2 = (vff) adapter;
            vffVar2.l = arrayList;
            vffVar2.a.b();
            ViewPager2 viewPager6 = this.b;
            if (viewPager6 == null) {
                rg6.l("viewPager");
                throw null;
            }
            viewPager6.c(i5, false);
            l(i5);
        }
        ViewPager2 viewPager7 = this.b;
        if (viewPager7 == null) {
            rg6.l("viewPager");
            throw null;
        }
        zzum zzumVar4 = this.f;
        if (zzumVar4 == null) {
            rg6.l("analyticsReporter");
            throw null;
        }
        kn9 adapter2 = viewPager7.getAdapter();
        Integer numValueOf2 = adapter2 != null ? Integer.valueOf(adapter2.a()) : null;
        if (numValueOf2 == null) {
            Context context = pageSelectionIndicator.getContext();
            context.getClass();
            zzumVar4.s(context);
        } else if (numValueOf2.intValue() < 2) {
            pageSelectionIndicator.setVisibility(8);
        } else {
            pageSelectionIndicator.setVisibility(0);
            pageSelectionIndicator.removeAllViews();
            int iIntValue = numValueOf2.intValue();
            for (int i7 = 0; i7 < iIntValue; i7++) {
                View viewInflate = LayoutInflater.from(pageSelectionIndicator.getContext()).inflate(R.layout.page_indicator, (ViewGroup) pageSelectionIndicator, false);
                viewInflate.getClass();
                pageSelectionIndicator.addView(viewInflate);
            }
            ((ArrayList) viewPager7.c.b).add(new q53(pageSelectionIndicator, 3));
        }
        int childCount = pageSelectionIndicator.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            pageSelectionIndicator.getChildAt(i8).setSelected(i8 == i5);
            i8++;
        }
    }

    @Override // defpackage.kw, androidx.fragment.app.g, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ViewPager2 viewPager2 = this.b;
        if (viewPager2 != null) {
            viewPager2.setAdapter(null);
        }
    }

    @Override // defpackage.g23, defpackage.f23, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putInt("extra-number-of-photos-shown-in-gallery", this.g);
        bundle.putInt("extra-previous-photo-index", this.X);
    }
}
