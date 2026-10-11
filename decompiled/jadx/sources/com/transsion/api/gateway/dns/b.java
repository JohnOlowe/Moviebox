package com.transsion.api.gateway.dns;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: source */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public String f51834a;

    /* renamed from: b  reason: collision with root package name */
    public CopyOnWriteArrayList f51835b = new CopyOnWriteArrayList();

    public b(String str) {
        this.f51834a = str;
    }

    public void a(String str, int i11) {
        d dVar;
        synchronized (b.class) {
            try {
                Iterator it = this.f51835b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        dVar = null;
                        break;
                    }
                    dVar = (d) it.next();
                    if (dVar.f51838b.equals(str)) {
                        break;
                    }
                }
            } finally {
                while (true) {
                }
            }
        }
        synchronized (b.class) {
            if (dVar == null) {
                try {
                    this.f51835b.add(new d(str, i11));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public b(b bVar) {
        this.f51834a = bVar.f51834a;
        Iterator it = bVar.f51835b.iterator();
        while (it.hasNext()) {
            this.f51835b.add(new d((d) it.next()));
        }
    }
}
