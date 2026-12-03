package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.pickle.client.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fl extends y4 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final n58 b2;
    public n5 A1;
    public n5 B1;
    public boolean C1;
    public final o58 D1;
    public final o58 E1;
    public final qhb F1;
    public final qhb G1;
    public int H1;
    public Integer I1;
    public final t40 J1;
    public final l21 K1;
    public boolean L1;
    public bl M1;
    public o58 N1;
    public final p58 O1;
    public final m58 P1;
    public final m58 Q1;
    public final String R1;
    public final String S1;
    public final yaa T1;
    public final o58 U1;
    public wta V1;
    public boolean W1;
    public long X;
    public final m58 X1;
    public List Y;
    public final b2 Y1;
    public final al Z;
    public final ArrayList Z1;
    public final el a2;
    public final zk d;
    public int e = Integer.MIN_VALUE;
    public final el f = new el(this, 0);
    public final AccessibilityManager g;
    public int y1;
    public int z1;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        n58 n58Var = la6.a;
        n58 n58Var2 = new n58(32);
        int i = n58Var2.b;
        if (i < 0) {
            rr3.g("");
            return;
        }
        int i2 = i + 32;
        n58Var2.b(i2);
        int[] iArr2 = n58Var2.a;
        int i3 = n58Var2.b;
        if (i != i3) {
            x40.l(i2, i, i3, iArr2, iArr2);
        }
        x40.o(i, 0, 12, iArr, iArr2);
        n58Var2.b += 32;
        b2 = n58Var2;
    }

    public fl(zk zkVar) {
        this.d = zkVar;
        Object systemService = zkVar.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.g = (AccessibilityManager) systemService;
        this.X = 100L;
        new Handler(Looper.getMainLooper());
        this.Z = new al(this);
        this.y1 = Integer.MIN_VALUE;
        this.z1 = Integer.MIN_VALUE;
        this.D1 = new o58();
        this.E1 = new o58();
        this.F1 = new qhb(0);
        this.G1 = new qhb(0);
        this.H1 = -1;
        this.J1 = new t40(0);
        int i = 1;
        this.K1 = a4f.a(1, null, null, 6);
        this.L1 = true;
        o58 o58Var = oa6.a;
        o58Var.getClass();
        this.N1 = o58Var;
        this.O1 = new p58();
        this.P1 = new m58();
        this.Q1 = new m58();
        this.R1 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.S1 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.T1 = new yaa(19);
        this.U1 = new o58();
        this.V1 = new wta(zkVar.getSemanticsOwner().a(), o58Var);
        int i2 = ka6.a;
        this.X1 = new m58();
        zkVar.addOnAttachStateChangeListener(this);
        this.Y1 = new b2(this, i);
        this.Z1 = new ArrayList();
        this.a2 = new el(this, i);
    }

    public static /* synthetic */ void E(fl flVar, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        flVar.D(i, i2, num, null);
    }

    public static Rect L(onf onfVar, float f, float f2) {
        if (!(onfVar instanceof sn8) && !(onfVar instanceof tn8)) {
            return null;
        }
        fn9 fn9VarB = onfVar.b();
        return new Rect((int) (fn9VarB.a + f), (int) (fn9VarB.b + f2), (int) (fn9VarB.c + f), (int) (fn9VarB.d + f2));
    }

    public static float[] N(onf onfVar) {
        if (!(onfVar instanceof tn8)) {
            return null;
        }
        n1a n1aVar = ((tn8) onfVar).a;
        long j = n1aVar.h;
        long j2 = n1aVar.g;
        long j3 = n1aVar.f;
        long j4 = n1aVar.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region O(onf onfVar, float f, float f2) {
        if (onfVar instanceof rn8) {
            rn8 rn8Var = (rn8) onfVar;
            fn9 fn9VarJ = rn8Var.b().j(f, f2);
            Region region = new Region(new Rect((int) (fn9VarJ.a + 0.0f), (int) (fn9VarJ.b + 0.0f), (int) (fn9VarJ.c + 0.0f), (int) (fn9VarJ.d + 0.0f)));
            Region region2 = new Region();
            ko koVar = rn8Var.a;
            if (koVar instanceof ko) {
                Path path = koVar.a;
                path.offset(f, f2);
                region2.setPath(path, region);
                return region2;
            }
            g8a.r("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence P(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String t(vta vtaVar) {
        su suVar;
        if (vtaVar != null) {
            qta qtaVar = vtaVar.d;
            q68 q68Var = qtaVar.a;
            dua duaVar = aua.a;
            if (q68Var.c(duaVar)) {
                return l67.a((List) qtaVar.f(duaVar), ",", null, 62);
            }
            dua duaVar2 = aua.G;
            if (q68Var.c(duaVar2)) {
                Object objG = q68Var.g(duaVar2);
                if (objG == null) {
                    objG = null;
                }
                su suVar2 = (su) objG;
                if (suVar2 != null) {
                    return suVar2.b;
                }
            } else {
                Object objG2 = q68Var.g(aua.C);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                if (list != null && (suVar = (su) jv2.P(list)) != null) {
                    return suVar.b;
                }
            }
        }
        return null;
    }

    public static final boolean x(gia giaVar, float f) {
        ma5 ma5Var = giaVar.a;
        if (f >= 0.0f || ((Number) ma5Var.invoke()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) ma5Var.invoke()).floatValue() < ((Number) giaVar.b.invoke()).floatValue();
        }
        return true;
    }

    public static final boolean y(gia giaVar) {
        ma5 ma5Var = giaVar.a;
        boolean z = giaVar.c;
        if (((Number) ma5Var.invoke()).floatValue() <= 0.0f || z) {
            return ((Number) ma5Var.invoke()).floatValue() < ((Number) giaVar.b.invoke()).floatValue() && z;
        }
        return true;
    }

    public static final boolean z(gia giaVar) {
        ma5 ma5Var = giaVar.a;
        boolean z = giaVar.c;
        if (((Number) ma5Var.invoke()).floatValue() >= ((Number) giaVar.b.invoke()).floatValue() || z) {
            return ((Number) ma5Var.invoke()).floatValue() > 0.0f && z;
        }
        return true;
    }

    public final int A(int i) {
        if (i == this.d.getSemanticsOwner().a().f) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    public final void B(vta vtaVar, wta wtaVar) {
        int[] iArr = wa6.a;
        p58 p58Var = new p58();
        List listJ = vta.j(4, vtaVar);
        lw6 lw6Var = vtaVar.c;
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            vta vtaVar2 = (vta) listJ.get(i);
            na6 na6VarS = s();
            int i2 = vtaVar2.f;
            if (na6VarS.a(i2)) {
                if (!wtaVar.b.c(i2)) {
                    w(lw6Var);
                    return;
                }
                p58Var.a(i2);
            }
        }
        p58 p58Var2 = wtaVar.b;
        int[] iArr2 = p58Var2.b;
        long[] jArr = p58Var2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !p58Var.c(iArr2[(i3 << 3) + i5])) {
                            w(lw6Var);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listJ2 = vta.j(4, vtaVar);
        int size2 = listJ2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            vta vtaVar3 = (vta) listJ2.get(i6);
            wta wtaVar2 = (wta) this.U1.b(vtaVar3.f);
            if (wtaVar2 != null && s().a(vtaVar3.f)) {
                B(vtaVar3, wtaVar2);
            }
        }
    }

    public final boolean C(AccessibilityEvent accessibilityEvent) {
        if (!v()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.C1 = true;
        }
        try {
            return ((Boolean) this.f.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.C1 = false;
        }
    }

    public final boolean D(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !v()) {
            return false;
        }
        AccessibilityEvent accessibilityEventO = o(i, i2);
        if (num != null) {
            accessibilityEventO.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventO.setContentDescription(l67.a(list, ",", null, 62));
        }
        return C(accessibilityEventO);
    }

    public final void F(int i, int i2, String str) {
        AccessibilityEvent accessibilityEventO = o(A(i), 32);
        accessibilityEventO.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventO.getText().add(str);
        }
        C(accessibilityEventO);
    }

    public final void G(int i) {
        bl blVar = this.M1;
        if (blVar != null) {
            vta vtaVar = blVar.a;
            if (i != vtaVar.f) {
                return;
            }
            if (SystemClock.uptimeMillis() - blVar.f <= 1000) {
                AccessibilityEvent accessibilityEventO = o(A(vtaVar.f), 131072);
                accessibilityEventO.setFromIndex(blVar.d);
                accessibilityEventO.setToIndex(blVar.e);
                accessibilityEventO.setAction(blVar.b);
                accessibilityEventO.setMovementGranularity(blVar.c);
                accessibilityEventO.getText().add(t(vtaVar));
                C(accessibilityEventO);
            }
        }
        this.M1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0253  */
    /* JADX WARN: Code duplicated, block: B:103:0x0260  */
    /* JADX WARN: Code duplicated, block: B:108:0x028e  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:115:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:136:0x0301  */
    /* JADX WARN: Code duplicated, block: B:139:0x030e A[LOOP:4: B:134:0x02fd->B:139:0x030e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x031c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0330 A[LOOP:5: B:142:0x0318->B:147:0x0330, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:151:0x034f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x0356  */
    /* JADX WARN: Code duplicated, block: B:156:0x035a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x0360  */
    /* JADX WARN: Code duplicated, block: B:161:0x0363 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0388  */
    /* JADX WARN: Code duplicated, block: B:167:0x03a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:170:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:171:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:173:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:178:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:184:0x0437  */
    /* JADX WARN: Code duplicated, block: B:186:0x0440  */
    /* JADX WARN: Code duplicated, block: B:188:0x0448  */
    /* JADX WARN: Code duplicated, block: B:212:0x04f0 A[PHI: r37 r41
      0x04f0: PHI (r37v8 boolean) = (r37v7 boolean), (r37v7 boolean), (r37v7 boolean), (r37v7 boolean), (r37v7 boolean), (r37v9 boolean) binds: [B:214:0x04fa, B:221:0x050a, B:224:0x0519, B:231:0x0525, B:228:0x0520, B:211:0x04ee] A[DONT_GENERATE, DONT_INLINE]
      0x04f0: PHI (r41v7 int) = (r41v6 int), (r41v6 int), (r41v6 int), (r41v6 int), (r41v6 int), (r41v8 int) binds: [B:214:0x04fa, B:221:0x050a, B:224:0x0519, B:231:0x0525, B:228:0x0520, B:211:0x04ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:236:0x0535  */
    /* JADX WARN: Code duplicated, block: B:239:0x0546 A[LOOP:8: B:235:0x0533->B:239:0x0546, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:243:0x0553  */
    /* JADX WARN: Code duplicated, block: B:246:0x0560  */
    /* JADX WARN: Code duplicated, block: B:249:0x056d A[PHI: r38 r41
      0x056d: PHI (r38v9 boolean) = (r38v7 boolean), (r38v10 boolean), (r38v11 boolean), (r38v7 boolean), (r38v12 boolean) binds: [B:248:0x056b, B:233:0x0528, B:212:0x04f0, B:211:0x04ee, B:209:0x04d8] A[DONT_GENERATE, DONT_INLINE]
      0x056d: PHI (r41v5 int) = (r41v4 int), (r41v6 int), (r41v7 int), (r41v8 int), (r41v9 int) binds: [B:248:0x056b, B:233:0x0528, B:212:0x04f0, B:211:0x04ee, B:209:0x04d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:250:0x0570  */
    /* JADX WARN: Code duplicated, block: B:276:0x0664  */
    /* JADX WARN: Code duplicated, block: B:296:0x0315 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0317 A[EDGE_INSN: B:297:0x0317->B:141:0x0317 BREAK  A[LOOP:4: B:134:0x02fd->B:139:0x030e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0335 A[EDGE_INSN: B:298:0x0335->B:149:0x0335 BREAK  A[LOOP:5: B:142:0x0318->B:147:0x0330], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0549 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x053f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x011b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0121  */
    /* JADX WARN: Code duplicated, block: B:53:0x013a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x014f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0153  */
    /* JADX WARN: Code duplicated, block: B:60:0x015d  */
    /* JADX WARN: Code duplicated, block: B:61:0x016e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0178  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0197  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01af  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01db  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x021b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0229  */
    /* JADX WARN: Code duplicated, block: B:93:0x023c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0244  */
    /* JADX WARN: Code duplicated, block: B:97:0x024b  */
    /* JADX WARN: Code duplicated, block: B:99:0x024e  */
    public final void H(na6 na6Var) {
        Integer num;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        Integer num2;
        int i2;
        int i3;
        Integer num3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        Integer num4;
        qta qtaVar;
        vta vtaVar;
        boolean z;
        int i8;
        boolean z2;
        boolean z3;
        lw6 lw6Var;
        q68 q68Var;
        int i9;
        q68 q68Var2;
        qta qtaVar2;
        int i10;
        long j;
        int i11;
        vta vtaVar2;
        int i12;
        Integer num5;
        cja cjaVar;
        boolean z4;
        dua duaVar;
        int i13;
        dua duaVar2;
        dua duaVar3;
        String str;
        dua duaVar4;
        int i14;
        int size;
        int i15;
        cja cjaVar2;
        Object objG;
        Object objG2;
        boolean z5;
        cb5 cb5Var;
        int i16;
        Object objG3;
        su suVar;
        String str2;
        Object objG4;
        su suVar2;
        Object objG5;
        CharSequence charSequence;
        CharSequence charSequenceP;
        int length;
        int length2;
        int i17;
        Integer num6;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean zC;
        boolean z6;
        boolean z7;
        AccessibilityEvent accessibilityEventP;
        Object objG6;
        ex9 ex9Var;
        Object objG7;
        AccessibilityEvent accessibilityEventO;
        Object objG8;
        String strA;
        Object objG9;
        List list;
        String strA2;
        String str3;
        boolean zC2;
        int i22;
        Object objG10;
        fl flVar = this;
        na6 na6Var2 = na6Var;
        Integer num7 = 64;
        ArrayList arrayList3 = flVar.Z1;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int[] iArr3 = na6Var2.b;
        long[] jArr3 = na6Var2.a;
        int i23 = 2;
        int length3 = jArr3.length - 2;
        Integer num8 = 0;
        if (length3 < 0) {
            return;
        }
        int i24 = 0;
        while (true) {
            long j2 = jArr3[i24];
            int i25 = i24;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i26 = 8;
                int i27 = 8 - ((~(i25 - length3)) >>> 31);
                long j3 = j2;
                int i28 = 0;
                while (i28 < i27) {
                    if ((j3 & 255) < 128) {
                        int i29 = iArr3[(i25 << 3) + i28];
                        wta wtaVar = (wta) flVar.U1.b(i29);
                        if (wtaVar == null) {
                            i3 = i28;
                            num3 = num7;
                            arrayList2 = arrayList4;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i4 = i23;
                            i5 = length3;
                            i6 = i26;
                            i7 = i27;
                            num4 = num8;
                        } else {
                            qta qtaVar3 = wtaVar.a;
                            q68 q68Var3 = qtaVar3.a;
                            int i30 = i23;
                            xta xtaVar = (xta) na6Var2.b(i29);
                            int i31 = i26;
                            vta vtaVar3 = xtaVar != null ? xtaVar.a : null;
                            if (vtaVar3 == null) {
                                throw hh3.s("no value for specified key");
                            }
                            lw6 lw6Var2 = vtaVar3.c;
                            qta qtaVar4 = vtaVar3.d;
                            iArr2 = iArr3;
                            int i32 = vtaVar3.f;
                            jArr2 = jArr3;
                            q68 q68Var4 = qtaVar4.a;
                            i5 = length3;
                            Object[] objArr = q68Var4.b;
                            Object[] objArr2 = q68Var4.c;
                            long[] jArr4 = q68Var4.a;
                            i3 = i28;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                lw6 lw6Var3 = lw6Var2;
                                z2 = false;
                                int i33 = 0;
                                while (true) {
                                    long j4 = jArr4[i33];
                                    int i34 = i32;
                                    q68 q68Var5 = q68Var4;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i35 = 8 - ((~(i33 - length4)) >>> 31);
                                        int i36 = 0;
                                        while (i36 < i35) {
                                            if ((j4 & 255) < 128) {
                                                int i37 = (i33 << 3) + i36;
                                                Object obj = objArr[i37];
                                                int i38 = length4;
                                                Object obj2 = objArr2[i37];
                                                qtaVar2 = qtaVar3;
                                                dua duaVar5 = (dua) obj;
                                                i10 = i36;
                                                dua duaVar6 = aua.v;
                                                if (rg6.d(duaVar5, duaVar6)) {
                                                    j = j4;
                                                } else {
                                                    j = j4;
                                                    if (!rg6.d(duaVar5, aua.w)) {
                                                        z4 = false;
                                                    }
                                                    if (z4) {
                                                        duaVar = aua.d;
                                                        if (rg6.d(duaVar5, duaVar)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            zC2 = q68Var3.c(duaVar);
                                                            i22 = i31;
                                                            if (zC2) {
                                                                flVar.F(i29, i22, str3);
                                                            }
                                                        } else {
                                                            i13 = i31;
                                                            if (rg6.d(duaVar5, aua.b)) {
                                                                E(flVar, flVar.A(i29), 2048, num7, i13);
                                                                E(flVar, flVar.A(i29), 2048, num8, i13);
                                                            } else if (rg6.d(duaVar5, aua.K)) {
                                                                E(flVar, flVar.A(i29), 2048, 8192, 8);
                                                                E(flVar, flVar.A(i29), 2048, num8, 8);
                                                            } else if (rg6.d(duaVar5, aua.M)) {
                                                                E(flVar, flVar.A(i29), 2048, 3072, 8);
                                                            } else if (rg6.d(duaVar5, aua.c)) {
                                                                E(flVar, flVar.A(i29), 2048, num7, 8);
                                                                E(flVar, flVar.A(i29), 2048, num8, 8);
                                                            } else {
                                                                duaVar2 = aua.J;
                                                                arrayList4 = arrayList4;
                                                                if (rg6.d(duaVar5, duaVar2)) {
                                                                    q68Var5 = q68Var5;
                                                                    objG6 = q68Var5.g(aua.z);
                                                                    if (objG6 == null) {
                                                                        objG6 = null;
                                                                    }
                                                                    ex9Var = (ex9) objG6;
                                                                    if (ex9Var == null && ex9Var.a == 4) {
                                                                        objG7 = q68Var5.g(duaVar2);
                                                                        if (objG7 == null) {
                                                                            objG7 = null;
                                                                        }
                                                                        if (rg6.d(objG7, Boolean.TRUE)) {
                                                                            accessibilityEventO = flVar.o(flVar.A(i29), 4);
                                                                            lw6Var3 = lw6Var3;
                                                                            vta vtaVar4 = new vta(vtaVar3.a, true, lw6Var3, qtaVar4);
                                                                            objG8 = vtaVar4.k().a.g(aua.a);
                                                                            if (objG8 == null) {
                                                                                objG8 = null;
                                                                            }
                                                                            List list2 = (List) objG8;
                                                                            vtaVar2 = vtaVar3;
                                                                            strA = list2 != null ? l67.a(list2, ",", null, 62) : null;
                                                                            objG9 = vtaVar4.k().a.g(aua.C);
                                                                            if (objG9 == null) {
                                                                                objG9 = null;
                                                                            }
                                                                            list = (List) objG9;
                                                                            i27 = i27;
                                                                            if (list != null) {
                                                                                strA2 = l67.a(list, ",", null, 62);
                                                                            } else {
                                                                                strA2 = null;
                                                                            }
                                                                            if (strA != null) {
                                                                                accessibilityEventO.setContentDescription(strA);
                                                                            }
                                                                            if (strA2 != null) {
                                                                                accessibilityEventO.getText().add(strA2);
                                                                            }
                                                                            flVar.C(accessibilityEventO);
                                                                        } else {
                                                                            vtaVar2 = vtaVar3;
                                                                            i27 = i27;
                                                                            lw6Var3 = lw6Var3;
                                                                            E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                        }
                                                                    } else {
                                                                        vtaVar2 = vtaVar3;
                                                                        i27 = i27;
                                                                        lw6Var3 = lw6Var3;
                                                                        E(flVar, flVar.A(i29), 2048, num7, 8);
                                                                        E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                    }
                                                                } else {
                                                                    i27 = i27;
                                                                    lw6Var3 = lw6Var3;
                                                                    q68Var5 = q68Var5;
                                                                    vtaVar2 = vtaVar3;
                                                                    if (rg6.d(duaVar5, aua.a)) {
                                                                        int iA = flVar.A(i29);
                                                                        obj2.getClass();
                                                                        flVar.D(iA, 2048, 4, (List) obj2);
                                                                    } else {
                                                                        duaVar3 = aua.G;
                                                                        str = "";
                                                                        if (rg6.d(duaVar5, duaVar3)) {
                                                                            if (q68Var5.c(pta.k)) {
                                                                                objG4 = q68Var3.g(duaVar3);
                                                                                if (objG4 == null) {
                                                                                    objG4 = null;
                                                                                }
                                                                                suVar2 = (su) objG4;
                                                                                if (suVar2 == null) {
                                                                                    suVar2 = "";
                                                                                }
                                                                                objG5 = q68Var5.g(duaVar3);
                                                                                if (objG5 == null) {
                                                                                    objG5 = null;
                                                                                }
                                                                                charSequence = (su) objG5;
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                charSequenceP = P(charSequence);
                                                                                length = suVar2.length();
                                                                                length2 = charSequence.length();
                                                                                if (length > length2) {
                                                                                    i17 = length2;
                                                                                } else {
                                                                                    i17 = length;
                                                                                }
                                                                                num6 = num8;
                                                                                i18 = 0;
                                                                                while (true) {
                                                                                    num7 = num7;
                                                                                    if (i18 < i17) {
                                                                                        i19 = length;
                                                                                        break;
                                                                                    }
                                                                                    i19 = length;
                                                                                    if (suVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                        break;
                                                                                    }
                                                                                    i18++;
                                                                                    length = i19;
                                                                                    num7 = num7;
                                                                                }
                                                                                i20 = 0;
                                                                                while (true) {
                                                                                    if (i20 < i17 - i18) {
                                                                                        i21 = i20;
                                                                                        break;
                                                                                    }
                                                                                    i21 = i20;
                                                                                    if (suVar2.charAt((i19 - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                        break;
                                                                                    } else {
                                                                                        i20 = i21 + 1;
                                                                                    }
                                                                                }
                                                                                int i39 = (i19 - i21) - i18;
                                                                                int i40 = (length2 - i21) - i18;
                                                                                dua duaVar7 = aua.L;
                                                                                boolean zC3 = q68Var3.c(duaVar7);
                                                                                boolean zC4 = q68Var5.c(duaVar7);
                                                                                zC = q68Var3.c(aua.G);
                                                                                if (zC || zC3 || !zC4) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = true;
                                                                                }
                                                                                if (zC || !zC3 || zC4) {
                                                                                    z7 = false;
                                                                                } else {
                                                                                    z7 = true;
                                                                                }
                                                                                if (!z6 || z7) {
                                                                                    i12 = i29;
                                                                                    num8 = num6;
                                                                                    accessibilityEventP = flVar.p(flVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                } else {
                                                                                    accessibilityEventP = flVar.o(flVar.A(i29), 16);
                                                                                    accessibilityEventP.setFromIndex(i18);
                                                                                    accessibilityEventP.setRemovedCount(i39);
                                                                                    accessibilityEventP.setAddedCount(i40);
                                                                                    accessibilityEventP.setBeforeText(suVar2);
                                                                                    accessibilityEventP.getText().add(charSequenceP);
                                                                                    i12 = i29;
                                                                                    num8 = num6;
                                                                                }
                                                                                accessibilityEventP.setClassName("android.widget.EditText");
                                                                                flVar.C(accessibilityEventP);
                                                                                if (z6 || z7) {
                                                                                    long j5 = ((p5c) qtaVar4.f(aua.H)).a;
                                                                                    accessibilityEventP.setFromIndex((int) (j5 >> 32));
                                                                                    accessibilityEventP.setToIndex((int) (j5 & 4294967295L));
                                                                                    flVar.C(accessibilityEventP);
                                                                                }
                                                                            } else {
                                                                                i12 = i29;
                                                                                q68Var3 = q68Var3;
                                                                                num7 = num7;
                                                                                E(flVar, flVar.A(i12), 2048, Integer.valueOf(i30), 8);
                                                                            }
                                                                            num5 = num8;
                                                                            i11 = i38;
                                                                        } else {
                                                                            i12 = i29;
                                                                            q68Var3 = q68Var3;
                                                                            num7 = num7;
                                                                            i11 = i38;
                                                                            duaVar4 = aua.H;
                                                                            if (rg6.d(duaVar5, duaVar4)) {
                                                                                objG3 = q68Var5.g(duaVar3);
                                                                                if (objG3 == null) {
                                                                                    objG3 = null;
                                                                                }
                                                                                suVar = (su) objG3;
                                                                                if (suVar != null && (str2 = suVar.b) != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j6 = ((p5c) qtaVar4.f(duaVar4)).a;
                                                                                num5 = num8;
                                                                                flVar = this;
                                                                                flVar.C(flVar.p(flVar.A(i12), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                                flVar.G(i34);
                                                                            } else {
                                                                                num5 = num8;
                                                                                i14 = i34;
                                                                                if (!rg6.d(duaVar5, duaVar6) || rg6.d(duaVar5, aua.w)) {
                                                                                    i34 = i14;
                                                                                    flVar.w(lw6Var3);
                                                                                    size = arrayList3.size();
                                                                                    i15 = 0;
                                                                                    while (true) {
                                                                                        if (i15 >= size) {
                                                                                            cjaVar2 = null;
                                                                                            break;
                                                                                        } else {
                                                                                            if (((cja) arrayList3.get(i15)).a == i12) {
                                                                                                cjaVar2 = (cja) arrayList3.get(i15);
                                                                                                break;
                                                                                            }
                                                                                            i15++;
                                                                                        }
                                                                                    }
                                                                                    cjaVar2.getClass();
                                                                                    objG = q68Var5.g(duaVar6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    cjaVar2.e = (gia) objG;
                                                                                    objG2 = q68Var5.g(aua.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    cjaVar2.f = (gia) objG2;
                                                                                    if (cjaVar2.b.contains(cjaVar2)) {
                                                                                        i30 = i30;
                                                                                        flVar.d.getSnapshotObserver().a.d(cjaVar2, flVar.a2, new rk(i30, cjaVar2, flVar));
                                                                                    }
                                                                                } else if (rg6.d(duaVar5, aua.l)) {
                                                                                    obj2.getClass();
                                                                                    if (((Boolean) obj2).booleanValue()) {
                                                                                        i16 = 8;
                                                                                        flVar.C(flVar.o(flVar.A(i14), 8));
                                                                                    } else {
                                                                                        i16 = 8;
                                                                                    }
                                                                                    E(flVar, flVar.A(i14), 2048, num5, i16);
                                                                                    i34 = i14;
                                                                                } else {
                                                                                    dua duaVar8 = pta.x;
                                                                                    if (rg6.d(duaVar5, duaVar8)) {
                                                                                        List list3 = (List) qtaVar4.f(duaVar8);
                                                                                        Object objG11 = q68Var3.g(duaVar8);
                                                                                        if (objG11 == null) {
                                                                                            objG11 = null;
                                                                                        }
                                                                                        List list4 = (List) objG11;
                                                                                        if (list4 != null) {
                                                                                            r68 r68Var = taa.a;
                                                                                            r68 r68Var2 = new r68();
                                                                                            int size2 = list3.size();
                                                                                            int i41 = 0;
                                                                                            while (i41 < size2) {
                                                                                                r68Var2.a(((ml3) list3.get(i41)).a);
                                                                                                i41++;
                                                                                                list3 = list3;
                                                                                            }
                                                                                            r68 r68Var3 = new r68();
                                                                                            int size3 = list4.size();
                                                                                            int i42 = 0;
                                                                                            while (i42 < size3) {
                                                                                                r68Var3.a(((ml3) list4.get(i42)).a);
                                                                                                i42++;
                                                                                                i14 = i14;
                                                                                            }
                                                                                            i34 = i14;
                                                                                            z2 = !r68Var2.equals(r68Var3);
                                                                                        } else {
                                                                                            i34 = i14;
                                                                                            z5 = true;
                                                                                            if (!list3.isEmpty()) {
                                                                                                z2 = z5;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        i34 = i14;
                                                                                        z5 = true;
                                                                                        if (obj2 instanceof v4) {
                                                                                            v4 v4Var = (v4) obj2;
                                                                                            Object objG12 = q68Var3.g(duaVar5);
                                                                                            if (objG12 == null) {
                                                                                                objG12 = null;
                                                                                            }
                                                                                            if (v4Var != objG12) {
                                                                                                if (objG12 instanceof v4) {
                                                                                                    String str4 = v4Var.a;
                                                                                                    v4 v4Var2 = (v4) objG12;
                                                                                                    cb5 cb5Var2 = v4Var2.b;
                                                                                                    if (rg6.d(str4, v4Var2.a) && (((cb5Var = v4Var.b) != null || cb5Var2 == null) && (cb5Var == null || cb5Var2 != null))) {
                                                                                                    }
                                                                                                }
                                                                                                z2 = z5;
                                                                                            }
                                                                                            z2 = false;
                                                                                        } else {
                                                                                            z2 = z5;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i30 = i30;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                num5 = num8;
                                                                i12 = i29;
                                                                q68Var3 = q68Var3;
                                                                num7 = num7;
                                                                i11 = i38;
                                                            }
                                                        }
                                                        i11 = i38;
                                                    } else {
                                                        objG10 = q68Var3.g(duaVar5);
                                                        if (objG10 == null) {
                                                            objG10 = null;
                                                        }
                                                        if (!rg6.d(obj2, objG10)) {
                                                            duaVar = aua.d;
                                                            if (rg6.d(duaVar5, duaVar)) {
                                                                obj2.getClass();
                                                                str3 = (String) obj2;
                                                                zC2 = q68Var3.c(duaVar);
                                                                i22 = i31;
                                                                if (zC2) {
                                                                    flVar.F(i29, i22, str3);
                                                                }
                                                            } else {
                                                                i13 = i31;
                                                                if (rg6.d(duaVar5, aua.b)) {
                                                                    E(flVar, flVar.A(i29), 2048, num7, i13);
                                                                    E(flVar, flVar.A(i29), 2048, num8, i13);
                                                                } else if (rg6.d(duaVar5, aua.K)) {
                                                                    E(flVar, flVar.A(i29), 2048, 8192, 8);
                                                                    E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                } else if (rg6.d(duaVar5, aua.M)) {
                                                                    E(flVar, flVar.A(i29), 2048, 3072, 8);
                                                                } else if (rg6.d(duaVar5, aua.c)) {
                                                                    E(flVar, flVar.A(i29), 2048, num7, 8);
                                                                    E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                } else {
                                                                    duaVar2 = aua.J;
                                                                    arrayList4 = arrayList4;
                                                                    if (rg6.d(duaVar5, duaVar2)) {
                                                                        q68Var5 = q68Var5;
                                                                        objG6 = q68Var5.g(aua.z);
                                                                        if (objG6 == null) {
                                                                            objG6 = null;
                                                                        }
                                                                        ex9Var = (ex9) objG6;
                                                                        if (ex9Var == null) {
                                                                            vtaVar2 = vtaVar3;
                                                                            i27 = i27;
                                                                            lw6Var3 = lw6Var3;
                                                                            E(flVar, flVar.A(i29), 2048, num7, 8);
                                                                            E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                        } else {
                                                                            objG7 = q68Var5.g(duaVar2);
                                                                            if (objG7 == null) {
                                                                                objG7 = null;
                                                                            }
                                                                            if (rg6.d(objG7, Boolean.TRUE)) {
                                                                                accessibilityEventO = flVar.o(flVar.A(i29), 4);
                                                                                lw6Var3 = lw6Var3;
                                                                                vta vtaVar5 = new vta(vtaVar3.a, true, lw6Var3, qtaVar4);
                                                                                objG8 = vtaVar5.k().a.g(aua.a);
                                                                                if (objG8 == null) {
                                                                                    objG8 = null;
                                                                                }
                                                                                List list5 = (List) objG8;
                                                                                vtaVar2 = vtaVar3;
                                                                                if (list5 != null) {
                                                                                }
                                                                                objG9 = vtaVar5.k().a.g(aua.C);
                                                                                if (objG9 == null) {
                                                                                    objG9 = null;
                                                                                }
                                                                                list = (List) objG9;
                                                                                i27 = i27;
                                                                                if (list != null) {
                                                                                    strA2 = l67.a(list, ",", null, 62);
                                                                                } else {
                                                                                    strA2 = null;
                                                                                }
                                                                                if (strA != null) {
                                                                                    accessibilityEventO.setContentDescription(strA);
                                                                                }
                                                                                if (strA2 != null) {
                                                                                    accessibilityEventO.getText().add(strA2);
                                                                                }
                                                                                flVar.C(accessibilityEventO);
                                                                            } else {
                                                                                vtaVar2 = vtaVar3;
                                                                                i27 = i27;
                                                                                lw6Var3 = lw6Var3;
                                                                                E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        i27 = i27;
                                                                        lw6Var3 = lw6Var3;
                                                                        q68Var5 = q68Var5;
                                                                        vtaVar2 = vtaVar3;
                                                                        if (rg6.d(duaVar5, aua.a)) {
                                                                            int iA2 = flVar.A(i29);
                                                                            obj2.getClass();
                                                                            flVar.D(iA2, 2048, 4, (List) obj2);
                                                                        } else {
                                                                            duaVar3 = aua.G;
                                                                            str = "";
                                                                            if (rg6.d(duaVar5, duaVar3)) {
                                                                                if (q68Var5.c(pta.k)) {
                                                                                    objG4 = q68Var3.g(duaVar3);
                                                                                    if (objG4 == null) {
                                                                                        objG4 = null;
                                                                                    }
                                                                                    suVar2 = (su) objG4;
                                                                                    if (suVar2 == null) {
                                                                                        suVar2 = "";
                                                                                    }
                                                                                    objG5 = q68Var5.g(duaVar3);
                                                                                    if (objG5 == null) {
                                                                                        objG5 = null;
                                                                                    }
                                                                                    charSequence = (su) objG5;
                                                                                    if (charSequence == null) {
                                                                                        charSequence = "";
                                                                                    }
                                                                                    charSequenceP = P(charSequence);
                                                                                    length = suVar2.length();
                                                                                    length2 = charSequence.length();
                                                                                    if (length > length2) {
                                                                                        i17 = length2;
                                                                                    } else {
                                                                                        i17 = length;
                                                                                    }
                                                                                    num6 = num8;
                                                                                    i18 = 0;
                                                                                    while (true) {
                                                                                        num7 = num7;
                                                                                        if (i18 < i17) {
                                                                                            i19 = length;
                                                                                            break;
                                                                                        }
                                                                                        i19 = length;
                                                                                        if (suVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                            break;
                                                                                            break;
                                                                                        } else {
                                                                                            i18++;
                                                                                            length = i19;
                                                                                            num7 = num7;
                                                                                        }
                                                                                    }
                                                                                    i20 = 0;
                                                                                    while (true) {
                                                                                        if (i20 < i17 - i18) {
                                                                                            i21 = i20;
                                                                                            break;
                                                                                        }
                                                                                        i21 = i20;
                                                                                        if (suVar2.charAt((i19 - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        i20 = i21 + 1;
                                                                                    }
                                                                                    int i310 = (i19 - i21) - i18;
                                                                                    int i43 = (length2 - i21) - i18;
                                                                                    dua duaVar9 = aua.L;
                                                                                    boolean zC5 = q68Var3.c(duaVar9);
                                                                                    boolean zC6 = q68Var5.c(duaVar9);
                                                                                    zC = q68Var3.c(aua.G);
                                                                                    if (zC) {
                                                                                        z6 = false;
                                                                                    } else {
                                                                                        z6 = false;
                                                                                    }
                                                                                    if (zC) {
                                                                                        z7 = false;
                                                                                    } else {
                                                                                        z7 = false;
                                                                                    }
                                                                                    if (z6) {
                                                                                        i12 = i29;
                                                                                        num8 = num6;
                                                                                        accessibilityEventP = flVar.p(flVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                    } else {
                                                                                        i12 = i29;
                                                                                        num8 = num6;
                                                                                        accessibilityEventP = flVar.p(flVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                    }
                                                                                    accessibilityEventP.setClassName("android.widget.EditText");
                                                                                    flVar.C(accessibilityEventP);
                                                                                    if (z6) {
                                                                                        long j7 = ((p5c) qtaVar4.f(aua.H)).a;
                                                                                        accessibilityEventP.setFromIndex((int) (j7 >> 32));
                                                                                        accessibilityEventP.setToIndex((int) (j7 & 4294967295L));
                                                                                        flVar.C(accessibilityEventP);
                                                                                    } else {
                                                                                        long j8 = ((p5c) qtaVar4.f(aua.H)).a;
                                                                                        accessibilityEventP.setFromIndex((int) (j8 >> 32));
                                                                                        accessibilityEventP.setToIndex((int) (j8 & 4294967295L));
                                                                                        flVar.C(accessibilityEventP);
                                                                                    }
                                                                                } else {
                                                                                    i12 = i29;
                                                                                    q68Var3 = q68Var3;
                                                                                    num7 = num7;
                                                                                    E(flVar, flVar.A(i12), 2048, Integer.valueOf(i30), 8);
                                                                                }
                                                                                num5 = num8;
                                                                                i11 = i38;
                                                                            } else {
                                                                                i12 = i29;
                                                                                q68Var3 = q68Var3;
                                                                                num7 = num7;
                                                                                i11 = i38;
                                                                                duaVar4 = aua.H;
                                                                                if (rg6.d(duaVar5, duaVar4)) {
                                                                                    objG3 = q68Var5.g(duaVar3);
                                                                                    if (objG3 == null) {
                                                                                        objG3 = null;
                                                                                    }
                                                                                    suVar = (su) objG3;
                                                                                    if (suVar != null) {
                                                                                        str = str2;
                                                                                    }
                                                                                    long j9 = ((p5c) qtaVar4.f(duaVar4)).a;
                                                                                    num5 = num8;
                                                                                    flVar = this;
                                                                                    flVar.C(flVar.p(flVar.A(i12), Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) (j9 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                                    flVar.G(i34);
                                                                                } else {
                                                                                    num5 = num8;
                                                                                    i14 = i34;
                                                                                    if (rg6.d(duaVar5, duaVar6)) {
                                                                                        i34 = i14;
                                                                                        flVar.w(lw6Var3);
                                                                                        size = arrayList3.size();
                                                                                        i15 = 0;
                                                                                        while (true) {
                                                                                            if (i15 >= size) {
                                                                                                cjaVar2 = null;
                                                                                                break;
                                                                                            } else {
                                                                                                if (((cja) arrayList3.get(i15)).a == i12) {
                                                                                                    cjaVar2 = (cja) arrayList3.get(i15);
                                                                                                    break;
                                                                                                }
                                                                                                i15++;
                                                                                            }
                                                                                        }
                                                                                        cjaVar2.getClass();
                                                                                        objG = q68Var5.g(duaVar6);
                                                                                        if (objG == null) {
                                                                                            objG = null;
                                                                                        }
                                                                                        cjaVar2.e = (gia) objG;
                                                                                        objG2 = q68Var5.g(aua.w);
                                                                                        if (objG2 == null) {
                                                                                            objG2 = null;
                                                                                        }
                                                                                        cjaVar2.f = (gia) objG2;
                                                                                        if (cjaVar2.b.contains(cjaVar2)) {
                                                                                            i30 = i30;
                                                                                        } else {
                                                                                            i30 = i30;
                                                                                            flVar.d.getSnapshotObserver().a.d(cjaVar2, flVar.a2, new rk(i30, cjaVar2, flVar));
                                                                                        }
                                                                                    } else {
                                                                                        i34 = i14;
                                                                                        flVar.w(lw6Var3);
                                                                                        size = arrayList3.size();
                                                                                        i15 = 0;
                                                                                        while (true) {
                                                                                            if (i15 >= size) {
                                                                                                cjaVar2 = null;
                                                                                                break;
                                                                                            } else {
                                                                                                if (((cja) arrayList3.get(i15)).a == i12) {
                                                                                                    cjaVar2 = (cja) arrayList3.get(i15);
                                                                                                    break;
                                                                                                }
                                                                                                i15++;
                                                                                            }
                                                                                        }
                                                                                        cjaVar2.getClass();
                                                                                        objG = q68Var5.g(duaVar6);
                                                                                        if (objG == null) {
                                                                                            objG = null;
                                                                                        }
                                                                                        cjaVar2.e = (gia) objG;
                                                                                        objG2 = q68Var5.g(aua.w);
                                                                                        if (objG2 == null) {
                                                                                            objG2 = null;
                                                                                        }
                                                                                        cjaVar2.f = (gia) objG2;
                                                                                        if (cjaVar2.b.contains(cjaVar2)) {
                                                                                            i30 = i30;
                                                                                        } else {
                                                                                            i30 = i30;
                                                                                            flVar.d.getSnapshotObserver().a.d(cjaVar2, flVar.a2, new rk(i30, cjaVar2, flVar));
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    num5 = num8;
                                                                    i12 = i29;
                                                                    q68Var3 = q68Var3;
                                                                    num7 = num7;
                                                                    i11 = i38;
                                                                }
                                                            }
                                                        }
                                                        i11 = i38;
                                                    }
                                                    i36 = i10 + 1;
                                                    i30 = i30;
                                                    i31 = 8;
                                                    i29 = i12;
                                                    lw6Var3 = lw6Var3;
                                                    q68Var3 = q68Var3;
                                                    i27 = i27;
                                                    vtaVar3 = vtaVar2;
                                                    qtaVar3 = qtaVar2;
                                                    q68Var5 = q68Var5;
                                                    j4 = j >> 8;
                                                    length4 = i11;
                                                    num8 = num5;
                                                    arrayList4 = arrayList4;
                                                    num7 = num7;
                                                }
                                                int size4 = arrayList4.size();
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 >= size4) {
                                                        cjaVar = null;
                                                        break;
                                                    }
                                                    int i45 = size4;
                                                    if (((cja) arrayList4.get(i44)).a == i29) {
                                                        cjaVar = (cja) arrayList4.get(i44);
                                                        break;
                                                    } else {
                                                        i44++;
                                                        size4 = i45;
                                                    }
                                                }
                                                if (cjaVar != null) {
                                                    z4 = false;
                                                } else {
                                                    cjaVar = new cja(i29, arrayList3);
                                                    z4 = true;
                                                }
                                                arrayList3.add(cjaVar);
                                                if (z4) {
                                                    duaVar = aua.d;
                                                    if (rg6.d(duaVar5, duaVar)) {
                                                        obj2.getClass();
                                                        str3 = (String) obj2;
                                                        zC2 = q68Var3.c(duaVar);
                                                        i22 = i31;
                                                        if (zC2) {
                                                            flVar.F(i29, i22, str3);
                                                        }
                                                    } else {
                                                        i13 = i31;
                                                        if (rg6.d(duaVar5, aua.b)) {
                                                            E(flVar, flVar.A(i29), 2048, num7, i13);
                                                            E(flVar, flVar.A(i29), 2048, num8, i13);
                                                        } else if (rg6.d(duaVar5, aua.K)) {
                                                            E(flVar, flVar.A(i29), 2048, 8192, 8);
                                                            E(flVar, flVar.A(i29), 2048, num8, 8);
                                                        } else if (rg6.d(duaVar5, aua.M)) {
                                                            E(flVar, flVar.A(i29), 2048, 3072, 8);
                                                        } else if (rg6.d(duaVar5, aua.c)) {
                                                            E(flVar, flVar.A(i29), 2048, num7, 8);
                                                            E(flVar, flVar.A(i29), 2048, num8, 8);
                                                        } else {
                                                            duaVar2 = aua.J;
                                                            arrayList4 = arrayList4;
                                                            if (rg6.d(duaVar5, duaVar2)) {
                                                                q68Var5 = q68Var5;
                                                                objG6 = q68Var5.g(aua.z);
                                                                if (objG6 == null) {
                                                                    objG6 = null;
                                                                }
                                                                ex9Var = (ex9) objG6;
                                                                if (ex9Var == null) {
                                                                    vtaVar2 = vtaVar3;
                                                                    i27 = i27;
                                                                    lw6Var3 = lw6Var3;
                                                                    E(flVar, flVar.A(i29), 2048, num7, 8);
                                                                    E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                } else {
                                                                    objG7 = q68Var5.g(duaVar2);
                                                                    if (objG7 == null) {
                                                                        objG7 = null;
                                                                    }
                                                                    if (rg6.d(objG7, Boolean.TRUE)) {
                                                                        accessibilityEventO = flVar.o(flVar.A(i29), 4);
                                                                        lw6Var3 = lw6Var3;
                                                                        vta vtaVar6 = new vta(vtaVar3.a, true, lw6Var3, qtaVar4);
                                                                        objG8 = vtaVar6.k().a.g(aua.a);
                                                                        if (objG8 == null) {
                                                                            objG8 = null;
                                                                        }
                                                                        List list6 = (List) objG8;
                                                                        vtaVar2 = vtaVar3;
                                                                        if (list6 != null) {
                                                                        }
                                                                        objG9 = vtaVar6.k().a.g(aua.C);
                                                                        if (objG9 == null) {
                                                                            objG9 = null;
                                                                        }
                                                                        list = (List) objG9;
                                                                        i27 = i27;
                                                                        if (list != null) {
                                                                            strA2 = l67.a(list, ",", null, 62);
                                                                        } else {
                                                                            strA2 = null;
                                                                        }
                                                                        if (strA != null) {
                                                                            accessibilityEventO.setContentDescription(strA);
                                                                        }
                                                                        if (strA2 != null) {
                                                                            accessibilityEventO.getText().add(strA2);
                                                                        }
                                                                        flVar.C(accessibilityEventO);
                                                                    } else {
                                                                        vtaVar2 = vtaVar3;
                                                                        i27 = i27;
                                                                        lw6Var3 = lw6Var3;
                                                                        E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                    }
                                                                }
                                                            } else {
                                                                i27 = i27;
                                                                lw6Var3 = lw6Var3;
                                                                q68Var5 = q68Var5;
                                                                vtaVar2 = vtaVar3;
                                                                if (rg6.d(duaVar5, aua.a)) {
                                                                    int iA3 = flVar.A(i29);
                                                                    obj2.getClass();
                                                                    flVar.D(iA3, 2048, 4, (List) obj2);
                                                                } else {
                                                                    duaVar3 = aua.G;
                                                                    str = "";
                                                                    if (rg6.d(duaVar5, duaVar3)) {
                                                                        if (q68Var5.c(pta.k)) {
                                                                            objG4 = q68Var3.g(duaVar3);
                                                                            if (objG4 == null) {
                                                                                objG4 = null;
                                                                            }
                                                                            suVar2 = (su) objG4;
                                                                            if (suVar2 == null) {
                                                                                suVar2 = "";
                                                                            }
                                                                            objG5 = q68Var5.g(duaVar3);
                                                                            if (objG5 == null) {
                                                                                objG5 = null;
                                                                            }
                                                                            charSequence = (su) objG5;
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequenceP = P(charSequence);
                                                                            length = suVar2.length();
                                                                            length2 = charSequence.length();
                                                                            if (length > length2) {
                                                                                i17 = length2;
                                                                            } else {
                                                                                i17 = length;
                                                                            }
                                                                            num6 = num8;
                                                                            i18 = 0;
                                                                            while (true) {
                                                                                num7 = num7;
                                                                                if (i18 < i17) {
                                                                                    i19 = length;
                                                                                    break;
                                                                                }
                                                                                i19 = length;
                                                                                if (suVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                    break;
                                                                                    break;
                                                                                } else {
                                                                                    i18++;
                                                                                    length = i19;
                                                                                    num7 = num7;
                                                                                }
                                                                            }
                                                                            i20 = 0;
                                                                            while (true) {
                                                                                if (i20 < i17 - i18) {
                                                                                    i21 = i20;
                                                                                    break;
                                                                                }
                                                                                i21 = i20;
                                                                                if (suVar2.charAt((i19 - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                i20 = i21 + 1;
                                                                            }
                                                                            int i311 = (i19 - i21) - i18;
                                                                            int i46 = (length2 - i21) - i18;
                                                                            dua duaVar10 = aua.L;
                                                                            boolean zC7 = q68Var3.c(duaVar10);
                                                                            boolean zC8 = q68Var5.c(duaVar10);
                                                                            zC = q68Var3.c(aua.G);
                                                                            if (zC) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            if (zC) {
                                                                                z7 = false;
                                                                            } else {
                                                                                z7 = false;
                                                                            }
                                                                            if (z6) {
                                                                                i12 = i29;
                                                                                num8 = num6;
                                                                                accessibilityEventP = flVar.p(flVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                            } else {
                                                                                i12 = i29;
                                                                                num8 = num6;
                                                                                accessibilityEventP = flVar.p(flVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                            }
                                                                            accessibilityEventP.setClassName("android.widget.EditText");
                                                                            flVar.C(accessibilityEventP);
                                                                            if (z6) {
                                                                                long j10 = ((p5c) qtaVar4.f(aua.H)).a;
                                                                                accessibilityEventP.setFromIndex((int) (j10 >> 32));
                                                                                accessibilityEventP.setToIndex((int) (j10 & 4294967295L));
                                                                                flVar.C(accessibilityEventP);
                                                                            } else {
                                                                                long j11 = ((p5c) qtaVar4.f(aua.H)).a;
                                                                                accessibilityEventP.setFromIndex((int) (j11 >> 32));
                                                                                accessibilityEventP.setToIndex((int) (j11 & 4294967295L));
                                                                                flVar.C(accessibilityEventP);
                                                                            }
                                                                        } else {
                                                                            i12 = i29;
                                                                            q68Var3 = q68Var3;
                                                                            num7 = num7;
                                                                            E(flVar, flVar.A(i12), 2048, Integer.valueOf(i30), 8);
                                                                        }
                                                                        num5 = num8;
                                                                        i11 = i38;
                                                                    } else {
                                                                        i12 = i29;
                                                                        q68Var3 = q68Var3;
                                                                        num7 = num7;
                                                                        i11 = i38;
                                                                        duaVar4 = aua.H;
                                                                        if (rg6.d(duaVar5, duaVar4)) {
                                                                            objG3 = q68Var5.g(duaVar3);
                                                                            if (objG3 == null) {
                                                                                objG3 = null;
                                                                            }
                                                                            suVar = (su) objG3;
                                                                            if (suVar != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j12 = ((p5c) qtaVar4.f(duaVar4)).a;
                                                                            num5 = num8;
                                                                            flVar = this;
                                                                            flVar.C(flVar.p(flVar.A(i12), Integer.valueOf((int) (j12 >> 32)), Integer.valueOf((int) (j12 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                            flVar.G(i34);
                                                                        } else {
                                                                            num5 = num8;
                                                                            i14 = i34;
                                                                            if (rg6.d(duaVar5, duaVar6)) {
                                                                                i34 = i14;
                                                                                flVar.w(lw6Var3);
                                                                                size = arrayList3.size();
                                                                                i15 = 0;
                                                                                while (true) {
                                                                                    if (i15 >= size) {
                                                                                        cjaVar2 = null;
                                                                                        break;
                                                                                    } else {
                                                                                        if (((cja) arrayList3.get(i15)).a == i12) {
                                                                                            cjaVar2 = (cja) arrayList3.get(i15);
                                                                                            break;
                                                                                        }
                                                                                        i15++;
                                                                                    }
                                                                                }
                                                                                cjaVar2.getClass();
                                                                                objG = q68Var5.g(duaVar6);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                cjaVar2.e = (gia) objG;
                                                                                objG2 = q68Var5.g(aua.w);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                cjaVar2.f = (gia) objG2;
                                                                                if (cjaVar2.b.contains(cjaVar2)) {
                                                                                    i30 = i30;
                                                                                } else {
                                                                                    i30 = i30;
                                                                                    flVar.d.getSnapshotObserver().a.d(cjaVar2, flVar.a2, new rk(i30, cjaVar2, flVar));
                                                                                }
                                                                            } else {
                                                                                i34 = i14;
                                                                                flVar.w(lw6Var3);
                                                                                size = arrayList3.size();
                                                                                i15 = 0;
                                                                                while (true) {
                                                                                    if (i15 >= size) {
                                                                                        cjaVar2 = null;
                                                                                        break;
                                                                                    } else {
                                                                                        if (((cja) arrayList3.get(i15)).a == i12) {
                                                                                            cjaVar2 = (cja) arrayList3.get(i15);
                                                                                            break;
                                                                                        }
                                                                                        i15++;
                                                                                    }
                                                                                }
                                                                                cjaVar2.getClass();
                                                                                objG = q68Var5.g(duaVar6);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                cjaVar2.e = (gia) objG;
                                                                                objG2 = q68Var5.g(aua.w);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                cjaVar2.f = (gia) objG2;
                                                                                if (cjaVar2.b.contains(cjaVar2)) {
                                                                                    i30 = i30;
                                                                                } else {
                                                                                    i30 = i30;
                                                                                    flVar.d.getSnapshotObserver().a.d(cjaVar2, flVar.a2, new rk(i30, cjaVar2, flVar));
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            num5 = num8;
                                                            i12 = i29;
                                                            q68Var3 = q68Var3;
                                                            num7 = num7;
                                                            i11 = i38;
                                                        }
                                                    }
                                                    i11 = i38;
                                                } else {
                                                    objG10 = q68Var3.g(duaVar5);
                                                    if (objG10 == null) {
                                                        objG10 = null;
                                                    }
                                                    if (!rg6.d(obj2, objG10)) {
                                                        duaVar = aua.d;
                                                        if (rg6.d(duaVar5, duaVar)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            zC2 = q68Var3.c(duaVar);
                                                            i22 = i31;
                                                            if (zC2) {
                                                                flVar.F(i29, i22, str3);
                                                            }
                                                        } else {
                                                            i13 = i31;
                                                            if (rg6.d(duaVar5, aua.b)) {
                                                                E(flVar, flVar.A(i29), 2048, num7, i13);
                                                                E(flVar, flVar.A(i29), 2048, num8, i13);
                                                            } else if (rg6.d(duaVar5, aua.K)) {
                                                                E(flVar, flVar.A(i29), 2048, 8192, 8);
                                                                E(flVar, flVar.A(i29), 2048, num8, 8);
                                                            } else if (rg6.d(duaVar5, aua.M)) {
                                                                E(flVar, flVar.A(i29), 2048, 3072, 8);
                                                            } else if (rg6.d(duaVar5, aua.c)) {
                                                                E(flVar, flVar.A(i29), 2048, num7, 8);
                                                                E(flVar, flVar.A(i29), 2048, num8, 8);
                                                            } else {
                                                                duaVar2 = aua.J;
                                                                arrayList4 = arrayList4;
                                                                if (rg6.d(duaVar5, duaVar2)) {
                                                                    q68Var5 = q68Var5;
                                                                    objG6 = q68Var5.g(aua.z);
                                                                    if (objG6 == null) {
                                                                        objG6 = null;
                                                                    }
                                                                    ex9Var = (ex9) objG6;
                                                                    if (ex9Var == null) {
                                                                        vtaVar2 = vtaVar3;
                                                                        i27 = i27;
                                                                        lw6Var3 = lw6Var3;
                                                                        E(flVar, flVar.A(i29), 2048, num7, 8);
                                                                        E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                    } else {
                                                                        objG7 = q68Var5.g(duaVar2);
                                                                        if (objG7 == null) {
                                                                            objG7 = null;
                                                                        }
                                                                        if (rg6.d(objG7, Boolean.TRUE)) {
                                                                            accessibilityEventO = flVar.o(flVar.A(i29), 4);
                                                                            lw6Var3 = lw6Var3;
                                                                            vta vtaVar7 = new vta(vtaVar3.a, true, lw6Var3, qtaVar4);
                                                                            objG8 = vtaVar7.k().a.g(aua.a);
                                                                            if (objG8 == null) {
                                                                                objG8 = null;
                                                                            }
                                                                            List list7 = (List) objG8;
                                                                            vtaVar2 = vtaVar3;
                                                                            if (list7 != null) {
                                                                            }
                                                                            objG9 = vtaVar7.k().a.g(aua.C);
                                                                            if (objG9 == null) {
                                                                                objG9 = null;
                                                                            }
                                                                            list = (List) objG9;
                                                                            i27 = i27;
                                                                            if (list != null) {
                                                                                strA2 = l67.a(list, ",", null, 62);
                                                                            } else {
                                                                                strA2 = null;
                                                                            }
                                                                            if (strA != null) {
                                                                                accessibilityEventO.setContentDescription(strA);
                                                                            }
                                                                            if (strA2 != null) {
                                                                                accessibilityEventO.getText().add(strA2);
                                                                            }
                                                                            flVar.C(accessibilityEventO);
                                                                        } else {
                                                                            vtaVar2 = vtaVar3;
                                                                            i27 = i27;
                                                                            lw6Var3 = lw6Var3;
                                                                            E(flVar, flVar.A(i29), 2048, num8, 8);
                                                                        }
                                                                    }
                                                                } else {
                                                                    i27 = i27;
                                                                    lw6Var3 = lw6Var3;
                                                                    q68Var5 = q68Var5;
                                                                    vtaVar2 = vtaVar3;
                                                                    if (rg6.d(duaVar5, aua.a)) {
                                                                        int iA4 = flVar.A(i29);
                                                                        obj2.getClass();
                                                                        flVar.D(iA4, 2048, 4, (List) obj2);
                                                                    } else {
                                                                        duaVar3 = aua.G;
                                                                        str = "";
                                                                        if (rg6.d(duaVar5, duaVar3)) {
                                                                            if (q68Var5.c(pta.k)) {
                                                                                objG4 = q68Var3.g(duaVar3);
                                                                                if (objG4 == null) {
                                                                                    objG4 = null;
                                                                                }
                                                                                suVar2 = (su) objG4;
                                                                                if (suVar2 == null) {
                                                                                    suVar2 = "";
                                                                                }
                                                                                objG5 = q68Var5.g(duaVar3);
                                                                                if (objG5 == null) {
                                                                                    objG5 = null;
                                                                                }
                                                                                charSequence = (su) objG5;
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                charSequenceP = P(charSequence);
                                                                                length = suVar2.length();
                                                                                length2 = charSequence.length();
                                                                                if (length > length2) {
                                                                                    i17 = length2;
                                                                                } else {
                                                                                    i17 = length;
                                                                                }
                                                                                num6 = num8;
                                                                                i18 = 0;
                                                                                while (true) {
                                                                                    num7 = num7;
                                                                                    if (i18 < i17) {
                                                                                        i19 = length;
                                                                                        break;
                                                                                    }
                                                                                    i19 = length;
                                                                                    if (suVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                        break;
                                                                                        break;
                                                                                    } else {
                                                                                        i18++;
                                                                                        length = i19;
                                                                                        num7 = num7;
                                                                                    }
                                                                                }
                                                                                i20 = 0;
                                                                                while (true) {
                                                                                    if (i20 < i17 - i18) {
                                                                                        i21 = i20;
                                                                                        break;
                                                                                    }
                                                                                    i21 = i20;
                                                                                    if (suVar2.charAt((i19 - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i20 = i21 + 1;
                                                                                }
                                                                                int i312 = (i19 - i21) - i18;
                                                                                int i47 = (length2 - i21) - i18;
                                                                                dua duaVar11 = aua.L;
                                                                                boolean zC9 = q68Var3.c(duaVar11);
                                                                                boolean zC10 = q68Var5.c(duaVar11);
                                                                                zC = q68Var3.c(aua.G);
                                                                                if (zC) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                if (zC) {
                                                                                    z7 = false;
                                                                                } else {
                                                                                    z7 = false;
                                                                                }
                                                                                if (z6) {
                                                                                    i12 = i29;
                                                                                    num8 = num6;
                                                                                    accessibilityEventP = flVar.p(flVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                } else {
                                                                                    i12 = i29;
                                                                                    num8 = num6;
                                                                                    accessibilityEventP = flVar.p(flVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                }
                                                                                accessibilityEventP.setClassName("android.widget.EditText");
                                                                                flVar.C(accessibilityEventP);
                                                                                if (z6) {
                                                                                    long j13 = ((p5c) qtaVar4.f(aua.H)).a;
                                                                                    accessibilityEventP.setFromIndex((int) (j13 >> 32));
                                                                                    accessibilityEventP.setToIndex((int) (j13 & 4294967295L));
                                                                                    flVar.C(accessibilityEventP);
                                                                                } else {
                                                                                    long j14 = ((p5c) qtaVar4.f(aua.H)).a;
                                                                                    accessibilityEventP.setFromIndex((int) (j14 >> 32));
                                                                                    accessibilityEventP.setToIndex((int) (j14 & 4294967295L));
                                                                                    flVar.C(accessibilityEventP);
                                                                                }
                                                                            } else {
                                                                                i12 = i29;
                                                                                q68Var3 = q68Var3;
                                                                                num7 = num7;
                                                                                E(flVar, flVar.A(i12), 2048, Integer.valueOf(i30), 8);
                                                                            }
                                                                            num5 = num8;
                                                                            i11 = i38;
                                                                        } else {
                                                                            i12 = i29;
                                                                            q68Var3 = q68Var3;
                                                                            num7 = num7;
                                                                            i11 = i38;
                                                                            duaVar4 = aua.H;
                                                                            if (rg6.d(duaVar5, duaVar4)) {
                                                                                objG3 = q68Var5.g(duaVar3);
                                                                                if (objG3 == null) {
                                                                                    objG3 = null;
                                                                                }
                                                                                suVar = (su) objG3;
                                                                                if (suVar != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j15 = ((p5c) qtaVar4.f(duaVar4)).a;
                                                                                num5 = num8;
                                                                                flVar = this;
                                                                                flVar.C(flVar.p(flVar.A(i12), Integer.valueOf((int) (j15 >> 32)), Integer.valueOf((int) (j15 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                                flVar.G(i34);
                                                                            } else {
                                                                                num5 = num8;
                                                                                i14 = i34;
                                                                                if (rg6.d(duaVar5, duaVar6)) {
                                                                                    i34 = i14;
                                                                                    flVar.w(lw6Var3);
                                                                                    size = arrayList3.size();
                                                                                    i15 = 0;
                                                                                    while (true) {
                                                                                        if (i15 >= size) {
                                                                                            cjaVar2 = null;
                                                                                            break;
                                                                                        } else {
                                                                                            if (((cja) arrayList3.get(i15)).a == i12) {
                                                                                                cjaVar2 = (cja) arrayList3.get(i15);
                                                                                                break;
                                                                                            }
                                                                                            i15++;
                                                                                        }
                                                                                    }
                                                                                    cjaVar2.getClass();
                                                                                    objG = q68Var5.g(duaVar6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    cjaVar2.e = (gia) objG;
                                                                                    objG2 = q68Var5.g(aua.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    cjaVar2.f = (gia) objG2;
                                                                                    if (cjaVar2.b.contains(cjaVar2)) {
                                                                                        i30 = i30;
                                                                                    } else {
                                                                                        i30 = i30;
                                                                                        flVar.d.getSnapshotObserver().a.d(cjaVar2, flVar.a2, new rk(i30, cjaVar2, flVar));
                                                                                    }
                                                                                } else {
                                                                                    i34 = i14;
                                                                                    flVar.w(lw6Var3);
                                                                                    size = arrayList3.size();
                                                                                    i15 = 0;
                                                                                    while (true) {
                                                                                        if (i15 >= size) {
                                                                                            cjaVar2 = null;
                                                                                            break;
                                                                                        } else {
                                                                                            if (((cja) arrayList3.get(i15)).a == i12) {
                                                                                                cjaVar2 = (cja) arrayList3.get(i15);
                                                                                                break;
                                                                                            }
                                                                                            i15++;
                                                                                        }
                                                                                    }
                                                                                    cjaVar2.getClass();
                                                                                    objG = q68Var5.g(duaVar6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    cjaVar2.e = (gia) objG;
                                                                                    objG2 = q68Var5.g(aua.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    cjaVar2.f = (gia) objG2;
                                                                                    if (cjaVar2.b.contains(cjaVar2)) {
                                                                                        i30 = i30;
                                                                                    } else {
                                                                                        i30 = i30;
                                                                                        flVar.d.getSnapshotObserver().a.d(cjaVar2, flVar.a2, new rk(i30, cjaVar2, flVar));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                num5 = num8;
                                                                i12 = i29;
                                                                q68Var3 = q68Var3;
                                                                num7 = num7;
                                                                i11 = i38;
                                                            }
                                                        }
                                                    }
                                                    i11 = i38;
                                                }
                                                i36 = i10 + 1;
                                                i30 = i30;
                                                i31 = 8;
                                                i29 = i12;
                                                lw6Var3 = lw6Var3;
                                                q68Var3 = q68Var3;
                                                i27 = i27;
                                                vtaVar3 = vtaVar2;
                                                qtaVar3 = qtaVar2;
                                                q68Var5 = q68Var5;
                                                j4 = j >> 8;
                                                length4 = i11;
                                                num8 = num5;
                                                arrayList4 = arrayList4;
                                                num7 = num7;
                                            } else {
                                                qtaVar2 = qtaVar3;
                                                i10 = i36;
                                                j = j4;
                                                i11 = length4;
                                            }
                                            num5 = num8;
                                            q68Var3 = q68Var3;
                                            vtaVar2 = vtaVar3;
                                            i12 = i29;
                                            i36 = i10 + 1;
                                            i30 = i30;
                                            i31 = 8;
                                            i29 = i12;
                                            lw6Var3 = lw6Var3;
                                            q68Var3 = q68Var3;
                                            i27 = i27;
                                            vtaVar3 = vtaVar2;
                                            qtaVar3 = qtaVar2;
                                            q68Var5 = q68Var5;
                                            j4 = j >> 8;
                                            length4 = i11;
                                            num8 = num5;
                                            arrayList4 = arrayList4;
                                            num7 = num7;
                                        }
                                        qtaVar = qtaVar3;
                                        num3 = num7;
                                        arrayList2 = arrayList4;
                                        i7 = i27;
                                        i4 = i30;
                                        lw6Var = lw6Var3;
                                        q68Var = q68Var5;
                                        z = true;
                                        i9 = length4;
                                        num4 = num8;
                                        q68Var2 = q68Var3;
                                        vtaVar = vtaVar3;
                                        i8 = i29;
                                        if (i35 != i31) {
                                            break;
                                        }
                                    } else {
                                        qtaVar = qtaVar3;
                                        num3 = num7;
                                        arrayList2 = arrayList4;
                                        i7 = i27;
                                        i4 = i30;
                                        lw6Var = lw6Var3;
                                        q68Var = q68Var5;
                                        z = true;
                                        i9 = length4;
                                        num4 = num8;
                                        q68Var2 = q68Var3;
                                        vtaVar = vtaVar3;
                                        i8 = i29;
                                    }
                                    int i48 = i33;
                                    if (i48 == i9) {
                                        break;
                                    }
                                    i33 = i48 + 1;
                                    i30 = i4;
                                    length4 = i9;
                                    num8 = num4;
                                    i29 = i8;
                                    lw6Var3 = lw6Var;
                                    q68Var4 = q68Var;
                                    q68Var3 = q68Var2;
                                    i27 = i7;
                                    i32 = i34;
                                    vtaVar3 = vtaVar;
                                    qtaVar3 = qtaVar;
                                    arrayList4 = arrayList2;
                                    num7 = num3;
                                    i31 = 8;
                                }
                            } else {
                                qtaVar = qtaVar3;
                                num3 = num7;
                                arrayList2 = arrayList4;
                                vtaVar = vtaVar3;
                                i7 = i27;
                                i4 = i30;
                                z = true;
                                num4 = num8;
                                i8 = i29;
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator it = qtaVar.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    if (!vtaVar.k().a.c((dua) ((Map.Entry) it.next()).getKey())) {
                                        z3 = z;
                                        break;
                                    }
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                i6 = 8;
                                E(flVar, flVar.A(i8), 2048, num4, 8);
                            } else {
                                i6 = 8;
                            }
                        }
                    } else {
                        i3 = i28;
                        num3 = num7;
                        arrayList2 = arrayList4;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i4 = i23;
                        i5 = length3;
                        i6 = i26;
                        i7 = i27;
                        num4 = num8;
                    }
                    j3 >>= i6;
                    i28 = i3 + 1;
                    na6Var2 = na6Var;
                    i23 = i4;
                    num8 = num4;
                    i26 = i6;
                    i27 = i7;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    length3 = i5;
                    arrayList4 = arrayList2;
                    num7 = num3;
                }
                num = num7;
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                i = i23;
                int i49 = length3;
                num2 = num8;
                if (i27 != i26) {
                    return;
                } else {
                    i2 = i49;
                }
            } else {
                num = num7;
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                i = i23;
                num2 = num8;
                i2 = length3;
            }
            if (i25 == i2) {
                return;
            }
            i24 = i25 + 1;
            na6Var2 = na6Var;
            length3 = i2;
            i23 = i;
            num8 = num2;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList4 = arrayList;
            num7 = num;
        }
    }

    public final void I(lw6 lw6Var, p58 p58Var) {
        qta qtaVarY;
        if (lw6Var.I() && !this.d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(lw6Var)) {
            lw6 lw6Var2 = null;
            if (!lw6Var.T1.f(8)) {
                lw6Var = lw6Var.w();
                while (true) {
                    if (lw6Var == null) {
                        lw6Var = null;
                        break;
                    } else if (lw6Var.T1.f(8)) {
                        break;
                    } else {
                        lw6Var = lw6Var.w();
                    }
                }
            }
            if (lw6Var == null || (qtaVarY = lw6Var.y()) == null) {
                return;
            }
            if (!qtaVarY.c) {
                for (lw6 lw6VarW = lw6Var.w(); lw6VarW != null; lw6VarW = lw6VarW.w()) {
                    qta qtaVarY2 = lw6VarW.y();
                    if (qtaVarY2 != null && qtaVarY2.c) {
                        lw6Var2 = lw6VarW;
                        break;
                    }
                }
                if (lw6Var2 != null) {
                    lw6Var = lw6Var2;
                }
            }
            int i = lw6Var.b;
            if (p58Var.a(i)) {
                E(this, A(i), 2048, 1, 8);
            }
        }
    }

    public final void J(lw6 lw6Var) {
        if (lw6Var.I() && !this.d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(lw6Var)) {
            int i = lw6Var.b;
            gia giaVar = (gia) this.D1.b(i);
            gia giaVar2 = (gia) this.E1.b(i);
            if (giaVar == null && giaVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventO = o(i, 4096);
            if (giaVar != null) {
                accessibilityEventO.setScrollX((int) ((Number) giaVar.a.invoke()).floatValue());
                accessibilityEventO.setMaxScrollX((int) ((Number) giaVar.b.invoke()).floatValue());
            }
            if (giaVar2 != null) {
                accessibilityEventO.setScrollY((int) ((Number) giaVar2.a.invoke()).floatValue());
                accessibilityEventO.setMaxScrollY((int) ((Number) giaVar2.b.invoke()).floatValue());
            }
            C(accessibilityEventO);
        }
    }

    public final boolean K(vta vtaVar, int i, int i2, boolean z) {
        String strT;
        qta qtaVar = vtaVar.d;
        int i3 = vtaVar.f;
        dua duaVar = pta.j;
        if (qtaVar.a.c(duaVar) && qr7.d(vtaVar)) {
            Function3 function3 = (Function3) ((v4) vtaVar.d.f(duaVar)).b;
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.H1) && (strT = t(vtaVar)) != null) {
            if (i < 0 || i != i2 || i2 > strT.length()) {
                i = -1;
            }
            this.H1 = i;
            boolean z2 = strT.length() > 0;
            C(p(A(i3), z2 ? Integer.valueOf(this.H1) : null, z2 ? Integer.valueOf(this.H1) : null, z2 ? Integer.valueOf(strT.length()) : null, strT));
            G(i3);
            return true;
        }
        return false;
    }

    public final Rect M(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f2)) & 4294967295L;
        zk zkVar = this.d;
        long jR = zkVar.r(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jR2 = zkVar.r((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (jR >> 32);
        int i2 = (int) (jR2 >> 32);
        int i3 = (int) (jR & 4294967295L);
        int i4 = (int) (jR2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Q() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int iNumberOfTrailingZeros;
        char c2;
        wta wtaVar;
        p58 p58Var = new p58();
        p58 p58Var2 = this.O1;
        int[] iArr = p58Var2.b;
        long[] jArr3 = p58Var2.a;
        int length = jArr3.length - 2;
        o58 o58Var = this.U1;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j5 & 255) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            c2 = c3;
                            xta xtaVar = (xta) s().b(i6);
                            Object obj = null;
                            vta vtaVar = xtaVar != null ? xtaVar.a : null;
                            if (vtaVar != null) {
                                if (!vtaVar.d.a.c(aua.d)) {
                                    p58Var.a(i6);
                                    wtaVar = (wta) o58Var.b(i6);
                                    if (wtaVar != null) {
                                        Object objG = wtaVar.a.a.g(aua.d);
                                        obj = (String) (objG != null ? objG : null);
                                    }
                                    F(i6, 32, obj);
                                }
                            } else {
                                p58Var.a(i6);
                                wtaVar = (wta) o58Var.b(i6);
                                if (wtaVar != null) {
                                    Object objG2 = wtaVar.a.a.g(aua.d);
                                    obj = (String) (objG2 != null ? objG2 : null);
                                }
                                F(i6, 32, obj);
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = p58Var.b;
        long[] jArr4 = p58Var.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr4[i7];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & j2) < j) {
                            int i10 = iArr2[(i7 << 3) + i9];
                            int iHashCode = Integer.hashCode(i10) * (-862048943);
                            int i11 = iHashCode ^ (iHashCode << 16);
                            int i12 = i11 & 127;
                            int i13 = p58Var2.c;
                            int i14 = (i11 >>> 7) & i13;
                            i = i2;
                            int i15 = 0;
                            while (true) {
                                long[] jArr5 = p58Var2.a;
                                int i16 = i14 >> 3;
                                jArr2 = jArr4;
                                int i17 = (i14 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i16] >>> i17) | ((jArr5[i16 + 1] << (64 - i17)) & ((-i17) >> 63));
                                int i18 = i13;
                                long j8 = (((long) i12) * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j3;
                                while (j9 != 0) {
                                    iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j9) >> 3)) & i18;
                                    int i19 = i18;
                                    if (p58Var2.b[iNumberOfTrailingZeros] == i10) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i18 = i19;
                                }
                                int i20 = i18;
                                if ((j7 & ((~j7) << 6) & j3) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i15 += 8;
                                i14 = (i14 + i15) & i20;
                                jArr4 = jArr2;
                                i13 = i20;
                                j6 = j4;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                p58Var2.g(i21);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i2;
                        }
                        j6 = j4 >> i;
                        i9++;
                        i2 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i8 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i7 == length2) {
                    break;
                }
                i7++;
                jArr4 = jArr;
                i2 = 8;
            }
        }
        o58Var.c();
        na6 na6VarS = s();
        int[] iArr3 = na6VarS.b;
        Object[] objArr = na6VarS.c;
        long[] jArr6 = na6VarS.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i22 = 0;
            while (true) {
                long j10 = jArr6[i22];
                if ((((~j10) << c) & j10 & j3) != j3) {
                    int i23 = 8 - ((~(i22 - length3)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j10 & j2) < j) {
                            int i25 = (i22 << 3) + i24;
                            int i26 = iArr3[i25];
                            vta vtaVar2 = ((xta) objArr[i25]).a;
                            qta qtaVar = vtaVar2.d;
                            dua duaVar = aua.d;
                            if (qtaVar.a.c(duaVar) && p58Var2.a(i26)) {
                                F(i26, 16, (String) vtaVar2.d.f(duaVar));
                            }
                            o58Var.i(i26, new wta(vtaVar2, s()));
                        }
                        j10 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length3) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.V1 = new wta(this.d.getSemanticsOwner().a(), s());
    }

    @Override // defpackage.y4
    public final yn7 b(View view) {
        return this.Z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, n5 n5Var, String str, Bundle bundle) {
        vta vtaVar;
        fn9 fn9Var;
        zk zkVar;
        RectF rectF;
        fn9 fn9VarG;
        AccessibilityNodeInfo accessibilityNodeInfo = n5Var.a;
        xta xtaVar = (xta) s().b(i);
        if (xtaVar == null || (vtaVar = xtaVar.a) == null) {
            return;
        }
        lw6 lw6Var = vtaVar.c;
        qta qtaVar = vtaVar.d;
        q68 q68Var = qtaVar.a;
        String strT = t(vtaVar);
        if (rg6.d(str, this.R1)) {
            int iD = this.P1.d(i);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (rg6.d(str, this.S1)) {
            int iD2 = this.Q1.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean zC = q68Var.c(pta.a);
        zk zkVar2 = this.d;
        we8 we8Var = null;
        if (zC && bundle != null && rg6.d(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i3 > 0 && i2 >= 0) {
                if (i2 < (strT != null ? strT.length() : Integer.MAX_VALUE)) {
                    f5c f5cVarC = jwe.c(qtaVar);
                    if (f5cVarC == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i4 < i3) {
                        int i5 = i2 + i4;
                        if (i5 >= f5cVarC.a.a.b.length()) {
                            arrayList.add(we8Var);
                            i2 = i2;
                            i3 = i3;
                            zkVar = zkVar2;
                        } else {
                            fn9 fn9VarB = f5cVarC.b(i5);
                            we8 we8VarD = vtaVar.d();
                            long jP = 0;
                            if (we8VarD != null) {
                                if (!we8VarD.c1().B1) {
                                    we8VarD = we8Var;
                                }
                                if (we8VarD != null) {
                                    jP = we8VarD.P(0L);
                                }
                            }
                            fn9 fn9VarK = fn9VarB.k(jP);
                            fn9 fn9VarG2 = vtaVar.g();
                            if (fn9VarK.i(fn9VarG2)) {
                                fn9VarG = fn9VarK.g(fn9VarG2);
                            } else {
                                fn9Var = we8Var;
                            }
                            if (fn9Var != 0) {
                                fn9Var = fn9VarG;
                                long jR = zkVar2.r((((long) Float.floatToRawIntBits(fn9Var.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(fn9Var.a)) << 32));
                                zkVar = zkVar2;
                                long jR2 = zkVar.r((((long) Float.floatToRawIntBits(fn9Var.d)) & 4294967295L) | (((long) Float.floatToRawIntBits(fn9Var.c)) << 32));
                                int i6 = (int) (jR >> 32);
                                int i7 = (int) (jR2 >> 32);
                                int i8 = (int) (jR & 4294967295L);
                                int i9 = (int) (jR2 & 4294967295L);
                                rectF = new RectF(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.min(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)), Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                            } else {
                                fn9Var = fn9VarG;
                                zkVar = zkVar2;
                                rectF = null;
                            }
                            arrayList.add(rectF);
                        }
                        i4++;
                        i3 = i3;
                        zkVar2 = zkVar;
                        i2 = i2;
                        we8Var = null;
                    }
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        dua duaVar = aua.A;
        if (q68Var.c(duaVar) && bundle != null && rg6.d(str, "androidx.compose.ui.semantics.testTag")) {
            Object objG = q68Var.g(duaVar);
            String str2 = (String) (objG == null ? null : objG);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (rg6.d(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, vtaVar.f);
            return;
        }
        if (rg6.d(str, "androidx.compose.ui.semantics.shapeType")) {
            Object objG2 = q68Var.g(aua.Q);
            e3b e3bVar = (e3b) (objG2 == null ? null : objG2);
            if (e3bVar != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                fn9 fn9VarU = u(vtaVar, rect, e3bVar);
                float f = fn9VarU.b;
                float f2 = fn9VarU.a;
                onf onfVarA = e3bVar.a(fn9VarU.e(), lw6Var.N1, zkVar2.getDensity());
                if (onfVarA instanceof sn8) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", L(onfVarA, f2, f));
                    return;
                } else if (onfVarA instanceof tn8) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", L(onfVarA, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", N(onfVarA));
                    return;
                } else if (!(onfVarA instanceof rn8)) {
                    x21.d();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", O(onfVarA, f2, f));
                    return;
                }
            }
            return;
        }
        if (rg6.d(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objG3 = q68Var.g(aua.Q);
            e3b e3bVar2 = (e3b) (objG3 == null ? null : objG3);
            if (e3bVar2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                fn9 fn9VarU2 = u(vtaVar, rect2, e3bVar2);
                Rect rectL = L(e3bVar2.a(fn9VarU2.e(), lw6Var.N1, zkVar2.getDensity()), fn9VarU2.a, fn9VarU2.b);
                if (rectL != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectL);
                    return;
                }
                return;
            }
            return;
        }
        if (rg6.d(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objG4 = q68Var.g(aua.Q);
            e3b e3bVar3 = (e3b) (objG4 == null ? null : objG4);
            if (e3bVar3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrN = N(e3bVar3.a(u(vtaVar, rect3, e3bVar3).e(), lw6Var.N1, zkVar2.getDensity()));
                if (fArrN != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrN);
                    return;
                }
                return;
            }
            return;
        }
        if (rg6.d(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object objG5 = q68Var.g(aua.Q);
            e3b e3bVar4 = (e3b) (objG5 == null ? null : objG5);
            if (e3bVar4 != null) {
                Rect rect4 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect4);
                fn9 fn9VarU3 = u(vtaVar, rect4, e3bVar4);
                Region regionO = O(e3bVar4.a(fn9VarU3.e(), lw6Var.N1, zkVar2.getDensity()), fn9VarU3.a, fn9VarU3.b);
                if (regionO != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionO);
                }
            }
        }
    }

    public final Rect k(xta xtaVar) {
        ta6 ta6Var = xtaVar.b;
        return M(ta6Var.a, ta6Var.b, ta6Var.c, ta6Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0078 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d A[Catch: all -> 0x0032, LOOP:0: B:33:0x007b->B:34:0x007d, LOOP_END, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
    
        if (defpackage.zmf.d(r7, r0) == r5) goto L41;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00bb -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.kf3 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.cl
            if (r0 == 0) goto L13
            r0 = r11
            cl r0 = (defpackage.cl) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            cl r0 = new cl
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.c
            int r1 = r0.e
            r2 = 2
            t40 r3 = r10.J1
            r4 = 1
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L44
            if (r1 == r4) goto L3c
            if (r1 != r2) goto L35
            g21 r1 = r0.b
            p58 r6 = r0.a
            defpackage.mwc.g(r11)     // Catch: java.lang.Throwable -> L32
        L2f:
            r11 = r6
            r6 = r1
            goto L56
        L32:
            r10 = move-exception
            goto Lc4
        L35:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r10)
            r10 = 0
            return r10
        L3c:
            g21 r1 = r0.b
            p58 r6 = r0.a
            defpackage.mwc.g(r11)     // Catch: java.lang.Throwable -> L32
            goto L67
        L44:
            defpackage.mwc.g(r11)
            p58 r11 = new p58     // Catch: java.lang.Throwable -> L32
            r11.<init>()     // Catch: java.lang.Throwable -> L32
            l21 r1 = r10.K1     // Catch: java.lang.Throwable -> L32
            r1.getClass()     // Catch: java.lang.Throwable -> L32
            g21 r6 = new g21     // Catch: java.lang.Throwable -> L32
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L32
        L56:
            r0.a = r11     // Catch: java.lang.Throwable -> L32
            r0.b = r6     // Catch: java.lang.Throwable -> L32
            r0.e = r4     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r6.b(r0)     // Catch: java.lang.Throwable -> L32
            if (r1 != r5) goto L63
            goto Lbd
        L63:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L67:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L32
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L32
            if (r11 == 0) goto Lbe
            r1.c()     // Catch: java.lang.Throwable -> L32
            boolean r11 = r10.v()     // Catch: java.lang.Throwable -> L32
            if (r11 == 0) goto La2
            int r11 = r3.c     // Catch: java.lang.Throwable -> L32
            r7 = 0
        L7b:
            if (r7 >= r11) goto L8c
            java.lang.Object[] r8 = r3.b     // Catch: java.lang.Throwable -> L32
            r8 = r8[r7]     // Catch: java.lang.Throwable -> L32
            lw6 r8 = (defpackage.lw6) r8     // Catch: java.lang.Throwable -> L32
            r10.I(r8, r6)     // Catch: java.lang.Throwable -> L32
            r10.J(r8)     // Catch: java.lang.Throwable -> L32
            int r7 = r7 + 1
            goto L7b
        L8c:
            r6.b()     // Catch: java.lang.Throwable -> L32
            zk r11 = r10.d     // Catch: java.lang.Throwable -> L32
            android.os.Handler r11 = r11.getHandler()     // Catch: java.lang.Throwable -> L32
            boolean r7 = r10.W1     // Catch: java.lang.Throwable -> L32
            if (r7 != 0) goto La2
            if (r11 == 0) goto La2
            r10.W1 = r4     // Catch: java.lang.Throwable -> L32
            b2 r7 = r10.Y1     // Catch: java.lang.Throwable -> L32
            r11.post(r7)     // Catch: java.lang.Throwable -> L32
        La2:
            r3.clear()     // Catch: java.lang.Throwable -> L32
            o58 r11 = r10.D1     // Catch: java.lang.Throwable -> L32
            r11.c()     // Catch: java.lang.Throwable -> L32
            o58 r11 = r10.E1     // Catch: java.lang.Throwable -> L32
            r11.c()     // Catch: java.lang.Throwable -> L32
            long r7 = r10.X     // Catch: java.lang.Throwable -> L32
            r0.a = r6     // Catch: java.lang.Throwable -> L32
            r0.b = r1     // Catch: java.lang.Throwable -> L32
            r0.e = r2     // Catch: java.lang.Throwable -> L32
            java.lang.Object r11 = defpackage.zmf.d(r7, r0)     // Catch: java.lang.Throwable -> L32
            if (r11 != r5) goto L2f
        Lbd:
            return r5
        Lbe:
            r3.clear()
            iic r10 = defpackage.iic.a
            return r10
        Lc4:
            r3.clear()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl.l(kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:59:0x010c  */
    public final boolean m(int i, long j, boolean z) {
        dua duaVar;
        int i2;
        if (rg6.d(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            na6 na6VarS = s();
            if (!nh8.c(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    duaVar = aua.w;
                } else {
                    if (z) {
                        x21.d();
                        return false;
                    }
                    duaVar = aua.v;
                }
                Object[] objArr = na6VarS.c;
                long[] jArr = na6VarS.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((j2 & 255) < 128) {
                                    xta xtaVar = (xta) objArr[(i3 << 3) + i6];
                                    ta6 ta6Var = xtaVar.b;
                                    i2 = i4;
                                    float f = ta6Var.a;
                                    float f2 = ta6Var.b;
                                    float f3 = ta6Var.c;
                                    float f4 = ta6Var.d;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                    if ((fIntBitsToFloat2 < f4) & (fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2)) {
                                        Object objG = xtaVar.a.d.a.g(duaVar);
                                        if (objG == null) {
                                            objG = null;
                                        }
                                        gia giaVar = (gia) objG;
                                        if (giaVar != null) {
                                            boolean z3 = giaVar.c;
                                            int i7 = z3 ? -i : i;
                                            if (i == 0 && z3) {
                                                i7 = -1;
                                            }
                                            ma5 ma5Var = giaVar.a;
                                            if (i7 < 0) {
                                                if (((Number) ma5Var.invoke()).floatValue() > 0.0f) {
                                                    z2 = true;
                                                }
                                            } else if (((Number) ma5Var.invoke()).floatValue() < ((Number) giaVar.b.invoke()).floatValue()) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                return z2;
                            }
                        }
                        if (i3 == length) {
                            return z2;
                        }
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    public final void n() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (v()) {
                B(this.d.getSemanticsOwner().a(), this.V1);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                H(s());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    Q();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent o(int i, int i2) {
        xta xtaVar;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        zk zkVar = this.d;
        accessibilityEventObtain.setPackageName(zkVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(zkVar, i);
        if (v() && (xtaVar = (xta) s().b(i)) != null) {
            vta vtaVar = xtaVar.a;
            accessibilityEventObtain.setPassword(vtaVar.d.a.c(aua.L));
            Object objG = vtaVar.d.a.g(aua.o);
            if (objG == null) {
                objG = null;
            }
            boolean zD = rg6.d(objG, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                z4.m(accessibilityEventObtain, zD);
            }
        }
        return accessibilityEventObtain;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.Y = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.Y = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.g;
        if (accessibilityManager.isEnabled()) {
            this.Y = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.d.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.Y1);
        AccessibilityManager accessibilityManager = this.g;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    public final AccessibilityEvent p(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventO = o(i, 8192);
        if (num != null) {
            accessibilityEventO.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventO.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventO.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventO.getText().add(charSequence);
        }
        return accessibilityEventO;
    }

    public final int q(vta vtaVar) {
        qta qtaVar = vtaVar.d;
        if (!qtaVar.a.c(aua.a)) {
            dua duaVar = aua.H;
            if (qtaVar.a.c(duaVar)) {
                return (int) (((p5c) qtaVar.f(duaVar)).a & 4294967295L);
            }
        }
        return this.H1;
    }

    public final int r(vta vtaVar) {
        qta qtaVar = vtaVar.d;
        if (!qtaVar.a.c(aua.a)) {
            dua duaVar = aua.H;
            if (qtaVar.a.c(duaVar)) {
                return (int) (((p5c) qtaVar.f(duaVar)).a >> 32);
            }
        }
        return this.H1;
    }

    public final na6 s() {
        if (this.L1) {
            this.L1 = false;
            zk zkVar = this.d;
            this.N1 = amf.b(zkVar.getSemanticsOwner(), jb.z1);
            if (v()) {
                o58 o58Var = this.N1;
                Resources resources = zkVar.getContext().getResources();
                m58 m58Var = this.P1;
                m58Var.a();
                m58 m58Var2 = this.Q1;
                m58Var2.a();
                xta xtaVar = (xta) o58Var.b(-1);
                vta vtaVar = xtaVar != null ? xtaVar.a : null;
                vtaVar.getClass();
                ArrayList arrayListB = fua.b(vtaVar, new fi(o58Var, 3), new fi(resources, 4), kv2.m(vtaVar));
                int i = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((vta) arrayListB.get(i - 1)).f;
                        int i3 = ((vta) arrayListB.get(i)).f;
                        m58Var.f(i2, i3);
                        m58Var2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.N1;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:4:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:37:0x0078 BREAK  A[LOOP:0: B:4:0x0016->B:36:0x0075], SYNTHETIC] */
    public final fn9 u(vta vtaVar, Rect rect, e3b e3bVar) {
        dl dlVar = new dl(e3bVar);
        lw6 lw6Var = vtaVar.c;
        t08 t08Var = (t08) lw6Var.T1.g;
        r14 r14Var = null;
        if ((t08Var.d & 8) != 0) {
            loop0: while (t08Var != null) {
                if ((t08Var.c & 8) == 0) {
                    if ((t08Var.d & 8) != 0) {
                        break;
                        break;
                    }
                    t08Var = t08Var.f;
                } else {
                    t08 t08VarF = t08Var;
                    d78 d78Var = null;
                    while (t08VarF != null) {
                        if (t08VarF instanceof tta) {
                            ((tta) t08VarF).J0(dlVar);
                            if (dlVar.a) {
                                r14Var = t08VarF;
                                break loop0;
                            }
                        } else if ((t08VarF.c & 8) != 0 && (t08VarF instanceof u14)) {
                            int i = 0;
                            for (t08 t08Var2 = ((u14) t08VarF).D1; t08Var2 != null; t08Var2 = t08Var2.f) {
                                if ((t08Var2.c & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        t08VarF = t08Var2;
                                    } else {
                                        if (d78Var == null) {
                                            d78Var = new d78(new t08[16]);
                                        }
                                        if (t08VarF != null) {
                                            d78Var.b(t08VarF);
                                            t08VarF = null;
                                        }
                                        d78Var.b(t08Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        t08VarF = anf.f(d78Var);
                    }
                    if ((t08Var.d & 8) != 0) {
                        break;
                    }
                    t08Var = t08Var.f;
                }
            }
        }
        r14 r14Var2 = (tta) r14Var;
        if (r14Var2 == null || !((t08) r14Var2).a.B1) {
            return j3f.b((we8) lw6Var.T1.e, false);
        }
        we8 we8VarI = anf.i(r14Var2);
        fn9 fn9VarN = j3f.e(we8VarI).N(we8VarI, false);
        Rect rectM = M(fn9VarN.a, fn9VarN.b, fn9VarN.c, fn9VarN.d);
        float f = rectM.left - rect.left;
        float f2 = rectM.top - rect.top;
        return new fn9(f, f2, rectM.width() + f, rectM.height() + f2);
    }

    public final boolean v() {
        AccessibilityManager accessibilityManager = this.g;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.Y;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.Y = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void w(lw6 lw6Var) {
        if (this.J1.add(lw6Var)) {
            this.K1.m(iic.a);
        }
    }
}
