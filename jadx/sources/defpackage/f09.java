package defpackage;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f09 {
    public static final f09 a = new f09();
    public static final xub b = new xub(new gd8(8));

    public static String a(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        for (String str4 : kv2.n(str, str2, str3)) {
            if (str4 != null && str4.length() != 0 && !rg6.d(jv2.X(arrayList), str4)) {
                arrayList.add(str4);
            }
        }
        return jv2.V(arrayList, ", ", null, null, null, 62);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Context context, String str, int i, kf3 kf3Var) {
        c09 c09Var;
        if (kf3Var instanceof c09) {
            c09Var = (c09) kf3Var;
            int i2 = c09Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c09Var.c = i2 - Integer.MIN_VALUE;
            } else {
                c09Var = new c09(this, kf3Var);
            }
        } else {
            c09Var = new c09(this, kf3Var);
        }
        Object objG = c09Var.a;
        int i3 = c09Var.c;
        if (i3 == 0) {
            mwc.g(objG);
            if (Geocoder.isPresent()) {
                a8 a8Var = new a8(new Geocoder(context, Locale.getDefault()), str, i, (jf3) null, 10);
                c09Var.c = 1;
                objG = sbf.g(5000L, a8Var, c09Var);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
            }
            return bn4.a;
        }
        if (i3 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(objG);
        List list = (List) objG;
        if (list != null) {
            return list;
        }
        return bn4.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(Context context, String str, int i, kf3 kf3Var) {
        e09 e09Var;
        int i2;
        if (kf3Var instanceof e09) {
            e09Var = (e09) kf3Var;
            int i3 = e09Var.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                e09Var.d = i3 - Integer.MIN_VALUE;
            } else {
                e09Var = new e09(this, kf3Var);
            }
        } else {
            e09Var = new e09(this, kf3Var);
        }
        Object objB = e09Var.b;
        int i4 = e09Var.d;
        if (i4 == 0) {
            mwc.g(objB);
            String string = sob.k0(str).toString();
            if (string.length() == 0) {
                return bn4.a;
            }
            int iMax = Math.max(i, 1);
            e09Var.a = iMax;
            e09Var.d = 1;
            objB = b(context, string, iMax * 3, e09Var);
            zh3 zh3Var = zh3.a;
            if (objB == zh3Var) {
                return zh3Var;
            }
            i2 = iMax;
        } else {
            if (i4 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = e09Var.a;
            mwc.g(objB);
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (Address address : (List) objB) {
            if (address.getThoroughfare() == null && address.getSubThoroughfare() == null) {
                String locality = address.getLocality();
                if (locality == null && (locality = address.getSubAdminArea()) == null && (locality = address.getAdminArea()) == null) {
                    locality = address.getFeatureName();
                }
                String strA = a(locality, address.getAdminArea(), address.getCountryName());
                if (strA.length() != 0 && hashSet.add(strA)) {
                    arrayList.add(new n09(address.getLatitude(), address.getLongitude(), strA));
                    if (arrayList.size() == i2) {
                        break;
                    }
                }
            }
        }
        return arrayList;
    }
}
