package defpackage;

import android.content.Context;
import android.telecom.DisconnectCause;
import android.util.Log;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h91 {
    public int a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public h91(i9 i9Var) {
        this.c = i9Var;
        this.d = new Object();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
    }

    public void a(final nq4 nq4Var) {
        ex6 ex6Var;
        ex6 ex6Var2;
        nq4Var.getClass();
        if (nq4Var instanceof mq4) {
            synchronized (this.d) {
                try {
                    HashMap map = (HashMap) this.e;
                    String str = ((mq4) nq4Var).a;
                    Object obj = map.get(str);
                    if (obj == null) {
                        final int i = 0;
                        xub xubVar = new xub(new ma5(this) { // from class: my2
                            public final /* synthetic */ h91 b;

                            {
                                this.b = this;
                            }

                            @Override // defpackage.ma5
                            public final Object invoke() {
                                Object py2Var;
                                Collection collectionValues;
                                switch (i) {
                                    case 0:
                                        h91 h91Var = this.b;
                                        String str2 = ((mq4) nq4Var).a;
                                        i9 i9Var = (i9) h91Var.c;
                                        try {
                                            b bVarH = ((u04) i9Var.b).h(str2);
                                            if (bVarH == null) {
                                                return ny2.a;
                                            }
                                            synchronized (h91Var.d) {
                                                h91Var.a++;
                                            }
                                            py2Var = new oy2(nmf.c(str2, bVarH, i9Var));
                                        } catch (Exception e) {
                                            String message = e.getMessage();
                                            if (message == null) {
                                                message = e.toString();
                                            }
                                            py2Var = new py2(message);
                                        }
                                        return py2Var;
                                    default:
                                        h91 h91Var2 = this.b;
                                        String str3 = ((lq4) nq4Var).a;
                                        i9 i9Var2 = (i9) h91Var2.c;
                                        try {
                                            k23 k23VarB = ((u04) i9Var2.b).b(str3);
                                            if (k23VarB != null && (collectionValues = k23VarB.a.values()) != null) {
                                                Collection collection = collectionValues;
                                                if (!collection.isEmpty()) {
                                                    Iterator it = collection.iterator();
                                                    while (it.hasNext()) {
                                                        if (!((j23) it.next()).c) {
                                                        }
                                                    }
                                                }
                                                synchronized (h91Var2.d) {
                                                    h91Var2.a++;
                                                }
                                                return new oy2(nmf.i(str3, i9Var2));
                                            }
                                            return ny2.a;
                                        } catch (Exception e2) {
                                            String message2 = e2.getMessage();
                                            if (message2 == null) {
                                                message2 = e2.toString();
                                            }
                                            return new py2(message2);
                                        }
                                }
                            }
                        });
                        map.put(str, xubVar);
                        obj = xubVar;
                    }
                    ex6Var2 = (ex6) obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!(nq4Var instanceof lq4)) {
            x21.d();
            return;
        }
        synchronized (this.d) {
            try {
                HashMap map2 = (HashMap) this.f;
                String str2 = ((lq4) nq4Var).a;
                Object obj2 = map2.get(str2);
                if (obj2 == null) {
                    final int i2 = 1;
                    xub xubVar2 = new xub(new ma5(this) { // from class: my2
                        public final /* synthetic */ h91 b;

                        {
                            this.b = this;
                        }

                        @Override // defpackage.ma5
                        public final Object invoke() {
                            Object py2Var;
                            Collection collectionValues;
                            switch (i2) {
                                case 0:
                                    h91 h91Var = this.b;
                                    String str3 = ((mq4) nq4Var).a;
                                    i9 i9Var = (i9) h91Var.c;
                                    try {
                                        b bVarH = ((u04) i9Var.b).h(str3);
                                        if (bVarH == null) {
                                            return ny2.a;
                                        }
                                        synchronized (h91Var.d) {
                                            h91Var.a++;
                                        }
                                        py2Var = new oy2(nmf.c(str3, bVarH, i9Var));
                                    } catch (Exception e) {
                                        String message = e.getMessage();
                                        if (message == null) {
                                            message = e.toString();
                                        }
                                        py2Var = new py2(message);
                                    }
                                    return py2Var;
                                default:
                                    h91 h91Var2 = this.b;
                                    String str4 = ((lq4) nq4Var).a;
                                    i9 i9Var2 = (i9) h91Var2.c;
                                    try {
                                        k23 k23VarB = ((u04) i9Var2.b).b(str4);
                                        if (k23VarB != null && (collectionValues = k23VarB.a.values()) != null) {
                                            Collection collection = collectionValues;
                                            if (!collection.isEmpty()) {
                                                Iterator it = collection.iterator();
                                                while (it.hasNext()) {
                                                    if (!((j23) it.next()).c) {
                                                    }
                                                }
                                            }
                                            synchronized (h91Var2.d) {
                                                h91Var2.a++;
                                            }
                                            return new oy2(nmf.i(str4, i9Var2));
                                        }
                                        return ny2.a;
                                    } catch (Exception e2) {
                                        String message2 = e2.getMessage();
                                        if (message2 == null) {
                                            message2 = e2.toString();
                                        }
                                        return new py2(message2);
                                    }
                            }
                        }
                    });
                    map2.put(str2, xubVar2);
                    obj2 = xubVar2;
                }
                ex6Var = (ex6) obj2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(i71 i71Var, kf3 kf3Var) {
        b91 b91Var;
        if (kf3Var instanceof b91) {
            b91Var = (b91) kf3Var;
            int i = b91Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                b91Var.c = i - Integer.MIN_VALUE;
            } else {
                b91Var = new b91(this, kf3Var);
            }
        } else {
            b91Var = new b91(this, kf3Var);
        }
        Object obj = b91Var.a;
        int i2 = b91Var.c;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                DisconnectCause disconnectCause = new DisconnectCause(2);
                b91Var.c = 1;
                Object objU = i71Var.u(disconnectCause, b91Var);
                Object obj2 = zh3.a;
                if (objU == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("CallTelecom", "telecom disconnect failed: " + e2);
        }
        return iic.a;
    }

    public boolean c(nq4 nq4Var) {
        ex6 ex6Var;
        nq4Var.getClass();
        synchronized (this.d) {
            try {
                if (this.b) {
                    return true;
                }
                if (nq4Var instanceof mq4) {
                    ex6Var = (ex6) ((HashMap) this.e).get(((mq4) nq4Var).a);
                } else {
                    if (!(nq4Var instanceof lq4)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ex6Var = (ex6) ((HashMap) this.f).get(((lq4) nq4Var).a);
                }
                return ex6Var != null && ex6Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(nq4 nq4Var, String str) {
        eo eoVar;
        synchronized (this.d) {
            eoVar = (eo) this.g;
            if (eoVar == null || !((HashSet) this.h).add(nq4Var.getId())) {
                eoVar = null;
            }
        }
        if (eoVar != null) {
            eoVar.invoke(nq4Var.getId(), str);
        }
    }

    public h91(Context context, hf0 hf0Var, cf3 cf3Var) {
        z91 z91Var;
        this.c = hf0Var;
        this.d = cf3Var;
        try {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            z91Var = new z91(applicationContext);
            z91Var.d();
        } catch (Exception unused) {
            z91Var = null;
        }
        this.e = z91Var;
    }
}
