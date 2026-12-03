package defpackage;

import android.util.Rational;
import android.util.Size;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i26 implements dlc {
    public final /* synthetic */ int a;
    public final h68 b;

    public i26(h68 h68Var, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = h68Var;
                ai0 ai0Var = mzb.V;
                Class cls = (Class) h68Var.a(ai0Var, null);
                if (cls != null && !cls.equals(n36.class)) {
                    omc.j("Invalid target class configuration for ", this, ": ", cls);
                    throw null;
                }
                h68Var.n(elc.l0, glc.a);
                h68Var.n(ai0Var, n36.class);
                ai0 ai0Var2 = mzb.U;
                if (h68Var.a(ai0Var2, null) == null) {
                    h68Var.n(ai0Var2, n36.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            default:
                this.b = h68Var;
                ai0 ai0Var3 = mzb.V;
                Class cls2 = (Class) h68Var.a(ai0Var3, null);
                if (cls2 != null && !cls2.equals(l26.class)) {
                    omc.j("Invalid target class configuration for ", this, ": ", cls2);
                    throw null;
                }
                h68Var.n(elc.l0, glc.c);
                h68Var.n(ai0Var3, l26.class);
                ai0 ai0Var4 = mzb.U;
                if (h68Var.a(ai0Var4, null) == null) {
                    h68Var.n(ai0Var4, l26.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    public n36 a() {
        ai0 ai0Var = o36.e;
        h68 h68Var = this.b;
        Integer num = (Integer) h68Var.a(ai0Var, null);
        if (num != null) {
            h68Var.n(w36.B, num);
        } else {
            k36 k36Var = n36.C;
            ai0 ai0Var2 = o36.f;
            if (Objects.equals(h68Var.a(ai0Var2, null), 2)) {
                h68Var.n(w36.B, 32);
            } else if (Objects.equals(h68Var.a(ai0Var2, null), 3)) {
                h68Var.n(w36.B, 32);
                h68Var.n(w36.C, 256);
            } else if (Objects.equals(h68Var.a(ai0Var2, null), 1)) {
                h68Var.n(w36.B, 4101);
                h68Var.n(w36.D, of4.c);
            } else {
                h68Var.n(w36.B, 256);
            }
        }
        o36 o36Var = new o36(wm8.c(h68Var));
        a46.C(o36Var);
        n36 n36Var = new n36(o36Var);
        Size size = (Size) h68Var.a(a46.I, null);
        if (size != null) {
            n36Var.v = new Rational(size.getWidth(), size.getHeight());
        }
        frf.d((Executor) h68Var.a(gh6.O, f80.a()), "The IO executor can't be null");
        ai0 ai0Var3 = o36.c;
        if (h68Var.a.containsKey(ai0Var3)) {
            Integer num2 = (Integer) h68Var.d(ai0Var3);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                ms4.m(num2, "The flash mode is not allowed to set: ");
                return null;
            }
            if (num2.intValue() == 3 && h68Var.a(o36.y1, null) == null) {
                oq3.n("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
                return null;
            }
        }
        return n36Var;
    }

    @Override // defpackage.cv4
    public final h68 f() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.dlc
    public final elc g() {
        int i = this.a;
        h68 h68Var = this.b;
        switch (i) {
            case 0:
                return new q26(wm8.c(h68Var));
            default:
                return new o36(wm8.c(h68Var));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i26(int i) {
        this(h68.j(), 0);
        this.a = i;
        switch (i) {
            case 1:
                this(h68.j(), 1);
                break;
            default:
                break;
        }
    }
}
