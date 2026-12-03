package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;

/* JADX INFO: renamed from: com.google.android.libraries.places.api.model.$AutoValue_ConsumerAlert, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class C$AutoValue_ConsumerAlert extends ConsumerAlert {
    public final String a;
    public final ConsumerAlertDetails b;
    public final String c;

    public C$AutoValue_ConsumerAlert(String str, ConsumerAlertDetails consumerAlertDetails, String str2) {
        this.a = str;
        this.b = consumerAlertDetails;
        this.c = str2;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert
    public final ConsumerAlertDetails a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert
    public final String b() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConsumerAlert)) {
            return false;
        }
        ConsumerAlert consumerAlert = (ConsumerAlert) obj;
        String str = this.a;
        if (str == null) {
            if (consumerAlert.c() != null) {
                return false;
            }
        } else if (!str.equals(consumerAlert.c())) {
            return false;
        }
        ConsumerAlertDetails consumerAlertDetails = this.b;
        if (consumerAlertDetails == null) {
            if (consumerAlert.a() != null) {
                return false;
            }
        } else if (!consumerAlertDetails.equals(consumerAlert.a())) {
            return false;
        }
        String str2 = this.c;
        if (str2 == null) {
            return consumerAlert.b() == null;
        }
        return str2.equals(consumerAlert.b());
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        ConsumerAlertDetails consumerAlertDetails = this.b;
        int iHashCode2 = consumerAlertDetails == null ? 0 : consumerAlertDetails.hashCode();
        int i = iHashCode ^ 1000003;
        String str2 = this.c;
        return (((i * 1000003) ^ iHashCode2) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.b);
        String str = this.a;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        String str2 = this.c;
        StringBuilder sb = new StringBuilder(length + 33 + length2 + 15 + String.valueOf(str2).length() + 1);
        qq6.o(sb, "ConsumerAlert{overview=", str, ", details=", strValueOf);
        return hh3.j(sb, ", languageCode=", str2, '}');
    }
}
