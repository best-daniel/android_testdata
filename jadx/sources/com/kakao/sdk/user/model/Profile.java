package com.kakao.sdk.user.model;

import defpackage.ch0;
import defpackage.cx0;
import defpackage.kva;
import defpackage.l53;
import defpackage.lob;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class Profile {
    public static final Companion Companion = new Companion();
    private final Boolean isDefaultImage;
    private final String nickname;
    private final String profileImageUrl;
    private final String thumbnailImageUrl;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return Profile$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Profile(int i, String str, String str2, String str3, Boolean bool) {
        if (15 != (i & 15)) {
            zpf.b(i, 15, Profile$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.nickname = str;
        this.profileImageUrl = str2;
        this.thumbnailImageUrl = str3;
        this.isDefaultImage = bool;
    }

    public static final void a(Profile profile, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        lob lobVar = lob.a;
        l53Var.r(pluginGeneratedSerialDescriptor, 0, lobVar, profile.nickname);
        l53Var.r(pluginGeneratedSerialDescriptor, 1, lobVar, profile.profileImageUrl);
        l53Var.r(pluginGeneratedSerialDescriptor, 2, lobVar, profile.thumbnailImageUrl);
        l53Var.r(pluginGeneratedSerialDescriptor, 3, cx0.a, profile.isDefaultImage);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Profile)) {
            return false;
        }
        Profile profile = (Profile) obj;
        return rg6.d(this.nickname, profile.nickname) && rg6.d(this.profileImageUrl, profile.profileImageUrl) && rg6.d(this.thumbnailImageUrl, profile.thumbnailImageUrl) && rg6.d(this.isDefaultImage, profile.isDefaultImage);
    }

    public final int hashCode() {
        String str = this.nickname;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.profileImageUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thumbnailImageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isDefaultImage;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        String str = this.nickname;
        String str2 = this.profileImageUrl;
        String str3 = this.thumbnailImageUrl;
        Boolean bool = this.isDefaultImage;
        StringBuilder sbO = ch0.o("Profile(nickname=", str, ", profileImageUrl=", str2, ", thumbnailImageUrl=");
        sbO.append(str3);
        sbO.append(", isDefaultImage=");
        sbO.append(bool);
        sbO.append(")");
        return sbO.toString();
    }
}
