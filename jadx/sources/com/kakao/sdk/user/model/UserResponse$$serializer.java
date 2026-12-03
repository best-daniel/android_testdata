package com.kakao.sdk.user.model;

import defpackage.cx0;
import defpackage.g8a;
import defpackage.gl7;
import defpackage.if3;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.lob;
import defpackage.tcf;
import defpackage.wl5;
import defpackage.x24;
import defpackage.yo9;
import defpackage.zye;
import java.util.Date;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@x24
public final class UserResponse$$serializer implements kd5 {
    public static final UserResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        UserResponse$$serializer userResponse$$serializer = new UserResponse$$serializer();
        INSTANCE = userResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.user.model.UserResponse", userResponse$$serializer, 8);
        pluginGeneratedSerialDescriptor.k("id", false);
        pluginGeneratedSerialDescriptor.k("properties", false);
        pluginGeneratedSerialDescriptor.k("kakao_account", false);
        pluginGeneratedSerialDescriptor.k("group_user_token", false);
        pluginGeneratedSerialDescriptor.k("connected_at", false);
        pluginGeneratedSerialDescriptor.k("synched_at", false);
        pluginGeneratedSerialDescriptor.k("has_signed_up", false);
        pluginGeneratedSerialDescriptor.k("for_partner", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerG = zye.g(gl7.a);
        lob lobVar = lob.a;
        return new KSerializer[]{kSerializerG, zye.g(new wl5(lobVar, lobVar, 1)), zye.g(Account$$serializer.INSTANCE), zye.g(lobVar), zye.g(new if3(yo9.a(Date.class), new KSerializer[0])), zye.g(new if3(yo9.a(Date.class), new KSerializer[0])), zye.g(cx0.a), zye.g(ForPartner$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        Object obj = null;
        int i = 0;
        Object objX = null;
        Object objX2 = null;
        Object objX3 = null;
        Object objX4 = null;
        Object objX5 = null;
        Object objX6 = null;
        Object objX7 = null;
        Object objX8 = null;
        boolean z = true;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            switch (iW) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    objX = k53VarC.x(pluginGeneratedSerialDescriptor, 0, gl7.a, objX);
                    i |= 1;
                    break;
                case 1:
                    lob lobVar = lob.a;
                    objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 1, new wl5(lobVar, lobVar, 1), objX2);
                    i |= 2;
                    break;
                case 2:
                    objX3 = k53VarC.x(pluginGeneratedSerialDescriptor, 2, Account$$serializer.INSTANCE, objX3);
                    i |= 4;
                    break;
                case 3:
                    objX4 = k53VarC.x(pluginGeneratedSerialDescriptor, 3, lob.a, objX4);
                    i |= 8;
                    break;
                case 4:
                    objX5 = k53VarC.x(pluginGeneratedSerialDescriptor, 4, new if3(yo9.a(Date.class), new KSerializer[0]), objX5);
                    i |= 16;
                    break;
                case 5:
                    objX6 = k53VarC.x(pluginGeneratedSerialDescriptor, 5, new if3(yo9.a(Date.class), new KSerializer[0]), objX6);
                    i |= 32;
                    break;
                case 6:
                    objX7 = k53VarC.x(pluginGeneratedSerialDescriptor, 6, cx0.a, objX7);
                    i |= 64;
                    break;
                case 7:
                    objX8 = k53VarC.x(pluginGeneratedSerialDescriptor, 7, ForPartner$$serializer.INSTANCE, objX8);
                    i |= 128;
                    break;
                default:
                    g8a.e(iW);
                    return obj;
            }
            obj = null;
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new UserResponse(i, (Long) objX, (Map) objX2, (Account) objX3, (String) objX4, (Date) objX5, (Date) objX6, (Boolean) objX7, (ForPartner) objX8);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        UserResponse userResponse = (UserResponse) obj;
        userResponse.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        UserResponse.a(userResponse, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
