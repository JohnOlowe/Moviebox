/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import android.os.BaseBundle;
import android.os.Bundle;
import com.blankj.utilcode.util.o;
import com.transsion.lib_web.download_render.utils.DownloadData;
import hj.i;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ReportUtil$reportManifestDownload$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Map $datas;
    int label;

    ReportUtil$reportManifestDownload$1(Map map2, Continuation continuation) {
        this.$datas = map2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Map map2 = this.$datas;
        object = new ReportUtil$reportManifestDownload$1(map2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ReportUtil$reportManifestDownload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ReportUtil$reportManifestDownload$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            int n9;
            ResultKt.b(object);
            object = new ArrayList();
            Object object3 = this.$datas.entrySet().iterator();
            while ((n9 = object3.hasNext()) != 0) {
                object2 = object3.next();
                LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
                Object object4 = object2.getKey();
                linkedHashMap.put("url", object4);
                object4 = ((DownloadData)object2.getValue()).getVersion();
                linkedHashMap.put("version", object4);
                int n10 = ((DownloadData)object2.getValue()).getTotalFiles();
                object4 = Boxing.d(n10);
                String string2 = "tfs";
                linkedHashMap.put(string2, object4);
                n9 = ((DownloadData)object2.getValue()).getDownloadFiles();
                object2 = Boxing.d(n9);
                object4 = "tdedfs";
                linkedHashMap.put((String)object4, object2);
                ((ArrayList)object).add(linkedHashMap);
            }
            object3 = new Bundle();
            object = TuplesKt.a("pageList", object);
            object2 = new Pair[]{object};
            object = o.j(MapsKt.j(object2));
            ((BaseBundle)object3).putString("ext", (String)object);
            i.a.h("pages_download", (Bundle)object3, 2337);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

