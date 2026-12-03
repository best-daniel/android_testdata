package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bj0 extends yh7 {
    public final long a;
    public final Integer b;
    public final q13 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final fd8 h;
    public final qu4 i;

    public bj0(long j, Integer num, q13 q13Var, long j2, byte[] bArr, String str, long j3, fd8 fd8Var, qu4 qu4Var) {
        this.a = j;
        this.b = num;
        this.c = q13Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = fd8Var;
        this.i = qu4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yh7) {
            yh7 yh7Var = (yh7) obj;
            bj0 bj0Var = (bj0) yh7Var;
            if (this.a == bj0Var.a) {
                Integer num = bj0Var.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    q13 q13Var = bj0Var.c;
                    q13 q13Var2 = this.c;
                    if (q13Var2 != null ? q13Var2.equals(q13Var) : q13Var == null) {
                        if (this.d == bj0Var.d) {
                            if (Arrays.equals(this.e, yh7Var instanceof bj0 ? ((bj0) yh7Var).e : bj0Var.e)) {
                                String str = bj0Var.f;
                                String str2 = this.f;
                                if (str2 != null ? str2.equals(str) : str == null) {
                                    if (this.g == bj0Var.g) {
                                        fd8 fd8Var = bj0Var.h;
                                        fd8 fd8Var2 = this.h;
                                        if (fd8Var2 != null ? fd8Var2.equals(fd8Var) : fd8Var == null) {
                                            qu4 qu4Var = bj0Var.i;
                                            qu4 qu4Var2 = this.i;
                                            if (qu4Var2 != null ? qu4Var2.equals(qu4Var) : qu4Var == null) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        q13 q13Var = this.c;
        int iHashCode2 = (iHashCode ^ (q13Var == null ? 0 : q13Var.hashCode())) * 1000003;
        long j2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (iHashCode4 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        fd8 fd8Var = this.h;
        int iHashCode5 = (i2 ^ (fd8Var == null ? 0 : fd8Var.hashCode())) * 1000003;
        qu4 qu4Var = this.i;
        return iHashCode5 ^ (qu4Var != null ? qu4Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
