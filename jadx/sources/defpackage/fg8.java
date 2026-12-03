package defpackage;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fg8 extends aq0 {
    public ArrayList b;
    public ArrayList c;
    public int d;
    public boolean e;
    public IconCompat f;

    public final int A0() {
        ArrayList arrayList = this.b;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i = 0;
            int iAddExact = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((eg8) arrayList.get(i2)).getClass();
                try {
                    iAddExact = Math.addExact(iAddExact, 1000);
                    i++;
                } catch (ArithmeticException unused) {
                    return 100;
                }
            }
            if (i != 0) {
                return iAddExact;
            }
        }
        return 100;
    }

    @Override // defpackage.aq0
    public final void a(Bundle bundle) {
        super.a(bundle);
        if (Build.VERSION.SDK_INT < 36) {
            ArrayList arrayList = this.b;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    eg8 eg8Var = (eg8) arrayList.get(i);
                    eg8Var.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("length", 1000);
                    bundle2.putInt("id", 0);
                    bundle2.putInt("colorInt", eg8Var.a);
                    arrayList2.add(bundle2);
                }
            }
            bundle.putParcelableArrayList("android.progressSegments", arrayList2);
            ArrayList arrayList3 = this.c;
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    dg8 dg8Var = (dg8) arrayList3.get(i2);
                    if (dg8Var.a >= 0) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt("position", dg8Var.a);
                        bundle3.putInt("id", 0);
                        bundle3.putInt("colorInt", dg8Var.b);
                        arrayList4.add(bundle3);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressPoints", arrayList4);
            bundle.putInt("android.progress", this.d);
            bundle.putBoolean("android.progressIndeterminate", false);
            bundle.putInt("android.progressMax", A0());
            bundle.putBoolean("android.styledByProgress", this.e);
            vf8 vf8Var = (vf8) this.a;
            Context context = vf8Var != null ? vf8Var.a : null;
            if (context == null) {
                return;
            }
            bundle.remove("android.progressTrackerIcon");
            bundle.remove("android.progressStartIcon");
            IconCompat iconCompat = this.f;
            if (iconCompat != null) {
                bundle.putParcelable("android.progressEndIcon", sxd.p(iconCompat, context));
            } else {
                bundle.remove("android.progressEndIcon");
            }
        }
    }

    @Override // defpackage.aq0
    public final void g(ny7 ny7Var) {
        Notification.Builder builder = (Notification.Builder) ny7Var.b;
        if (Build.VERSION.SDK_INT < 36) {
            int iA0 = A0();
            builder.setProgress(iA0, Math.min(this.d, iA0), false);
            return;
        }
        Context context = (Context) ny7Var.a;
        Notification.ProgressStyle progressStyle = new Notification.ProgressStyle();
        cg8.h(progressStyle, this.e);
        cg8.a(progressStyle, this.d);
        cg8.c(progressStyle, false);
        cg8.f(progressStyle, null);
        IconCompat iconCompat = this.f;
        cg8.b(progressStyle, iconCompat != null ? sxd.p(iconCompat, context) : null);
        cg8.g(progressStyle, null);
        cg8.d(progressStyle, this.c);
        cg8.e(progressStyle, this.b);
        builder.setStyle(progressStyle);
    }

    @Override // defpackage.aq0
    public final String r() {
        return "androidx.core.app.NotificationCompat$ProgressStyle";
    }
}
