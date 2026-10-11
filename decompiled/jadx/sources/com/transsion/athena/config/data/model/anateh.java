package com.transsion.athena.config.data.model;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.transsion.athena.taaneh.aethna;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* compiled from: source */
public class anateh {

    /* renamed from: a  reason: collision with root package name */
    private enatha f51897a = new enatha();

    /* renamed from: b  reason: collision with root package name */
    private List<athena> f51898b = new CopyOnWriteArrayList();

    public List<athena> a() {
        return this.f51898b;
    }

    public enatha b() {
        return this.f51897a;
    }

    public List<TidConfigBean> c() {
        ArrayList arrayList = new ArrayList();
        for (athena j11 : this.f51898b) {
            arrayList.addAll(j11.j());
        }
        return arrayList;
    }

    public void d() {
        for (athena next : this.f51898b) {
            next.c(0);
            next.b(-1);
        }
        this.f51897a.f(0);
        this.f51897a.c(-1);
    }

    public String e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("global_config", this.f51897a.j());
            return jSONObject.toString();
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            com.transsion.ga.anateh.a("toJSON", e11);
            return "";
        }
    }

    public void a(List<athena> list) {
        this.f51898b.clear();
        this.f51898b.addAll(list);
    }

    public String a(long j11) {
        return this.f51897a.a(j11);
    }

    public athena a(int i11) {
        if (!anehat.b((Collection<?>) this.f51898b)) {
            return null;
        }
        for (athena next : this.f51898b) {
            if (next.b() == i11) {
                return next;
            }
        }
        return null;
    }

    @Nullable
    public static anateh a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            anateh anateh = new anateh();
            enatha a11 = enatha.a(jSONObject.getJSONObject("global_config"));
            if (a11 != null) {
                anateh.f51897a = a11;
            }
            return anateh;
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            com.transsion.ga.anateh.a("fromJSON", e11);
            return null;
        }
    }
}
