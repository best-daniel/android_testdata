package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class en9 implements v27 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ en9(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.v27
    public final void onStateChanged(a37 a37Var, g27 g27Var) {
        View view;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                v9a v9aVar = (v9a) obj;
                if (g27Var != g27.ON_CREATE) {
                    oq3.h("Next event must be ON_CREATE");
                    return;
                }
                a37Var.getLifecycle().d(this);
                Bundle bundleA = v9aVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    oq3.j("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                int size = stringArrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    String str = stringArrayList.get(i2);
                    i2++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, en9.class.getClassLoader()).asSubclass(q9a.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                if (!(v9aVar instanceof ptc)) {
                                    lb8.j(v9aVar, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                    return;
                                }
                                otc viewModelStore = ((ptc) v9aVar).getViewModelStore();
                                s9a savedStateRegistry = v9aVar.getSavedStateRegistry();
                                viewModelStore.getClass();
                                LinkedHashMap linkedHashMap = viewModelStore.a;
                                for (String str3 : new HashSet(linkedHashMap.keySet())) {
                                    str3.getClass();
                                    etc etcVar = (etc) linkedHashMap.get(str3);
                                    if (etcVar != null) {
                                        a7f.j(etcVar, savedStateRegistry, v9aVar.getLifecycle());
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    savedStateRegistry.d();
                                }
                            } catch (Exception e) {
                                lb8.p(ch0.i("Failed to instantiate ", str2), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        lb8.p(oe9.m("Class ", str2, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                g23 g23Var = (g23) obj;
                g23.access$ensureViewModelStore(g23Var);
                g23Var.getLifecycle().d(this);
                return;
            case 2:
                new HashMap();
                ad5[] ad5VarArr = (ad5[]) obj;
                if (ad5VarArr.length > 0) {
                    ad5 ad5Var = ad5VarArr[0];
                    throw null;
                }
                if (ad5VarArr.length <= 0) {
                    return;
                }
                ad5 ad5Var2 = ad5VarArr[0];
                throw null;
            case 3:
                if (g27Var != g27.ON_STOP || (view = ((Fragment) obj).T1) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            case 4:
                ((t85) obj).e(false);
                return;
            default:
                if (g27Var != g27.ON_CREATE) {
                    lb8.j(g27Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    a37Var.getLifecycle().d(this);
                    ((o9a) obj).b();
                    return;
                }
        }
    }
}
