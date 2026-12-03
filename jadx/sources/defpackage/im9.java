package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class im9 {
    public static final /* synthetic */ int e = 0;
    public final gm9 a;
    public final uf5 b;
    public final u23 c;
    public volatile /* synthetic */ int d;

    static {
        AtomicIntegerFieldUpdater.newUpdater(im9.class, "d");
    }

    public im9(gm9 gm9Var) {
        this.a = gm9Var;
        int i = 1;
        qkf.a(jkf.u(f6f.b(), new b65(i08.c, i)));
        zp zpVar = new zp();
        zpVar.b = new WeakReference(this);
        zpVar.c = new xp(zpVar, this);
        int i2 = 0;
        zpVar.d = new yp(zpVar, i2);
        uf5 uf5Var = new uf5(this);
        this.b = uf5Var;
        v7 v7Var = new v7(gm9Var.f);
        ArrayList arrayList = (ArrayList) v7Var.b;
        ArrayList arrayList2 = (ArrayList) v7Var.e;
        ArrayList arrayList3 = (ArrayList) v7Var.d;
        ArrayList arrayList4 = (ArrayList) v7Var.f;
        r46 r46Var = gm9Var.b;
        Object obj = r46Var.n.a.get(e4f.a);
        if (((Boolean) (obj == null ? Boolean.TRUE : obj)).booleanValue()) {
            arrayList2.add(new gd8(14));
            arrayList4.add(new gd8(15));
        }
        v7Var.j(new wq(i2), yo9.a(Uri.class));
        v7Var.j(new wq(3), yo9.a(Integer.class));
        arrayList3.add(new lr8(new fp(0), yo9.a(sjc.class)));
        v7Var.k(new z50(i2), yo9.a(sjc.class));
        v7Var.k(new z50(4), yo9.a(sjc.class));
        v7Var.k(new z50(9), yo9.a(sjc.class));
        v7Var.k(new z50(6), yo9.a(Drawable.class));
        pm7 pm7Var = y36.a;
        Object obj2 = r46Var.n.a.get(y36.a);
        int iIntValue = ((Number) (obj2 == null ? 4 : obj2)).intValue();
        int i3 = kua.a;
        jua juaVar = new jua(iIntValue);
        Object obj3 = r46Var.n.a.get(y36.c);
        boolean zBooleanValue = ((Boolean) (obj3 == null ? Boolean.TRUE : obj3)).booleanValue();
        Object obj4 = ct4.a;
        if (zBooleanValue) {
            Object obj5 = r46Var.n.a.get(y36.b);
            if (((ct4) (obj5 == null ? obj4 : obj5)).equals(obj4)) {
                arrayList4.add(new t23(new xlb(juaVar), i2));
            }
        }
        Object obj6 = r46Var.n.a.get(y36.b);
        arrayList4.add(new t23(new cu0(juaVar, (ct4) (obj6 != null ? obj6 : obj4)), i2));
        v7Var.j(new wq(i), yo9.a(File.class));
        v7Var.k(new z50(8), yo9.a(sjc.class));
        v7Var.k(new z50(3), yo9.a(ByteBuffer.class));
        v7Var.j(new wq(4), yo9.a(String.class));
        int i4 = 2;
        v7Var.j(new wq(i4), yo9.a(du8.class));
        arrayList3.add(new lr8(new fp(1), yo9.a(sjc.class)));
        arrayList3.add(new lr8(new fp(2), yo9.a(sjc.class)));
        v7Var.k(new z50(7), yo9.a(sjc.class));
        v7Var.k(new z50(i4), yo9.a(byte[].class));
        v7Var.k(new z50(5), yo9.a(sjc.class));
        v7Var.k(new z50(i), yo9.a(Bitmap.class));
        arrayList.add(new mp4(this, zpVar, uf5Var));
        this.c = new u23(qcf.g(arrayList), qcf.g((ArrayList) v7Var.c), qcf.g(arrayList3), qcf.g(arrayList2), qcf.g(arrayList4));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ad A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #3 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0185, B:94:0x018b, B:98:0x01a2, B:97:0x0197, B:99:0x01a9, B:101:0x01ad, B:104:0x01b9, B:105:0x01be), top: B:126:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01b9 A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #3 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0185, B:94:0x018b, B:98:0x01a2, B:97:0x0197, B:99:0x01a9, B:101:0x01ad, B:104:0x01b9, B:105:0x01be), top: B:126:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01d1 A[Catch: all -> 0x01de, TRY_LEAVE, TryCatch #4 {all -> 0x01de, blocks: (B:110:0x01cd, B:112:0x01d1, B:117:0x01e0, B:118:0x01e6), top: B:127:0x01cd }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01e0 A[Catch: all -> 0x01de, TRY_ENTER, TryCatch #4 {all -> 0x01de, blocks: (B:110:0x01cd, B:112:0x01d1, B:117:0x01e0, B:118:0x01e6), top: B:127:0x01cd }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0129 A[Catch: all -> 0x006d, TryCatch #2 {all -> 0x006d, blocks: (B:29:0x0068, B:78:0x0122, B:80:0x0129, B:82:0x0133, B:83:0x013d, B:84:0x0140), top: B:124:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0133 A[Catch: all -> 0x006d, TryCatch #2 {all -> 0x006d, blocks: (B:29:0x0068, B:78:0x0122, B:80:0x0129, B:82:0x0133, B:83:0x013d, B:84:0x0140), top: B:124:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0158  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0181  */
    /* JADX WARN: Code duplicated, block: B:94:0x018b A[Catch: all -> 0x003d, TryCatch #3 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0185, B:94:0x018b, B:98:0x01a2, B:97:0x0197, B:99:0x01a9, B:101:0x01ad, B:104:0x01b9, B:105:0x01be), top: B:126:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0196  */
    /* JADX WARN: Code duplicated, block: B:97:0x0197 A[Catch: all -> 0x003d, TryCatch #3 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0185, B:94:0x018b, B:98:0x01a2, B:97:0x0197, B:99:0x01a9, B:101:0x01ad, B:104:0x01b9, B:105:0x01be), top: B:126:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01a9 A[Catch: all -> 0x003d, TryCatch #3 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0185, B:94:0x018b, B:98:0x01a2, B:97:0x0197, B:99:0x01a9, B:101:0x01ad, B:104:0x01b9, B:105:0x01be), top: B:126:0x0038 }] */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0114, code lost:
    
        if (r4.a(r8) == r11) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.t46 r16, int r17, defpackage.kf3 r18) {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im9.a(t46, int, kf3):java.lang.Object");
    }

    public final Object b(t46 t46Var, kf3 kf3Var) {
        kzb kzbVar = t46Var.c;
        return ((t46Var.o instanceof nm9) || ((j27) jrf.b(t46Var, w46.e)) != null) ? qkf.d(new iw8(this, t46Var, (jf3) null, 6), kf3Var) : a(t46Var, 1, kf3Var);
    }

    public final km9 c() {
        return (km9) this.a.d.getValue();
    }

    public final void d(vq4 vq4Var, kzb kzbVar, ike ikeVar) {
        t46 t46Var = vq4Var.b;
        if (kzbVar instanceof a80) {
            ((lf8) jrf.b(t46Var, w46.a)).getClass();
        }
        ikeVar.getClass();
        t46Var.getClass();
    }
}
