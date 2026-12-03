package defpackage;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class if3 implements KSerializer {
    public final /* synthetic */ int a = 2;
    public final Object b;
    public Object c;
    public final Object d;

    public if3(ms2 ms2Var, KSerializer[] kSerializerArr) {
        this.b = ms2Var;
        List listAsList = Arrays.asList(kSerializerArr);
        listAsList.getClass();
        this.c = listAsList;
        SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[0];
        if (sob.K("kotlinx.serialization.ContextualSerializer")) {
            oq3.n("Blank serial names are prohibited");
            throw null;
        }
        cpb cpbVar = cpb.d;
        hva hvaVar = hva.d;
        if (hvaVar == cpbVar) {
            oq3.n("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            throw null;
        }
        ns2 ns2Var = new ns2("kotlinx.serialization.ContextualSerializer");
        ns2Var.b = bn4.a;
        this.d = new xe3(new gva("kotlinx.serialization.ContextualSerializer", hvaVar, ns2Var.c.size(), x40.M(serialDescriptorArr), ns2Var), ms2Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ms2 ms2Var = (ms2) obj;
                KSerializer kSerializerB = decoder.a().b(ms2Var, (List) this.c);
                if (kSerializerB != null) {
                    return decoder.t(kSerializerB);
                }
                throw new SerializationException(qcf.e(ms2Var));
            case 1:
                Enum[] enumArr = (Enum[]) obj;
                int iH = decoder.h(getDescriptor());
                if (iH >= 0 && iH < enumArr.length) {
                    return enumArr[iH];
                }
                throw new SerializationException(iH + " is not among valid " + getDescriptor().b() + " enum values, values size is " + enumArr.length);
            default:
                SerialDescriptor descriptor = getDescriptor();
                k53 k53VarC = decoder.c(descriptor);
                int iW = k53VarC.w(getDescriptor());
                if (iW != -1) {
                    throw new SerializationException(oe9.j(iW, "Unexpected index "));
                }
                k53VarC.b(descriptor);
                return obj;
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        switch (this.a) {
            case 0:
                return (xe3) this.d;
            case 1:
                return (SerialDescriptor) ((xub) this.d).getValue();
            default:
                return (SerialDescriptor) ((ex6) this.d).getValue();
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                obj.getClass();
                ms2 ms2Var = (ms2) obj2;
                KSerializer kSerializerB = encoder.a().b(ms2Var, (List) this.c);
                if (kSerializerB == null) {
                    throw new SerializationException(qcf.e(ms2Var));
                }
                encoder.y(kSerializerB, obj);
                return;
            case 1:
                Enum r5 = (Enum) obj;
                r5.getClass();
                Enum[] enumArr = (Enum[]) obj2;
                int iB = x40.B(enumArr, r5);
                if (iB != -1) {
                    encoder.t(getDescriptor(), iB);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(r5);
                String strB = getDescriptor().b();
                String string = Arrays.toString(enumArr);
                string.getClass();
                sb.append(" is not a valid enum ");
                sb.append(strB);
                sb.append(", must be one of ");
                sb.append(string);
                throw new SerializationException(sb.toString());
            default:
                obj.getClass();
                encoder.c(getDescriptor()).b(getDescriptor());
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().b() + '>';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public if3(String str, Object obj, Annotation[] annotationArr) {
        this(str, obj);
        obj.getClass();
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.c = listAsList;
    }

    public if3(String str, Object obj) {
        obj.getClass();
        this.b = obj;
        this.c = bn4.a;
        this.d = tob.c(d17.a, new ge6(20, str, this));
    }

    public if3(Enum[] enumArr, String str) {
        enumArr.getClass();
        this.b = enumArr;
        this.d = new xub(new y53(13, this, str));
    }
}
