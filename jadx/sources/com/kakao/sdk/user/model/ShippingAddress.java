package com.kakao.sdk.user.model;

import defpackage.kva;
import defpackage.l53;
import defpackage.lob;
import defpackage.ok7;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zpf;
import java.util.Date;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class ShippingAddress {
    public static final Companion Companion = new Companion();
    private final String baseAddress;
    private final String detailAddress;
    private final long id;
    private final boolean isDefault;
    private final String name;
    private final String receiverName;
    private final String receiverPhoneNumber1;
    private final String receiverPhoneNumber2;
    private final ShippingAddressType type;
    private final Date updatedAt;
    private final String zipCode;
    private final String zoneNumber;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return ShippingAddress$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ShippingAddress(int i, long j, String str, boolean z, Date date, ShippingAddressType shippingAddressType, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (4095 != (i & 4095)) {
            zpf.b(i, 4095, ShippingAddress$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = j;
        this.name = str;
        this.isDefault = z;
        this.updatedAt = date;
        this.type = shippingAddressType;
        this.baseAddress = str2;
        this.detailAddress = str3;
        this.receiverName = str4;
        this.receiverPhoneNumber1 = str5;
        this.receiverPhoneNumber2 = str6;
        this.zoneNumber = str7;
        this.zipCode = str8;
    }

    public static final void a(ShippingAddress shippingAddress, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.D(pluginGeneratedSerialDescriptor, 0, shippingAddress.id);
        lob lobVar = lob.a;
        l53Var.r(pluginGeneratedSerialDescriptor, 1, lobVar, shippingAddress.name);
        l53Var.p(pluginGeneratedSerialDescriptor, 2, shippingAddress.isDefault);
        l53Var.r(pluginGeneratedSerialDescriptor, 3, new ok7(), shippingAddress.updatedAt);
        l53Var.r(pluginGeneratedSerialDescriptor, 4, ShippingAddressTypeSerializer.INSTANCE, shippingAddress.type);
        l53Var.r(pluginGeneratedSerialDescriptor, 5, lobVar, shippingAddress.baseAddress);
        l53Var.r(pluginGeneratedSerialDescriptor, 6, lobVar, shippingAddress.detailAddress);
        l53Var.r(pluginGeneratedSerialDescriptor, 7, lobVar, shippingAddress.receiverName);
        l53Var.r(pluginGeneratedSerialDescriptor, 8, lobVar, shippingAddress.receiverPhoneNumber1);
        l53Var.r(pluginGeneratedSerialDescriptor, 9, lobVar, shippingAddress.receiverPhoneNumber2);
        l53Var.r(pluginGeneratedSerialDescriptor, 10, lobVar, shippingAddress.zoneNumber);
        l53Var.r(pluginGeneratedSerialDescriptor, 11, lobVar, shippingAddress.zipCode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShippingAddress)) {
            return false;
        }
        ShippingAddress shippingAddress = (ShippingAddress) obj;
        return this.id == shippingAddress.id && rg6.d(this.name, shippingAddress.name) && this.isDefault == shippingAddress.isDefault && rg6.d(this.updatedAt, shippingAddress.updatedAt) && this.type == shippingAddress.type && rg6.d(this.baseAddress, shippingAddress.baseAddress) && rg6.d(this.detailAddress, shippingAddress.detailAddress) && rg6.d(this.receiverName, shippingAddress.receiverName) && rg6.d(this.receiverPhoneNumber1, shippingAddress.receiverPhoneNumber1) && rg6.d(this.receiverPhoneNumber2, shippingAddress.receiverPhoneNumber2) && rg6.d(this.zoneNumber, shippingAddress.zoneNumber) && rg6.d(this.zipCode, shippingAddress.zipCode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.isDefault;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode2 + r1) * 31;
        Date date = this.updatedAt;
        int iHashCode3 = (i + (date == null ? 0 : date.hashCode())) * 31;
        ShippingAddressType shippingAddressType = this.type;
        int iHashCode4 = (iHashCode3 + (shippingAddressType == null ? 0 : shippingAddressType.hashCode())) * 31;
        String str2 = this.baseAddress;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.detailAddress;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.receiverName;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.receiverPhoneNumber1;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.receiverPhoneNumber2;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.zoneNumber;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.zipCode;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        long j = this.id;
        String str = this.name;
        boolean z = this.isDefault;
        Date date = this.updatedAt;
        ShippingAddressType shippingAddressType = this.type;
        String str2 = this.baseAddress;
        String str3 = this.detailAddress;
        String str4 = this.receiverName;
        String str5 = this.receiverPhoneNumber1;
        String str6 = this.receiverPhoneNumber2;
        String str7 = this.zoneNumber;
        String str8 = this.zipCode;
        StringBuilder sb = new StringBuilder("ShippingAddress(id=");
        sb.append(j);
        sb.append(", name=");
        sb.append(str);
        sb.append(", isDefault=");
        sb.append(z);
        sb.append(", updatedAt=");
        sb.append(date);
        sb.append(", type=");
        sb.append(shippingAddressType);
        sb.append(", baseAddress=");
        sb.append(str2);
        qq6.o(sb, ", detailAddress=", str3, ", receiverName=", str4);
        qq6.o(sb, ", receiverPhoneNumber1=", str5, ", receiverPhoneNumber2=", str6);
        qq6.o(sb, ", zoneNumber=", str7, ", zipCode=", str8);
        sb.append(")");
        return sb.toString();
    }
}
