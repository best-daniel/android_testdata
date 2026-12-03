package defpackage;

import androidx.appcompat.widget.ActionBarContextView;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements euc {
    public static final a0[] d = new a0[0];
    public boolean a;
    public int b;
    public Object c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b0(int i, boolean z) {
        this(10);
        switch (i) {
            case 4:
                this.c = new Object[4];
                this.b = 0;
                break;
            default:
                break;
        }
    }

    public static final List s(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return arrayList2;
        }
        if (arrayList2.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size());
        for (int i = 0; i < Math.max(arrayList.size(), arrayList2.size()); i++) {
            if (i < arrayList.size()) {
                arrayList3.add((ode) arrayList.get(i));
            }
            if (i < arrayList2.size()) {
                arrayList3.add((ode) arrayList2.get(i));
            }
        }
        return arrayList3;
    }

    @Override // defpackage.euc
    public void a() {
        this.a = true;
    }

    @Override // defpackage.euc
    public void b() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }

    @Override // defpackage.euc
    public void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.f = null;
        super/*android.view.View*/.setVisibility(this.b);
    }

    public void d(a0 a0Var) {
        if (a0Var == null) {
            s16.u("'element' cannot be null");
            return;
        }
        a0[] a0VarArr = (a0[]) this.c;
        int length = a0VarArr.length;
        int i = this.b + 1;
        if (this.a | (i > length)) {
            a0VarArr = new a0[Math.max(a0VarArr.length, (i >> 1) + i)];
            System.arraycopy((a0[]) this.c, 0, a0VarArr, 0, this.b);
            this.c = a0VarArr;
            this.a = false;
        }
        a0VarArr[this.b] = a0Var;
        this.b = i;
    }

    public a0 e(int i) {
        if (i < this.b) {
            return ((a0[]) this.c)[i];
        }
        throw new ArrayIndexOutOfBoundsException(i + " >= " + this.b);
    }

    public b f() {
        b cVar;
        Object obj;
        qc qcVar = (qc) this.c;
        byte B = qcVar.B();
        if (B == 1) {
            return i(true);
        }
        if (B == 0) {
            return i(false);
        }
        if (B != 6) {
            if (B == 8) {
                return g();
            }
            qc.t(qcVar, "Cannot read Json element because of unexpected ".concat(zrf.f(B)), 0, null, 6);
            throw null;
        }
        int i = this.b + 1;
        this.b = i;
        if (i == 200) {
            xo6 xo6Var = new xo6(this, null);
            mr3 mr3Var = new mr3();
            mr3Var.a = xo6Var;
            mr3Var.b = mr3Var;
            zh3 zh3Var = fxe.a;
            mr3Var.c = zh3Var;
            while (true) {
                obj = mr3Var.c;
                jf3 jf3Var = mr3Var.b;
                if (jf3Var == null) {
                    break;
                }
                if (rg6.d(zh3Var, obj)) {
                    try {
                        xo6 xo6Var2 = mr3Var.a;
                        gfc.d(3, xo6Var2);
                        xo6 xo6Var3 = new xo6(xo6Var2.d, jf3Var);
                        xo6Var3.c = mr3Var;
                        Object objInvokeSuspend = xo6Var3.invokeSuspend(iic.a);
                        if (objInvokeSuspend != zh3.a) {
                            jf3Var.resumeWith(objInvokeSuspend);
                        }
                    } catch (Throwable th) {
                        jf3Var.resumeWith(new ev9(th));
                    }
                } else {
                    mr3Var.c = zh3Var;
                    jf3Var.resumeWith(obj);
                }
            }
            mwc.g(obj);
            cVar = (b) obj;
        } else {
            byte bI = qcVar.i((byte) 6);
            if (qcVar.B() == 4) {
                qc.t(qcVar, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (qcVar.d()) {
                String strN = this.a ? qcVar.n() : qcVar.m();
                qcVar.i((byte) 5);
                linkedHashMap.put(strN, f());
                bI = qcVar.h();
                if (bI != 4) {
                    if (bI == 7) {
                        break;
                    }
                    qc.t(qcVar, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bI == 6) {
                qcVar.i((byte) 7);
            } else if (bI == 4) {
                e0f.f(qcVar, "object");
                throw null;
            }
            cVar = new c(linkedHashMap);
        }
        this.b--;
        return cVar;
    }

    public a g() {
        qc qcVar = (qc) this.c;
        byte bH = qcVar.h();
        if (qcVar.B() == 4) {
            qc.t(qcVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (qcVar.d()) {
            arrayList.add(f());
            bH = qcVar.h();
            if (bH != 4) {
                boolean z = bH == 9;
                int i = qcVar.b;
                if (!z) {
                    qc.t(qcVar, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bH == 8) {
            qcVar.i((byte) 9);
        } else if (bH == 4) {
            e0f.f(qcVar, "array");
            throw null;
        }
        return new a(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object h(mr3 mr3Var, rp0 rp0Var) {
        yo6 yo6Var;
        LinkedHashMap linkedHashMap;
        mr3 mr3Var2;
        byte bH;
        b0 b0Var;
        qc qcVar;
        qc qcVar2 = (qc) this.c;
        if (rp0Var instanceof yo6) {
            yo6Var = (yo6) rp0Var;
            int i = yo6Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                yo6Var.X = i - Integer.MIN_VALUE;
            } else {
                yo6Var = new yo6(this, rp0Var);
            }
        } else {
            yo6Var = new yo6(this, rp0Var);
        }
        Object obj = yo6Var.f;
        int i2 = yo6Var.X;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = yo6Var.e;
            String str = yo6Var.d;
            linkedHashMap = yo6Var.c;
            b0Var = yo6Var.b;
            mr3Var2 = yo6Var.a;
            mwc.g(obj);
            linkedHashMap.put(str, (b) obj);
            bH = ((qc) b0Var.c).h();
            if (bH == 4) {
                i3 = i4;
                this = b0Var;
            } else if (bH != 7) {
                qc.t((qc) b0Var.c, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            qcVar = (qc) b0Var.c;
            if (bH == 6) {
                qcVar.i((byte) 7);
            } else if (bH == 4) {
                e0f.f(qcVar, "object");
                throw null;
            }
            return new c(linkedHashMap);
        }
        mwc.g(obj);
        byte bI = qcVar2.i((byte) 6);
        if (qcVar2.B() == 4) {
            qc.t(qcVar2, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        mr3Var2 = mr3Var;
        bH = bI;
        qc qcVar3 = (qc) this.c;
        if (!qcVar3.d()) {
            b0Var = this;
            qcVar = (qc) b0Var.c;
            if (bH == 6) {
                qcVar.i((byte) 7);
            } else if (bH == 4) {
                e0f.f(qcVar, "object");
                throw null;
            }
            return new c(linkedHashMap);
        }
        String strN = this.a ? qcVar3.n() : qcVar3.m();
        qcVar3.i((byte) 5);
        yo6Var.a = mr3Var2;
        yo6Var.b = this;
        yo6Var.c = linkedHashMap;
        yo6Var.d = strN;
        yo6Var.e = i3;
        yo6Var.X = 1;
        mr3Var2.getClass();
        mr3Var2.b = yo6Var;
        return zh3.a;
    }

    public d i(boolean z) {
        qc qcVar = (qc) this.c;
        String strN = (this.a || !z) ? qcVar.n() : qcVar.m();
        return (z || !rg6.d(strN, "null")) ? new bo6(strN, z, null) : JsonNull.INSTANCE;
    }

    public a0[] j() {
        int i = this.b;
        if (i == 0) {
            return d;
        }
        a0[] a0VarArr = (a0[]) this.c;
        if (a0VarArr.length == i) {
            this.a = true;
            return a0VarArr;
        }
        a0[] a0VarArr2 = new a0[i];
        System.arraycopy(a0VarArr, 0, a0VarArr2, 0, i);
        return a0VarArr2;
    }

    public boolean k() {
        return this.b < ((List) this.c).size();
    }

    public void l(Object obj) {
        obj.getClass();
        o(this.b + 1);
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        this.b = i + 1;
        objArr[i] = obj;
    }

    public boolean m() {
        if (!k()) {
            return false;
        }
        this.b++;
        return k();
    }

    public SocketAddress n() {
        if (k()) {
            return ((ode) ((List) this.c).get(this.b)).b;
        }
        oq3.j("Index is past the end of the address group list");
        return null;
    }

    public void o(int i) {
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        if (length >= i) {
            if (this.a) {
                this.c = (Object[]) objArr.clone();
                this.a = false;
                return;
            }
            return;
        }
        int i2 = length + (length >> 1) + 1;
        if (i2 < i) {
            int iHighestOneBit = Integer.highestOneBit(i - 1);
            i2 = iHighestOneBit + iHighestOneBit;
        }
        if (i2 < 0) {
            i2 = Integer.MAX_VALUE;
        }
        this.c = Arrays.copyOf(objArr, i2);
        this.a = false;
    }

    public ume p() {
        this.a = true;
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        wge wgeVar = oie.b;
        return i == 0 ? ume.e : new ume(i, objArr);
    }

    public void q(List list) {
        List listS;
        crf.l(list, "newGroups");
        if (this.a) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = null;
            for (int i = 0; i < list.size(); i++) {
                a3e a3eVar = (a3e) list.get(i);
                int i2 = 0;
                while (true) {
                    List list2 = a3eVar.a;
                    r1e r1eVar = a3eVar.b;
                    if (i2 < list2.size()) {
                        SocketAddress socketAddress = (SocketAddress) a3eVar.a.get(i2);
                        if ((socketAddress instanceof InetSocketAddress) && (((InetSocketAddress) socketAddress).getAddress() instanceof Inet4Address)) {
                            if (bool == null) {
                                bool = Boolean.FALSE;
                            }
                            arrayList.add(new ode(r1eVar, socketAddress));
                        } else {
                            if (bool == null) {
                                bool = Boolean.TRUE;
                            }
                            arrayList2.add(new ode(r1eVar, socketAddress));
                        }
                        i2++;
                    }
                }
            }
            listS = (bool == null || !bool.booleanValue()) ? s(arrayList, arrayList2) : s(arrayList2, arrayList);
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < list.size(); i3++) {
                a3e a3eVar2 = (a3e) list.get(i3);
                for (int i4 = 0; i4 < a3eVar2.a.size(); i4++) {
                    arrayList3.add(new ode(a3eVar2.b, (SocketAddress) a3eVar2.a.get(i4)));
                }
            }
            listS = arrayList3;
        }
        this.c = listS;
        this.b = 0;
    }

    public boolean r(SocketAddress socketAddress) {
        crf.l(socketAddress, "needle");
        for (int i = 0; i < ((List) this.c).size(); i++) {
            if (((ode) ((List) this.c).get(i)).b.equals(socketAddress)) {
                this.b = i;
                return true;
            }
        }
        return false;
    }

    public b0(int i) {
        if (i < 0) {
            oq3.n("'initialCapacity' must not be negative");
            throw null;
        }
        this.c = i == 0 ? d : new a0[i];
        this.b = 0;
        this.a = false;
    }

    public b0(MessageDigest messageDigest, int i) {
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        this.c = messageDigest;
        this.b = i;
    }
}
