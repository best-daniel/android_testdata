package defpackage;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hj8 implements kd5 {
    public static final hj8 a;
    private static final SerialDescriptor descriptor;

    static {
        hj8 hj8Var = new hj8();
        a = hj8Var;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.wire.OnboardingFactsDto", hj8Var, 21);
        pluginGeneratedSerialDescriptor.k("region_name", true);
        pluginGeneratedSerialDescriptor.k("region_waitlist_joined", true);
        pluginGeneratedSerialDescriptor.k("region_waitlist_phone", true);
        pluginGeneratedSerialDescriptor.k("region_waitlist_place", true);
        pluginGeneratedSerialDescriptor.k("invite_waitlist_joined", true);
        pluginGeneratedSerialDescriptor.k("character_named", true);
        pluginGeneratedSerialDescriptor.k("character_name", true);
        pluginGeneratedSerialDescriptor.k("display_name", true);
        pluginGeneratedSerialDescriptor.k("bio", true);
        pluginGeneratedSerialDescriptor.k("profile_avatar_present", true);
        pluginGeneratedSerialDescriptor.k("suspension_reason", true);
        pluginGeneratedSerialDescriptor.k("birthday", true);
        pluginGeneratedSerialDescriptor.k("consented", true);
        pluginGeneratedSerialDescriptor.k("consent_marketing", true);
        pluginGeneratedSerialDescriptor.k("consent_screen_recorded", true);
        pluginGeneratedSerialDescriptor.k("location_terms_consented", true);
        pluginGeneratedSerialDescriptor.k("location_terms_withdrawn", true);
        pluginGeneratedSerialDescriptor.k("model_training_consented", true);
        pluginGeneratedSerialDescriptor.k("model_training_consent_recorded", true);
        pluginGeneratedSerialDescriptor.k("jaum_glyph", true);
        pluginGeneratedSerialDescriptor.k("name_suggestions", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        ex6[] ex6VarArr = jj8.v;
        lob lobVar = lob.a;
        cx0 cx0Var = cx0.a;
        return new KSerializer[]{lobVar, cx0Var, lobVar, lobVar, cx0Var, cx0Var, lobVar, lobVar, lobVar, cx0Var, lobVar, lobVar, cx0Var, cx0Var, cx0Var, cx0Var, cx0Var, cx0Var, cx0Var, lobVar, ex6VarArr[20].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int i;
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        ex6[] ex6VarArr = jj8.v;
        Object obj = null;
        boolean z = true;
        List list = null;
        String strU = null;
        String strU2 = null;
        String strU3 = null;
        String strU4 = null;
        String strU5 = null;
        String strU6 = null;
        String strU7 = null;
        String strU8 = null;
        String strU9 = null;
        int i2 = 0;
        boolean zS = false;
        boolean zS2 = false;
        boolean zS3 = false;
        boolean zS4 = false;
        boolean zS5 = false;
        boolean zS6 = false;
        boolean zS7 = false;
        boolean zS8 = false;
        boolean zS9 = false;
        boolean zS10 = false;
        boolean zS11 = false;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            switch (iW) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strU = k53VarC.u(serialDescriptor, 0);
                    i2 |= 1;
                    obj = null;
                    break;
                case 1:
                    zS = k53VarC.s(serialDescriptor, 1);
                    i2 |= 2;
                    obj = null;
                    break;
                case 2:
                    strU2 = k53VarC.u(serialDescriptor, 2);
                    i2 |= 4;
                    obj = null;
                    break;
                case 3:
                    strU3 = k53VarC.u(serialDescriptor, 3);
                    i2 |= 8;
                    obj = null;
                    break;
                case 4:
                    zS2 = k53VarC.s(serialDescriptor, 4);
                    i2 |= 16;
                    obj = null;
                    break;
                case 5:
                    zS3 = k53VarC.s(serialDescriptor, 5);
                    i2 |= 32;
                    obj = null;
                    break;
                case 6:
                    strU4 = k53VarC.u(serialDescriptor, 6);
                    i2 |= 64;
                    obj = null;
                    break;
                case 7:
                    strU5 = k53VarC.u(serialDescriptor, 7);
                    i2 |= 128;
                    obj = null;
                    break;
                case 8:
                    strU6 = k53VarC.u(serialDescriptor, 8);
                    i2 |= 256;
                    obj = null;
                    break;
                case 9:
                    zS4 = k53VarC.s(serialDescriptor, 9);
                    i2 |= 512;
                    obj = null;
                    break;
                case 10:
                    strU7 = k53VarC.u(serialDescriptor, 10);
                    i2 |= 1024;
                    obj = null;
                    break;
                case 11:
                    strU8 = k53VarC.u(serialDescriptor, 11);
                    i2 |= 2048;
                    obj = null;
                    break;
                case 12:
                    zS5 = k53VarC.s(serialDescriptor, 12);
                    i2 |= 4096;
                    obj = null;
                    break;
                case 13:
                    zS6 = k53VarC.s(serialDescriptor, 13);
                    i2 |= 8192;
                    obj = null;
                    break;
                case 14:
                    zS7 = k53VarC.s(serialDescriptor, 14);
                    i2 |= 16384;
                    obj = null;
                    break;
                case 15:
                    zS8 = k53VarC.s(serialDescriptor, 15);
                    i = 32768;
                    i2 |= i;
                    obj = null;
                    break;
                case 16:
                    zS9 = k53VarC.s(serialDescriptor, 16);
                    i = 65536;
                    i2 |= i;
                    obj = null;
                    break;
                case 17:
                    zS10 = k53VarC.s(serialDescriptor, 17);
                    i = 131072;
                    i2 |= i;
                    obj = null;
                    break;
                case 18:
                    zS11 = k53VarC.s(serialDescriptor, 18);
                    i = 262144;
                    i2 |= i;
                    obj = null;
                    break;
                case 19:
                    strU9 = k53VarC.u(serialDescriptor, 19);
                    i = 524288;
                    i2 |= i;
                    obj = null;
                    break;
                case 20:
                    list = (List) k53VarC.A(serialDescriptor, 20, (KSerializer) ex6VarArr[20].getValue(), list);
                    i = 1048576;
                    i2 |= i;
                    obj = null;
                    break;
                default:
                    g8a.e(iW);
                    return obj;
            }
        }
        k53VarC.b(serialDescriptor);
        return new jj8(i2, strU, zS, strU2, strU3, zS2, zS3, strU4, strU5, strU6, zS4, strU7, strU8, zS5, zS6, zS7, zS8, zS9, zS10, zS11, strU9, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019f  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a2  */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        String str;
        List list;
        jj8 jj8Var = (jj8) obj;
        jj8Var.getClass();
        List list2 = jj8Var.u;
        String str2 = jj8Var.t;
        boolean z = jj8Var.s;
        boolean z2 = jj8Var.r;
        boolean z3 = jj8Var.q;
        boolean z4 = jj8Var.p;
        boolean z5 = jj8Var.o;
        boolean z6 = jj8Var.n;
        boolean z7 = jj8Var.m;
        String str3 = jj8Var.l;
        String str4 = jj8Var.k;
        boolean z8 = jj8Var.j;
        String str5 = jj8Var.i;
        String str6 = jj8Var.h;
        String str7 = jj8Var.g;
        boolean z9 = jj8Var.f;
        boolean z10 = jj8Var.e;
        String str8 = jj8Var.d;
        String str9 = jj8Var.c;
        boolean z11 = jj8Var.b;
        String str10 = jj8Var.a;
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        ex6[] ex6VarArr = jj8.v;
        if (l53VarC.E(serialDescriptor) || !rg6.d(str10, "")) {
            l53VarC.q(serialDescriptor, 0, str10);
        }
        if (l53VarC.E(serialDescriptor) || z11) {
            l53VarC.p(serialDescriptor, 1, z11);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(str9, "")) {
            l53VarC.q(serialDescriptor, 2, str9);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(str8, "")) {
            l53VarC.q(serialDescriptor, 3, str8);
        }
        if (l53VarC.E(serialDescriptor) || z10) {
            l53VarC.p(serialDescriptor, 4, z10);
        }
        if (l53VarC.E(serialDescriptor) || z9) {
            l53VarC.p(serialDescriptor, 5, z9);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(str7, "")) {
            l53VarC.q(serialDescriptor, 6, str7);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(str6, "")) {
            l53VarC.q(serialDescriptor, 7, str6);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(str5, "")) {
            l53VarC.q(serialDescriptor, 8, str5);
        }
        if (l53VarC.E(serialDescriptor) || z8) {
            l53VarC.p(serialDescriptor, 9, z8);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(str4, "")) {
            l53VarC.q(serialDescriptor, 10, str4);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(str3, "")) {
            l53VarC.q(serialDescriptor, 11, str3);
        }
        if (l53VarC.E(serialDescriptor) || z7 != 0) {
            l53VarC.p(serialDescriptor, 12, z7);
        }
        if (l53VarC.E(serialDescriptor) || z6) {
            l53VarC.p(serialDescriptor, 13, z6);
        }
        if (l53VarC.E(serialDescriptor) || z5) {
            l53VarC.p(serialDescriptor, 14, z5);
        }
        if (l53VarC.E(serialDescriptor) || z4) {
            l53VarC.p(serialDescriptor, 15, z4);
        }
        if (l53VarC.E(serialDescriptor) || z3) {
            l53VarC.p(serialDescriptor, 16, z3);
        }
        if (l53VarC.E(serialDescriptor) || z2) {
            l53VarC.p(serialDescriptor, 17, z2);
        }
        if (l53VarC.E(serialDescriptor) || z) {
            l53VarC.p(serialDescriptor, 18, z);
        }
        if (!l53VarC.E(serialDescriptor)) {
            str = str2;
            if (!rg6.d(str, "")) {
            }
            if (l53VarC.E(serialDescriptor)) {
                if (!rg6.d(list, bn4.a)) {
                }
                list = list2;
                l53VarC.b(serialDescriptor);
            }
            list = list2;
            list = list2;
            l53VarC.h(serialDescriptor, 20, (KSerializer) ex6VarArr[20].getValue(), list);
            list = list2;
            l53VarC.b(serialDescriptor);
        }
        str = str2;
        l53VarC.q(serialDescriptor, 19, str);
        if (l53VarC.E(serialDescriptor)) {
            if (!rg6.d(list, bn4.a)) {
            }
            list = list2;
            l53VarC.b(serialDescriptor);
        }
        list = list2;
        list = list2;
        l53VarC.h(serialDescriptor, 20, (KSerializer) ex6VarArr[20].getValue(), list);
        list = list2;
        l53VarC.b(serialDescriptor);
    }
}
