package com.transsion.postdetail.shorttv_pugc.factory;

import com.transsion.mb.config.manager.ConfigBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lg.a;
import sm.f;

/* compiled from: source */
public final class b implements st.b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f58190a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public String a() {
        String str;
        ConfigBean c11 = f.f2508c.a().c("shorts_unlock_config", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "ShortTv", "getUnlockConfig config：" + str, false, 4, (Object) null);
        return str;
    }
}
