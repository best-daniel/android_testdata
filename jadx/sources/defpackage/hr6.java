package defpackage;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hr6 {
    public static final Logger b = Logger.getLogger(hr6.class.getName());
    public final ConcurrentHashMap a;

    public hr6(hr6 hr6Var) {
        this.a = new ConcurrentHashMap(hr6Var.a);
    }

    public final synchronized gr6 a(String str) {
        if (!this.a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (gr6) this.a.get(str);
    }

    public final synchronized void b(ci4 ci4Var, g1 g1Var) {
        Class clsC;
        try {
            int iH = ci4Var.h();
            int iH2 = g1Var.h();
            if (!ksb.a(iH)) {
                throw new GeneralSecurityException("failed to register key manager " + ci4Var.getClass() + " as it is not FIPS compatible.");
            }
            if (!ksb.a(iH2)) {
                throw new GeneralSecurityException("failed to register key manager " + g1Var.getClass() + " as it is not FIPS compatible.");
            }
            String strR = ci4Var.r();
            String strR2 = g1Var.r();
            if (this.a.containsKey(strR) && ((gr6) this.a.get(strR)).c() != null && (clsC = ((gr6) this.a.get(strR)).c()) != null && !clsC.getName().equals(g1Var.getClass().getName())) {
                b.warning("Attempted overwrite of a registered key manager for key type " + strR + " with inconsistent public key type " + strR2);
                throw new GeneralSecurityException("public key manager corresponding to " + ci4Var.getClass().getName() + " is already registered with " + clsC.getName() + ", cannot be re-registered with " + g1Var.getClass().getName());
            }
            d(new fr6(ci4Var, g1Var), true);
            d(new er6(g1Var), false);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(g1 g1Var) {
        if (!ksb.a(g1Var.h())) {
            throw new GeneralSecurityException("failed to register key manager " + g1Var.getClass() + " as it is not FIPS compatible.");
        }
        d(new er6(g1Var), false);
    }

    public final synchronized void d(gr6 gr6Var, boolean z) {
        String strR = ((g1) gr6Var.b().b).r();
        gr6 gr6Var2 = (gr6) this.a.get(strR);
        if (gr6Var2 != null && !gr6Var2.d().equals(gr6Var.d())) {
            b.warning("Attempted overwrite of a registered key manager for key type ".concat(strR));
            throw new GeneralSecurityException("typeUrl (" + strR + ") is already registered with " + gr6Var2.d().getName() + ", cannot be re-registered with " + gr6Var.d().getName());
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        if (z) {
            concurrentHashMap.put(strR, gr6Var);
        } else {
            concurrentHashMap.putIfAbsent(strR, gr6Var);
        }
    }

    public hr6() {
        this.a = new ConcurrentHashMap();
    }
}
