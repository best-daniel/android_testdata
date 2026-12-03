package com.kakao.sdk.user.model;

import defpackage.cx0;
import defpackage.g8a;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.lob;
import defpackage.tcf;
import defpackage.x24;
import defpackage.zye;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@x24
public final class Profile$$serializer implements kd5 {
    public static final Profile$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Profile$$serializer profile$$serializer = new Profile$$serializer();
        INSTANCE = profile$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.user.model.Profile", profile$$serializer, 4);
        pluginGeneratedSerialDescriptor.k("nickname", false);
        pluginGeneratedSerialDescriptor.k("profile_image_url", false);
        pluginGeneratedSerialDescriptor.k("thumbnail_image_url", false);
        pluginGeneratedSerialDescriptor.k("is_default_image", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        return new KSerializer[]{zye.g(lobVar), zye.g(lobVar), zye.g(lobVar), zye.g(cx0.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        boolean z = true;
        int i = 0;
        Object objX = null;
        Object objX2 = null;
        Object objX3 = null;
        Object objX4 = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                objX = k53VarC.x(pluginGeneratedSerialDescriptor, 0, lob.a, objX);
                i |= 1;
            } else if (iW == 1) {
                objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 1, lob.a, objX2);
                i |= 2;
            } else if (iW == 2) {
                objX3 = k53VarC.x(pluginGeneratedSerialDescriptor, 2, lob.a, objX3);
                i |= 4;
            } else {
                if (iW != 3) {
                    g8a.e(iW);
                    return null;
                }
                objX4 = k53VarC.x(pluginGeneratedSerialDescriptor, 3, cx0.a, objX4);
                i |= 8;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new Profile(i, (String) objX, (String) objX2, (String) objX3, (Boolean) objX4);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Profile profile = (Profile) obj;
        profile.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        Profile.a(profile, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
