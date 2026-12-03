package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ba8 {
    public static final /* synthetic */ int Y = 0;
    public xub X;
    public final String a;
    public ea8 b;
    public final ArrayList c;
    public final qhb d;
    public final LinkedHashMap e;
    public int f;
    public String g;

    static {
        new LinkedHashMap();
    }

    public ba8(qb8 qb8Var) {
        LinkedHashMap linkedHashMap = vb8.b;
        this.a = zlf.b(qb8Var.getClass());
        this.c = new ArrayList();
        this.d = new qhb(0);
        this.e = new LinkedHashMap();
    }

    public final Bundle a(Bundle bundle) {
        LinkedHashMap linkedHashMap = this.e;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            ((i98) entry.getValue()).getClass();
            str.getClass();
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                i98 i98Var = (i98) entry2.getValue();
                boolean z = i98Var.d;
                wa8 wa8Var = i98Var.a;
                if (!z) {
                    str2.getClass();
                    if (i98Var.b || !bundle2.containsKey(str2) || bundle2.get(str2) != null) {
                        try {
                            wa8Var.a(str2, bundle2);
                        } catch (ClassCastException unused) {
                        }
                    }
                    s16.x(hh3.r("Wrong argument type for '", str2, "' in argument bundle. "), wa8Var.b(), " expected.");
                    return null;
                }
            }
        }
        return bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    public z98 c(i46 i46Var) {
        z98 z98Var;
        this = this;
        ArrayList arrayList = this.c;
        Bundle bundle = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        z98 z98Var2 = null;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            y98 y98Var = (y98) arrayList.get(i);
            Uri uri = (Uri) i46Var.d;
            LinkedHashMap linkedHashMap = this.e;
            Bundle bundleD = uri != null ? y98Var.d(uri, linkedHashMap) : bundle;
            int iB = y98Var.b(uri);
            String str = (String) i46Var.b;
            boolean z = str != null && str.equals(bundle);
            if (bundleD != 0) {
                z98Var = new z98(this, bundleD, y98Var.l, iB, z);
                if (z98Var2 != null || z98Var.compareTo(z98Var2) > 0) {
                    bundle = null;
                    z98Var2 = z98Var;
                } else {
                    bundle = null;
                }
            } else {
                if (z) {
                    Bundle bundle2 = new Bundle();
                    if (uri != null) {
                        Pattern pattern = (Pattern) y98Var.d.getValue();
                        Matcher matcher = pattern != null ? pattern.matcher(uri.toString()) : null;
                        if (matcher != null && matcher.matches()) {
                            y98Var.e(matcher, bundle2, linkedHashMap);
                            if (((Boolean) y98Var.e.getValue()).booleanValue()) {
                                y98Var.f(uri, bundle2, linkedHashMap);
                            }
                        }
                    }
                    if (vkf.e(linkedHashMap, new x98(1, bundle2)).isEmpty()) {
                        z98Var = new z98(this, bundleD, y98Var.l, iB, z);
                        if (z98Var2 != null) {
                        }
                        bundle = null;
                        z98Var2 = z98Var;
                    }
                }
                bundle = null;
            }
            i = i2;
        }
        return z98Var2;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this != obj) {
            if (obj != null && (obj instanceof ba8)) {
                ba8 ba8Var = (ba8) obj;
                qhb qhbVar = ba8Var.d;
                LinkedHashMap linkedHashMap = ba8Var.e;
                boolean zEquals = this.c.equals(ba8Var.c);
                qhb qhbVar2 = this.d;
                if (qhbVar2.g() != qhbVar.g()) {
                    z = false;
                    break;
                }
                Iterator it = ((lc3) zua.d(new rhb(qhbVar2))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!rg6.d(ymf.e(qhbVar2, iIntValue), ymf.e(qhbVar, iIntValue))) {
                        z = false;
                        break;
                    }
                }
                LinkedHashMap linkedHashMap2 = this.e;
                if (linkedHashMap2.size() != linkedHashMap.size()) {
                    z2 = false;
                    break;
                }
                Set setEntrySet = linkedHashMap2.entrySet();
                setEntrySet.getClass();
                Iterator it2 = setEntrySet.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!linkedHashMap.containsKey(entry.getKey()) || !rg6.d(linkedHashMap.get(entry.getKey()), entry.getValue())) {
                        z2 = false;
                        break;
                    }
                }
                if (this.f != ba8Var.f || !rg6.d(this.g, ba8Var.g) || !zEquals || !z || !z2) {
                }
            }
            return false;
        }
        return true;
    }

    public final z98 f(String str) {
        y98 y98Var;
        str.getClass();
        xub xubVar = this.X;
        if (xubVar == null || (y98Var = (y98) xubVar.getValue()) == null) {
            return null;
        }
        Uri uri = Uri.parse("android-app://androidx.navigation/".concat(str));
        uri.getClass();
        Bundle bundleD = y98Var.d(uri, this.e);
        if (bundleD == null) {
            return null;
        }
        return new z98(this, bundleD, y98Var.l, y98Var.b(uri), false);
    }

    public int hashCode() {
        int i = this.f * 31;
        String str = this.g;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            iHashCode = (((y98) obj).a.hashCode() + (iHashCode * 31)) * 961;
        }
        qhb qhbVar = this.d;
        if (qhbVar.g() > 0) {
            qhbVar.h(0).getClass();
            lb8.a();
            return 0;
        }
        LinkedHashMap linkedHashMap = this.e;
        for (String str2 : linkedHashMap.keySet()) {
            int iH = ksb.h(iHashCode * 31, 31, str2);
            Object obj2 = linkedHashMap.get(str2);
            iHashCode = iH + (obj2 != null ? obj2.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("(0x");
        sb.append(Integer.toHexString(this.f));
        sb.append(")");
        String str = this.g;
        if (str != null && !sob.K(str)) {
            sb.append(" route=");
            sb.append(this.g);
        }
        return sb.toString();
    }
}
