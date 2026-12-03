package defpackage;

import android.app.Person;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dpf {
    public static final byte[] a = new byte[0];

    public static float a(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return xi4.b(edgeEffect);
        }
        return 0.0f;
    }

    public static float b(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return xi4.c(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    public static Person c(wx8 wx8Var) {
        Person.Builder name = new Person.Builder().setName(wx8Var.a);
        IconCompat iconCompat = wx8Var.b;
        return name.setIcon(iconCompat != null ? sxd.p(iconCompat, null) : null).setUri(null).setKey(wx8Var.c).setBot(false).setImportant(false).build();
    }

    public abstract boolean d(tfe tfeVar);

    public abstract void e(tfe tfeVar);
}
