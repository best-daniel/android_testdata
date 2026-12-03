package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class e0d extends d0d {
    public e0d(n0d n0dVar, WindowInsets windowInsets) {
        super(n0dVar, windowInsets);
    }

    @Override // defpackage.k0d
    public n0d a() {
        return n0d.g(this.c.consumeDisplayCutout(), null);
    }

    @Override // defpackage.c0d, defpackage.k0d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0d)) {
            return false;
        }
        e0d e0dVar = (e0d) obj;
        return Objects.equals(this.c, e0dVar.c) && Objects.equals(this.g, e0dVar.g) && c0d.L(this.h, e0dVar.h);
    }

    @Override // defpackage.k0d
    public r84 h() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new r84(displayCutout);
    }

    @Override // defpackage.k0d
    public int hashCode() {
        return this.c.hashCode();
    }

    public e0d(n0d n0dVar, e0d e0dVar) {
        super(n0dVar, e0dVar);
    }
}
