package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraUpdateException;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i9 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public i9(iz2 iz2Var) {
        vjb vjbVar;
        Object next;
        String strJ;
        Object next2;
        this.a = 6;
        LinkedHashMap linkedHashMap = iz2Var.b;
        r03 r03Var = (r03) linkedHashMap.get("accessibility_hidden");
        this.b = r03Var != null ? r03Var.d() : null;
        r03 r03Var2 = (r03) linkedHashMap.get("accessibility_label");
        this.c = r03Var2 != null ? r03Var2.k() : null;
        r03 r03Var3 = (r03) linkedHashMap.get("accessibility_selected");
        this.d = r03Var3 != null ? r03Var3.d() : null;
        r03 r03Var4 = (r03) linkedHashMap.get("accessibility_value");
        this.e = r03Var4 != null ? r03Var4.k() : null;
        r03 r03Var5 = (r03) linkedHashMap.get("align");
        if (r03Var5 == null || (strJ = r03Var5.j()) == null) {
            vjbVar = null;
        } else {
            vjb.b.getClass();
            Iterator it = vjb.d.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!((vjb) next2).a.equals(strJ));
            vjbVar = (vjb) next2;
        }
        this.f = vjbVar;
        r03 r03Var6 = (r03) linkedHashMap.get("anchor");
        this.g = r03Var6 != null ? r03Var6.k() : null;
        String strJ2 = ((r03) jq7.e("axis", linkedHashMap)).j();
        strJ2.getClass();
        wjb.b.getClass();
        Iterator it2 = wjb.f.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((wjb) next).a.equals(strJ2));
        wjb wjbVar = (wjb) next;
        wjbVar.getClass();
        this.h = wjbVar;
        r03 r03Var7 = (r03) linkedHashMap.get("lazy");
        this.i = r03Var7 != null ? r03Var7.b() : null;
        r03 r03Var8 = (r03) linkedHashMap.get("spacing");
        this.j = r03Var8 != null ? r03Var8.h() : null;
        r03 r03Var9 = (r03) linkedHashMap.get("sticky");
        this.k = r03Var9 != null ? r03Var9.d() : null;
    }

    public static t08 b(s08 s08Var, t08 t08Var) {
        t08 t08VarF;
        if (s08Var instanceof w08) {
            t08VarF = ((w08) s08Var).f();
            t08VarF.c = xe8.f(t08VarF);
        } else {
            wo0 wo0Var = new wo0();
            wo0Var.c = xe8.d(s08Var);
            wo0Var.C1 = s08Var;
            new HashSet();
            t08VarF = wo0Var;
        }
        if (t08VarF.B1) {
            o86.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        t08VarF.Y = true;
        t08 t08Var2 = t08Var.f;
        if (t08Var2 != null) {
            t08Var2.e = t08VarF;
            t08VarF.f = t08Var2;
        }
        t08Var.f = t08VarF;
        t08VarF.e = t08Var;
        return t08VarF;
    }

    public static t08 c(t08 t08Var) {
        boolean z = t08Var.B1;
        if (z) {
            c68 c68Var = xe8.a;
            if (!z) {
                o86.b("autoInvalidateRemovedNode called on unattached node");
            }
            xe8.a(t08Var, -1, 2);
            t08Var.X0();
            t08Var.R0();
        }
        t08 t08Var2 = t08Var.f;
        t08 t08Var3 = t08Var.e;
        if (t08Var2 != null) {
            t08Var2.e = t08Var3;
            t08Var.f = null;
        }
        if (t08Var3 != null) {
            t08Var3.f = t08Var2;
            t08Var.e = null;
        }
        t08Var3.getClass();
        return t08Var3;
    }

    public static void l(s08 s08Var, s08 s08Var2, t08 t08Var) {
        if ((s08Var instanceof w08) && (s08Var2 instanceof w08)) {
            t08Var.getClass();
            ((w08) s08Var2).h(t08Var);
            if (t08Var.B1) {
                xe8.c(t08Var);
                return;
            } else {
                t08Var.Z = true;
                return;
            }
        }
        if (!(t08Var instanceof wo0)) {
            o86.b("Unknown Modifier.Node type");
            return;
        }
        wo0 wo0Var = (wo0) t08Var;
        boolean z = wo0Var.B1;
        if (z) {
            if (!z) {
                o86.b("unInitializeModifier called on unattached node");
            }
            if ((wo0Var.c & 8) != 0) {
                ((zk) anf.k(wo0Var)).z();
            }
        }
        wo0Var.C1 = s08Var2;
        wo0Var.c = xe8.d(s08Var2);
        if (wo0Var.B1) {
            wo0Var.a1(false);
        }
        if (t08Var.B1) {
            xe8.c(t08Var);
        } else {
            t08Var.Z = true;
        }
    }

    public LinkedHashSet a(List list) throws InitializationException {
        String strC;
        xub xubVar = (xub) this.h;
        co3 co3Var = (co3) xubVar.getValue();
        pg1 pg1Var = (pg1) this.c;
        List<String> listV0 = jv2.v0(list);
        zw9 zw9Var = (zw9) this.d;
        co3Var.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            sd1 sd1VarA = co3Var.a();
            if (pg1Var != null) {
                try {
                    strC = d2f.c(sd1VarA, pg1Var.b());
                } catch (IllegalStateException e) {
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "Unable to get Metadata for cameraID 0 and/or 1", e);
                    }
                    strC = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : listV0) {
                    if (!rg6.d(str, strC)) {
                        co3 co3Var2 = co3Var.b;
                        te1.a(str);
                        ye1 ye1VarQ = ((af1) new eo3(co3Var2, new wf(str, 3), zw9Var).z.get()).q();
                        ye1VarQ.getClass();
                        arrayList2.add(ye1VarQ);
                    }
                }
                ArrayList arrayListA = pg1Var.a(arrayList2);
                int size = arrayListA.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListA.get(i);
                    i++;
                    ve1 ve1Var = (ve1) obj;
                    ve1Var.getClass();
                    String strG = ((ye1) ve1Var).g();
                    strG.getClass();
                    arrayList.add(strG);
                }
                listV0 = arrayList;
            }
            sd1 sd1VarA2 = ((co3) xubVar.getValue()).a();
            ArrayList arrayList3 = new ArrayList();
            for (String str2 : listV0) {
                if (rg6.d(str2, "0") || rg6.d(str2, "1")) {
                    arrayList3.add(str2);
                } else if (v0f.c(sd1VarA2, str2)) {
                    arrayList3.add(str2);
                } else if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "Camera " + str2 + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
                }
            }
            return new LinkedHashSet(arrayList3);
        } catch (IllegalStateException e2) {
            if (s9f.n(6, "CXCP")) {
                Log.e("CXCP", "Error while accessing info about cameras.", e2);
            }
            throw new InitializationException(e2);
        }
    }

    public Set d() {
        synchronized (this.j) {
            if (((AtomicBoolean) this.k).get()) {
                return fn4.a;
            }
            return new LinkedHashSet((Set) this.i);
        }
    }

    public af1 e(String str) throws CameraUpdateException {
        str.getClass();
        if (((AtomicBoolean) this.k).get()) {
            throw new CameraUpdateException("CameraFactory has been shut down.");
        }
        co3 co3Var = ((co3) ((xub) this.h).getValue()).b;
        te1.a(str);
        return (af1) new eo3(co3Var, new wf(str, 3), (zw9) this.d).z.get();
    }

    public boolean f(int i) {
        return (((t08) this.g).d & i) != 0;
    }

    public void g(List list) throws InitializationException {
        if (((AtomicBoolean) this.k).get()) {
            return;
        }
        LinkedHashSet linkedHashSetA = a(list);
        synchronized (this.j) {
            try {
                if (((AtomicBoolean) this.k).get()) {
                    return;
                }
                if (rg6.d((Set) this.i, linkedHashSetA)) {
                    return;
                }
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "Updated available camera list: " + ((Set) this.i) + " -> " + linkedHashSetA);
                }
                this.i = linkedHashSetA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(t08 t08Var, we8 we8Var) {
        for (t08 t08Var2 = t08Var.e; t08Var2 != null; t08Var2 = t08Var2.e) {
            if (t08Var2 == ((oe8) this.c)) {
                lw6 lw6VarW = ((lw6) this.b).w();
                we8Var.E1 = lw6VarW != null ? (v86) lw6VarW.T1.d : null;
                this.e = we8Var;
                return;
            } else {
                if ((t08Var2.c & 2) != 0) {
                    return;
                }
                t08Var2.Z0(we8Var);
            }
        }
    }

    public void i() {
        for (t08 t08Var = (t08) this.g; t08Var != null; t08Var = t08Var.f) {
            t08Var.W0();
            if (t08Var.Y) {
                c68 c68Var = xe8.a;
                if (!t08Var.B1) {
                    o86.b("autoInvalidateInsertedNode called on unattached node");
                }
                xe8.a(t08Var, -1, 1);
            }
            if (t08Var.Z) {
                xe8.c(t08Var);
            }
            t08Var.Y = false;
            t08Var.Z = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0144 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:40:0x010d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0142  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:73:0x018f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:76:0x0196  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:78:0x01a2
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public void j(int r32, defpackage.d78 r33, defpackage.d78 r34, defpackage.t08 r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i9.j(int, d78, d78, t08, boolean):void");
    }

    public void k() {
        fw6 fw6Var;
        lp8 lp8Var;
        lw6 lw6Var = (lw6) this.b;
        we8 we8Var = (v86) this.d;
        for (t08 t08Var = ((pyb) this.f).e; t08Var != null; t08Var = t08Var.e) {
            dw6 dw6VarD = anf.d(t08Var);
            if (dw6VarD != null) {
                we8 we8Var2 = t08Var.X;
                if (we8Var2 != null) {
                    fw6Var = (fw6) we8Var2;
                    dw6 dw6Var = fw6Var.g2;
                    fw6Var.F1(dw6VarD);
                    if (dw6Var != t08Var && (lp8Var = fw6Var.Z1) != null) {
                        ((ri5) lp8Var).c();
                    }
                } else {
                    fw6Var = new fw6(lw6Var, dw6VarD);
                    t08Var.Z0(fw6Var);
                }
                we8Var.E1 = fw6Var;
                fw6Var.D1 = we8Var;
                we8Var = fw6Var;
            } else {
                t08Var.Z0(we8Var);
            }
        }
        lw6 lw6VarW = lw6Var.w();
        we8Var.E1 = lw6VarW != null ? (v86) lw6VarW.T1.d : null;
        this.e = we8Var;
    }

    public String toString() {
        switch (this.a) {
            case 3:
                StringBuilder sb = new StringBuilder("[");
                t08 t08Var = (t08) this.g;
                pyb pybVar = (pyb) this.f;
                if (t08Var == pybVar) {
                    sb.append("]");
                } else {
                    while (t08Var != null && t08Var != pybVar) {
                        sb.append(String.valueOf(t08Var));
                        if (t08Var.f == pybVar) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            t08Var = t08Var.f;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public i9(lw6 lw6Var) {
        this.a = 3;
        this.b = lw6Var;
        oe8 oe8Var = new oe8();
        oe8Var.d = -1;
        this.c = oe8Var;
        v86 v86Var = new v86(lw6Var);
        this.d = v86Var;
        this.e = v86Var;
        pyb pybVar = v86Var.g2;
        this.f = pybVar;
        this.g = pybVar;
        this.j = new d78(new Modifier[16]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [i9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [bn4] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.ArrayList] */
    public i9(xub xubVar, Context context, wh0 wh0Var, pz0 pz0Var, pg1 pg1Var, zw9 zw9Var, di1 di1Var) throws InitializationException {
        ?? arrayList;
        this.a = 1;
        this.b = xubVar;
        this.c = pg1Var;
        this.d = zw9Var;
        this.e = di1Var;
        this.f = new pd1((rf1) xubVar.getValue(), ((rf1) xubVar.getValue()).b());
        xub xubVar2 = new xub(new t9(context, wh0Var, (Object) this, pz0Var, 3));
        this.h = xubVar2;
        this.i = fn4.a;
        this.j = new Object();
        int i = 0;
        this.k = new AtomicBoolean(false);
        ArrayList arrayListA = sd1.a(((co3) xubVar2.getValue()).a());
        if (arrayListA != null) {
            arrayList = new ArrayList(kv2.d(arrayListA, 10));
            int size = arrayListA.size();
            while (i < size) {
                Object obj = arrayListA.get(i);
                i++;
                arrayList.add(((te1) obj).a);
            }
        } else {
            arrayList = bn4.a;
        }
        yl9 yl9Var = ((rf1) ((xub) this.b).getValue()).b().d().b.k;
        Executor executor = wh0Var.a;
        executor.getClass();
        this.g = new ss1(yl9Var, qkf.a(brf.k(executor)), arrayList, context);
        g(arrayList);
    }

    public i9(ScrollView scrollView, View view, TextView textView, View view2, EditText editText, TextView textView2, View view3, EditText editText2, TextView textView3, CheckBox checkBox, ConstraintLayout constraintLayout) {
        this.a = 4;
        this.b = view;
        this.c = textView;
        this.d = view2;
        this.e = editText;
        this.f = textView2;
        this.g = view3;
        this.h = editText2;
        this.i = textView3;
        this.j = checkBox;
        this.k = constraintLayout;
    }

    public i9(cu4 cu4Var, yt4 yt4Var, dxb dxbVar, int i, int i2, int i3, int i4) {
        this.a = 7;
        this.b = cu4Var;
        this.d = yt4Var;
        this.e = dxbVar;
        this.f = new z7c();
        this.g = dxbVar.a(cu4Var.H1, new am3(this, 2));
        this.h = new epb(this, i);
        this.i = new fpb(this, i2);
        this.j = new gpb(this, i3);
        this.k = new hpb(this, i4);
        dpb dpbVar = new dpb(this);
        this.c = dpbVar;
        cu4Var.A1.a(dpbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i9(int i) {
        this.a = i;
        switch (i) {
            case 5:
                this.c = u2f.j();
                this.b = u2f.j();
                this.f = u2f.j();
                this.g = u2f.j();
                this.d = u2f.j();
                this.e = u2f.j();
                this.h = u2f.j();
                this.i = u2f.j();
                this.j = u2f.j();
                break;
            default:
                this.b = new v7(21, false);
                this.c = new n08(12, (boolean) (0 == true ? 1 : 0));
                this.d = new x23();
                this.e = new bnb();
                this.f = new n08(11, (boolean) (0 == true ? 1 : 0));
                this.g = new x7a();
                this.h = new x23();
                this.i = new ny7();
                this.j = new ej();
                this.k = new o26((char) (0 == true ? 1 : 0), 20);
                break;
        }
    }

    public i9(u04 u04Var, xhc xhcVar, g9c g9cVar, y28 y28Var, c cVar, LinkedHashMap linkedHashMap, Set set, LinkedHashMap linkedHashMap2, Set set2, ArrayList arrayList) {
        this.a = 2;
        xhcVar.getClass();
        this.b = u04Var;
        this.c = xhcVar;
        this.d = g9cVar;
        this.e = y28Var;
        this.f = cVar;
        this.g = linkedHashMap;
        this.h = set;
        this.i = linkedHashMap2;
        this.j = set2;
        this.k = arrayList;
    }
}
