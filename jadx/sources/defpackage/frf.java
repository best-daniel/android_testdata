package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class frf {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        oq3.n(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        g8a.b();
    }

    public static void c(int i, int i2, int i3, String str) {
        if (i < i2) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too low)");
        }
        if (i <= i3) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too high)");
    }

    public static void d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        s16.u(str);
    }

    public static void e(String str, boolean z) {
        if (z) {
            return;
        }
        oq3.j(str);
    }

    public static final int f(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static final a g(b bVar) {
        bVar.getClass();
        if (bVar instanceof a) {
            return (a) bVar;
        }
        return null;
    }

    public static final Boolean h(b bVar) {
        String strA;
        bVar.getClass();
        d dVar = bVar instanceof d ? (d) bVar : null;
        if (dVar != null) {
            if (dVar.c()) {
                dVar = null;
            }
            if (dVar != null && (strA = dVar.a()) != null) {
                return sob.h0(strA);
            }
        }
        return null;
    }

    public static final Double i(b bVar) {
        String strA;
        bVar.getClass();
        d dVar = bVar instanceof d ? (d) bVar : null;
        if (dVar != null) {
            if (dVar.c() || (dVar instanceof JsonNull)) {
                dVar = null;
            }
            if (dVar != null && (strA = dVar.a()) != null) {
                return yob.h(strA);
            }
        }
        return null;
    }

    public static final c j(b bVar) {
        bVar.getClass();
        if (bVar instanceof c) {
            return (c) bVar;
        }
        return null;
    }

    public static final String k(b bVar) {
        bVar.getClass();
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean l(b bVar, b bVar2) {
        bVar.getClass();
        bVar2.getClass();
        if ((bVar instanceof c) && (bVar2 instanceof c)) {
            c cVar = (c) bVar2;
            if (((c) bVar).a.size() != cVar.a.size()) {
                return false;
            }
            Map map = (Map) bVar;
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    b bVar3 = (b) entry.getValue();
                    b bVar4 = (b) cVar.get(str);
                    if (bVar4 == null || !l(bVar3, bVar4)) {
                        return false;
                    }
                }
            }
        } else {
            if (!(bVar instanceof a) || !(bVar2 instanceof a)) {
                if ((bVar instanceof d) && (bVar2 instanceof d)) {
                    return bv4.f(bVar, bVar2);
                }
                return false;
            }
            a aVar = (a) bVar;
            a aVar2 = (a) bVar2;
            if (aVar.a.size() != aVar2.a.size()) {
                return false;
            }
            Iterable iterableJ = kv2.j((Collection) bVar);
            if (!(iterableJ instanceof Collection) || !((Collection) iterableJ).isEmpty()) {
                Iterator it = iterableJ.iterator();
                while (((ra6) it).d) {
                    int iNextInt = ((xp1) it).nextInt();
                    if (!l(aVar.get(iNextInt), aVar2.get(iNextInt))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean m(byte b) {
        return b > -65;
    }
}
