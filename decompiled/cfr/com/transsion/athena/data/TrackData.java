/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.data.TrackData$athena;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.AthenaAnalytics$b;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class TrackData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final int TRACK_ADD = 1;
    public static final int TRACK_APPEND = 2;
    public static final int TRACK_NORMAL;
    private JSONObject a;
    private int b;
    private float c;

    static {
        TrackData$athena trackData$athena = new TrackData$athena();
        CREATOR = trackData$athena;
    }

    public TrackData() {
        JSONObject jSONObject;
        this.b = 0;
        this.c = 1.0f;
        this.a = jSONObject = new JSONObject();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TrackData(int n8, String string2) {
        JSONException jSONException2;
        block3: {
            JSONObject jSONObject;
            float f9;
            this.c = f9 = 1.0f;
            this.b = n8;
            try {
                n8 = TextUtils.isEmpty(string2) ? '\u0001' : '\u0000';
                if (n8 != 0) {
                    JSONObject jSONObject2;
                    this.a = jSONObject2 = new JSONObject();
                    return;
                }
            }
            catch (JSONException jSONException2) {
                break block3;
            }
            this.a = jSONObject = new JSONObject(string2);
            return;
        }
        jSONException2.printStackTrace();
    }

    public TrackData(int n8, JSONObject jSONObject) {
        this.c = 1.0f;
        this.b = n8;
        this.a = jSONObject;
    }

    public TrackData(Bundle bundle) {
        float f9;
        this.b = 0;
        this.c = f9 = 1.0f;
        Object object = new JSONObject();
        this.a = object;
        if (bundle != null) {
            boolean bl;
            object = bundle.keySet().iterator();
            while (bl = object.hasNext()) {
                String string2 = (String)object.next();
                String string3 = String.valueOf(bundle.get(string2));
                this.add(string2, string3);
            }
        }
    }

    protected TrackData(Parcel parcel) {
        float f9;
        JSONObject jSONObject = null;
        this.b = 0;
        int n8 = 1065353216;
        this.c = f9 = 1.0f;
        n8 = parcel.readInt();
        this.b = n8;
        String string2 = parcel.readString();
        jSONObject = new JSONObject(string2);
        this.a = jSONObject;
        float f10 = parcel.readFloat();
        try {
            this.c = f10;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
    }

    public JSONObject a() {
        return this.a;
    }

    public void a(float f9) {
        this.c = f9;
    }

    public TrackData add(String string2, double d9) {
        return this.add(string2, d9, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TrackData add(String string2, double d9, int n8) {
        Exception exception2;
        block7: {
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "_";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            if (n8 != 0) {
                this.b = n8;
            }
            if (n8 != 0) {
                int n9 = 1;
                string3 = "&";
                if (n8 != n9) {
                    n9 = 2;
                    if (n8 != n9) {
                        return this;
                    }
                    try {
                        JSONObject jSONObject = this.a;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(string2);
                        stringBuilder.append(string3);
                        string2 = "append";
                        stringBuilder.append(string2);
                        string2 = stringBuilder.toString();
                        jSONObject.put(string2, d9);
                        return this;
                    }
                    catch (Exception exception2) {}
                    break block7;
                } else {
                    JSONObject jSONObject = this.a;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(string3);
                    string2 = "add";
                    stringBuilder.append(string2);
                    string2 = stringBuilder.toString();
                    jSONObject.put(string2, d9);
                    return this;
                }
            }
            JSONObject jSONObject = this.a;
            jSONObject.put(string2, d9);
            return this;
        }
        String string4 = Log.getStackTraceString(exception2);
        aethna.b(string4);
        return this;
    }

    public TrackData add(String string2, int n8) {
        return this.add(string2, n8, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TrackData add(String string2, int n8, int n9) {
        Exception exception2;
        block7: {
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "_";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            if (n9 != 0) {
                this.b = n9;
            }
            if (n9 != 0) {
                int n10 = 1;
                string3 = "&";
                if (n9 != n10) {
                    n10 = 2;
                    if (n9 != n10) {
                        return this;
                    }
                    try {
                        JSONObject jSONObject = this.a;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(string2);
                        stringBuilder.append(string3);
                        string2 = "append";
                        stringBuilder.append(string2);
                        string2 = stringBuilder.toString();
                        jSONObject.put(string2, n8);
                        return this;
                    }
                    catch (Exception exception2) {}
                    break block7;
                } else {
                    JSONObject jSONObject = this.a;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(string3);
                    string2 = "add";
                    stringBuilder.append(string2);
                    string2 = stringBuilder.toString();
                    jSONObject.put(string2, n8);
                    return this;
                }
            }
            JSONObject jSONObject = this.a;
            jSONObject.put(string2, n8);
            return this;
        }
        String string4 = Log.getStackTraceString(exception2);
        aethna.b(string4);
        return this;
    }

    public TrackData add(String string2, long l8) {
        return this.add(string2, l8, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TrackData add(String string2, long l8, int n8) {
        Exception exception2;
        block7: {
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "_";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            if (n8 != 0) {
                this.b = n8;
            }
            if (n8 != 0) {
                int n9 = 1;
                string3 = "&";
                if (n8 != n9) {
                    n9 = 2;
                    if (n8 != n9) {
                        return this;
                    }
                    try {
                        JSONObject jSONObject = this.a;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(string2);
                        stringBuilder.append(string3);
                        string2 = "append";
                        stringBuilder.append(string2);
                        string2 = stringBuilder.toString();
                        jSONObject.put(string2, l8);
                        return this;
                    }
                    catch (Exception exception2) {}
                    break block7;
                } else {
                    JSONObject jSONObject = this.a;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(string3);
                    string2 = "add";
                    stringBuilder.append(string2);
                    string2 = stringBuilder.toString();
                    jSONObject.put(string2, l8);
                    return this;
                }
            }
            JSONObject jSONObject = this.a;
            jSONObject.put(string2, l8);
            return this;
        }
        String string4 = Log.getStackTraceString(exception2);
        aethna.b(string4);
        return this;
    }

    public TrackData add(String string2, Bundle bundle) {
        return this.add(string2, bundle, 0);
    }

    /*
     * Exception decompiling
     */
    public TrackData add(String var1_1, Bundle var2_4, int var3_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 14[TRYBLOCK] [15 : 231->234)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public TrackData add(String string2, Number number) {
        return this.add(string2, number, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TrackData add(String string2, Number number, int n8) {
        Exception exception2;
        block7: {
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "_";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            if (n8 != 0) {
                this.b = n8;
            }
            if (n8 != 0) {
                int n9 = 1;
                string3 = "&";
                if (n8 != n9) {
                    n9 = 2;
                    if (n8 != n9) {
                        return this;
                    }
                    try {
                        JSONObject jSONObject = this.a;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(string2);
                        stringBuilder.append(string3);
                        string2 = "append";
                        stringBuilder.append(string2);
                        string2 = stringBuilder.toString();
                        jSONObject.put(string2, number);
                        return this;
                    }
                    catch (Exception exception2) {}
                    break block7;
                } else {
                    JSONObject jSONObject = this.a;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(string3);
                    string2 = "add";
                    stringBuilder.append(string2);
                    string2 = stringBuilder.toString();
                    jSONObject.put(string2, number);
                    return this;
                }
            }
            JSONObject jSONObject = this.a;
            jSONObject.put(string2, number);
            return this;
        }
        String string4 = Log.getStackTraceString(exception2);
        aethna.b(string4);
        return this;
    }

    public TrackData add(String string2, String string3) {
        if (string3 == null) {
            string3 = "null";
        }
        return this.add(string2, string3, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TrackData add(String object, String string2, int n8) {
        Exception exception2;
        block7: {
            Object object2 = new StringBuilder();
            String string3 = "_";
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            if (n8 != 0) {
                this.b = n8;
            }
            if (n8 != 0) {
                int n9 = 1;
                if (n8 != n9) {
                    n9 = 2;
                    if (n8 != n9) {
                        return this;
                    }
                    try {
                        JSONObject jSONObject = this.a;
                        object2 = new StringBuilder();
                        ((StringBuilder)object2).append((String)object);
                        object = "&";
                        ((StringBuilder)object2).append((String)object);
                        object = "append";
                        ((StringBuilder)object2).append((String)object);
                        object = ((StringBuilder)object2).toString();
                        object2 = AthenaAnalytics.M();
                        string2 = object2.a(string2);
                        jSONObject.put((String)object, string2);
                        return this;
                    }
                    catch (Exception exception2) {}
                    break block7;
                } else {
                    string2 = "json object can not set TRACK_ADD flag";
                    object = new IllegalArgumentException(string2);
                    throw object;
                }
            }
            JSONObject jSONObject = this.a;
            object2 = AthenaAnalytics.M();
            string2 = object2.a(string2);
            jSONObject.put((String)object, string2);
            return this;
        }
        String string4 = Log.getStackTraceString(exception2);
        aethna.b(string4);
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TrackData add(String string2, List object) {
        Object object2 = new StringBuilder();
        String string3 = "_";
        ((StringBuilder)object2).append(string3);
        ((StringBuilder)object2).append(string2);
        string2 = ((StringBuilder)object2).toString();
        try {
            object2 = new JSONArray();
            object = object.iterator();
            while (true) {
                boolean bl;
                JSONObject jSONObject;
                Object object3;
                Object object4;
                boolean bl2;
                if (bl2 = object.hasNext()) {
                    object4 = object.next();
                    object4 = (Bundle)object4;
                    object3 = ((BaseBundle)object4).keySet();
                    jSONObject = new JSONObject();
                    object3 = object3.iterator();
                } else {
                    object = this.a;
                    ((JSONObject)object).put(string2, object2);
                    return this;
                }
                while (bl = object3.hasNext()) {
                    Object object5 = object3.next();
                    Object object6 = ((BaseBundle)object4).get((String)(object5 = (String)object5));
                    boolean bl3 = object6 instanceof String;
                    if (bl3) {
                        object6 = new StringBuilder();
                        ((StringBuilder)object6).append(string3);
                        ((StringBuilder)object6).append((String)object5);
                        object6 = ((StringBuilder)object6).toString();
                        AthenaAnalytics$b athenaAnalytics$b = AthenaAnalytics.M();
                        object5 = ((BaseBundle)object4).get((String)object5);
                        object5 = (String)object5;
                        object5 = athenaAnalytics$b.a((String)object5);
                        jSONObject.put((String)object6, object5);
                        continue;
                    }
                    object6 = new StringBuilder();
                    ((StringBuilder)object6).append(string3);
                    ((StringBuilder)object6).append((String)object5);
                    object6 = ((StringBuilder)object6).toString();
                    object5 = ((BaseBundle)object4).get((String)object5);
                    jSONObject.put((String)object6, object5);
                }
                ((JSONArray)object2).put(jSONObject);
            }
        }
        catch (Exception exception) {}
        String string4 = Log.getStackTraceString(exception);
        aethna.b(string4);
        return this;
    }

    public TrackData add(String string2, boolean bl) {
        return this.add(string2, bl, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TrackData add(String object, boolean bl, int n8) {
        Exception exception2;
        block7: {
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "_";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            if (n8 != 0) {
                this.b = n8;
            }
            if (n8 != 0) {
                int n9 = 1;
                if (n8 != n9) {
                    n9 = 2;
                    if (n8 != n9) {
                        return this;
                    }
                    try {
                        JSONObject jSONObject = this.a;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append((String)object);
                        object = "&";
                        stringBuilder.append((String)object);
                        object = "append";
                        stringBuilder.append((String)object);
                        object = stringBuilder.toString();
                        jSONObject.put((String)object, bl);
                        return this;
                    }
                    catch (Exception exception2) {}
                    break block7;
                } else {
                    String string3 = "json object can not set TRACK_ADD flag";
                    object = new IllegalArgumentException(string3);
                    throw object;
                }
            }
            JSONObject jSONObject = this.a;
            jSONObject.put((String)object, bl);
            return this;
        }
        String string4 = Log.getStackTraceString(exception2);
        aethna.b(string4);
        return this;
    }

    public float b() {
        return this.c;
    }

    public int c() {
        Object object;
        int n8 = 4;
        try {
            object = this.a;
        }
        catch (Exception exception) {
            return n8;
        }
        object = ((JSONObject)object).toString();
        object = ((String)object).getBytes();
        return ((Object)object).length + n8;
    }

    public int d() {
        return this.b;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        n8 = this.b;
        parcel.writeInt(n8);
        String string2 = this.a.toString();
        parcel.writeString(string2);
        float f9 = this.c;
        parcel.writeFloat(f9);
    }
}

