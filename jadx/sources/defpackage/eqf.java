package defpackage;

import com.google.android.libraries.places.internal.zzsy;
import com.google.android.libraries.places.internal.zzta;
import com.google.android.libraries.places.internal.zzto;
import com.google.android.libraries.places.widget.model.AutocompleteListDensity;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eqf {
    public final m7e a;
    public final jgf b;

    public eqf(m7e m7eVar, jgf jgfVar) {
        this.a = m7eVar;
        this.b = jgfVar;
    }

    public final void a(zzta zztaVar) {
        int i;
        hmd hmdVarP = jmd.p();
        boolean z = zztaVar.z1;
        hmdVarP.i();
        ((jmd) hmdVarP.b).q(z);
        boolean z2 = zztaVar.e;
        hmdVarP.i();
        ((jmd) hmdVarP.b).r(z2);
        boolean z3 = zztaVar.f;
        hmdVarP.i();
        ((jmd) hmdVarP.b).s(z3);
        int i2 = zztaVar.y1;
        hmdVarP.i();
        ((jmd) hmdVarP.b).t(i2);
        int i3 = zztaVar.g;
        hmdVarP.i();
        ((jmd) hmdVarP.b).u(i3);
        int i4 = zztaVar.X;
        hmdVarP.i();
        ((jmd) hmdVarP.b).v(i4);
        int i5 = zztaVar.Y;
        hmdVarP.i();
        ((jmd) hmdVarP.b).D(i5);
        int i6 = zztaVar.Z;
        hmdVarP.i();
        ((jmd) hmdVarP.b).w(i6);
        int length = zztaVar.B1.length();
        hmdVarP.i();
        ((jmd) hmdVarP.b).x(length);
        int i7 = zztaVar.C1;
        hmdVarP.i();
        ((jmd) hmdVarP.b).y(i7);
        int i8 = zztaVar.D1;
        hmdVarP.i();
        ((jmd) hmdVarP.b).z(i8);
        boolean z4 = zztaVar.E1;
        hmdVarP.i();
        ((jmd) hmdVarP.b).A(z4);
        int i9 = zztaVar.F1;
        hmdVarP.i();
        ((jmd) hmdVarP.b).B(i9);
        zzto zztoVar = zztaVar.a;
        int iOrdinal = zztoVar.ordinal();
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                oq3.n("Unknown WidgetBackend: ".concat(String.valueOf(zztoVar)));
                return;
            }
            i = 4;
        }
        hmdVarP.i();
        ((jmd) hmdVarP.b).H(i);
        hmdVarP.i();
        ((jmd) hmdVarP.b).E();
        AutocompleteUiCustomization autocompleteUiCustomization = zztaVar.b;
        if (autocompleteUiCustomization != null) {
            zzsy zzsyVar = zztaVar.c;
            pnd pndVarU = qnd.u();
            if (zzsyVar != null) {
                boolean z5 = zzsyVar.a;
                pndVarU.i();
                ((qnd) pndVarU.b).v(z5);
                boolean z6 = zzsyVar.b;
                pndVarU.i();
                ((qnd) pndVarU.b).w(z6);
                boolean z7 = zzsyVar.c;
                pndVarU.i();
                ((qnd) pndVarU.b).x(z7);
                boolean z8 = zzsyVar.d;
                pndVarU.i();
                ((qnd) pndVarU.b).y(z8);
                boolean z9 = zzsyVar.e;
                pndVarU.i();
                ((qnd) pndVarU.b).z(z9);
            }
            fmd fmdVarP = gmd.p();
            int i10 = autocompleteUiCustomization.a == AutocompleteListDensity.a ? 3 : 2;
            fmdVarP.i();
            ((gmd) fmdVarP.b).r(i10);
            qnd qndVar = (qnd) pndVarU.d();
            fmdVarP.i();
            ((gmd) fmdVarP.b).q(qndVar);
            gmd gmdVar = (gmd) fmdVarP.d();
            hmdVarP.i();
            ((jmd) hmdVarP.b).C(gmdVar);
        }
        hmdVarP.i();
        ((jmd) hmdVarP.b).F(3);
        hmdVarP.i();
        ((jmd) hmdVarP.b).G(2);
        jmd jmdVar = (jmd) hmdVarP.d();
        jgf jgfVar = this.b;
        mmd mmdVarG = rsf.g(jgfVar, jgfVar.c, dle.a);
        mmdVarG.n(10);
        mmdVarG.i();
        ((nmd) mmdVarG.b).t(jmdVar);
        this.a.h(mmdVarG);
    }
}
