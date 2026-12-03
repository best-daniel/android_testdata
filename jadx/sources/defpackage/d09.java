package defpackage;

import android.location.Geocoder$GeocodeListener;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d09 implements Geocoder$GeocodeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ji1 b;

    public /* synthetic */ d09(ji1 ji1Var, int i) {
        this.a = i;
        this.b = ji1Var;
    }

    public final void onError(String str) {
        int i = this.a;
        ji1 ji1Var = this.b;
        switch (i) {
            case 0:
                ji1Var.resumeWith(bn4.a);
                break;
            default:
                ji1Var.resumeWith(null);
                break;
        }
    }

    public final void onGeocode(List list) {
        int i = this.a;
        ji1 ji1Var = this.b;
        list.getClass();
        switch (i) {
            case 0:
                ji1Var.resumeWith(jv2.v0(list));
                break;
            default:
                ji1Var.resumeWith(jv2.P(list));
                break;
        }
    }
}
