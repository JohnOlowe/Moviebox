package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private a f51502a;

    /* renamed from: com.transsion.ad.monopoly.intercept.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0658a {

        /* renamed from: a  reason: collision with root package name */
        private a f51503a;

        /* renamed from: b  reason: collision with root package name */
        private a f51504b;

        public final C0658a a(a aVar) {
            if (this.f51503a == null) {
                this.f51504b = aVar;
                this.f51503a = aVar;
                return this;
            }
            a aVar2 = this.f51504b;
            if (aVar2 != null) {
                aVar2.f(aVar);
            }
            this.f51504b = aVar;
            return this;
        }

        public final a b() {
            return this.f51503a;
        }
    }

    /* access modifiers changed from: private */
    public final void f(a aVar) {
        this.f51502a = aVar;
    }

    public abstract Object b(String str, MbAdDbPlans mbAdDbPlans, Map map, Continuation continuation);

    public final a c() {
        return this.f51502a;
    }

    /* access modifiers changed from: protected */
    public final String d() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: protected */
    public final AdPlansHitResponse e() {
        return new AdPlansHitResponse(true, "default");
    }
}
