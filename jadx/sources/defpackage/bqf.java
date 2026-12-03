package defpackage;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.Feature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bqf {
    public static final Feature a;
    public static final Feature b;
    public static final Feature[] c;

    static {
        Feature feature = new Feature("EXECUTE", 1L);
        a = feature;
        Feature feature2 = new Feature("INIT", 1L);
        b = feature2;
        c = new Feature[]{feature, feature2};
    }

    public static String a(int i) {
        if (i == 1) {
            return "EARPIECE";
        }
        if (i == 2) {
            return "Bluetooth Device";
        }
        if (i == 3) {
            return "WIRED_HEADSET";
        }
        if (i != 4) {
            return i != 5 ? ksb.m(')', i, "UNKNOWN (") : "EXTERNAL";
        }
        return "SPEAKER";
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        return "[**:**:**:**:" + sob.g0(4, str) + ']';
    }

    public static p71 c(List list) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p71 p71Var = (p71) it.next();
            if (p71Var.b == 4) {
                return p71Var;
            }
        }
        return null;
    }

    public static boolean d(Context context, List list, iq8 iq8Var) {
        list.getClass();
        if (!e(context)) {
            Log.w(ho4.a, "Permission denied. Assuming a BT device could be present.");
            return true;
        }
        try {
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    p71 p71Var = (p71) it.next();
                    if (p71Var.b == 2) {
                        BluetoothDevice bluetoothDevice = (BluetoothDevice) iq8Var.invoke(p71Var);
                        String str = ho4.a;
                        if (!e(context)) {
                            Log.w(ho4.a, "Permission denied. Assuming a BT device could be present.");
                        } else if (bluetoothDevice != null) {
                            try {
                                BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
                                if (bluetoothClass == null || bluetoothClass.getMajorDeviceClass() != 1792) {
                                }
                            } catch (SecurityException e) {
                                Log.w(ho4.a, "isWearableDevice: Permission denied", e);
                            }
                        }
                        return true;
                    }
                }
            }
            return false;
        } catch (SecurityException e2) {
            Log.w(ho4.a, "Security Exception hit. Assuming a BT device could be present.", e2);
            return true;
        }
    }

    public static boolean e(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return pj1.a(context, "android.permission.BLUETOOTH_CONNECT") == 0;
        }
        return pj1.a(context, "android.permission.BLUETOOTH") == 0;
    }

    public static final int f(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        serialDescriptorArr.getClass();
        int iHashCode = (serialDescriptor.b().hashCode() * 31) + Arrays.hashCode(serialDescriptorArr);
        int iF = serialDescriptor.f();
        int i = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iF > 0)) {
                break;
            }
            int i2 = iF - 1;
            int i3 = i * 31;
            String strB = serialDescriptor.i(serialDescriptor.f() - iF).b();
            if (strB != null) {
                iHashCode2 = strB.hashCode();
            }
            i = i3 + iHashCode2;
            iF = i2;
        }
        int iF2 = serialDescriptor.f();
        int iHashCode3 = 1;
        while (true) {
            if (!(iF2 > 0)) {
                return (((iHashCode * 31) + i) * 31) + iHashCode3;
            }
            int i4 = iF2 - 1;
            int i5 = iHashCode3 * 31;
            twe tweVarA = serialDescriptor.i(serialDescriptor.f() - iF2).a();
            iHashCode3 = i5 + (tweVarA != null ? tweVarA.hashCode() : 0);
            iF2 = i4;
        }
    }

    public static boolean g(p71 p71Var) {
        return p71Var != null && p71Var.b == 4;
    }

    public static void h(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((p71) obj).b == 3) {
                final bg3 bg3Var = new bg3(21);
                arrayList.removeIf(new Predicate() { // from class: go4
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ((Boolean) bg3Var.invoke(obj2)).booleanValue();
                    }
                });
                return;
            }
        }
    }

    public static final String i(SerialDescriptor serialDescriptor) {
        return jv2.V(pj1.m(0, serialDescriptor.f()), ", ", serialDescriptor.b() + '(', ")", new c08(serialDescriptor, 13), 24);
    }

    public static int j(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public static boolean k(p2b p2bVar, Collection collection) {
        collection.getClass();
        if (collection instanceof lme) {
            collection = ((lme) collection).zza();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= p2bVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= p2bVar.remove(it.next());
            }
            return zRemove;
        }
        Iterator<E> it2 = p2bVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }
}
