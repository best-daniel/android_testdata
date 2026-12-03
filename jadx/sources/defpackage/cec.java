package defpackage;

import com.auth0.android.jwt.DecodeException;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import io.jsonwebtoken.Claims;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cec extends nva {
    public final hi6 a;
    public final v7 b;
    public final jfc c;
    public final afc d;
    public final boolean e;
    public volatile zec f;

    public cec(hi6 hi6Var, v7 v7Var, jfc jfcVar, bec becVar, boolean z) {
        this.a = hi6Var;
        this.b = v7Var;
        this.c = jfcVar;
        this.d = becVar;
        this.e = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    @Override // defpackage.zec
    public final Object a(so6 so6Var) {
        boolean z;
        Object obj;
        if (this.a == null) {
            zec zecVarZ = this.f;
            if (zecVarZ == null) {
                zecVarZ = this.b.z(this.d, this.c);
                this.f = zecVarZ;
            }
            return zecVarZ.a(so6Var);
        }
        try {
            try {
                so6Var.r0();
                try {
                    obj = (sn6) dfc.z.a(so6Var);
                } catch (EOFException e) {
                    e = e;
                    z = false;
                    if (!z) {
                        throw new JsonSyntaxException(e);
                    }
                    obj = eo6.a;
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            if (this.e) {
                obj.getClass();
                if (obj instanceof eo6) {
                    return null;
                }
            }
            obj.getClass();
            if ((obj instanceof eo6) || !(obj instanceof go6)) {
                throw new DecodeException("The token's payload had an invalid JSON format.");
            }
            go6 go6Var = (go6) obj;
            i57 i57Var = go6Var.a;
            if (i57Var.containsKey(Claims.ISSUER)) {
                ((sn6) i57Var.get(Claims.ISSUER)).c();
            }
            i57 i57Var2 = go6Var.a;
            if (i57Var2.containsKey(Claims.SUBJECT)) {
                ((sn6) i57Var2.get(Claims.SUBJECT)).c();
            }
            hi6.a(go6Var, Claims.EXPIRATION);
            hi6.a(go6Var, Claims.NOT_BEFORE);
            hi6.a(go6Var, Claims.ISSUED_AT);
            i57 i57Var3 = go6Var.a;
            if (i57Var3.containsKey(Claims.ID)) {
                ((sn6) i57Var3.get(Claims.ID)).c();
            }
            ?? SingletonList = Collections.EMPTY_LIST;
            if (i57Var.containsKey(Claims.AUDIENCE)) {
                sn6 sn6Var = (sn6) go6Var.a.get(Claims.AUDIENCE);
                sn6Var.getClass();
                if (sn6Var instanceof en6) {
                    ArrayList arrayList = ((en6) sn6Var).a;
                    SingletonList = new ArrayList(arrayList.size());
                    for (int i = 0; i < arrayList.size(); i++) {
                        SingletonList.add(((sn6) arrayList.get(i)).c());
                    }
                } else {
                    SingletonList = Collections.singletonList(sn6Var.c());
                }
            }
            HashMap map = new HashMap();
            Iterator it = ((g57) i57Var.entrySet()).iterator();
            while (((c57) it).hasNext()) {
                h57 h57VarB = ((f57) it).b();
                Object key = h57VarB.getKey();
                map.put(key, new mm5());
            }
            return new ii6(SingletonList, map);
        } catch (MalformedJsonException e3) {
            throw new JsonSyntaxException(e3);
        } catch (IOException e4) {
            throw new JsonIOException(e4);
        } catch (NumberFormatException e5) {
            throw new JsonSyntaxException(e5);
        }
    }
}
