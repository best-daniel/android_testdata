package defpackage;

import com.dokar.quickjs.QuickJs;
import com.pickle.client.secure.SecureBridgeError;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cqa {
    public static final Set j = x40.O(new String[]{"webAuth", "deviceOwnerAuth"});
    public static final String k = "(function () {\n  \"use strict\";\n  if (typeof globalThis.Intl !== \"undefined\") return;\n  globalThis.Intl = {\n    DateTimeFormat: function (locale, options) {\n      const dateStyle = options && options.dateStyle ? String(options.dateStyle) : \"\";\n      const timeStyle = options && options.timeStyle ? String(options.timeStyle) : \"\";\n      return {\n        format: function (date) {\n          const ms = date instanceof Date ? date.getTime() : Number(date);\n          return __secure_format_datetime(Number.isFinite(ms) ? ms : 0, dateStyle, timeStyle);\n        },\n      };\n    },\n  };\n})();";
    public static final String l = "(function () {\n  \"use strict\";\n  class SecureError extends Error {\n    constructor(code, message) {\n      super(message || String(code));\n      this.name = \"SecureError\";\n      this.code = String(code);\n    }\n  }\n  function unwrap(json) {\n    const result = JSON.parse(json);\n    if (result.ok) return result.value;\n    throw new SecureError(result.code || \"bridge_error\", result.message || \"\");\n  }\n  function sync(name, args) {\n    return unwrap(__secure_sync(name, JSON.stringify(args || {})));\n  }\n  const pending = new Map();\n  let sequence = 0;\n  function async(name, args) {\n    return new Promise(function (resolve, reject) {\n      sequence += 1;\n      pending.set(sequence, { resolve: resolve, reject: reject });\n      __secure_async(name, sequence, JSON.stringify(args || {}));\n    });\n  }\n  globalThis.__secure_settle = function (id, json) {\n    const entry = pending.get(id);\n    if (!entry) return;\n    pending.delete(id);\n    try {\n      entry.resolve(unwrap(json));\n    } catch (error) {\n      entry.reject(error);\n    }\n  };\n  function failure(error) {\n    return JSON.stringify({\n      code: error && error.code ? String(error.code) : \"program_error\",\n      message: String((error && error.message) || error),\n    });\n  }\n  globalThis.__secure_run = function (runId, name, argsJson) {\n    let promise;\n    try {\n      const program = globalThis.secureProgram;\n      const procedure = program && program.procedures && program.procedures[name];\n      if (typeof procedure !== \"function\") {\n        __secure_done(runId, false, JSON.stringify({ code: \"unknown_procedure\", message: String(name) }));\n        return;\n      }\n      promise = Promise.resolve(procedure.call(program.procedures, JSON.parse(argsJson)));\n    } catch (error) {\n      promise = Promise.reject(error);\n    }\n    promise.then(\n      function (value) {\n        let json;\n        try {\n          json = JSON.stringify(value === undefined || value === null ? {} : value);\n        } catch (error) {\n          __secure_done(runId, false, failure(error));\n          return;\n        }\n        __secure_done(runId, true, json);\n      },\n      function (error) {\n        __secure_done(runId, false, failure(error));\n      }\n    );\n  };\n  globalThis.__secure_event = function (runId, name, payloadJson) {\n    let promise;\n    try {\n      const program = globalThis.secureProgram;\n      if (program && typeof program.onEvent === \"function\") {\n        promise = Promise.resolve(program.onEvent(name, JSON.parse(payloadJson)));\n      } else {\n        promise = Promise.resolve();\n      }\n    } catch (error) {\n      promise = Promise.reject(error);\n    }\n    promise.then(\n      function () {\n        __secure_done(runId, true, \"{}\");\n      },\n      function (error) {\n        sync(\"log\", { message: \"onEvent \" + name + \" failed: \" + String((error && error.message) || error) });\n        __secure_done(runId, false, failure(error));\n      }\n    );\n  };\n  const native = {\n    error: function (code, message) { return new SecureError(code, message); },\n    randomBytes: function (n) { return sync(\"randomBytes\", { n: n }); },\n    nowMs: function () { return sync(\"nowMs\"); },\n    sha256: function (data) { return sync(\"sha256\", { data: data }); },\n    sha384: function (data) { return sync(\"sha384\", { data: data }); },\n    sha512: function (data) { return sync(\"sha512\", { data: data }); },\n    hmac: function (hash, key, data) { return sync(\"hmac\", { hash: hash, key: key, data: data }); },\n    hkdf: function (hash, ikm, salt, info, length) {\n      return sync(\"hkdf\", { hash: hash, ikm: ikm, salt: salt, info: info, length: length });\n    },\n    x25519PublicKey: function (privateKey) { return sync(\"x25519PublicKey\", { privateKey: privateKey }); },\n    x25519: function (privateKey, publicKey) {\n      return sync(\"x25519\", { privateKey: privateKey, publicKey: publicKey });\n    },\n    ed25519PublicKey: function (seed) { return sync(\"ed25519PublicKey\", { seed: seed }); },\n    ed25519Sign: function (seed, message) { return sync(\"ed25519Sign\", { seed: seed, message: message }); },\n    ed25519Verify: function (publicKey, message, signature) {\n      return sync(\"ed25519Verify\", { publicKey: publicKey, message: message, signature: signature });\n    },\n    ecdsaVerify: function (args) { return sync(\"ecdsaVerify\", args); },\n    rsaVerify: function (args) { return sync(\"rsaVerify\", args); },\n    aeadSeal: function (args) { return sync(\"aeadSeal\", args); },\n    aeadOpen: function (args) { return sync(\"aeadOpen\", args); },\n    hpkeSeal: function (args) { return sync(\"hpkeSeal\", args); },\n    hpkeOpen: function (args) { return sync(\"hpkeOpen\", args); },\n    x509Verify: function (args) { return sync(\"x509Verify\", args); },\n    x509PublicKey: function (certificate) { return sync(\"x509PublicKey\", { certificate: certificate }); },\n    secureEnclaveAvailable: function () { return sync(\"secureEnclaveAvailable\"); },\n    secureEnclaveP256Create: function (args) { return sync(\"secureEnclaveP256Create\", args); },\n    secureEnclaveP256PublicKey: function (key) { return sync(\"secureEnclaveP256PublicKey\", { key: key }); },\n    secureEnclaveP256Sign: function (key, message) {\n      return sync(\"secureEnclaveP256Sign\", { key: key, message: message });\n    },\n    keychainGet: function (args) { return sync(\"keychainGet\", args); },\n    keychainSet: function (args) { return sync(\"keychainSet\", args); },\n    keychainDelete: function (args) { return sync(\"keychainDelete\", args); },\n    storeGet: function (key) { return sync(\"storeGet\", { key: key }); },\n    storeSet: function (key, value) { return sync(\"storeSet\", { key: key, value: value }); },\n    publish: function (fields) { return sync(\"publish\", { fields: fields }); },\n    deviceInfo: function () { return sync(\"deviceInfo\"); },\n    log: function (message) { return sync(\"log\", { message: String(message) }); },\n    http: function (args) { return async(\"http\", args); },\n    webAuth: function (args) { return async(\"webAuth\", args); },\n    deviceOwnerAuth: function (reason) { return async(\"deviceOwnerAuth\", { reason: reason }); },\n    sleep: function (ms) { return async(\"sleep\", { ms: ms }); },\n  };\n  globalThis.native = Object.freeze(native);\n  globalThis.SecureError = SecureError;\n  globalThis.console = {\n    log: function () {\n      native.log(Array.prototype.map.call(arguments, String).join(\" \"));\n    },\n  };\n})();";
    public final moa a;
    public final ExecutorService b;
    public final ks4 c;
    public final cf3 d;
    public final cf3 e;
    public final Object f;
    public final tpa g;
    public QuickJs h;
    public volatile boolean i;

    public cqa(moa moaVar) {
        this.a = moaVar;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new va2(1));
        this.b = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.getClass();
        ks4 ks4Var = new ks4(executorServiceNewSingleThreadExecutor);
        this.c = ks4Var;
        this.d = qkf.a(jkf.u(f6f.b(), ks4Var));
        this.e = qkf.a(jkf.u(f6f.b(), q84.a));
        this.f = new Object();
        tpa tpaVar = new tpa();
        tpaVar.d = new HashMap();
        this.g = tpaVar;
    }

    public static String d(c cVar) {
        return ym6.d.d(b.Companion.serializer(), cVar);
    }

    public static String h(Object obj) {
        String message;
        Throwable thA = gv9.a(obj);
        if (thA == null) {
            return d(new c(jq7.g(new lr8("ok", tn6.a(Boolean.TRUE)), new lr8("value", (b) obj))));
        }
        SecureBridgeError secureBridgeError = thA instanceof SecureBridgeError ? (SecureBridgeError) thA : null;
        lr8 lr8Var = new lr8("ok", tn6.a(Boolean.FALSE));
        lr8 lr8Var2 = new lr8("code", tn6.c(secureBridgeError != null ? secureBridgeError.a : "program_error"));
        if (secureBridgeError != null) {
            message = secureBridgeError.b;
        } else {
            message = thA.getMessage();
            if (message == null) {
                message = "";
            }
        }
        return d(new c(jq7.g(lr8Var, lr8Var2, new lr8("message", tn6.c(message)))));
    }

    public final void a() {
        if (this.i) {
            return;
        }
        this.i = true;
        wye.e(this.d, null, null, new vf9(this, null, 6), 3);
    }

    public final void b(int i, rpa rpaVar) {
        Function1 function1;
        synchronized (this.f) {
            function1 = (Function1) ((HashMap) this.g.d).remove(Integer.valueOf(i));
        }
        if (function1 != null) {
            function1.invoke(rpaVar);
        }
    }

    public final void c(QuickJs quickJs) {
        moa moaVar = this.a;
        quickJs.defineBinding("__secure_sync", new upa(quickJs, this, moaVar));
        quickJs.defineBinding("__secure_async", new vpa(quickJs, this, moaVar));
        quickJs.defineBinding("__secure_format_datetime", new wpa(quickJs));
        quickJs.defineBinding("__secure_done", new upa(quickJs, this));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:54:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a A[Catch: Exception -> 0x013e, TryCatch #1 {Exception -> 0x013e, blocks: (B:56:0x0125, B:58:0x013a, B:61:0x0140, B:52:0x0105, B:48:0x00e7, B:44:0x00c6), top: B:80:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0140 A[Catch: Exception -> 0x013e, TRY_LEAVE, TryCatch #1 {Exception -> 0x013e, blocks: (B:56:0x0125, B:58:0x013a, B:61:0x0140, B:52:0x0105, B:48:0x00e7, B:44:0x00c6), top: B:80:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0154  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a A[Catch: Exception -> 0x017b, TryCatch #3 {Exception -> 0x017b, blocks: (B:16:0x003b, B:65:0x0156, B:67:0x016a, B:70:0x0170, B:71:0x0174), top: B:83:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:68:0x016d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0170 A[Catch: Exception -> 0x017b, TryCatch #3 {Exception -> 0x017b, blocks: (B:16:0x003b, B:65:0x0156, B:67:0x016a, B:70:0x0170, B:71:0x0174), top: B:83:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(String str, kf3 kf3Var) {
        zpa zpaVar;
        QuickJs quickJs;
        String str2;
        QuickJs quickJs2;
        QuickJs quickJs3;
        QuickJs quickJs4;
        QuickJs quickJs5;
        QuickJs quickJs6;
        QuickJs quickJs7;
        Object objA;
        Number number;
        if (kf3Var instanceof zpa) {
            zpaVar = (zpa) kf3Var;
            int i = zpaVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                zpaVar.g = i - Integer.MIN_VALUE;
            } else {
                zpaVar = new zpa(this, kf3Var);
            }
        } else {
            zpaVar = new zpa(this, kf3Var);
        }
        Object objEvaluateInternal = zpaVar.e;
        Object obj = zh3.a;
        int i2 = zpaVar.g;
        int i3 = 4;
        int i4 = 3;
        int i5 = 2;
        int i6 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (i2 == 0) {
            mwc.g(objEvaluateInternal);
            if (!this.i) {
                try {
                    ji9 ji9Var = QuickJs.Companion;
                    ks4 ks4Var = this.c;
                    ji9Var.getClass();
                    QuickJs quickJs8 = new QuickJs(ks4Var, defaultConstructorMarker);
                    try {
                        c(quickJs8);
                        String str3 = k;
                        str2 = str;
                        zpaVar.a = str2;
                        zpaVar.b = quickJs8;
                        zpaVar.c = quickJs8;
                        zpaVar.d = null;
                        zpaVar.g = 1;
                        Object objEvaluateInternal2 = quickJs8.evaluateInternal(str3, "main.js", false, zpaVar);
                        if (objEvaluateInternal2 != obj) {
                            quickJs2 = quickJs8;
                            objEvaluateInternal = objEvaluateInternal2;
                            quickJs3 = quickJs2;
                            f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs2, i6));
                            String str4 = l;
                            zpaVar.a = str2;
                            zpaVar.b = quickJs3;
                            zpaVar.c = quickJs3;
                            zpaVar.d = null;
                            zpaVar.g = 2;
                            objEvaluateInternal = quickJs3.evaluateInternal(str4, "main.js", false, zpaVar);
                            if (objEvaluateInternal == obj) {
                                quickJs4 = quickJs3;
                                f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs4, i5));
                                zpaVar.a = null;
                                zpaVar.b = quickJs3;
                                zpaVar.c = quickJs3;
                                zpaVar.d = null;
                                zpaVar.g = 3;
                                objEvaluateInternal = quickJs3.evaluateInternal(str2, "main.js", false, zpaVar);
                                if (objEvaluateInternal != obj) {
                                    quickJs5 = quickJs3;
                                    f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs5, i4));
                                    zpaVar.a = null;
                                    zpaVar.b = quickJs3;
                                    zpaVar.c = quickJs3;
                                    zpaVar.d = null;
                                    zpaVar.g = 4;
                                    objEvaluateInternal = quickJs3.evaluateInternal("typeof secureProgram === 'object' && secureProgram !== null && typeof secureProgram.procedures === 'object' && secureProgram.procedures !== null", "main.js", false, zpaVar);
                                    if (objEvaluateInternal == obj) {
                                        quickJs6 = quickJs3;
                                        if (!rg6.d(f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs6, i3)), Boolean.TRUE)) {
                                            quickJs3.close();
                                            return null;
                                        }
                                        zpaVar.a = null;
                                        zpaVar.b = quickJs3;
                                        zpaVar.c = null;
                                        zpaVar.d = quickJs3;
                                        zpaVar.g = 5;
                                        objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, zpaVar);
                                        if (objEvaluateInternal != obj) {
                                            quickJs = quickJs3;
                                            quickJs7 = quickJs;
                                            objA = f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs7, 5));
                                            this.h = quickJs;
                                            if (objA instanceof Number) {
                                                number = (Number) objA;
                                            } else {
                                                number = null;
                                            }
                                            return new Integer(number != null ? number.intValue() : 0);
                                        }
                                    }
                                }
                            }
                        }
                        return obj;
                    } catch (Exception unused) {
                        quickJs = quickJs8;
                    }
                } catch (Exception unused2) {
                }
            }
            return null;
        }
        if (i2 == 1) {
            QuickJs quickJs9 = zpaVar.c;
            QuickJs quickJs10 = zpaVar.b;
            String str5 = zpaVar.a;
            try {
                mwc.g(objEvaluateInternal);
                quickJs2 = quickJs9;
                quickJs3 = quickJs10;
                str2 = str5;
                try {
                    f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs2, i6));
                    String str6 = l;
                    zpaVar.a = str2;
                    zpaVar.b = quickJs3;
                    zpaVar.c = quickJs3;
                    zpaVar.d = null;
                    zpaVar.g = 2;
                    objEvaluateInternal = quickJs3.evaluateInternal(str6, "main.js", false, zpaVar);
                    if (objEvaluateInternal == obj) {
                        quickJs4 = quickJs3;
                        f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs4, i5));
                        zpaVar.a = null;
                        zpaVar.b = quickJs3;
                        zpaVar.c = quickJs3;
                        zpaVar.d = null;
                        zpaVar.g = 3;
                        objEvaluateInternal = quickJs3.evaluateInternal(str2, "main.js", false, zpaVar);
                        if (objEvaluateInternal != obj) {
                            quickJs5 = quickJs3;
                            f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs5, i4));
                            zpaVar.a = null;
                            zpaVar.b = quickJs3;
                            zpaVar.c = quickJs3;
                            zpaVar.d = null;
                            zpaVar.g = 4;
                            objEvaluateInternal = quickJs3.evaluateInternal("typeof secureProgram === 'object' && secureProgram !== null && typeof secureProgram.procedures === 'object' && secureProgram.procedures !== null", "main.js", false, zpaVar);
                            if (objEvaluateInternal == obj) {
                                quickJs6 = quickJs3;
                                if (!rg6.d(f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs6, i3)), Boolean.TRUE)) {
                                    quickJs3.close();
                                    return null;
                                }
                                zpaVar.a = null;
                                zpaVar.b = quickJs3;
                                zpaVar.c = null;
                                zpaVar.d = quickJs3;
                                zpaVar.g = 5;
                                objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, zpaVar);
                                if (objEvaluateInternal != obj) {
                                    quickJs = quickJs3;
                                    quickJs7 = quickJs;
                                    objA = f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs7, 5));
                                    this.h = quickJs;
                                    if (objA instanceof Number) {
                                        number = (Number) objA;
                                    } else {
                                        number = null;
                                    }
                                    return new Integer(number != null ? number.intValue() : 0);
                                }
                            }
                        }
                    }
                    return obj;
                } catch (Exception unused3) {
                    quickJs = quickJs3;
                }
            } catch (Exception unused4) {
                quickJs = quickJs10;
            }
        } else if (i2 == 2) {
            QuickJs quickJs11 = zpaVar.c;
            QuickJs quickJs12 = zpaVar.b;
            str2 = zpaVar.a;
            try {
                mwc.g(objEvaluateInternal);
                quickJs4 = quickJs11;
                quickJs3 = quickJs12;
                f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs4, i5));
                zpaVar.a = null;
                zpaVar.b = quickJs3;
                zpaVar.c = quickJs3;
                zpaVar.d = null;
                zpaVar.g = 3;
                objEvaluateInternal = quickJs3.evaluateInternal(str2, "main.js", false, zpaVar);
                if (objEvaluateInternal != obj) {
                    quickJs5 = quickJs3;
                    f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs5, i4));
                    zpaVar.a = null;
                    zpaVar.b = quickJs3;
                    zpaVar.c = quickJs3;
                    zpaVar.d = null;
                    zpaVar.g = 4;
                    objEvaluateInternal = quickJs3.evaluateInternal("typeof secureProgram === 'object' && secureProgram !== null && typeof secureProgram.procedures === 'object' && secureProgram.procedures !== null", "main.js", false, zpaVar);
                    if (objEvaluateInternal == obj) {
                        quickJs6 = quickJs3;
                        if (!rg6.d(f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs6, i3)), Boolean.TRUE)) {
                            quickJs3.close();
                            return null;
                        }
                        zpaVar.a = null;
                        zpaVar.b = quickJs3;
                        zpaVar.c = null;
                        zpaVar.d = quickJs3;
                        zpaVar.g = 5;
                        objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, zpaVar);
                        if (objEvaluateInternal != obj) {
                            quickJs = quickJs3;
                            quickJs7 = quickJs;
                            objA = f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs7, 5));
                            this.h = quickJs;
                            if (objA instanceof Number) {
                                number = (Number) objA;
                            } else {
                                number = null;
                            }
                            return new Integer(number != null ? number.intValue() : 0);
                        }
                    }
                }
                return obj;
            } catch (Exception unused5) {
                quickJs = quickJs12;
            }
        } else if (i2 == 3) {
            QuickJs quickJs13 = zpaVar.c;
            QuickJs quickJs14 = zpaVar.b;
            try {
                mwc.g(objEvaluateInternal);
                quickJs5 = quickJs13;
                quickJs3 = quickJs14;
                f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs5, i4));
                zpaVar.a = null;
                zpaVar.b = quickJs3;
                zpaVar.c = quickJs3;
                zpaVar.d = null;
                zpaVar.g = 4;
                objEvaluateInternal = quickJs3.evaluateInternal("typeof secureProgram === 'object' && secureProgram !== null && typeof secureProgram.procedures === 'object' && secureProgram.procedures !== null", "main.js", false, zpaVar);
                if (objEvaluateInternal == obj) {
                    quickJs6 = quickJs3;
                    if (!rg6.d(f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs6, i3)), Boolean.TRUE)) {
                        quickJs3.close();
                        return null;
                    }
                    zpaVar.a = null;
                    zpaVar.b = quickJs3;
                    zpaVar.c = null;
                    zpaVar.d = quickJs3;
                    zpaVar.g = 5;
                    objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, zpaVar);
                    if (objEvaluateInternal != obj) {
                        quickJs = quickJs3;
                        quickJs7 = quickJs;
                        objA = f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs7, 5));
                        this.h = quickJs;
                        if (objA instanceof Number) {
                            number = (Number) objA;
                        } else {
                            number = null;
                        }
                        return new Integer(number != null ? number.intValue() : 0);
                    }
                }
                return obj;
            } catch (Exception unused6) {
                quickJs = quickJs14;
            }
        } else if (i2 == 4) {
            QuickJs quickJs15 = zpaVar.c;
            QuickJs quickJs16 = zpaVar.b;
            try {
                mwc.g(objEvaluateInternal);
                quickJs6 = quickJs15;
                quickJs3 = quickJs16;
                if (!rg6.d(f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs6, i3)), Boolean.TRUE)) {
                    quickJs3.close();
                    return null;
                }
                zpaVar.a = null;
                zpaVar.b = quickJs3;
                zpaVar.c = null;
                zpaVar.d = quickJs3;
                zpaVar.g = 5;
                objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, zpaVar);
                if (objEvaluateInternal != obj) {
                    quickJs = quickJs3;
                    quickJs7 = quickJs;
                    objA = f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs7, 5));
                    this.h = quickJs;
                    if (objA instanceof Number) {
                        number = (Number) objA;
                    } else {
                        number = null;
                    }
                    return new Integer(number != null ? number.intValue() : 0);
                }
                return obj;
            } catch (Exception unused7) {
                quickJs = quickJs16;
            }
        } else {
            if (i2 != 5) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            quickJs7 = zpaVar.d;
            quickJs = zpaVar.b;
            try {
                mwc.g(objEvaluateInternal);
                objA = f3f.a(objEvaluateInternal, yo9.b(), new xpa(quickJs7, 5));
                this.h = quickJs;
                if (objA instanceof Number) {
                    number = (Number) objA;
                } else {
                    number = null;
                }
                return new Integer(number != null ? number.intValue() : 0);
            } catch (Exception unused8) {
            }
        }
        quickJs.close();
        return null;
    }

    public final void f(String str, Map map, eda edaVar) throws Throwable {
        str.getClass();
        map.getClass();
        if (!this.i) {
            wye.e(this.d, null, null, new kg(this, edaVar, str, d(new c(map)), null), 3);
        } else if (edaVar != null) {
            edaVar.invoke();
        }
    }

    public final int g(Function1 function1) {
        Integer numValueOf;
        Long lValueOf;
        long jNanoTime = System.nanoTime();
        synchronized (this.f) {
            try {
                tpa tpaVar = this.g;
                int i = tpaVar.a + 1;
                tpaVar.a = i;
                if (function1 != null) {
                    ((HashMap) tpaVar.d).put(Integer.valueOf(i), function1);
                }
                numValueOf = Integer.valueOf(this.g.a);
                tpa tpaVar2 = this.g;
                long j2 = tpaVar2.b;
                Long l2 = (Long) tpaVar2.e;
                lValueOf = Long.valueOf(j2 + (l2 != null ? jNanoTime - l2.longValue() : 0L));
            } catch (Throwable th) {
                throw th;
            }
        }
        int iIntValue = numValueOf.intValue();
        long jLongValue = lValueOf.longValue();
        if (function1 != null) {
            wye.e(this.e, null, null, new aqa(120.0d, this, iIntValue, jNanoTime, jLongValue, null), 3);
        }
        return iIntValue;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object i(String str, String str2, s9 s9Var, kf3 kf3Var) {
        bqa bqaVar;
        Exception e;
        int i;
        QuickJs quickJs;
        if (kf3Var instanceof bqa) {
            bqaVar = (bqa) kf3Var;
            int i2 = bqaVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bqaVar.e = i2 - Integer.MIN_VALUE;
            } else {
                bqaVar = new bqa(this, kf3Var);
            }
        } else {
            bqaVar = new bqa(this, kf3Var);
        }
        Object obj = bqaVar.c;
        int i3 = bqaVar.e;
        iic iicVar = iic.a;
        if (i3 == 0) {
            mwc.g(obj);
            QuickJs quickJs2 = this.h;
            if (quickJs2 == null) {
                s9Var.invoke(new ppa("program_unavailable", ""));
                return iicVar;
            }
            int iG = g(s9Var);
            try {
                xm6 xm6Var = ym6.d;
                lob lobVar = lob.a;
                String strD = xm6Var.d(lobVar, str);
                try {
                    String str3 = "__secure_run(" + iG + ", " + strD + ", " + xm6Var.d(lobVar, str2) + ")";
                    bqaVar.a = quickJs2;
                    bqaVar.b = iG;
                    bqaVar.e = 1;
                    Object objEvaluateInternal = quickJs2.evaluateInternal(str3, "main.js", false, bqaVar);
                    zh3 zh3Var = zh3.a;
                    if (objEvaluateInternal == zh3Var) {
                        return zh3Var;
                    }
                    quickJs = quickJs2;
                    obj = objEvaluateInternal;
                    i = iG;
                } catch (Exception e2) {
                    e = e2;
                    i = iG;
                    String message = e.getMessage();
                    b(i, new ppa("program_error", message != null ? message : ""));
                    return iicVar;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } else {
            if (i3 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = bqaVar.b;
            quickJs = bqaVar.a;
            try {
                mwc.g(obj);
            } catch (Exception e4) {
                e = e4;
                String message2 = e.getMessage();
                b(i, new ppa("program_error", message2 != null ? message2 : ""));
                return iicVar;
            }
        }
        f3f.a(obj, yo9.b(), new xpa(quickJs, 7));
        return iicVar;
    }
}
