package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hg1 implements eh8 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ hg1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [i9] */
    /* JADX WARN: Type inference failed for: r4v0, types: [bn4] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList] */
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
    @Override // defpackage.eh8
    public final void a(Object obj) {
        ig1 ig1Var;
        ?? r1;
        ng1 ng1Var;
        lx0 lx0Var;
        ?? arrayList;
        int i;
        switch (this.a) {
            case 0:
                List list = (List) obj;
                if (!((ig1) this.b).l.get() || (r1 = (ig1Var = (ig1) this.b).f) == 0 || (ng1Var = ig1Var.g) == null || (lx0Var = ig1Var.i) == null) {
                    return;
                }
                if (list != null) {
                    arrayList = new ArrayList(kv2.d(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ue1) it.next()).a());
                    }
                } else {
                    arrayList = bn4.a;
                }
                try {
                    List list2 = ((ig1) this.b).k;
                    Iterable<String> iterableV0 = ((AtomicBoolean) r1.k).get() ? bn4.a : jv2.v0(r1.a(arrayList));
                    ArrayList arrayList2 = new ArrayList(kv2.d(iterableV0, 10));
                    for (String str : iterableV0) {
                        str.getClass();
                        arrayList2.add(i1f.b(str, null, null));
                    }
                    Set setE = q2b.e(jv2.A0(list2), jv2.A0(arrayList2));
                    if (!setE.isEmpty() && lx0Var.e(ng1Var.c(), setE)) {
                        s9f.r("CameraPresencePrvdr", "Camera removal update invalid. Aborting.");
                        return;
                    }
                } catch (Exception e) {
                    s9f.s("CameraPresencePrvdr", "Failed to interrogate camera factory. Falling back to full update.", e);
                }
                try {
                    r1.g(arrayList);
                    Set<String> setD = r1.d();
                    ArrayList arrayList3 = new ArrayList(kv2.d(setD, 10));
                    for (String str2 : setD) {
                        str2.getClass();
                        arrayList3.add(i1f.b(str2, null, null));
                    }
                    if (arrayList3.equals(((ig1) this.b).k)) {
                        return;
                    }
                    ig1 ig1Var2 = (ig1) this.b;
                    List listV0 = jv2.v0(ig1Var2.k);
                    if (arrayList3.equals(listV0)) {
                        return;
                    }
                    synchronized (ig1Var2.d) {
                        i = 0;
                        if (ig1Var2.e != null) {
                            s9f.g("CameraPresencePrvdr", "Camera list updated. Cancelling any pending retries.");
                            ScheduledFuture scheduledFuture = ig1Var2.e;
                            scheduledFuture.getClass();
                            scheduledFuture.cancel(false);
                            ig1Var2.e = null;
                        }
                        break;
                    }
                    Set setA0 = jv2.A0(listV0);
                    Set setA1 = jv2.A0(arrayList3);
                    Set setE2 = q2b.e(setA1, setA0);
                    Set setE3 = q2b.e(setA0, setA1);
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList(kv2.d(arrayList3, 10));
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        arrayList5.add(((ue1) obj2).a());
                    }
                    try {
                        Iterator it2 = setE3.iterator();
                        while (it2.hasNext()) {
                            ig1Var2.c(((ue1) it2.next()).a());
                        }
                        ng1 ng1Var2 = ig1Var2.g;
                        if (ng1Var2 != null) {
                            s9f.g("CameraPresencePrvdr", "Updating CameraRepository...");
                            ng1Var2.a(arrayList5);
                            arrayList4.add(ng1Var2);
                            s9f.g("CameraPresencePrvdr", "CameraRepository updated successfully.");
                        }
                        if (!ig1Var2.m.isEmpty()) {
                            s9f.g("CameraPresencePrvdr", "Updating " + ig1Var2.m.size() + " dependent listeners...");
                            for (yb6 yb6Var : ig1Var2.m) {
                                yb6Var.a(arrayList5);
                                arrayList4.add(yb6Var);
                            }
                        }
                        ig1Var2.k = arrayList3;
                        Iterator it3 = setE2.iterator();
                        while (it3.hasNext()) {
                            ig1Var2.a(((ue1) it3.next()).a());
                        }
                        ig1Var2.b(setE2, setE3);
                        return;
                    } catch (Exception e2) {
                        s9f.j("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e2);
                        ArrayList arrayList6 = new ArrayList(kv2.d(listV0, 10));
                        Iterator it4 = listV0.iterator();
                        while (it4.hasNext()) {
                            arrayList6.add(((ue1) it4.next()).a());
                        }
                        Iterator it5 = new jw9(arrayList4).iterator();
                        while (true) {
                            iw9 iw9Var = (iw9) it5;
                            if (!((ListIterator) iw9Var.b).hasPrevious()) {
                                Iterator it6 = setE3.iterator();
                                while (it6.hasNext()) {
                                    ig1Var2.a(((ue1) it6.next()).a());
                                }
                                Iterator it7 = setE2.iterator();
                                while (it7.hasNext()) {
                                    ig1Var2.c(((ue1) it7.next()).a());
                                }
                                return;
                            }
                            yb6 yb6Var2 = (yb6) ((ListIterator) iw9Var.b).previous();
                            try {
                                yb6Var2.a(arrayList6);
                            } catch (Exception e3) {
                                s9f.j("CameraPresencePrvdr", "Failed to rollback listener: " + yb6Var2, e3);
                            }
                        }
                    }
                } catch (Exception e4) {
                    s9f.s("CameraPresencePrvdr", "CameraFactory failed to update. The camera list may be stale until the next update.", e4);
                    return;
                }
                break;
            default:
                ((nd3) this.b).accept(obj);
                return;
        }
    }

    @Override // defpackage.eh8
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                th.getClass();
                ig1 ig1Var = (ig1) this.b;
                if (ig1Var.l.get()) {
                    s9f.j("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", th);
                    ss1 ss1Var = ig1Var.h;
                    if (ss1Var != null) {
                        ss1Var.b();
                    }
                    break;
                }
                break;
            default:
                s9f.j("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
                break;
        }
    }
}
