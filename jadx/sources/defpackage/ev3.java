package defpackage;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import android.util.Size;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.stytch.sdk.common.ConstantsKt;
import io.livekit.android.room.c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import livekit.org.webrtc.FrameCryptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ev3 implements wub, qw3, FrameCryptor.Observer, SuccessContinuation, jtb, m5a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ev3(zf4 zf4Var, c cVar, jbc jbcVar, vf7 vf7Var) {
        this.a = 2;
        this.b = zf4Var;
        this.c = jbcVar;
        this.d = vf7Var;
    }

    @Override // defpackage.qw3
    public up9 a(int i, fbc fbcVar, int[] iArr) {
        ow3 ow3Var = (ow3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        x56 x56VarO = b66.o();
        for (int i2 = 0; i2 < fbcVar.a; i2++) {
            x56VarO.b(new pw3(i, fbcVar, i2, ow3Var, iArr[i2], str, str2));
        }
        return x56VarO.g();
    }

    @Override // defpackage.m5a
    public Object apply(Object obj) throws Throwable {
        long jInsert;
        byte[] bArrArray;
        Cursor cursor;
        ArrayList arrayList;
        o5a o5aVar;
        ArrayList arrayList2;
        int i;
        zh7 zh7Var;
        zh7 zh7Var2;
        int i2 = this.a;
        int i3 = 6;
        int i4 = 5;
        int i5 = 3;
        zh7 zh7Var3 = zh7.CACHE_FULL;
        int i6 = 2;
        int i7 = 4;
        int i8 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i9 = 0;
        switch (i2) {
            case 7:
                o5a o5aVar2 = (o5a) obj4;
                ki0 ki0Var = (ki0) obj2;
                jn4 jn4Var = ki0Var.c;
                String str = ki0Var.a;
                fk0 fk0Var = (fk0) obj3;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = o5aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * o5aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                li0 li0Var = o5aVar2.d;
                if (jSimpleQueryForLong >= li0Var.a) {
                    o5aVar2.i(1L, zh7Var3, str);
                    return -1L;
                }
                Long lC = o5a.c(sQLiteDatabase, fk0Var);
                if (lC != null) {
                    jInsert = lC.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", fk0Var.a);
                    contentValues.put("priority", Integer.valueOf(ea9.a(fk0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = fk0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i10 = li0Var.e;
                byte[] bArr2 = jn4Var.b;
                boolean z = bArr2.length <= i10;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(ki0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(ki0Var.e));
                contentValues2.put("payload_encoding", jn4Var.a.a);
                contentValues2.put("code", ki0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", ki0Var.g);
                contentValues2.put("pseudonymous_id", ki0Var.h);
                contentValues2.put("experiment_ids_clear_blob", ki0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", ki0Var.j);
                List list = ki0Var.k;
                if (list == null) {
                    bArrArray = new byte[0];
                } else {
                    byte[][] bArr3 = (byte[][]) list.toArray(new byte[0][]);
                    int length = bArr3.length * 4;
                    int length2 = 0;
                    for (byte[] bArr4 : bArr3) {
                        length2 += bArr4.length;
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2 + length);
                    for (byte[] bArr5 : bArr3) {
                        byteBufferAllocate.putInt(bArr5.length);
                        byteBufferAllocate.put(bArr5);
                    }
                    bArrArray = byteBufferAllocate.array();
                }
                contentValues2.put("experiment_ids_encrypted_list_blob", bArrArray);
                contentValues2.put("pseudonymous_id_update_receiver_class_name", ki0Var.l);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i10));
                    for (int i11 = 1; i11 <= iCeil; i11++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i11 - 1) * i10, Math.min(i11 * i10, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i11));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(ki0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            case 8:
                o5a o5aVar3 = (o5a) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                fk0 fk0Var2 = (fk0) obj3;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i12 = cursor2.getInt(7) != 0 ? i8 : 0;
                    ji0 ji0Var = new ji0();
                    ji0Var.i = new HashMap();
                    String string = cursor2.getString(i8);
                    if (string == null) {
                        s16.u("Null transportName");
                        return null;
                    }
                    ji0Var.a = string;
                    ji0Var.g = Long.valueOf(cursor2.getLong(i6));
                    ji0Var.h = Long.valueOf(cursor2.getLong(3));
                    if (i12 != 0) {
                        String string2 = cursor2.getString(i7);
                        ji0Var.f = new jn4(string2 == null ? o5a.f : new un4(string2), cursor2.getBlob(5));
                        o5aVar = o5aVar3;
                        arrayList = null;
                    } else {
                        String string3 = cursor2.getString(i7);
                        un4 un4Var = string3 == null ? o5a.f : new un4(string3);
                        Cursor cursorQuery = o5aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList4 = new ArrayList();
                            int length3 = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList4.add(blob);
                                length3 += blob.length;
                            }
                            byte[] bArr6 = new byte[length3];
                            int i13 = 0;
                            int length4 = 0;
                            arrayList = null;
                            while (i13 < arrayList4.size()) {
                                byte[] bArr7 = (byte[]) arrayList4.get(i13);
                                o5a o5aVar4 = o5aVar3;
                                cursor = cursorQuery;
                                try {
                                    System.arraycopy(bArr7, 0, bArr6, length4, bArr7.length);
                                    length4 += bArr7.length;
                                    i13++;
                                    cursorQuery = cursor;
                                    o5aVar3 = o5aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            o5aVar = o5aVar3;
                            cursorQuery.close();
                            ji0Var.f = new jn4(un4Var, bArr6);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        ji0Var.d = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        ji0Var.e = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        ji0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        ji0Var.j = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        ji0Var.k = cursor2.getBlob(11);
                    }
                    if (!cursor2.isNull(12)) {
                        byte[] blob2 = cursor2.getBlob(12);
                        if (blob2 == null || blob2.length == 0) {
                            arrayList2 = arrayList;
                        } else {
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(blob2);
                            arrayList2 = new ArrayList();
                            while (byteBufferWrap.hasRemaining() && (i = byteBufferWrap.getInt()) <= byteBufferWrap.remaining()) {
                                byte[] bArr8 = new byte[i];
                                byteBufferWrap.get(bArr8);
                                arrayList2.add(bArr8);
                            }
                        }
                        ji0Var.l = arrayList2;
                    }
                    if (!cursor2.isNull(13)) {
                        ji0Var.c = cursor2.getString(13);
                    }
                    arrayList3.add(new ij0(j, fk0Var2, ji0Var.b()));
                    i7 = i7;
                    o5aVar3 = o5aVar;
                    i6 = 2;
                    i8 = 1;
                }
                return null;
            default:
                o5a o5aVar5 = (o5a) obj4;
                HashMap map = (HashMap) obj3;
                hxa hxaVar = (hxa) obj2;
                ArrayList arrayList5 = (ArrayList) hxaVar.d;
                Cursor cursor3 = (Cursor) obj;
                o5aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i9);
                    int i14 = cursor3.getInt(1);
                    zh7 zh7Var4 = zh7.REASON_UNKNOWN;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            zh7Var4 = zh7.MESSAGE_TOO_OLD;
                        } else if (i14 == 2) {
                            zh7Var = zh7Var3;
                            zh7Var2 = zh7Var;
                        } else if (i14 == i5) {
                            zh7Var4 = zh7.PAYLOAD_TOO_BIG;
                        } else if (i14 == 4) {
                            zh7Var4 = zh7.MAX_RETRIES_REACHED;
                        } else if (i14 == i4) {
                            zh7Var4 = zh7.INVALID_PAYLOD;
                        } else if (i14 == i3) {
                            zh7Var4 = zh7.SERVER_ERROR;
                        } else {
                            u9f.i("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i14));
                        }
                        zh7Var2 = zh7Var3;
                        zh7Var = zh7Var4;
                    } else {
                        zh7Var2 = zh7Var3;
                        zh7Var = zh7Var4;
                    }
                    long j2 = cursor3.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new ai7(j2, zh7Var));
                    zh7Var3 = zh7Var2;
                    i3 = 6;
                    i4 = 5;
                    i5 = 3;
                    i9 = 0;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i15 = ci7.c;
                    new ArrayList();
                    arrayList5.add(new ci7((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jA = o5aVar5.b.a();
                SQLiteDatabase sQLiteDatabaseA = o5aVar5.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        w7c w7cVar = new w7c(cursorRawQuery.getLong(0), jA);
                        cursorRawQuery.close();
                        sQLiteDatabaseA.setTransactionSuccessful();
                        sQLiteDatabaseA.endTransaction();
                        hxaVar.c = w7cVar;
                        hxaVar.e = new vf5(new smb(o5aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * o5aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), li0.f.a));
                        hxaVar.b = (String) o5aVar5.e.get();
                        return new ct2((w7c) hxaVar.c, Collections.unmodifiableList(arrayList5), (vf5) hxaVar.e, (String) hxaVar.b);
                    } catch (Throwable th3) {
                        cursorRawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    sQLiteDatabaseA.endTransaction();
                    throw th4;
                }
        }
    }

    public void b() {
        z86 z86Var = (z86) this.b;
        w89 w89Var = (w89) this.c;
        af1 af1Var = (af1) this.d;
        AtomicReference atomicReference = ((b99) z86Var.a).g;
        do {
            if (atomicReference.compareAndSet(w89Var, null)) {
                w89Var.b(a99.a);
                break;
            }
        } while (atomicReference.get() == w89Var);
        sb5 sb5Var = w89Var.e;
        if (sb5Var != null) {
            sb5Var.cancel(false);
            w89Var.e = null;
        }
        af1Var.b().q(w89Var);
    }

    @Override // defpackage.wub
    public Object c() {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                gv3 gv3Var = (gv3) obj3;
                fk0 fk0Var = (fk0) obj;
                ki0 ki0Var = (ki0) obj2;
                o5a o5aVar = gv3Var.d;
                o5aVar.getClass();
                ba9 ba9Var = fk0Var.c;
                String str = ki0Var.a;
                String str2 = fk0Var.a;
                String strConcat = "TRuntime.".concat("SQLiteEventStore");
                if (Log.isLoggable(strConcat, 3)) {
                    Log.d(strConcat, "Storing event with priority=" + ba9Var + ", name=" + str + " for destination " + str2);
                }
                ((Long) o5aVar.f(new ev3(o5aVar, ki0Var, fk0Var, 7))).getClass();
                gv3Var.a.H(fk0Var, 1, false);
                return null;
            default:
                aj0 aj0Var = (aj0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                fk0 fk0Var2 = (fk0) obj;
                o5a o5aVar2 = (o5a) aj0Var.d;
                o5aVar2.getClass();
                if (arrayList.iterator().hasNext()) {
                    String strConcat2 = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(o5a.p(arrayList));
                    SQLiteDatabase sQLiteDatabaseA = o5aVar2.a();
                    sQLiteDatabaseA.beginTransaction();
                    try {
                        sQLiteDatabaseA.compileStatement(strConcat2).execute();
                        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                o5aVar2.i(cursorRawQuery.getInt(0), zh7.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                            } catch (Throwable th) {
                                cursorRawQuery.close();
                                throw th;
                            }
                        }
                        cursorRawQuery.close();
                        sQLiteDatabaseA.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                        sQLiteDatabaseA.setTransactionSuccessful();
                        sQLiteDatabaseA.endTransaction();
                    } catch (Throwable th2) {
                        sQLiteDatabaseA.endTransaction();
                        throw th2;
                    }
                }
                o5aVar2.f(new yj4(((mt2) aj0Var.a).a(), fk0Var2));
                return null;
        }
    }

    @Override // defpackage.jtb
    public void d(ak0 ak0Var) {
        c99 c99Var;
        z86 z86Var = (z86) this.b;
        af1 af1Var = (af1) this.c;
        ktb ktbVar = (ktb) this.d;
        b99 b99Var = (b99) z86Var.a;
        s9f.g("PreviewView", "Preview transformation info updated. " + ak0Var);
        boolean z = af1Var.q().n() == 0;
        x89 x89Var = b99Var.d;
        Size size = ktbVar.b;
        x89Var.getClass();
        s9f.g("PreviewTransform", "Transformation info set: " + ak0Var + " " + size + " " + z);
        x89Var.b = ak0Var.a;
        x89Var.c = ak0Var.b;
        int i = ak0Var.c;
        x89Var.e = i;
        x89Var.a = size;
        x89Var.f = z;
        x89Var.g = ak0Var.d;
        x89Var.d = ak0Var.e;
        if (i == -1 || ((c99Var = b99Var.b) != null && (c99Var instanceof qtb))) {
            b99Var.e = true;
        } else {
            b99Var.e = false;
        }
        b99Var.a();
    }

    @Override // livekit.org.webrtc.FrameCryptor.Observer
    public void onFrameCryptionStateChanged(String str, FrameCryptor.FrameCryptionState frameCryptionState) {
        int i = this.a;
        fi7 fi7Var = g7f.a;
        fi7 fi7Var2 = fi7.c;
        Object obj = this.d;
        Object obj2 = this.c;
        zf4 zf4Var = (zf4) this.b;
        switch (i) {
            case 2:
                jbc jbcVar = (jbc) obj2;
                ((vf7) obj).getClass();
                if (fi7Var2.compareTo(fi7Var) >= 0) {
                    ou6.d(fi7Var2, null, "Sender::onFrameCryptionStateChanged: " + str + ", state:  " + frameCryptionState);
                }
                mx9 mx9Var = zf4Var.e;
                if (mx9Var == null) {
                    rg6.l("emitEvent");
                    throw null;
                }
                jbcVar.b().getClass();
                zf4.c(frameCryptionState);
                mx9Var.invoke(new ly9());
                return;
            default:
                jbc jbcVar2 = (jbc) obj;
                ((c) obj2).getClass();
                if (fi7Var2.compareTo(fi7Var) >= 0) {
                    ou6.d(fi7Var2, null, "Receiver::onFrameCryptionStateChanged: " + str + ", state:  " + frameCryptionState);
                }
                mx9 mx9Var2 = zf4Var.e;
                if (mx9Var2 == null) {
                    rg6.l("emitEvent");
                    throw null;
                }
                jbcVar2.b().getClass();
                zf4.c(frameCryptionState);
                mx9Var2.invoke(new ly9());
                return;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.b;
        String str = (String) this.c;
        re0 re0Var = (re0) this.d;
        String str2 = (String) obj;
        d26 d26VarC = FirebaseMessaging.c(firebaseMessaging.b);
        n05 n05Var = firebaseMessaging.a;
        n05Var.a();
        String strC = "[DEFAULT]".equals(n05Var.b) ? "" : n05Var.c();
        String strC2 = firebaseMessaging.i.c();
        synchronized (d26VarC) {
            String strE = re0.e(System.currentTimeMillis(), str2, strC2);
            if (strE != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) d26VarC.b).edit();
                editorEdit.putString(strC + "|T|" + str + "|*", strE);
                editorEdit.commit();
            }
        }
        if (firebaseMessaging.d.H() || re0Var == null || !str2.equals((String) re0Var.b)) {
            n05 n05Var2 = firebaseMessaging.a;
            n05Var2.a();
            String str3 = n05Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    n05Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean zH = firebaseMessaging.d.H();
                Intent intent = new Intent();
                intent.putExtra(ConstantsKt.QUERY_TOKEN, str2);
                if (zH) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new c96(firebaseMessaging.b, 4).E(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public /* synthetic */ ev3(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ev3(zf4 zf4Var, c cVar, jbc jbcVar, ir9 ir9Var) {
        this.a = 3;
        this.b = zf4Var;
        this.c = cVar;
        this.d = jbcVar;
    }

    public /* synthetic */ ev3(Object obj, Object obj2, fk0 fk0Var, int i) {
        this.a = i;
        this.b = obj;
        this.d = obj2;
        this.c = fk0Var;
    }
}
