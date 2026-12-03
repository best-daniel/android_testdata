package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bv7 {
    public final h49 a;
    public final ds3 b;
    public final ku4 f;
    public final ur3 i;
    public final hxb j;
    public boolean l;
    public q5b k = new q5b();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public bv7(ku4 ku4Var, ur3 ur3Var, hxb hxbVar, h49 h49Var, ds3 ds3Var) {
        this.a = h49Var;
        this.b = ds3Var;
        this.f = ku4Var;
        this.i = ur3Var;
        this.j = hxbVar;
    }

    public final b8c a(int i, ArrayList arrayList, q5b q5bVar) {
        if (!arrayList.isEmpty()) {
            this.k = q5bVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                av7 av7Var = (av7) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    av7 av7Var2 = (av7) arrayList2.get(i2 - 1);
                    av7Var.d = av7Var2.a.o.b.o() + av7Var2.d;
                    av7Var.e = false;
                    av7Var.c.clear();
                } else {
                    av7Var.d = 0;
                    av7Var.e = false;
                    av7Var.c.clear();
                }
                int iO = av7Var.a.o.b.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((av7) arrayList2.get(i3)).d += iO;
                }
                arrayList2.add(i2, av7Var);
                this.e.put(av7Var.b, av7Var);
                if (this.l) {
                    e(av7Var);
                    if (this.d.isEmpty()) {
                        this.h.add(av7Var);
                    } else {
                        zu7 zu7Var = (zu7) this.g.get(av7Var);
                        if (zu7Var != null) {
                            zu7Var.a.b(zu7Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final b8c b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return b8c.a;
        }
        int iO = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            av7 av7Var = (av7) arrayList.get(i);
            av7Var.d = iO;
            iO += av7Var.a.o.b.o();
        }
        return new r49(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            av7 av7Var = (av7) it.next();
            if (av7Var.c.isEmpty()) {
                zu7 zu7Var = (zu7) this.g.get(av7Var);
                if (zu7Var != null) {
                    zu7Var.a.b(zu7Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(av7 av7Var) {
        if (av7Var.e && av7Var.c.isEmpty()) {
            zu7 zu7Var = (zu7) this.g.remove(av7Var);
            zu7Var.getClass();
            yu7 yu7Var = zu7Var.c;
            bq0 bq0Var = zu7Var.a;
            bq0Var.n(zu7Var.b);
            bq0Var.q(yu7Var);
            bq0Var.p(yu7Var);
            this.h.remove(av7Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [nu7, uu7] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(av7 av7Var) {
        sq7 sq7Var = av7Var.a;
        ?? r1 = new nu7() { // from class: uu7
            @Override // defpackage.nu7
            public final void a(bq0 bq0Var, b8c b8cVar) {
                hxb hxbVar = this.a.f.g;
                hxbVar.g(2);
                hxbVar.h(22);
            }
        };
        yu7 yu7Var = new yu7(this, av7Var);
        this.g.put(av7Var, new zu7(sq7Var, r1, yu7Var));
        String str = mmc.a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        CopyOnWriteArrayList copyOnWriteArrayList = sq7Var.c.c;
        ru7 ru7Var = new ru7();
        ru7Var.a = handler;
        ru7Var.b = yu7Var;
        copyOnWriteArrayList.add(ru7Var);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        CopyOnWriteArrayList copyOnWriteArrayList2 = sq7Var.d.c;
        ce4 ce4Var = new ce4();
        ce4Var.a = yu7Var;
        copyOnWriteArrayList2.add(ce4Var);
        sq7Var.j(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            av7 av7Var = (av7) arrayList.remove(i3);
            this.e.remove(av7Var.b);
            int i4 = -av7Var.a.o.b.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((av7) arrayList.get(i5)).d += i4;
            }
            av7Var.e = true;
            if (this.l) {
                d(av7Var);
            }
        }
    }
}
