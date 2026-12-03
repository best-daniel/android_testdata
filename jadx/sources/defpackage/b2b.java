package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b2b implements kd5 {
    public static final b2b a;
    private static final SerialDescriptor descriptor;

    static {
        b2b b2bVar = new b2b();
        a = b2bVar;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.app.SessionSourceValues", b2bVar, 13);
        pluginGeneratedSerialDescriptor.k("plan", true);
        pluginGeneratedSerialDescriptor.k("plans", true);
        pluginGeneratedSerialDescriptor.k("consumables", true);
        pluginGeneratedSerialDescriptor.k("credits", true);
        pluginGeneratedSerialDescriptor.k("creditTerms", true);
        pluginGeneratedSerialDescriptor.k("energy", true);
        pluginGeneratedSerialDescriptor.k("jellyCount", true);
        pluginGeneratedSerialDescriptor.k("jellyRewards", true);
        pluginGeneratedSerialDescriptor.k("characterStatus", true);
        pluginGeneratedSerialDescriptor.k("profile", true);
        pluginGeneratedSerialDescriptor.k("character", true);
        pluginGeneratedSerialDescriptor.k("seenFlags", true);
        pluginGeneratedSerialDescriptor.k("memory", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{zye.g(z09.a), zye.g(c19.a), zye.g(jd3.a), zye.g(zj3.a), zye.g(rj3.a), zye.g(ap4.a), zye.g(kl6.a), zye.g(zl6.a), zye.g(tq1.a), zye.g(kc9.a), zye.g(wq1.a), zye.g(xqa.a), zye.g(lv7.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        zqa zqaVar = null;
        yq1 yq1Var = null;
        mc9 mc9Var = null;
        nv7 nv7Var = null;
        vq1 vq1Var = null;
        int i = 0;
        b19 b19Var = null;
        e19 e19Var = null;
        ld3 ld3Var = null;
        bk3 bk3Var = null;
        tj3 tj3Var = null;
        cp4 cp4Var = null;
        ml6 ml6Var = null;
        bm6 bm6Var = null;
        boolean z = true;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            switch (iW) {
                case -1:
                    z = false;
                    yq1Var = yq1Var;
                    zqaVar = zqaVar;
                    break;
                case 0:
                    b19Var = (b19) k53VarC.x(serialDescriptor, 0, z09.a, b19Var);
                    i |= 1;
                    yq1Var = yq1Var;
                    zqaVar = zqaVar;
                    break;
                case 1:
                    zqaVar = zqaVar;
                    e19Var = (e19) k53VarC.x(serialDescriptor, 1, c19.a, e19Var);
                    i |= 2;
                    b19Var = b19Var;
                    zqaVar = zqaVar;
                    break;
                case 2:
                    ld3Var = (ld3) k53VarC.x(serialDescriptor, 2, jd3.a, ld3Var);
                    i |= 4;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 3:
                    bk3Var = (bk3) k53VarC.x(serialDescriptor, 3, zj3.a, bk3Var);
                    i |= 8;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 4:
                    tj3Var = (tj3) k53VarC.x(serialDescriptor, 4, rj3.a, tj3Var);
                    i |= 16;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 5:
                    cp4Var = (cp4) k53VarC.x(serialDescriptor, 5, ap4.a, cp4Var);
                    i |= 32;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 6:
                    ml6Var = (ml6) k53VarC.x(serialDescriptor, 6, kl6.a, ml6Var);
                    i |= 64;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 7:
                    bm6Var = (bm6) k53VarC.x(serialDescriptor, 7, zl6.a, bm6Var);
                    i |= 128;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 8:
                    vq1Var = (vq1) k53VarC.x(serialDescriptor, 8, tq1.a, vq1Var);
                    i |= 256;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 9:
                    mc9Var = (mc9) k53VarC.x(serialDescriptor, 9, kc9.a, mc9Var);
                    i |= 512;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 10:
                    yq1Var = (yq1) k53VarC.x(serialDescriptor, 10, wq1.a, yq1Var);
                    i |= 1024;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 11:
                    zqaVar = (zqa) k53VarC.x(serialDescriptor, 11, xqa.a, zqaVar);
                    i |= 2048;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                case 12:
                    nv7Var = (nv7) k53VarC.x(serialDescriptor, 12, lv7.a, nv7Var);
                    i |= 4096;
                    b19Var = b19Var;
                    e19Var = e19Var;
                    break;
                default:
                    g8a.e(iW);
                    return null;
            }
        }
        yq1 yq1Var2 = yq1Var;
        k53VarC.b(serialDescriptor);
        return new d2b(i, b19Var, e19Var, ld3Var, bk3Var, tj3Var, cp4Var, ml6Var, bm6Var, vq1Var, mc9Var, yq1Var2, zqaVar, nv7Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        d2b d2bVar = (d2b) obj;
        d2bVar.getClass();
        nv7 nv7Var = d2bVar.m;
        zqa zqaVar = d2bVar.l;
        yq1 yq1Var = d2bVar.k;
        mc9 mc9Var = d2bVar.j;
        vq1 vq1Var = d2bVar.i;
        bm6 bm6Var = d2bVar.h;
        ml6 ml6Var = d2bVar.g;
        cp4 cp4Var = d2bVar.f;
        tj3 tj3Var = d2bVar.e;
        bk3 bk3Var = d2bVar.d;
        ld3 ld3Var = d2bVar.c;
        e19 e19Var = d2bVar.b;
        b19 b19Var = d2bVar.a;
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        if (l53VarC.E(serialDescriptor) || b19Var != null) {
            l53VarC.r(serialDescriptor, 0, z09.a, b19Var);
        }
        if (l53VarC.E(serialDescriptor) || e19Var != null) {
            l53VarC.r(serialDescriptor, 1, c19.a, e19Var);
        }
        if (l53VarC.E(serialDescriptor) || ld3Var != null) {
            l53VarC.r(serialDescriptor, 2, jd3.a, ld3Var);
        }
        if (l53VarC.E(serialDescriptor) || bk3Var != null) {
            l53VarC.r(serialDescriptor, 3, zj3.a, bk3Var);
        }
        if (l53VarC.E(serialDescriptor) || tj3Var != null) {
            l53VarC.r(serialDescriptor, 4, rj3.a, tj3Var);
        }
        if (l53VarC.E(serialDescriptor) || cp4Var != null) {
            l53VarC.r(serialDescriptor, 5, ap4.a, cp4Var);
        }
        if (l53VarC.E(serialDescriptor) || ml6Var != null) {
            l53VarC.r(serialDescriptor, 6, kl6.a, ml6Var);
        }
        if (l53VarC.E(serialDescriptor) || bm6Var != null) {
            l53VarC.r(serialDescriptor, 7, zl6.a, bm6Var);
        }
        if (l53VarC.E(serialDescriptor) || vq1Var != null) {
            l53VarC.r(serialDescriptor, 8, tq1.a, vq1Var);
        }
        if (l53VarC.E(serialDescriptor) || mc9Var != null) {
            l53VarC.r(serialDescriptor, 9, kc9.a, mc9Var);
        }
        if (l53VarC.E(serialDescriptor) || yq1Var != null) {
            l53VarC.r(serialDescriptor, 10, wq1.a, yq1Var);
        }
        if (l53VarC.E(serialDescriptor) || zqaVar != null) {
            l53VarC.r(serialDescriptor, 11, xqa.a, zqaVar);
        }
        if (l53VarC.E(serialDescriptor) || nv7Var != 0) {
            l53VarC.r(serialDescriptor, 12, lv7.a, nv7Var);
        }
        l53VarC.b(serialDescriptor);
    }
}
