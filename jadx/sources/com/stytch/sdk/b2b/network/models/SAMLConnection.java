package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SAMLConnection implements Parcelable {
    private final String acsUrl;
    private final Map<String, String> attributeMapping;
    private final String audienceUri;
    private final String connectionId;
    private final String displayName;
    private final String idpEntityId;
    private final String idpSSOUrl;
    private final String organizationId;
    private final List<ConnectionRoleAssignment> samlConnectionImplicitRoleAssignments;
    private final List<GroupRoleAssignment> samlGroupImplicitRoleAssignments;
    private final List<X509Certificate> signingCertificate;
    private final String status;
    private final List<X509Certificate> verificationCertificates;
    public static final Parcelable.Creator<SAMLConnection> CREATOR = new Creator();
    public static final int $stable = 8;

    public SAMLConnection(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, String str3, @zm6(name = "attribute_mapping") Map<String, String> map, @zm6(name = "idp_entity_id") String str4, @zm6(name = "display_name") String str5, @zm6(name = "idp_sso_url") String str6, @zm6(name = "acs_url") String str7, @zm6(name = "audience_uri") String str8, @zm6(name = "signing_certificates") List<X509Certificate> list, @zm6(name = "verification_certificates") List<X509Certificate> list2, @zm6(name = "saml_connection_implicit_role_assignments") List<ConnectionRoleAssignment> list3, @zm6(name = "saml_group_implicit_role_assignments") List<GroupRoleAssignment> list4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        map.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        this.organizationId = str;
        this.connectionId = str2;
        this.status = str3;
        this.attributeMapping = map;
        this.idpEntityId = str4;
        this.displayName = str5;
        this.idpSSOUrl = str6;
        this.acsUrl = str7;
        this.audienceUri = str8;
        this.signingCertificate = list;
        this.verificationCertificates = list2;
        this.samlConnectionImplicitRoleAssignments = list3;
        this.samlGroupImplicitRoleAssignments = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SAMLConnection copy$default(SAMLConnection sAMLConnection, String str, String str2, String str3, Map map, String str4, String str5, String str6, String str7, String str8, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sAMLConnection.organizationId;
        }
        return sAMLConnection.copy(str, (i & 2) != 0 ? sAMLConnection.connectionId : str2, (i & 4) != 0 ? sAMLConnection.status : str3, (i & 8) != 0 ? sAMLConnection.attributeMapping : map, (i & 16) != 0 ? sAMLConnection.idpEntityId : str4, (i & 32) != 0 ? sAMLConnection.displayName : str5, (i & 64) != 0 ? sAMLConnection.idpSSOUrl : str6, (i & 128) != 0 ? sAMLConnection.acsUrl : str7, (i & 256) != 0 ? sAMLConnection.audienceUri : str8, (i & 512) != 0 ? sAMLConnection.signingCertificate : list, (i & 1024) != 0 ? sAMLConnection.verificationCertificates : list2, (i & 2048) != 0 ? sAMLConnection.samlConnectionImplicitRoleAssignments : list3, (i & 4096) != 0 ? sAMLConnection.samlGroupImplicitRoleAssignments : list4);
    }

    public final String component1() {
        return this.organizationId;
    }

    public final List<X509Certificate> component10() {
        return this.signingCertificate;
    }

    public final List<X509Certificate> component11() {
        return this.verificationCertificates;
    }

    public final List<ConnectionRoleAssignment> component12() {
        return this.samlConnectionImplicitRoleAssignments;
    }

    public final List<GroupRoleAssignment> component13() {
        return this.samlGroupImplicitRoleAssignments;
    }

    public final String component2() {
        return this.connectionId;
    }

    public final String component3() {
        return this.status;
    }

    public final Map<String, String> component4() {
        return this.attributeMapping;
    }

    public final String component5() {
        return this.idpEntityId;
    }

    public final String component6() {
        return this.displayName;
    }

    public final String component7() {
        return this.idpSSOUrl;
    }

    public final String component8() {
        return this.acsUrl;
    }

    public final String component9() {
        return this.audienceUri;
    }

    public final SAMLConnection copy(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, String str3, @zm6(name = "attribute_mapping") Map<String, String> map, @zm6(name = "idp_entity_id") String str4, @zm6(name = "display_name") String str5, @zm6(name = "idp_sso_url") String str6, @zm6(name = "acs_url") String str7, @zm6(name = "audience_uri") String str8, @zm6(name = "signing_certificates") List<X509Certificate> list, @zm6(name = "verification_certificates") List<X509Certificate> list2, @zm6(name = "saml_connection_implicit_role_assignments") List<ConnectionRoleAssignment> list3, @zm6(name = "saml_group_implicit_role_assignments") List<GroupRoleAssignment> list4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        map.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        return new SAMLConnection(str, str2, str3, map, str4, str5, str6, str7, str8, list, list2, list3, list4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SAMLConnection)) {
            return false;
        }
        SAMLConnection sAMLConnection = (SAMLConnection) obj;
        return rg6.d(this.organizationId, sAMLConnection.organizationId) && rg6.d(this.connectionId, sAMLConnection.connectionId) && rg6.d(this.status, sAMLConnection.status) && rg6.d(this.attributeMapping, sAMLConnection.attributeMapping) && rg6.d(this.idpEntityId, sAMLConnection.idpEntityId) && rg6.d(this.displayName, sAMLConnection.displayName) && rg6.d(this.idpSSOUrl, sAMLConnection.idpSSOUrl) && rg6.d(this.acsUrl, sAMLConnection.acsUrl) && rg6.d(this.audienceUri, sAMLConnection.audienceUri) && rg6.d(this.signingCertificate, sAMLConnection.signingCertificate) && rg6.d(this.verificationCertificates, sAMLConnection.verificationCertificates) && rg6.d(this.samlConnectionImplicitRoleAssignments, sAMLConnection.samlConnectionImplicitRoleAssignments) && rg6.d(this.samlGroupImplicitRoleAssignments, sAMLConnection.samlGroupImplicitRoleAssignments);
    }

    public final String getAcsUrl() {
        return this.acsUrl;
    }

    public final Map<String, String> getAttributeMapping() {
        return this.attributeMapping;
    }

    public final String getAudienceUri() {
        return this.audienceUri;
    }

    public final String getConnectionId() {
        return this.connectionId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getIdpEntityId() {
        return this.idpEntityId;
    }

    public final String getIdpSSOUrl() {
        return this.idpSSOUrl;
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    public final List<ConnectionRoleAssignment> getSamlConnectionImplicitRoleAssignments() {
        return this.samlConnectionImplicitRoleAssignments;
    }

    public final List<GroupRoleAssignment> getSamlGroupImplicitRoleAssignments() {
        return this.samlGroupImplicitRoleAssignments;
    }

    public final List<X509Certificate> getSigningCertificate() {
        return this.signingCertificate;
    }

    public final String getStatus() {
        return this.status;
    }

    public final List<X509Certificate> getVerificationCertificates() {
        return this.verificationCertificates;
    }

    public int hashCode() {
        return this.samlGroupImplicitRoleAssignments.hashCode() + ch0.b(ch0.b(ch0.b(ksb.h(ksb.h(ksb.h(ksb.h(ksb.h(ksb.j(this.attributeMapping, ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.connectionId), 31, this.status), 31), 31, this.idpEntityId), 31, this.displayName), 31, this.idpSSOUrl), 31, this.acsUrl), 31, this.audienceUri), 31, this.signingCertificate), 31, this.verificationCertificates), 31, this.samlConnectionImplicitRoleAssignments);
    }

    public String toString() {
        String str = this.organizationId;
        String str2 = this.connectionId;
        String str3 = this.status;
        Map<String, String> map = this.attributeMapping;
        String str4 = this.idpEntityId;
        String str5 = this.displayName;
        String str6 = this.idpSSOUrl;
        String str7 = this.acsUrl;
        String str8 = this.audienceUri;
        List<X509Certificate> list = this.signingCertificate;
        List<X509Certificate> list2 = this.verificationCertificates;
        List<ConnectionRoleAssignment> list3 = this.samlConnectionImplicitRoleAssignments;
        List<GroupRoleAssignment> list4 = this.samlGroupImplicitRoleAssignments;
        StringBuilder sbO = ch0.o("SAMLConnection(organizationId=", str, ", connectionId=", str2, ", status=");
        sbO.append(str3);
        sbO.append(", attributeMapping=");
        sbO.append(map);
        sbO.append(", idpEntityId=");
        qq6.o(sbO, str4, ", displayName=", str5, ", idpSSOUrl=");
        qq6.o(sbO, str6, ", acsUrl=", str7, ", audienceUri=");
        sbO.append(str8);
        sbO.append(", signingCertificate=");
        sbO.append(list);
        sbO.append(", verificationCertificates=");
        sbO.append(list2);
        sbO.append(", samlConnectionImplicitRoleAssignments=");
        sbO.append(list3);
        sbO.append(", samlGroupImplicitRoleAssignments=");
        return ih1.k(sbO, list4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.organizationId);
        parcel.writeString(this.connectionId);
        parcel.writeString(this.status);
        Map<String, String> map = this.attributeMapping;
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
        parcel.writeString(this.idpEntityId);
        parcel.writeString(this.displayName);
        parcel.writeString(this.idpSSOUrl);
        parcel.writeString(this.acsUrl);
        parcel.writeString(this.audienceUri);
        Iterator itQ = ch0.q(this.signingCertificate, parcel);
        while (itQ.hasNext()) {
            ((X509Certificate) itQ.next()).writeToParcel(parcel, i);
        }
        Iterator itQ2 = ch0.q(this.verificationCertificates, parcel);
        while (itQ2.hasNext()) {
            ((X509Certificate) itQ2.next()).writeToParcel(parcel, i);
        }
        Iterator itQ3 = ch0.q(this.samlConnectionImplicitRoleAssignments, parcel);
        while (itQ3.hasNext()) {
            ((ConnectionRoleAssignment) itQ3.next()).writeToParcel(parcel, i);
        }
        Iterator itQ4 = ch0.q(this.samlGroupImplicitRoleAssignments, parcel);
        while (itQ4.hasNext()) {
            ((GroupRoleAssignment) itQ4.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SAMLConnection> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SAMLConnection createFromParcel(Parcel parcel) {
            String str;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            int iG = 0;
            while (iG != i3) {
                iG = dwd.g(X509Certificate.CREATOR, parcel, arrayList, iG, 1);
            }
            int i4 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i4);
            int iG2 = 0;
            while (iG2 != i4) {
                iG2 = dwd.g(X509Certificate.CREATOR, parcel, arrayList2, iG2, 1);
            }
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            int iG3 = 0;
            while (true) {
                str = string;
                if (iG3 == i5) {
                    break;
                }
                iG3 = dwd.g(ConnectionRoleAssignment.CREATOR, parcel, arrayList3, iG3, 1);
                string = str;
            }
            int i6 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i6);
            int iG4 = 0;
            while (iG4 != i6) {
                iG4 = dwd.g(GroupRoleAssignment.CREATOR, parcel, arrayList4, iG4, 1);
                i6 = i6;
            }
            return new SAMLConnection(str, string2, string3, linkedHashMap, string4, string5, string6, string7, string8, arrayList, arrayList2, arrayList3, arrayList4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SAMLConnection[] newArray(int i) {
            return new SAMLConnection[i];
        }
    }
}
