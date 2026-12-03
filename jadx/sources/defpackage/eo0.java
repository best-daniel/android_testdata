package defpackage;

import androidx.fragment.app.j;
import com.google.android.libraries.places.widget.internal.autocomplete.ui.BaseAutocompleteImplFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eo0 extends li8 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eo0(Object obj, int i) {
        super(false);
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.li8
    public void a() {
        switch (this.d) {
            case 0:
                ((a5) this.e).x();
                break;
        }
    }

    @Override // defpackage.li8
    public final void b() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                ((a5) obj).y();
                break;
            case 1:
                j jVar = (j) obj;
                jVar.y(true);
                if (!jVar.h.b) {
                    jVar.g.b().a();
                } else {
                    jVar.Q();
                }
                break;
            case 2:
                ha8 ha8Var = (ha8) obj;
                f40 f40Var = ha8Var.g;
                if (!f40Var.isEmpty()) {
                    n98 n98Var = (n98) f40Var.n();
                    ba8 ba8Var = n98Var != null ? n98Var.b : null;
                    ba8Var.getClass();
                    if (ha8Var.k(ba8Var.f, true, false)) {
                        ha8Var.b();
                    }
                    break;
                }
                break;
            case 3:
                ((Function1) obj).invoke(this);
                break;
            default:
                ((BaseAutocompleteImplFragment) obj).m2.i();
                break;
        }
    }

    @Override // defpackage.li8
    public void c(co0 co0Var) {
        switch (this.d) {
            case 0:
                ((a5) this.e).z(co0Var);
                break;
        }
    }

    @Override // defpackage.li8
    public void d(co0 co0Var) {
        switch (this.d) {
            case 0:
                ((a5) this.e).A();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eo0(Object obj, boolean z, int i) {
        super(true);
        this.d = i;
        this.e = obj;
    }
}
