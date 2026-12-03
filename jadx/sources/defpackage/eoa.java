package defpackage;

import com.pickle.client.secure.SecureBridgeError;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eoa {
    public final Map a;

    public eoa(Map map) {
        this.a = map;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    public static Double d(b bVar) {
        d dVar = bVar instanceof d ? (d) bVar : null;
        if (dVar != null) {
            if (dVar.c()) {
                dVar = null;
            } else {
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                if (kob.b(((d) bVar).a()) != null) {
                    dVar = null;
                }
            }
            if (dVar != null) {
                InlineClassDescriptor inlineClassDescriptor2 = tn6.a;
                return yob.h(dVar.a());
            }
        }
        return null;
    }

    public static String e(b bVar) {
        d dVar = bVar instanceof d ? (d) bVar : null;
        if (dVar != null) {
            if (!dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                return dVar.a();
            }
        }
        return null;
    }

    public final Boolean a(String str) {
        Object obj = this.a.get(str);
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            if (dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                return kob.b(dVar.a());
            }
        }
        return null;
    }

    public final byte[] b(String str) throws SecureBridgeError {
        String strE;
        byte[] bArrDecode;
        b bVar = (b) this.a.get(str);
        if (bVar == null || (strE = e(bVar)) == null) {
            int i = SecureBridgeError.c;
            g8a.m("invalid_argument", str.concat(" must be a base64url string"));
            return null;
        }
        String strReplace = strE.replace('-', '+');
        strReplace.getClass();
        String strReplace2 = strReplace.replace('_', '/');
        strReplace2.getClass();
        while (strReplace2.length() % 4 != 0) {
            strReplace2 = strReplace2.concat("=");
        }
        try {
            bArrDecode = Base64.getDecoder().decode(strReplace2);
        } catch (IllegalArgumentException unused) {
            bArrDecode = null;
        }
        if (bArrDecode != null) {
            return bArrDecode;
        }
        int i2 = SecureBridgeError.c;
        g8a.m("invalid_argument", str.concat(" must be a base64url string"));
        return null;
    }

    public final List c(String str) throws SecureBridgeError {
        byte[] bArrDecode;
        b bVar = (b) this.a.get(str);
        if (bVar == null || (bVar instanceof JsonNull)) {
            return bn4.a;
        }
        a aVar = bVar instanceof a ? (a) bVar : null;
        if (aVar == null) {
            int i = SecureBridgeError.c;
            g8a.m("invalid_argument", str.concat(" must be an array"));
            return null;
        }
        ArrayList arrayList = new ArrayList(kv2.d(aVar, 10));
        Iterator it = aVar.a.iterator();
        while (it.hasNext()) {
            String strE = e((b) it.next());
            if (strE == null) {
                int i2 = SecureBridgeError.c;
                g8a.m("invalid_argument", str.concat(" must contain base64url strings"));
                return null;
            }
            String strReplace = strE.replace('-', '+');
            strReplace.getClass();
            String strReplace2 = strReplace.replace('_', '/');
            strReplace2.getClass();
            while (strReplace2.length() % 4 != 0) {
                strReplace2 = strReplace2.concat("=");
            }
            try {
                bArrDecode = Base64.getDecoder().decode(strReplace2);
            } catch (IllegalArgumentException unused) {
                bArrDecode = null;
            }
            if (bArrDecode == null) {
                int i3 = SecureBridgeError.c;
                g8a.m("invalid_argument", str.concat(" must contain base64url strings"));
                return null;
            }
            arrayList.add(bArrDecode);
        }
        return arrayList;
    }

    public final long f(String str) throws SecureBridgeError {
        b bVar = (b) this.a.get(str);
        Double d = bVar != null ? d(bVar) : null;
        if (d != null && Math.rint(d.doubleValue()) == d.doubleValue() && Math.abs(d.doubleValue()) < 1.0E15d) {
            return (long) d.doubleValue();
        }
        int i = SecureBridgeError.c;
        g8a.m("invalid_argument", str.concat(" must be an integer"));
        return 0L;
    }

    public final byte[] g(String str) throws SecureBridgeError {
        byte[] bArrDecode;
        b bVar = (b) this.a.get(str);
        if (bVar == null || (bVar instanceof JsonNull)) {
            return new byte[0];
        }
        String strE = e(bVar);
        if (strE == null) {
            int i = SecureBridgeError.c;
            g8a.m("invalid_argument", str.concat(" must be a base64url string"));
            return null;
        }
        String strReplace = strE.replace('-', '+');
        strReplace.getClass();
        String strReplace2 = strReplace.replace('_', '/');
        strReplace2.getClass();
        while (strReplace2.length() % 4 != 0) {
            strReplace2 = strReplace2.concat("=");
        }
        try {
            bArrDecode = Base64.getDecoder().decode(strReplace2);
        } catch (IllegalArgumentException unused) {
            bArrDecode = null;
        }
        if (bArrDecode != null) {
            return bArrDecode;
        }
        int i2 = SecureBridgeError.c;
        g8a.m("invalid_argument", str.concat(" must be a base64url string"));
        return null;
    }

    public final Double h(String str) {
        b bVar = (b) this.a.get(str);
        if (bVar != null) {
            return d(bVar);
        }
        return null;
    }

    public final String i(String str) {
        b bVar = (b) this.a.get(str);
        if (bVar != null) {
            return e(bVar);
        }
        return null;
    }

    public final String j(String str) throws SecureBridgeError {
        String strE;
        b bVar = (b) this.a.get(str);
        if (bVar != null && (strE = e(bVar)) != null) {
            return strE;
        }
        int i = SecureBridgeError.c;
        g8a.m("invalid_argument", str.concat(" must be a string"));
        return null;
    }
}
