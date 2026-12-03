package com.kakao.sdk.user.model;

import defpackage.cx0;
import defpackage.gl7;
import defpackage.if3;
import defpackage.kva;
import defpackage.l53;
import defpackage.lob;
import defpackage.rg6;
import defpackage.wl5;
import defpackage.yo9;
import defpackage.zpf;
import java.util.Date;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class UserResponse {
    public static final Companion Companion = new Companion();
    private final Date connectedAt;
    private final ForPartner forPartner;
    private final String groupUserToken;
    private final Boolean hasSignedUp;
    private final Long id;
    private final Account kakaoAccount;
    private final Map<String, String> properties;
    private final Date synchedAt;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return UserResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserResponse(int i, Long l, Map map, Account account, String str, Date date, Date date2, Boolean bool, ForPartner forPartner) {
        if (255 != (i & 255)) {
            zpf.b(i, 255, UserResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = l;
        this.properties = map;
        this.kakaoAccount = account;
        this.groupUserToken = str;
        this.connectedAt = date;
        this.synchedAt = date2;
        this.hasSignedUp = bool;
        this.forPartner = forPartner;
    }

    public static final void a(UserResponse userResponse, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.r(pluginGeneratedSerialDescriptor, 0, gl7.a, userResponse.id);
        lob lobVar = lob.a;
        l53Var.r(pluginGeneratedSerialDescriptor, 1, new wl5(lobVar, lobVar, 1), userResponse.properties);
        l53Var.r(pluginGeneratedSerialDescriptor, 2, Account$$serializer.INSTANCE, userResponse.kakaoAccount);
        l53Var.r(pluginGeneratedSerialDescriptor, 3, lobVar, userResponse.groupUserToken);
        l53Var.r(pluginGeneratedSerialDescriptor, 4, new if3(yo9.a(Date.class), new KSerializer[0]), userResponse.connectedAt);
        l53Var.r(pluginGeneratedSerialDescriptor, 5, new if3(yo9.a(Date.class), new KSerializer[0]), userResponse.synchedAt);
        l53Var.r(pluginGeneratedSerialDescriptor, 6, cx0.a, userResponse.hasSignedUp);
        l53Var.r(pluginGeneratedSerialDescriptor, 7, ForPartner$$serializer.INSTANCE, userResponse.forPartner);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserResponse)) {
            return false;
        }
        UserResponse userResponse = (UserResponse) obj;
        return rg6.d(this.id, userResponse.id) && rg6.d(this.properties, userResponse.properties) && rg6.d(this.kakaoAccount, userResponse.kakaoAccount) && rg6.d(this.groupUserToken, userResponse.groupUserToken) && rg6.d(this.connectedAt, userResponse.connectedAt) && rg6.d(this.synchedAt, userResponse.synchedAt) && rg6.d(this.hasSignedUp, userResponse.hasSignedUp) && rg6.d(this.forPartner, userResponse.forPartner);
    }

    public final int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Map<String, String> map = this.properties;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Account account = this.kakaoAccount;
        int iHashCode3 = (iHashCode2 + (account == null ? 0 : account.hashCode())) * 31;
        String str = this.groupUserToken;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.connectedAt;
        int iHashCode5 = (iHashCode4 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.synchedAt;
        int iHashCode6 = (iHashCode5 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Boolean bool = this.hasSignedUp;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        ForPartner forPartner = this.forPartner;
        return iHashCode7 + (forPartner != null ? forPartner.hashCode() : 0);
    }

    public final String toString() {
        return "UserResponse(id=" + this.id + ", properties=" + this.properties + ", kakaoAccount=" + this.kakaoAccount + ", groupUserToken=" + this.groupUserToken + ", connectedAt=" + this.connectedAt + ", synchedAt=" + this.synchedAt + ", hasSignedUp=" + this.hasSignedUp + ", forPartner=" + this.forPartner + ")";
    }
}
