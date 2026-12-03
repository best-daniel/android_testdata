package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class au5 {
    public byte[] a;
    public final String b;
    public final xu5 c;
    public final boolean d;
    public final String e;
    public final List f;
    public final long g;
    public final List h;
    public final Integer i;
    public final Integer j;
    public List k;
    public final Integer l;
    public final Integer m;
    public final byte[] n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final eq5 u;
    public final mx5 v;

    public au5(byte[] bArr, String str, xu5 xu5Var, boolean z, String str2, List list, long j, List list2, Integer num, Integer num2, Integer num3, Integer num4, byte[] bArr2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, eq5 eq5Var, mx5 mx5Var, int i) {
        String str3 = (i & 2) != 0 ? null : str;
        xu5 xu5Var2 = (i & 4) != 0 ? null : xu5Var;
        boolean z8 = (i & 8) != 0 ? true : z;
        String str4 = (i & 16) != 0 ? "" : str2;
        int i2 = i & 32;
        bn4 bn4Var = bn4.a;
        List list3 = i2 != 0 ? bn4Var : list;
        long j2 = (i & 64) != 0 ? 0L : j;
        List list4 = (i & 128) != 0 ? bn4Var : list2;
        Integer num5 = (i & 256) != 0 ? null : num;
        Integer num6 = (i & 512) != 0 ? null : num2;
        Integer num7 = (i & 2048) != 0 ? null : num3;
        Integer num8 = (i & 4096) != 0 ? null : num4;
        byte[] bArr3 = (i & 8192) != 0 ? null : bArr2;
        boolean z9 = (i & 16384) != 0 ? false : z2;
        boolean z10 = (i & 32768) != 0 ? false : z3;
        boolean z11 = (i & 65536) != 0 ? false : z4;
        boolean z12 = (i & 262144) != 0 ? false : z6;
        boolean z13 = (i & 524288) != 0 ? false : z7;
        eq5 eq5Var2 = (i & 1048576) != 0 ? new eq5(false, 15000L, null) : eq5Var;
        mx5 mx5Var2 = (i & 2097152) != 0 ? mx5.b : mx5Var;
        mx5Var2.getClass();
        this.a = bArr;
        this.b = str3;
        this.c = xu5Var2;
        this.d = z8;
        this.e = str4;
        this.f = list3;
        this.g = j2;
        this.h = list4;
        this.i = num5;
        this.j = num6;
        this.k = bn4Var;
        this.l = num7;
        this.m = num8;
        this.n = bArr3;
        this.o = z9;
        this.p = z10;
        this.q = z11;
        this.r = z5;
        this.s = z12;
        this.t = z13;
        this.u = eq5Var2;
        this.v = mx5Var2;
    }
}
