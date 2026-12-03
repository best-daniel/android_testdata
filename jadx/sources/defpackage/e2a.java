package defpackage;

import io.livekit.android.room.a;
import io.livekit.android.rpc.RpcError;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e2a {
    public final Map a;
    public final Map b;

    public e2a(a aVar, in8 in8Var) {
        aVar.getClass();
        in8Var.getClass();
        this.a = Collections.synchronizedMap(new LinkedHashMap());
        this.b = Collections.synchronizedMap(new LinkedHashMap());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x008b, please report this as an issue */
    public final Object a(b6c b6cVar, kf3 kf3Var) {
        d2a d2aVar;
        String str;
        Object objE;
        Throwable th;
        e2a e2aVar = this;
        if (kf3Var instanceof d2a) {
            d2aVar = (d2a) kf3Var;
            int i = d2aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                d2aVar.e = i - Integer.MIN_VALUE;
            } else {
                d2aVar = new d2a(e2aVar, kf3Var);
            }
        } else {
            d2aVar = new d2a(e2aVar, kf3Var);
        }
        Object obj = d2aVar.c;
        int i2 = d2aVar.e;
        fi7 fi7Var = g7f.a;
        fi7 fi7Var2 = fi7.d;
        iic iicVar = iic.a;
        if (i2 == 0) {
            mwc.g(obj);
            str = (String) b6cVar.d.f.get("lk.rpc_request_id");
            if (str == null || str.length() == 0) {
                if (fi7Var2.compareTo(fi7Var) >= 0) {
                    ou6.d(fi7Var2, null, "RPC response stream malformed: lk.rpc_request_id not set.");
                }
                return iicVar;
            }
            if (e2aVar.b.get(str) != null) {
                lb8.a();
                return null;
            }
            try {
                d2aVar.a = e2aVar;
                d2aVar.b = str;
                d2aVar.e = 1;
                objE = b6cVar.e(d2aVar);
                Object obj2 = zh3.a;
                if (objE == obj2) {
                    return obj2;
                }
            } catch (Throwable th2) {
                th = th2;
                if (fi7Var2.compareTo(fi7Var) >= 0) {
                    ou6.d(fi7Var2, th, "Error reading RPC response payload for " + str);
                }
                e2aVar.b(str, new RpcError(1500, "Application error in method handler", "Error reading RPC response payload", th));
                return iicVar;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str2 = d2aVar.b;
            e2a e2aVar2 = d2aVar.a;
            try {
                mwc.g(obj);
                objE = obj;
                str = str2;
                e2aVar = e2aVar2;
            } catch (Throwable th3) {
                th = th3;
                str = str2;
                e2aVar = e2aVar2;
                if (fi7Var2.compareTo(fi7Var) >= 0) {
                    ou6.d(fi7Var2, th, "Error reading RPC response payload for " + str);
                }
                e2aVar.b(str, new RpcError(1500, "Application error in method handler", "Error reading RPC response payload", th));
                return iicVar;
            }
        }
        e2aVar.c(str, jv2.V((Iterable) objE, "", null, null, null, 62));
        return iicVar;
    }

    public final void b(String str, RpcError rpcError) {
        str.getClass();
        if (this.b.remove(str) != null) {
            lb8.a();
            return;
        }
        fi7 fi7Var = g7f.a;
        fi7 fi7Var2 = fi7.e;
        if (fi7Var2.compareTo(fi7Var) >= 0) {
            ou6.d(fi7Var2, null, "Error response received for unexpected RPC request, id = ".concat(str));
        }
    }

    public final void c(String str, String str2) {
        str.getClass();
        if (this.b.remove(str) != null) {
            lb8.a();
            return;
        }
        fi7 fi7Var = g7f.a;
        fi7 fi7Var2 = fi7.e;
        if (fi7Var2.compareTo(fi7Var) >= 0) {
            ou6.d(fi7Var2, null, "Response received for unexpected RPC request, id = ".concat(str));
        }
    }
}
