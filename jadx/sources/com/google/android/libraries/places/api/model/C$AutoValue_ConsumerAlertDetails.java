package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.qq6;

/* JADX INFO: renamed from: com.google.android.libraries.places.api.model.$AutoValue_ConsumerAlertDetails, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class C$AutoValue_ConsumerAlertDetails extends ConsumerAlertDetails {
    public final String a;
    public final String b;
    public final String c;
    public final Uri d;

    public C$AutoValue_ConsumerAlertDetails(Uri uri, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = uri;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails
    public final String a() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails
    public final Uri b() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails
    public final String c() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails
    public final String d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConsumerAlertDetails)) {
            return false;
        }
        ConsumerAlertDetails consumerAlertDetails = (ConsumerAlertDetails) obj;
        String str = this.a;
        if (str == null) {
            if (consumerAlertDetails.d() != null) {
                return false;
            }
        } else if (!str.equals(consumerAlertDetails.d())) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null) {
            if (consumerAlertDetails.c() != null) {
                return false;
            }
        } else if (!str2.equals(consumerAlertDetails.c())) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null) {
            if (consumerAlertDetails.a() != null) {
                return false;
            }
        } else if (!str3.equals(consumerAlertDetails.a())) {
            return false;
        }
        Uri uri = this.d;
        if (uri == null) {
            return consumerAlertDetails.b() == null;
        }
        return uri.equals(consumerAlertDetails.b());
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode ^ 1000003;
        String str3 = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        Uri uri = this.d;
        return iHashCode3 ^ (uri != null ? uri.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.d);
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        int length2 = String.valueOf(str2).length();
        String str3 = this.c;
        StringBuilder sb = new StringBuilder(length + 41 + length2 + 17 + String.valueOf(str3).length() + 15 + strValueOf.length() + 1);
        qq6.o(sb, "ConsumerAlertDetails{title=", str, ", description=", str2);
        qq6.o(sb, ", aboutLinkTitle=", str3, ", aboutLinkUri=", strValueOf);
        sb.append('}');
        return sb.toString();
    }
}
