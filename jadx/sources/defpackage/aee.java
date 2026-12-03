package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aee extends e5e {
    public static final x4e i = x4e.b("pick_first: attempting to connect");
    public final v4e f;
    public b5e g;
    public l2e h = l2e.d;

    public aee(v4e v4eVar) {
        crf.l(v4eVar, "helper");
        this.f = v4eVar;
    }

    @Override // defpackage.e5e
    public final f7e a(a5e a5eVar) {
        Boolean bool;
        List listE = a5eVar.a;
        if (listE.isEmpty()) {
            f7e f7eVar = f7e.m;
            String strValueOf = String.valueOf(listE);
            String strValueOf2 = String.valueOf(a5eVar.b);
            f7e f7eVarE = f7eVar.e(qq6.j(new StringBuilder(strValueOf.length() + 55 + strValueOf2.length()), "NameResolver returned no usable address. addrs=", strValueOf, ", attrs=", strValueOf2));
            b(f7eVarE);
            return f7eVarE;
        }
        Object obj = a5eVar.c;
        if ((obj instanceof yde) && (bool = ((yde) obj).a) != null && bool.booleanValue()) {
            listE = xde.e(listE, new Random());
        }
        b5e b5eVar = this.g;
        if (b5eVar == null) {
            r4e r4eVar = new r4e();
            crf.c("addrs is empty", !listE.isEmpty());
            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listE));
            r4eVar.a = listUnmodifiableList;
            s4e s4eVar = new s4e(listUnmodifiableList, r4eVar.b, r4eVar.c);
            v4e v4eVar = this.f;
            b5e b5eVarA = v4eVar.a(s4eVar);
            b5eVarA.a(new m7e((Object) this, (Object) b5eVarA, false, 3));
            this.g = b5eVarA;
            u4e u4eVar = new u4e(i);
            l2e l2eVar = l2e.a;
            this.h = l2eVar;
            v4eVar.b(l2eVar, u4eVar);
            b5eVarA.c();
        } else {
            b5eVar.d(listE);
        }
        return f7e.e;
    }

    @Override // defpackage.e5e
    public final void b(f7e f7eVar) {
        b5e b5eVar = this.g;
        if (b5eVar != null) {
            b5eVar.b();
            this.g = null;
        }
        u4e u4eVar = new u4e(x4e.a(f7eVar));
        l2e l2eVar = l2e.c;
        this.h = l2eVar;
        this.f.b(l2eVar, u4eVar);
    }

    @Override // defpackage.e5e
    public final void c() {
        b5e b5eVar = this.g;
        if (b5eVar != null) {
            b5eVar.b();
            this.g = null;
        }
    }

    @Override // defpackage.e5e
    public final void d() {
        b5e b5eVar = this.g;
        if (b5eVar != null) {
            b5eVar.c();
        }
    }
}
