package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.google.android.material.checkbox.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hr7 extends xr {
    public final /* synthetic */ b b;

    public hr7(b bVar) {
        this.b = bVar;
    }

    @Override // defpackage.xr
    public final void a(Drawable drawable) {
        ColorStateList colorStateList = this.b.F1;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // defpackage.xr
    public final void b(Drawable drawable) {
        b bVar = this.b;
        ColorStateList colorStateList = bVar.F1;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(bVar.J1, colorStateList.getDefaultColor()));
        }
    }
}
