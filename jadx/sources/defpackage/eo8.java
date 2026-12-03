package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eo8 implements AutoCloseable {
    public long X;
    public final ArrayList Y;
    public final LinkedHashMap Z;
    public final ho8 a;
    public final Object b;
    public boolean c;
    public long d;
    public long e;
    public long f;
    public long g;

    public eo8(ho8 ho8Var) {
        ho8Var.getClass();
        this.a = ho8Var;
        this.b = new Object();
        this.d = 1L;
        this.e = Long.MIN_VALUE;
        this.f = Long.MIN_VALUE;
        this.g = Long.MIN_VALUE;
        this.X = Long.MIN_VALUE;
        this.Y = new ArrayList();
        this.Z = new LinkedHashMap();
    }

    public final void a(long j) {
        synchronized (this.b) {
            try {
                if (this.c) {
                    return;
                }
                this.g = j;
                ArrayList arrayList = this.Y;
                int size = arrayList.size();
                do8 do8Var = null;
                boolean z = false;
                int i = 0;
                Object obj = null;
                while (true) {
                    if (i >= size) {
                        if (z) {
                            break;
                        }
                    } else {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (((do8) obj2).b == j) {
                            if (!z) {
                                obj = obj2;
                                z = true;
                            }
                        }
                    }
                    obj = null;
                    break;
                }
                do8 do8Var2 = (do8) obj;
                if (do8Var2 != null) {
                    this.X = do8Var2.e;
                    this.Y.remove(do8Var2);
                    do8Var = do8Var2;
                }
                if (do8Var != null) {
                    do8Var.a(new lo8(10), -1L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Object obj, long j) {
        int i;
        Object jo8Var;
        ArrayList arrayListH;
        Object obj2;
        synchronized (this.b) {
            try {
                i = 0;
                if (this.c || this.a.a(this.X, j)) {
                    jo8Var = new jo8(obj);
                } else {
                    ArrayList arrayList = this.Y;
                    int size = arrayList.size();
                    int i2 = 0;
                    do {
                        if (i2 >= size) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = arrayList.get(i2);
                            i2++;
                        }
                    } while (!this.a.a(((do8) obj2).e, j));
                    do8 do8Var = (do8) obj2;
                    if (do8Var != null) {
                        arrayListH = h(do8Var.d, do8Var.e, do8Var.a);
                        do8Var.a(obj, j);
                        this.Y.remove(do8Var);
                        jo8Var = null;
                    } else {
                        this.Z.put(Long.valueOf(j), new jo8(obj));
                        if (this.Z.size() > 3) {
                            jo8Var = this.Z.remove(Long.valueOf(((Number) jv2.M(this.Z.keySet())).longValue()));
                        } else {
                            jo8Var = null;
                            arrayListH = null;
                        }
                    }
                }
                arrayListH = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        jo8 jo8Var2 = (jo8) jo8Var;
        if (jo8Var2 != null) {
            Object obj3 = jo8Var2.a;
            if ((obj3 instanceof lo8) || obj3 != null) {
            }
        }
        if (arrayListH != null) {
            int size2 = arrayListH.size();
            while (i < size2) {
                Object obj4 = arrayListH.get(i);
                i++;
                do8 do8Var2 = (do8) obj4;
                do8Var2.getClass();
                do8Var2.a(new lo8(12), -1L);
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.b) {
            if (this.c) {
                return;
            }
            this.c = true;
            ArrayList arrayListX0 = jv2.x0(this.Z.values());
            this.Z.clear();
            ArrayList arrayList = new ArrayList(this.Y);
            this.Y.clear();
            int size = arrayListX0.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListX0.get(i2);
                i2++;
                Object obj2 = ((jo8) obj).a;
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                do8 do8Var = (do8) obj3;
                do8Var.getClass();
                do8Var.a(new lo8(11), -1L);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Code duplicated, block: B:78:0x0157 A[LOOP:2: B:77:0x0155->B:78:0x0157, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0171  */
    /* JADX WARN: Code duplicated, block: B:84:0x017b A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:86:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0180  */
    /* JADX WARN: Code duplicated, block: B:89:0x018a  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0191  */
    public final void f(long j, long j2, long j3, co8 co8Var) throws Throwable {
        Object obj;
        Object obj2;
        Object next;
        jo8 jo8Var;
        ArrayList arrayListH;
        boolean z;
        Object objRemove;
        jo8 jo8Var2;
        Object lo8Var;
        Object obj3;
        int size;
        int i;
        Object next2;
        co8Var.getClass();
        Object obj4 = this.b;
        synchronized (obj4) {
            try {
                ArrayList arrayList = this.Y;
                int size2 = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size2) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = arrayList.get(i2);
                        i2++;
                    }
                } while (!(((do8) obj2).b == j));
                do8 do8Var = (do8) obj2;
                if (do8Var == null) {
                    boolean z2 = this.c;
                    long j4 = this.d;
                    obj = obj4;
                    try {
                        this.d = j4 + 1;
                        if (!z2 && this.g != j && this.X != j3) {
                            boolean z3 = j < this.f;
                            if (!z3) {
                                this.f = j;
                            }
                            boolean z4 = j3 < this.e;
                            if (!z4) {
                                this.e = j3;
                            }
                            boolean z5 = z3 || z4;
                            Iterator it = this.Z.keySet().iterator();
                            do {
                                if (!it.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it.next();
                            } while (!this.a.a(j3, ((Number) next2).longValue()));
                            Long l = (Long) next2;
                            if (l != null) {
                                objRemove = this.Z.remove(l);
                                arrayListH = h(j4, j3, z5);
                                jo8Var = null;
                                z = true;
                            } else {
                                this.Y.add(new do8(z5, j, j2, j4, j3, co8Var));
                                arrayListH = null;
                                jo8Var = null;
                                z = false;
                            }
                            if (arrayListH != null) {
                                size = arrayListH.size();
                                i = 0;
                                while (i < size) {
                                    Object obj5 = arrayListH.get(i);
                                    i++;
                                    do8 do8Var2 = (do8) obj5;
                                    do8Var2.getClass();
                                    do8Var2.a(new lo8(12), -1L);
                                }
                            }
                            if (jo8Var != null) {
                                obj3 = jo8Var.a;
                                if (!(obj3 instanceof lo8) || obj3 != null) {
                                }
                            }
                            if (z) {
                                if (z2) {
                                    lo8Var = new lo8(11);
                                } else {
                                    jo8Var2 = (jo8) objRemove;
                                    if (jo8Var2 != null) {
                                        lo8Var = jo8Var2.a;
                                    } else {
                                        lo8Var = new lo8(10);
                                    }
                                }
                                co8Var.b(lo8Var);
                                return;
                            }
                            return;
                        }
                        Iterator it2 = this.Z.keySet().iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!this.a.a(j3, ((Number) next).longValue()));
                        Long l2 = (Long) next;
                        jo8Var = l2 != null ? (jo8) this.Z.remove(l2) : null;
                        arrayListH = null;
                        z = true;
                        objRemove = null;
                        if (arrayListH != null) {
                            size = arrayListH.size();
                            i = 0;
                            while (i < size) {
                                Object obj6 = arrayListH.get(i);
                                i++;
                                do8 do8Var3 = (do8) obj6;
                                do8Var3.getClass();
                                do8Var3.a(new lo8(12), -1L);
                            }
                        }
                        if (jo8Var != null) {
                            obj3 = jo8Var.a;
                            if (!(obj3 instanceof lo8)) {
                            }
                        }
                        if (z) {
                            if (z2) {
                                lo8Var = new lo8(11);
                            } else {
                                jo8Var2 = (jo8) objRemove;
                                if (jo8Var2 != null) {
                                    lo8Var = jo8Var2.a;
                                } else {
                                    lo8Var = new lo8(10);
                                }
                            }
                            co8Var.b(lo8Var);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                Log.w("CXCP", "onOutputStarted was invoked multiple times with a previously started output!onOutputStarted with " + ((Object) p95.a(j)) + ", " + ((Object) ("CameraTimestamp(value=" + j2 + ')')) + ", " + j3 + ". Previously started output: " + do8Var + ". Ignoring.");
            } catch (Throwable th2) {
                th = th2;
                obj = obj4;
            }
        }
    }

    public final ArrayList h(long j, long j2, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.Y;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            do8 do8Var = (do8) obj;
            if (do8Var.a == z && do8Var.d < j && do8Var.e < j2) {
                arrayList.add(obj);
            }
        }
        arrayList2.removeAll(arrayList);
        return arrayList;
    }
}
