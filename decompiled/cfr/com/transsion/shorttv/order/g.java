/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.shorttv.order.a;
import com.transsion.shorttv.order.a$a;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.e;
import com.transsion.shorttv.order.f;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import org.json.JSONObject;
import zg.c;

public final class g {
    public static final g a;
    private static final Lazy b;

    static {
        Object object = new g();
        a = object;
        object = new f();
        b = LazyKt.b((Function0)object);
    }

    private g() {
    }

    public static /* synthetic */ a a() {
        return g.e();
    }

    private final a d() {
        return (a)b.getValue();
    }

    private static final a e() {
        return (a)c.e.a().h(a.class);
    }

    public final Object b(CreatePaynicornOrderReqBean createPaynicornOrderReqBean, Continuation continuation) {
        Object object;
        Object object2 = new JsonObject();
        Boolean bl = null;
        Object object3 = createPaynicornOrderReqBean != null ? createPaynicornOrderReqBean.getProjectName() : null;
        Object object4 = "project_name";
        ((JsonObject)object2).addProperty((String)object4, (String)object3);
        object3 = createPaynicornOrderReqBean != null ? createPaynicornOrderReqBean.getSkuId() : null;
        object4 = "sku_id";
        ((JsonObject)object2).addProperty((String)object4, (String)object3);
        object3 = createPaynicornOrderReqBean != null ? createPaynicornOrderReqBean.getUserId() : null;
        object4 = "user_id";
        ((JsonObject)object2).addProperty((String)object4, (String)object3);
        object3 = createPaynicornOrderReqBean != null ? createPaynicornOrderReqBean.getCpFrontPage() : null;
        object4 = "cp_front_page";
        ((JsonObject)object2).addProperty((String)object4, (String)object3);
        object3 = "toString(...)";
        if (createPaynicornOrderReqBean != null && (object4 = createPaynicornOrderReqBean.getExtStrJson()) != null) {
            object = new JSONObject((Map)object4);
            object4 = ((JSONObject)object).toString();
            Intrinsics.g(object4, (String)object3);
            object = "ext";
            ((JsonObject)object2).addProperty((String)object, (String)object4);
        }
        object4 = RequestBody.Companion;
        object2 = ((JsonElement)object2).toString();
        Intrinsics.g(object2, (String)object3);
        object3 = MediaType.Companion.parse("application/json");
        RequestBody requestBody = ((RequestBody$Companion)object4).create((String)object2, (MediaType)object3);
        object = this.d();
        object2 = e.a;
        if (createPaynicornOrderReqBean != null) {
            boolean bl2 = createPaynicornOrderReqBean.isDebug();
            bl = Boxing.a(bl2);
        }
        String string2 = ((e)object2).a(bl);
        return a$a.a((a)object, null, requestBody, string2, continuation, 1, null);
    }

    public final Object c(String object, String object2, boolean bl, Continuation continuation) {
        a a9 = this.d();
        String string2 = "";
        Object object3 = object == null ? string2 : object;
        Object object4 = object2 == null ? string2 : object2;
        object = e.a;
        object2 = Boxing.a(bl);
        String string3 = ((e)object).a((Boolean)object2);
        return a$a.b(a9, null, (String)object3, (String)object4, string3, continuation, 1, null);
    }
}

