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
public final class User {
    public static final Companion Companion = new Companion();
    private final Date connectedAt;
    private final String groupUserToken;
    private final Boolean hasSignedUp;
    private final Long id;
    private final Account kakaoAccount;
    private final Map<String, String> properties;
    private final Date synchedAt;
    private final String uuid;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return User$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ User(int i, Long l, Map map, Account account, String str, Date date, Date date2, Boolean bool, String str2) {
        if (255 != (i & 255)) {
            zpf.b(i, 255, User$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = l;
        this.properties = map;
        this.kakaoAccount = account;
        this.groupUserToken = str;
        this.connectedAt = date;
        this.synchedAt = date2;
        this.hasSignedUp = bool;
        this.uuid = str2;
    }

    public static final void a(User user, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.r(pluginGeneratedSerialDescriptor, 0, gl7.a, user.id);
        lob lobVar = lob.a;
        l53Var.r(pluginGeneratedSerialDescriptor, 1, new wl5(lobVar, lobVar, 1), user.properties);
        l53Var.r(pluginGeneratedSerialDescriptor, 2, Account$$serializer.INSTANCE, user.kakaoAccount);
        l53Var.r(pluginGeneratedSerialDescriptor, 3, lobVar, user.groupUserToken);
        l53Var.r(pluginGeneratedSerialDescriptor, 4, new if3(yo9.a(Date.class), new KSerializer[0]), user.connectedAt);
        l53Var.r(pluginGeneratedSerialDescriptor, 5, new if3(yo9.a(Date.class), new KSerializer[0]), user.synchedAt);
        l53Var.r(pluginGeneratedSerialDescriptor, 6, cx0.a, user.hasSignedUp);
        l53Var.r(pluginGeneratedSerialDescriptor, 7, lobVar, user.uuid);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof User)) {
            return false;
        }
        User user = (User) obj;
        return rg6.d(this.id, user.id) && rg6.d(this.properties, user.properties) && rg6.d(this.kakaoAccount, user.kakaoAccount) && rg6.d(this.groupUserToken, user.groupUserToken) && rg6.d(this.connectedAt, user.connectedAt) && rg6.d(this.synchedAt, user.synchedAt) && rg6.d(this.hasSignedUp, user.hasSignedUp) && rg6.d(this.uuid, user.uuid);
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
        String str2 = this.uuid;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "User(id=" + this.id + ", properties=" + this.properties + ", kakaoAccount=" + this.kakaoAccount + ", groupUserToken=" + this.groupUserToken + ", connectedAt=" + this.connectedAt + ", synchedAt=" + this.synchedAt + ", hasSignedUp=" + this.hasSignedUp + ", uuid=" + this.uuid + ")";
    }
}
