package android.gov.nist.javax.sdp.parser;

import android.javax.sdp.SdpException;
import defpackage.a27;
import defpackage.dy8;
import defpackage.en8;
import defpackage.g5d;
import defpackage.g86;
import defpackage.hya;
import defpackage.ie9;
import defpackage.is9;
import defpackage.mt7;
import defpackage.nt7;
import defpackage.pb3;
import defpackage.r7c;
import defpackage.s3a;
import defpackage.s7c;
import defpackage.ts8;
import defpackage.wk4;
import defpackage.xgc;
import defpackage.xo0;
import defpackage.y0b;
import defpackage.zc0;
import defpackage.zq6;
import java.text.ParseException;
import java.util.Vector;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class SDPAnnounceParser extends ts8 {
    protected a27 lexer;
    protected Vector sdpMessage;

    public SDPAnnounceParser(String str) {
        String strSubstring;
        int i;
        int i2;
        if (str == null) {
            return;
        }
        this.sdpMessage = new Vector();
        String str2 = str.trim() + "\r\n";
        int i3 = 0;
        String str3 = null;
        while (i3 < str2.length()) {
            int iIndexOf = str2.indexOf("\n", i3);
            int iIndexOf2 = str2.indexOf("\r", i3);
            if (iIndexOf < 0 || iIndexOf2 >= 0) {
                if (iIndexOf >= 0 || iIndexOf2 < 0) {
                    if (iIndexOf < 0 || iIndexOf2 < 0) {
                        if (iIndexOf < 0 && iIndexOf2 < 0) {
                            return;
                        }
                    } else if (iIndexOf > iIndexOf2) {
                        strSubstring = str2.substring(i3, iIndexOf2);
                        i2 = iIndexOf2 + 1;
                        if (iIndexOf != i2) {
                            str3 = strSubstring;
                            i3 = i2;
                        }
                    } else {
                        strSubstring = str2.substring(i3, iIndexOf);
                        i = iIndexOf + 1;
                        if (iIndexOf2 != i) {
                            str3 = strSubstring;
                            i3 = i;
                        }
                    }
                    this.sdpMessage.addElement(str3);
                } else {
                    strSubstring = str2.substring(i3, iIndexOf2);
                }
                i2 = iIndexOf2 + 1;
                str3 = strSubstring;
                i3 = i2;
                this.sdpMessage.addElement(str3);
            } else {
                strSubstring = str2.substring(i3, iIndexOf);
            }
            i = iIndexOf + 1;
            str3 = strSubstring;
            i3 = i;
            this.sdpMessage.addElement(str3);
        }
    }

    public hya parse() {
        hya hyaVar = new hya();
        for (int i = 0; i < this.sdpMessage.size(); i++) {
            SDPParser sDPParserCreateParser = ParserFactory.createParser((String) this.sdpMessage.elementAt(i));
            s3a s3aVar = sDPParserCreateParser != null ? sDPParserCreateParser.parse() : null;
            try {
                if (s3aVar instanceof ie9) {
                    hyaVar.c = (ie9) s3aVar;
                } else if (s3aVar instanceof en8) {
                    hyaVar.d = (en8) s3aVar;
                } else if (s3aVar instanceof y0b) {
                    hyaVar.e = (y0b) s3aVar;
                } else if (s3aVar instanceof g86) {
                    mt7 mt7Var = hyaVar.b;
                    if (mt7Var != null) {
                        mt7Var.b = (g86) s3aVar;
                    } else {
                        hyaVar.f = (g86) s3aVar;
                    }
                } else if (s3aVar instanceof xgc) {
                    hyaVar.g = (xgc) s3aVar;
                } else if (s3aVar instanceof pb3) {
                    mt7 mt7Var2 = hyaVar.b;
                    if (mt7Var2 != null) {
                        mt7Var2.c = (pb3) s3aVar;
                    } else {
                        hyaVar.X = (pb3) s3aVar;
                    }
                } else if (s3aVar instanceof zq6) {
                    mt7 mt7Var3 = hyaVar.b;
                    if (mt7Var3 != null) {
                        mt7Var3.e = (zq6) s3aVar;
                    } else {
                        hyaVar.Y = (zq6) s3aVar;
                    }
                } else if (s3aVar instanceof wk4) {
                    hyaVar.g(true).add(s3aVar);
                } else if (s3aVar instanceof dy8) {
                    hyaVar.i(true).add(s3aVar);
                } else if (s3aVar instanceof s7c) {
                    hyaVar.a = new r7c((s7c) s3aVar);
                    hyaVar.j(true).add(hyaVar.a);
                } else if (s3aVar instanceof is9) {
                    r7c r7cVar = hyaVar.a;
                    if (r7cVar == null) {
                        throw new ParseException("no time specified", 0);
                    }
                    r7cVar.b.add((is9) s3aVar);
                } else if (s3aVar instanceof g5d) {
                    hyaVar.k(true).add(s3aVar);
                } else if (s3aVar instanceof xo0) {
                    mt7 mt7Var4 = hyaVar.b;
                    if (mt7Var4 != null) {
                        mt7Var4.d.add((xo0) s3aVar);
                    } else {
                        hyaVar.e(true).add(s3aVar);
                    }
                } else if (s3aVar instanceof zc0) {
                    mt7 mt7Var5 = hyaVar.b;
                    if (mt7Var5 != null) {
                        mt7Var5.f.add((zc0) s3aVar);
                    } else {
                        hyaVar.d(true).add(s3aVar);
                    }
                } else if (s3aVar instanceof nt7) {
                    hyaVar.b = new mt7();
                    hyaVar.h(true).add(hyaVar.b);
                    hyaVar.b.a = (nt7) s3aVar;
                }
            } catch (SdpException unused) {
                throw new ParseException(s3aVar.b(), 0);
            }
        }
        return hyaVar;
    }

    public SDPAnnounceParser(Vector vector) {
        this.sdpMessage = vector;
    }
}
