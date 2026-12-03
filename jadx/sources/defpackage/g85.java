package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f;
import androidx.fragment.app.h;
import androidx.fragment.app.j;
import androidx.fragment.app.k;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g85 implements LayoutInflater.Factory2 {
    public final j a;

    public g85(j jVar) {
        this.a = jVar;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        k kVarF;
        boolean zEquals = d85.class.getName().equals(str);
        j jVar = this.a;
        if (zEquals) {
            return new d85(context, attributeSet, jVar);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dj9.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(h.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentB = resourceId != -1 ? jVar.B(resourceId) : null;
                    if (fragmentB == null && string != null) {
                        fragmentB = jVar.C(string);
                    }
                    if (fragmentB == null && id != -1) {
                        fragmentB = jVar.B(id);
                    }
                    if (fragmentB == null) {
                        fragmentB = jVar.F().a(context.getClassLoader(), attributeValue);
                        fragmentB.A1 = true;
                        fragmentB.J1 = resourceId != 0 ? resourceId : id;
                        fragmentB.K1 = id;
                        fragmentB.L1 = string;
                        fragmentB.B1 = true;
                        fragmentB.F1 = jVar;
                        f fVar = jVar.u;
                        fragmentB.G1 = fVar;
                        Context context2 = fVar.e;
                        fragmentB.R1 = true;
                        if ((fVar == null ? null : fVar.d) != null) {
                            fragmentB.R1 = true;
                        }
                        kVarF = jVar.a(fragmentB);
                        if (j.I(2)) {
                            Log.v("FragmentManager", "Fragment " + fragmentB + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (fragmentB.B1) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        fragmentB.B1 = true;
                        fragmentB.F1 = jVar;
                        f fVar2 = jVar.u;
                        fragmentB.G1 = fVar2;
                        Context context3 = fVar2.e;
                        fragmentB.R1 = true;
                        if ((fVar2 == null ? null : fVar2.d) != null) {
                            fragmentB.R1 = true;
                        }
                        kVarF = jVar.f(fragmentB);
                        if (j.I(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + fragmentB + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    v85 v85Var = w85.a;
                    w85.b(new FragmentTagUsageViolation(fragmentB, "Attempting to use <fragment> tag to add fragment " + fragmentB + " to container " + viewGroup));
                    w85.a(fragmentB).getClass();
                    fragmentB.S1 = viewGroup;
                    kVarF.k();
                    kVarF.j();
                    View view2 = fragmentB.T1;
                    if (view2 == null) {
                        oq3.j(oe9.m("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragmentB.T1.getTag() == null) {
                        fragmentB.T1.setTag(string);
                    }
                    fragmentB.T1.addOnAttachStateChangeListener(new f85(this, kVarF));
                    return fragmentB.T1;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
