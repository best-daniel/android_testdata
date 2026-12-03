package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cv7 implements vo3 {
    public static final String[] d = {"_data"};
    public final /* synthetic */ int a;
    public final Object b;
    public Object c;

    public /* synthetic */ cv7(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.vo3
    public final Class a() {
        switch (this.a) {
            case 0:
                return File.class;
            case 1:
                return ((y31) this.c).a();
            default:
                return InputStream.class;
        }
    }

    @Override // defpackage.vo3
    public final void b() {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                try {
                    ((ByteArrayInputStream) this.c).close();
                } catch (IOException unused) {
                    return;
                }
                break;
        }
    }

    @Override // defpackage.vo3
    public final void c(ca9 ca9Var, uo3 uo3Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ContentResolver contentResolver = ((Context) obj).getContentResolver();
                Uri uri = (Uri) this.c;
                Cursor cursorQuery = contentResolver.query(uri, d, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    uo3Var.s(new File(string));
                    return;
                }
                uo3Var.d(new FileNotFoundException("Failed to find file path for: " + uri));
                return;
            case 1:
                uo3Var.s(((y31) this.c).l((byte[]) obj));
                return;
            default:
                try {
                    ByteArrayInputStream byteArrayInputStreamP = ike.p((String) obj);
                    this.c = byteArrayInputStreamP;
                    uo3Var.s(byteArrayInputStreamP);
                    return;
                } catch (IllegalArgumentException e) {
                    uo3Var.d(e);
                    return;
                }
        }
    }

    @Override // defpackage.vo3
    public final void cancel() {
        int i = this.a;
    }

    @Override // defpackage.vo3
    public final int e() {
        switch (this.a) {
        }
        return 1;
    }

    public cv7(String str, ike ikeVar) {
        this.a = 2;
        this.b = str;
    }

    private final void d() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }
}
