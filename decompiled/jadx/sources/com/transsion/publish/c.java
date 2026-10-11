package com.transsion.publish;

import android.text.TextUtils;
import com.transsion.publish.api.LinkEntity;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import org.jsoup.nodes.Document;
import uh.b;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final a f59333a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final Lazy f59334b = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new b());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a() {
            return (c) c.f59334b.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final c c() {
        return new c();
    }

    private final void e(Runnable runnable) {
        p.f59346b.a().d(runnable);
    }

    private final void f(String str, String str2, String str3, boolean z10) {
        LinkEntity linkEntity = new LinkEntity();
        linkEntity.setTitle(str);
        linkEntity.setCover(str2);
        linkEntity.setUrl(str3);
        linkEntity.setType(4);
        linkEntity.setLoading(z10);
        fp.a aVar = new fp.a();
        aVar.o(4);
        aVar.n(1);
        aVar.p(linkEntity);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
    }

    /* access modifiers changed from: private */
    public static final void h(c cVar, String str) {
        String str2;
        String str3;
        String str4;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        try {
            cVar.f(str2, "", str3, false);
            if (str != null) {
                cVar.i(str);
            }
        } catch (Exception e11) {
            String message = e11.getMessage();
            if (message != null) {
                a.C0299a.f(lg.a.f27369a, "LinkParseManager", message, false, 4, (Object) null);
            }
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                if (str == null) {
                    str = "";
                }
                cVar.f(str4, "", str, true);
            }
        }
    }

    private final void i(String str) {
        Document document = d10.a.a(str).a(true).get();
        Intrinsics.g(document, "get(...)");
        String j12 = document.j1();
        Intrinsics.g(j12, "title(...)");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "LinkParseManager", "title:" + j12, false, 4, (Object) null);
        f(j12, "", str, true);
    }

    public final void g(String str) {
        if (TextUtils.isEmpty(str)) {
            b.f35468a.e("Not a valid link");
        } else {
            e(new a(this, str));
        }
    }
}
