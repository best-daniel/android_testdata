package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cx2 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ita b;
    public final /* synthetic */ z23 c;

    public /* synthetic */ cx2(z23 z23Var, ita itaVar) {
        this.a = 2;
        this.c = z23Var;
        this.b = itaVar;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0168  */
    /* JADX WARN: Multi-variable type inference failed */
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
        isa isaVar;
        x48 x48VarC;
        isa isaVar2;
        x48 x48VarC2;
        boolean z;
        int i = this.a;
        iic iicVar = iic.a;
        ita itaVar = this.b;
        z23 z23Var = this.c;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                cdf.a(itaVar, z23Var, (Composer) obj, bc3.h(49));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ujf.a(itaVar, z23Var, (Composer) obj, bc3.h(49));
                break;
            default:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i2 = 1;
                int i3 = 0;
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    z23Var.invoke(qc5Var, 0);
                    if (itaVar.g() && ((Boolean) ((tbb) itaVar.i).getValue()).booleanValue()) {
                        jsa jsaVarF = itaVar.f();
                        if (!(jsaVarF == null ? true : rg6.d(jsaVarF.a, jsaVarF.b))) {
                            qc5Var.e0(-1736224054);
                            jsa jsaVarF2 = itaVar.f();
                            if (jsaVarF2 == null) {
                                qc5Var.e0(2011629175);
                                qc5Var.q(false);
                                z = false;
                            } else {
                                qc5Var.e0(2011629176);
                                qc5Var.e0(-1736222526);
                                List listN = kv2.n(Boolean.TRUE, Boolean.FALSE);
                                int size = listN.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    boolean zBooleanValue = ((Boolean) listN.get(i4)).booleanValue();
                                    boolean zH = qc5Var.h(zBooleanValue);
                                    Object objS = qc5Var.S();
                                    Object obj3 = s43.a;
                                    if (zH || objS == obj3) {
                                        objS = new hta(zBooleanValue, itaVar);
                                        qc5Var.o0(objS);
                                    }
                                    j2c j2cVar = (j2c) objS;
                                    boolean zH2 = qc5Var.h(zBooleanValue);
                                    Object objS2 = qc5Var.S();
                                    if (zH2 || objS2 == obj3) {
                                        objS2 = zBooleanValue ? new nsa(itaVar, i3) : new nsa(itaVar, i2);
                                        qc5Var.o0(objS2);
                                    }
                                    ma5 ma5Var = (ma5) objS2;
                                    eu9 eu9Var = zBooleanValue ? jsaVarF2.a.a : jsaVarF2.b.a;
                                    float fL = 0.0f;
                                    if (zBooleanValue) {
                                        jsa jsaVarF3 = itaVar.f();
                                        if (jsaVarF3 != null && (x48VarC2 = itaVar.c((isaVar2 = jsaVarF3.a))) != null) {
                                            int i5 = isaVar2.b;
                                            f5c f5cVar = (f5c) x48VarC2.c.invoke();
                                            if (f5cVar != null) {
                                                fL = u9f.l(f5cVar, i5);
                                            }
                                        }
                                    } else {
                                        jsa jsaVarF4 = itaVar.f();
                                        if (jsaVarF4 != null && (x48VarC = itaVar.c((isaVar = jsaVarF4.b))) != null) {
                                            int i6 = isaVar.b;
                                            f5c f5cVar2 = (f5c) x48VarC.c.invoke();
                                            if (f5cVar2 != null) {
                                                fL = u9f.l(f5cVar2, i6);
                                            }
                                        }
                                    }
                                    eu9 eu9Var2 = eu9Var;
                                    float f = fL;
                                    rsa rsaVar = new rsa(ma5Var);
                                    boolean z2 = jsaVarF2.c;
                                    boolean zI = qc5Var.i(j2cVar);
                                    Object objS3 = qc5Var.S();
                                    if (zI || objS3 == obj3) {
                                        objS3 = new qsa(j2cVar, 0);
                                        qc5Var.o0(objS3);
                                    }
                                    mwc.b(rsaVar, zBooleanValue, eu9Var2, z2, 0L, f, wtb.a(r08.b, j2cVar, (PointerInputEventHandler) objS3), qc5Var, 0);
                                    i4++;
                                    i2 = 1;
                                    i3 = 0;
                                }
                                boolean z3 = i3;
                                qc5Var.q(z3);
                                qc5Var.q(z3);
                                z = z3;
                            }
                            qc5Var.q(z);
                        } else {
                            qc5Var.e0(2013602667);
                            qc5Var.q(false);
                        }
                    } else {
                        qc5Var.e0(2013602667);
                        qc5Var.q(false);
                    }
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ cx2(ita itaVar, z23 z23Var, int i, int i2) {
        this.a = i2;
        this.b = itaVar;
        this.c = z23Var;
    }
}
