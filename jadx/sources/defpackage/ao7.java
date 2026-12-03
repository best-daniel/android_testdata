package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ao7 extends g1 {
    public final eh5 d;
    public final dq7 e;
    public final ko7 f;
    public final ArrayList g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao7(eh5 eh5Var, dq7 dq7Var, ko7 ko7Var) {
        super(rp7.a);
        eh5Var.getClass();
        this.d = eh5Var;
        this.e = dq7Var;
        this.f = ko7Var;
        this.g = new ArrayList();
        zn7 zn7Var = new zn7(this);
        oue oueVar = eh5Var.a;
        try {
            n9d n9dVar = new n9d(eh5Var, zn7Var);
            Parcel parcelI = oueVar.i();
            w3e.d(parcelI, n9dVar);
            oueVar.k(parcelI, 89);
            try {
                n9d n9dVar2 = new n9d(eh5Var, new zn7(this), (byte) 0, false);
                Parcel parcelI2 = oueVar.i();
                w3e.d(parcelI2, n9dVar2);
                oueVar.k(parcelI2, 83);
                try {
                    n9d n9dVar3 = new n9d(eh5Var, new zn7(this), (byte) 0, (byte) 0);
                    Parcel parcelI3 = oueVar.i();
                    w3e.d(parcelI3, n9dVar3);
                    oueVar.k(parcelI3, 85);
                    try {
                        n9d n9dVar4 = new n9d(eh5Var, new zn7(this), (byte) 0, (char) 0);
                        Parcel parcelI4 = oueVar.i();
                        w3e.d(parcelI4, n9dVar4);
                        oueVar.k(parcelI4, 87);
                        try {
                            n9d n9dVar5 = new n9d(eh5Var, new zn7(this), (byte) 0);
                            Parcel parcelI5 = oueVar.i();
                            w3e.d(parcelI5, n9dVar5);
                            oueVar.k(parcelI5, 30);
                            try {
                                n9d n9dVar6 = new n9d(eh5Var, new zn7(this), (char) 0);
                                Parcel parcelI6 = oueVar.i();
                                w3e.d(parcelI6, n9dVar6);
                                oueVar.k(parcelI6, 32);
                                try {
                                    n9d n9dVar7 = new n9d(eh5Var, new zn7(this), (short) 0);
                                    Parcel parcelI7 = oueVar.i();
                                    w3e.d(parcelI7, n9dVar7);
                                    oueVar.k(parcelI7, 86);
                                    try {
                                        n9d n9dVar8 = new n9d(eh5Var, new zn7(this), 0);
                                        Parcel parcelI8 = oueVar.i();
                                        w3e.d(parcelI8, n9dVar8);
                                        oueVar.k(parcelI8, 84);
                                        try {
                                            n9d n9dVar9 = new n9d(eh5Var, new z86(this));
                                            Parcel parcelI9 = oueVar.i();
                                            w3e.d(parcelI9, n9dVar9);
                                            oueVar.k(parcelI9, 31);
                                            yz5 yz5Var = new yz5(this, 27);
                                            dq7Var.getClass();
                                            uf5 uf5Var = new uf5();
                                            uf5Var.a = yz5Var;
                                            try {
                                                n9d n9dVar10 = new n9d(eh5Var, uf5Var);
                                                Parcel parcelI10 = oueVar.i();
                                                w3e.d(parcelI10, n9dVar10);
                                                oueVar.k(parcelI10, 33);
                                            } catch (RemoteException e) {
                                                omc.l(e);
                                                throw null;
                                            }
                                        } catch (RemoteException e2) {
                                            omc.l(e2);
                                            throw null;
                                        }
                                    } catch (RemoteException e3) {
                                        omc.l(e3);
                                        throw null;
                                    }
                                } catch (RemoteException e4) {
                                    omc.l(e4);
                                    throw null;
                                }
                            } catch (RemoteException e5) {
                                omc.l(e5);
                                throw null;
                            }
                        } catch (RemoteException e6) {
                            omc.l(e6);
                            throw null;
                        }
                    } catch (RemoteException e7) {
                        omc.l(e7);
                        throw null;
                    }
                } catch (RemoteException e8) {
                    omc.l(e8);
                    throw null;
                }
            } catch (RemoteException e9) {
                omc.l(e9);
                throw null;
            }
        } catch (RemoteException e10) {
            omc.l(e10);
            throw null;
        }
    }

    @Override // defpackage.q30
    public final void c(int i, Object obj) {
        qp7 qp7Var = (qp7) obj;
        qp7Var.getClass();
        this.g.add(i, qp7Var);
        qp7Var.b();
    }

    @Override // defpackage.q30
    public final void f(int i, int i2, int i3) {
        int i4 = i > i2 ? i2 : i2 - i3;
        ArrayList arrayList = this.g;
        if (i3 != 1) {
            List listSubList = arrayList.subList(i, i3 + i);
            ArrayList arrayListX0 = jv2.x0(listSubList);
            listSubList.clear();
            arrayList.addAll(i4, arrayListX0);
            return;
        }
        if (i == i2 + 1 || i == i2 - 1) {
            arrayList.set(i, arrayList.set(i2, arrayList.get(i)));
        } else {
            arrayList.add(i4, arrayList.remove(i));
        }
    }

    @Override // defpackage.q30
    public final void g(int i, int i2) {
        ArrayList arrayList;
        int i3 = 0;
        while (true) {
            arrayList = this.g;
            if (i3 >= i2) {
                break;
            }
            ((qp7) arrayList.get(i + i3)).c();
            i3++;
        }
        if (i2 == 1) {
            arrayList.remove(i);
        } else {
            arrayList.subList(i, i2 + i).clear();
        }
    }

    @Override // defpackage.q30
    public final void l(int i, Object obj) {
        ((qp7) obj).getClass();
    }

    @Override // defpackage.g1
    public final void w() {
        eh5 eh5Var = this.d;
        eh5Var.getClass();
        try {
            oue oueVar = eh5Var.a;
            oueVar.k(oueVar.i(), 14);
            ArrayList arrayList = this.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qp7) obj).a();
            }
            arrayList.clear();
        } catch (RemoteException e) {
            omc.l(e);
        }
    }
}
