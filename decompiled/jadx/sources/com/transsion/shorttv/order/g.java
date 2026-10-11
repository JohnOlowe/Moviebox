package com.transsion.shorttv.order;

import com.google.gson.JsonObject;
import com.transsion.shorttv.order.a;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;
import zg.c;

/* compiled from: source */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f65257a = new g();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f65258b = LazyKt.b(new f());

    private g() {
    }

    private final a d() {
        return (a) f65258b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a e() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final Object b(CreatePaynicornOrderReqBean createPaynicornOrderReqBean, Continuation continuation) {
        String str;
        String str2;
        String str3;
        String str4;
        Map<String, String> extStrJson;
        JsonObject jsonObject = new JsonObject();
        Boolean bool = null;
        if (createPaynicornOrderReqBean != null) {
            str = createPaynicornOrderReqBean.getProjectName();
        } else {
            str = null;
        }
        jsonObject.addProperty("project_name", str);
        if (createPaynicornOrderReqBean != null) {
            str2 = createPaynicornOrderReqBean.getSkuId();
        } else {
            str2 = null;
        }
        jsonObject.addProperty("sku_id", str2);
        if (createPaynicornOrderReqBean != null) {
            str3 = createPaynicornOrderReqBean.getUserId();
        } else {
            str3 = null;
        }
        jsonObject.addProperty("user_id", str3);
        if (createPaynicornOrderReqBean != null) {
            str4 = createPaynicornOrderReqBean.getCpFrontPage();
        } else {
            str4 = null;
        }
        jsonObject.addProperty("cp_front_page", str4);
        if (!(createPaynicornOrderReqBean == null || (extStrJson = createPaynicornOrderReqBean.getExtStrJson()) == null)) {
            String jSONObject = new JSONObject(extStrJson).toString();
            Intrinsics.g(jSONObject, "toString(...)");
            jsonObject.addProperty("ext", jSONObject);
        }
        RequestBody.Companion companion = RequestBody.Companion;
        String jsonElement = jsonObject.toString();
        Intrinsics.g(jsonElement, "toString(...)");
        RequestBody create = companion.create(jsonElement, MediaType.Companion.parse("application/json"));
        a d11 = d();
        e eVar = e.f65256a;
        if (createPaynicornOrderReqBean != null) {
            bool = Boxing.a(createPaynicornOrderReqBean.isDebug());
        }
        return a.C0747a.a(d11, (String) null, create, eVar.a(bool), continuation, 1, (Object) null);
    }

    public final Object c(String str, String str2, boolean z10, Continuation continuation) {
        String str3;
        String str4;
        a d11 = d();
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        return a.C0747a.b(d11, (String) null, str3, str4, e.f65256a.a(Boxing.a(z10)), continuation, 1, (Object) null);
    }
}
