package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aq7 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ eh5 b;

    public /* synthetic */ aq7(eh5 eh5Var, int i) {
        this.a = i;
        this.b = eh5Var;
    }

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
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        eh5 eh5Var = this.b;
        switch (i) {
            case 0:
                LatLngBounds latLngBounds = (LatLngBounds) obj2;
                ((up7) obj).getClass();
                eh5Var.getClass();
                try {
                    oue oueVar = eh5Var.a;
                    Parcel parcelI = oueVar.i();
                    w3e.c(parcelI, latLngBounds);
                    oueVar.k(parcelI, 95);
                    return iicVar;
                } catch (RemoteException e) {
                    omc.l(e);
                    return null;
                }
            case 1:
                MapStyleOptions mapStyleOptions = (MapStyleOptions) obj2;
                ((up7) obj).getClass();
                eh5Var.getClass();
                try {
                    oue oueVar2 = eh5Var.a;
                    Parcel parcelI2 = oueVar2.i();
                    w3e.c(parcelI2, mapStyleOptions);
                    Parcel parcelH = oueVar2.h(parcelI2, 91);
                    parcelH.readInt();
                    parcelH.recycle();
                    return iicVar;
                } catch (RemoteException e2) {
                    omc.l(e2);
                    return null;
                }
            case 2:
                wp7 wp7Var = (wp7) obj2;
                ((up7) obj).getClass();
                wp7Var.getClass();
                int i2 = wp7Var.a;
                eh5Var.getClass();
                try {
                    oue oueVar3 = eh5Var.a;
                    Parcel parcelI3 = oueVar3.i();
                    parcelI3.writeInt(i2);
                    oueVar3.k(parcelI3, 16);
                    return iicVar;
                } catch (RemoteException e3) {
                    omc.l(e3);
                    return null;
                }
            case 3:
                float fFloatValue = ((Number) obj2).floatValue();
                ((up7) obj).getClass();
                eh5Var.getClass();
                try {
                    oue oueVar4 = eh5Var.a;
                    Parcel parcelI4 = oueVar4.i();
                    parcelI4.writeFloat(fFloatValue);
                    oueVar4.k(parcelI4, 93);
                    return iicVar;
                } catch (RemoteException e4) {
                    omc.l(e4);
                    return null;
                }
            case 4:
                float fFloatValue2 = ((Number) obj2).floatValue();
                ((up7) obj).getClass();
                eh5Var.getClass();
                try {
                    oue oueVar5 = eh5Var.a;
                    Parcel parcelI5 = oueVar5.i();
                    parcelI5.writeFloat(fFloatValue2);
                    oueVar5.k(parcelI5, 92);
                    return iicVar;
                } catch (RemoteException e5) {
                    omc.l(e5);
                    return null;
                }
            case 5:
                Integer num = (Integer) obj2;
                ((up7) obj).getClass();
                if (num == null) {
                    return iicVar;
                }
                int iIntValue = num.intValue();
                eh5Var.getClass();
                try {
                    oue oueVar6 = eh5Var.a;
                    Parcel parcelI6 = oueVar6.i();
                    parcelI6.writeInt(iIntValue);
                    oueVar6.k(parcelI6, 113);
                    return iicVar;
                } catch (RemoteException e6) {
                    omc.l(e6);
                    return null;
                }
            case 6:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar = (m4e) eh5Var.b().a;
                    Parcel parcelI7 = m4eVar.i();
                    int i3 = w3e.a;
                    parcelI7.writeInt(zBooleanValue ? 1 : 0);
                    m4eVar.k(parcelI7, 2);
                    return iicVar;
                } catch (RemoteException e7) {
                    omc.l(e7);
                    return null;
                }
            case 7:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar2 = (m4e) eh5Var.b().a;
                    Parcel parcelI8 = m4eVar2.i();
                    int i4 = w3e.a;
                    parcelI8.writeInt(zBooleanValue2 ? 1 : 0);
                    m4eVar2.k(parcelI8, 16);
                    return iicVar;
                } catch (RemoteException e8) {
                    omc.l(e8);
                    return null;
                }
            case 8:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar3 = (m4e) eh5Var.b().a;
                    Parcel parcelI9 = m4eVar3.i();
                    int i5 = w3e.a;
                    parcelI9.writeInt(zBooleanValue3 ? 1 : 0);
                    m4eVar3.k(parcelI9, 18);
                    return iicVar;
                } catch (RemoteException e9) {
                    omc.l(e9);
                    return null;
                }
            case 9:
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar4 = (m4e) eh5Var.b().a;
                    Parcel parcelI10 = m4eVar4.i();
                    int i6 = w3e.a;
                    parcelI10.writeInt(zBooleanValue4 ? 1 : 0);
                    m4eVar4.k(parcelI10, 3);
                    return iicVar;
                } catch (RemoteException e10) {
                    omc.l(e10);
                    return null;
                }
            case 10:
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar5 = (m4e) eh5Var.b().a;
                    Parcel parcelI11 = m4eVar5.i();
                    int i7 = w3e.a;
                    parcelI11.writeInt(zBooleanValue5 ? 1 : 0);
                    m4eVar5.k(parcelI11, 7);
                    return iicVar;
                } catch (RemoteException e11) {
                    omc.l(e11);
                    return null;
                }
            case 11:
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar6 = (m4e) eh5Var.b().a;
                    Parcel parcelI12 = m4eVar6.i();
                    int i8 = w3e.a;
                    parcelI12.writeInt(zBooleanValue6 ? 1 : 0);
                    m4eVar6.k(parcelI12, 4);
                    return iicVar;
                } catch (RemoteException e12) {
                    omc.l(e12);
                    return null;
                }
            case 12:
                boolean zBooleanValue7 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar7 = (m4e) eh5Var.b().a;
                    Parcel parcelI13 = m4eVar7.i();
                    int i9 = w3e.a;
                    parcelI13.writeInt(zBooleanValue7 ? 1 : 0);
                    m4eVar7.k(parcelI13, 20);
                    return iicVar;
                } catch (RemoteException e13) {
                    omc.l(e13);
                    return null;
                }
            case 13:
                boolean zBooleanValue8 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar8 = (m4e) eh5Var.b().a;
                    Parcel parcelI14 = m4eVar8.i();
                    int i10 = w3e.a;
                    parcelI14.writeInt(zBooleanValue8 ? 1 : 0);
                    m4eVar8.k(parcelI14, 6);
                    return iicVar;
                } catch (RemoteException e14) {
                    omc.l(e14);
                    return null;
                }
            case 14:
                boolean zBooleanValue9 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar9 = (m4e) eh5Var.b().a;
                    Parcel parcelI15 = m4eVar9.i();
                    int i11 = w3e.a;
                    parcelI15.writeInt(zBooleanValue9 ? 1 : 0);
                    m4eVar9.k(parcelI15, 1);
                    return iicVar;
                } catch (RemoteException e15) {
                    omc.l(e15);
                    return null;
                }
            case 15:
                boolean zBooleanValue10 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                try {
                    m4e m4eVar10 = (m4e) eh5Var.b().a;
                    Parcel parcelI16 = m4eVar10.i();
                    int i12 = w3e.a;
                    parcelI16.writeInt(zBooleanValue10 ? 1 : 0);
                    m4eVar10.k(parcelI16, 5);
                    return iicVar;
                } catch (RemoteException e16) {
                    omc.l(e16);
                    return null;
                }
            case 16:
                up7 up7Var = (up7) obj;
                eq8 eq8Var = (eq8) obj2;
                up7Var.getClass();
                eq8Var.getClass();
                bq7.a(up7Var, eh5Var, eq8Var);
                return iicVar;
            case 17:
                up7 up7Var2 = (up7) obj;
                if (obj2 == null) {
                    up7Var2.getClass();
                    oue oueVar7 = eh5Var.a;
                    try {
                        Parcel parcelI17 = oueVar7.i();
                        w3e.d(parcelI17, null);
                        oueVar7.k(parcelI17, 24);
                        return iicVar;
                    } catch (RemoteException e17) {
                        omc.l(e17);
                    }
                } else {
                    lb8.a();
                }
                return null;
            case 18:
                boolean zBooleanValue11 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                eh5Var.getClass();
                try {
                    oue oueVar8 = eh5Var.a;
                    Parcel parcelI18 = oueVar8.i();
                    int i13 = w3e.a;
                    parcelI18.writeInt(zBooleanValue11 ? 1 : 0);
                    oueVar8.k(parcelI18, 41);
                    return iicVar;
                } catch (RemoteException e18) {
                    omc.l(e18);
                    return null;
                }
            case 19:
                boolean zBooleanValue12 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                eh5Var.getClass();
                try {
                    oue oueVar9 = eh5Var.a;
                    Parcel parcelI19 = oueVar9.i();
                    int i14 = w3e.a;
                    parcelI19.writeInt(zBooleanValue12 ? 1 : 0);
                    Parcel parcelH2 = oueVar9.h(parcelI19, 20);
                    parcelH2.readInt();
                    parcelH2.recycle();
                    return iicVar;
                } catch (RemoteException e19) {
                    omc.l(e19);
                    return null;
                }
            case 20:
                boolean zBooleanValue13 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                eh5Var.getClass();
                try {
                    oue oueVar10 = eh5Var.a;
                    Parcel parcelI20 = oueVar10.i();
                    int i15 = w3e.a;
                    parcelI20.writeInt(zBooleanValue13 ? 1 : 0);
                    oueVar10.k(parcelI20, 22);
                    return iicVar;
                } catch (RemoteException e20) {
                    omc.l(e20);
                    return null;
                }
            default:
                boolean zBooleanValue14 = ((Boolean) obj2).booleanValue();
                ((up7) obj).getClass();
                eh5Var.getClass();
                try {
                    oue oueVar11 = eh5Var.a;
                    Parcel parcelI21 = oueVar11.i();
                    int i16 = w3e.a;
                    parcelI21.writeInt(zBooleanValue14 ? 1 : 0);
                    oueVar11.k(parcelI21, 18);
                    return iicVar;
                } catch (RemoteException e21) {
                    omc.l(e21);
                    return null;
                }
        }
    }
}
