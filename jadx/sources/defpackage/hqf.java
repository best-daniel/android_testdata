package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hqf {
    public static final tm6 a = new tm6(21);

    public static final void a(t49 t49Var, long j, Function1 function1, boolean z) {
        MotionEvent motionEventA = t49Var.a();
        if (motionEventA == null) {
            oq3.n("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEventA.getAction();
        if (z) {
            motionEventA.setAction(3);
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        motionEventA.offsetLocation(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
        function1.invoke(motionEventA);
        motionEventA.offsetLocation(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        motionEventA.setAction(action);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final hp4 b(hp4 hp4Var, t46 t46Var, vm8 vm8Var, ike ikeVar, kf3 kf3Var) {
        np4 np4Var;
        List list;
        int i;
        boolean z;
        Bitmap bitmapD;
        int size;
        Bitmap bitmap;
        ike ikeVar2;
        hp4 hp4Var2 = hp4Var;
        t46 t46Var2 = t46Var;
        vm8 vm8Var2 = vm8Var;
        if (kf3Var instanceof np4) {
            np4Var = (np4) kf3Var;
            int i2 = np4Var.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                np4Var.Y = i2 - Integer.MIN_VALUE;
            } else {
                np4Var = new np4(kf3Var);
            }
        } else {
            np4Var = new np4(kf3Var);
        }
        Object obj = np4Var.X;
        int i3 = np4Var.Y;
        if (i3 == 0) {
            mwc.g(obj);
            list = (List) jrf.b(t46Var2, v46.a);
            if (list.isEmpty()) {
                return hp4Var2;
            }
            e26 e26Var = hp4Var2.a;
            boolean z2 = e26Var instanceof ju0;
            if (!z2 && !((Boolean) jrf.b(t46Var2, v46.d)).booleanValue()) {
                return hp4Var2;
            }
            i = 0;
            if (z2) {
                Bitmap bitmap2 = ((ju0) e26Var).a;
                Bitmap.Config config = bitmap2.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (x40.j(fnc.a, config)) {
                    bitmapD = bitmap2;
                } else {
                    Drawable drawableA = lue.a(e26Var, vm8Var2.a.getResources());
                    Bitmap.Config config2 = (Bitmap.Config) jrf.c(vm8Var2, w46.b);
                    b8b b8bVar = vm8Var2.b;
                    gaa gaaVar = vm8Var2.c;
                    b8b b8bVar2 = (b8b) jrf.c(vm8Var2, v46.b);
                    if (vm8Var2.d == f69.b) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bitmapD = rof.d(drawableA, config2, b8bVar, gaaVar, b8bVar2, z);
                }
            } else {
                Drawable drawableA2 = lue.a(e26Var, vm8Var2.a.getResources());
                Bitmap.Config config3 = (Bitmap.Config) jrf.c(vm8Var2, w46.b);
                b8b b8bVar3 = vm8Var2.b;
                gaa gaaVar2 = vm8Var2.c;
                b8b b8bVar4 = (b8b) jrf.c(vm8Var2, v46.b);
                if (vm8Var2.d == f69.b) {
                    z = true;
                } else {
                    z = false;
                }
                bitmapD = rof.d(drawableA2, config3, b8bVar3, gaaVar2, b8bVar4, z);
            }
            ikeVar.getClass();
            size = list.size();
            bitmap = bitmapD;
            ikeVar2 = ikeVar;
        } else {
            if (i3 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = np4Var.g;
            int i5 = np4Var.f;
            List list2 = np4Var.e;
            ikeVar2 = np4Var.d;
            vm8 vm8Var3 = np4Var.c;
            t46 t46Var3 = np4Var.b;
            hp4 hp4Var3 = np4Var.a;
            mwc.g(obj);
            xze.o(np4Var.getContext());
            size = i4;
            hp4Var2 = hp4Var3;
            bitmap = (Bitmap) obj;
            list = list2;
            vm8Var2 = vm8Var3;
            i = i5 + 1;
            t46Var2 = t46Var3;
        }
        if (i >= size) {
            ikeVar2.getClass();
            return new hp4(new ju0(bitmap), hp4Var2.b, hp4Var2.c, hp4Var2.d);
        }
        if (list.get(i) != null) {
            lb8.a();
            return null;
        }
        b8b b8bVar5 = vm8Var2.b;
        np4Var.a = hp4Var2;
        np4Var.b = t46Var2;
        np4Var.c = vm8Var2;
        np4Var.d = ikeVar2;
        np4Var.e = list;
        np4Var.f = i;
        np4Var.g = size;
        np4Var.Y = 1;
        throw null;
    }

    public static String c(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(d(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(d(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String d(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strK = hh3.k(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strK), (Throwable) e);
            String name2 = e.getClass().getName();
            StringBuilder sb = new StringBuilder(strK.length() + 8 + name2.length() + 1);
            qq6.o(sb, "<", strK, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }
}
