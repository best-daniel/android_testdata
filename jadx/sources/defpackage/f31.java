package defpackage;

import androidx.sqlite.driver.bundled.BundledSQLiteStatementKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f31 implements p5a {
    public final long a;
    public volatile boolean b;

    public f31(long j) {
        this.a = j;
    }

    @Override // defpackage.p5a
    public final void Q(byte[] bArr, int i) {
        bArr.getClass();
        a();
        BundledSQLiteStatementKt.nativeBindBlob(this.a, i, bArr);
    }

    @Override // defpackage.p5a
    public final String S(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetText(this.a, i);
    }

    @Override // defpackage.p5a
    public final void X(int i) {
        a();
        BundledSQLiteStatementKt.nativeBindNull(this.a, i);
    }

    public final void a() {
        if (this.b) {
            qkd.k("statement is closed");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        BundledSQLiteStatementKt.nativeClose(this.a);
    }

    public final byte[] getBlob(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetBlob(this.a, i);
    }

    @Override // defpackage.p5a
    public final int getColumnCount() {
        a();
        return BundledSQLiteStatementKt.nativeGetColumnCount(this.a);
    }

    @Override // defpackage.p5a
    public final String getColumnName(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetColumnName(this.a, i);
    }

    @Override // defpackage.p5a
    public final double getDouble(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetDouble(this.a, i);
    }

    @Override // defpackage.p5a
    public final long getLong(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetLong(this.a, i);
    }

    @Override // defpackage.p5a
    public final boolean isNull(int i) {
        a();
        return BundledSQLiteStatementKt.nativeGetColumnType(this.a, i) == 5;
    }

    @Override // defpackage.p5a
    public final void j0() {
        a();
        BundledSQLiteStatementKt.nativeClearBindings(this.a);
    }

    @Override // defpackage.p5a
    public final void m(int i, double d) {
        a();
        BundledSQLiteStatementKt.nativeBindDouble(this.a, i, d);
    }

    @Override // defpackage.p5a
    public final boolean p0() {
        a();
        return BundledSQLiteStatementKt.nativeStep(this.a);
    }

    @Override // defpackage.p5a
    public final void reset() {
        a();
        BundledSQLiteStatementKt.nativeReset(this.a);
    }

    @Override // defpackage.p5a
    public final void v(int i, String str) {
        str.getClass();
        a();
        BundledSQLiteStatementKt.nativeBindText(this.a, i, str);
    }

    @Override // defpackage.p5a
    public final void y(int i, long j) {
        a();
        BundledSQLiteStatementKt.nativeBindLong(this.a, i, j);
    }
}
