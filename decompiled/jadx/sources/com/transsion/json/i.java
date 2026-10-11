package com.transsion.json;

import java.util.HashMap;
import java.util.Map;

/* compiled from: source */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final Map f1903a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map f1904b = new HashMap();

    private m a() {
        m mVar = new m();
        for (Class cls : this.f1903a.keySet()) {
            mVar.b(cls, (o) this.f1903a.get(cls));
        }
        for (q qVar : this.f1904b.keySet()) {
            mVar.a(qVar, (o) this.f1904b.get(qVar));
        }
        return mVar;
    }

    public Object b(String str, Class cls) {
        return a().j(new l(str).j(), cls);
    }
}
