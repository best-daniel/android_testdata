package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h63 {
    public static final nf4 a;
    public static final nf4 b;
    public static final nf4 c;
    public static final nf4 d;
    public static final nf4 e;
    public static final nf4 f;
    public static final nf4 g;
    public static final nf4 h;
    public static final nf4 i;
    public static final nf4 j;
    public static final nf4 k;
    public static final nf4 l;
    public static final nf4 m;
    public static final nf4 n;
    public static final nf4 o;
    public static final nf4 p;
    public static final nf4 q;
    public static final nf4 r;
    public static final nf4 s;
    public static final nf4 t;
    public static final nf4 u;
    public static final nf4 v;
    public static final nf4 w;
    public static final nf4 x;

    static {
        int i2 = 1;
        a = new nf4(i2, h1.S1);
        b = new nf4(i2, f63.b);
        c = new nf4(i2, f63.d);
        d = new nf4(i2, f63.c);
        e = new nf4(i2, f63.f);
        f = new nf4(i2, f63.e);
        g = new nf4(i2, f63.z1);
        h = new nf4(i2, f63.X);
        i = new nf4(i2, f63.Y);
        j = new nf4(i2, f63.y1);
        k = new nf4(i2, f63.Z);
        l = new nf4(i2, f63.A1);
        m = new nf4(i2, f63.B1);
        n = new nf4(i2, f63.C1);
        o = new nf4(i2, f63.E1);
        tob.d(new vo2(14));
        p = new nf4(i2, f63.H1);
        q = new nf4(i2, f63.G1);
        r = new nf4(i2, f63.I1);
        s = new nf4(i2, f63.J1);
        t = new nf4(i2, f63.K1);
        u = new nf4(i2, f63.L1);
        v = new nf4(i2, f63.D1);
        w = new nf4(0, f63.F1);
        x = new nf4(i2, f63.g);
    }

    public static final void a(mp8 mp8Var, vq vqVar, z23 z23Var, Composer composer, int i2) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1925803616);
        int i3 = i2 | (qc5Var.g(mp8Var) ? 4 : 2) | (qc5Var.g(vqVar) ? 32 : 16) | (qc5Var.i(z23Var) ? 256 : 128);
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            zk zkVar = (zk) mp8Var;
            we9 we9VarA = a.a(zkVar.getAccessibilityManager());
            we9 we9VarA2 = b.a(zkVar.getAutofill());
            we9 we9VarA3 = d.a(zkVar.getAutofillManager());
            we9 we9VarA4 = c.a(zkVar.getAutofillTree());
            we9 we9VarA5 = e.a(zkVar.getClipboardManager());
            we9 we9VarA6 = f.a(zkVar.getClipboard());
            we9 we9VarA7 = h.a(zkVar.getDensity());
            we9 we9VarA8 = i.a(zkVar.getFocusOwner());
            we9 we9VarA9 = j.a(zkVar.getFontLoader());
            we9VarA9.f = false;
            we9 we9VarA10 = k.a(zkVar.getFontFamilyResolver());
            we9VarA10.f = false;
            jjf.b(new we9[]{we9VarA, we9VarA2, we9VarA3, we9VarA4, we9VarA5, we9VarA6, we9VarA7, we9VarA8, we9VarA9, we9VarA10, l.a(zkVar.getHapticFeedBack()), m.a(zkVar.getInputModeManager()), n.a(zkVar.getLayoutDirection()), p.a(zkVar.getTextInputService()), q.a(zkVar.getSoftwareKeyboardController()), r.a(zkVar.getTextToolbar()), s.a(vqVar), t.a(zkVar.getViewConfiguration()), u.a(zkVar.getWindowInfo()), v.a(zkVar.getPointerIconService()), g.a(zkVar.getGraphicsContext()), yf7.a.a(zkVar.getRetainedValuesStore()), o.a(zkVar.getLocaleList())}, z23Var, qc5Var, ((i3 >> 3) & 112) | 8);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g63(mp8Var, vqVar, z23Var, i2, 0);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
