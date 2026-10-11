/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadManagerApi$openDownloadVideo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ String $pageFrom;
    final /* synthetic */ String $resourceId;
    int label;

    DownloadManagerApi$openDownloadVideo$1(String string2, String string3, FragmentActivity fragmentActivity, Continuation continuation) {
        this.$resourceId = string2;
        this.$pageFrom = string3;
        this.$activity = fragmentActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        String string3 = this.$pageFrom;
        FragmentActivity fragmentActivity = this.$activity;
        object = new DownloadManagerApi$openDownloadVideo$1(string2, string3, fragmentActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerApi$openDownloadVideo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerApi$openDownloadVideo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        int n8;
        Object object2 = IntrinsicsKt.f();
        int n9 = this.label;
        int n10 = 1;
        if (n9 != 0) {
            if (n9 != n10) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = DownloadEsHelper.m.a();
            String string3 = this.$resourceId;
            this.label = n10;
            object = ((DownloadEsHelper)object).p(string3, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (DownloadBean)object;
        if (object == null) {
            return Unit.a;
        }
        boolean bl = ((DownloadBean)object).isOutside();
        n9 = 2;
        String string4 = "extra_width";
        String string5 = "extra_height";
        String string6 = "extra_page_from";
        String string7 = "extra_name";
        String string8 = "extra_resource_id";
        Object object3 = "extra_url";
        Object object4 = "extra_local_path";
        Object object5 = "/video/detail";
        if (bl) {
            object2 = TheRouter.c((String)object5);
            String string9 = ((DownloadBean)object).getPath();
            object2 = ((Navigator)object2).K((String)object4, string9);
            string9 = ((DownloadBean)object).getUrl();
            object2 = ((Navigator)object2).K((String)object3, string9);
            string9 = ((DownloadBean)object).getResourceId();
            object2 = ((Navigator)object2).K(string8, string9);
            string9 = ((DownloadBean)object).getName();
            object2 = ((Navigator)object2).K(string7, string9);
            string9 = this.$pageFrom;
            object2 = ((Navigator)object2).K(string6, string9);
            n10 = ((DownloadBean)object).getVideoHeight();
            object2 = ((Navigator)object2).F(string5, n10);
            int n11 = ((DownloadBean)object).getVideoWidth();
            object = ((Navigator)object2).F(string4, n11);
            object2 = this.$activity;
            Navigator.x((Navigator)object, (Context)object2, null, n9, null);
            return Unit.a;
        }
        object2 = p.a;
        Object object6 = Utils.a();
        object2 = ((p$a)object2).a((Context)object6);
        int n12 = ((DownloadBean)object).getStatus();
        if (n12 != (n8 = 5)) {
            object2.k((DownloadBean)object);
        }
        object2 = (n12 = ((DownloadBean)object).getStatus()) == n8 ? "" : object2.h((DownloadBean)object);
        object5 = TheRouter.c((String)object5);
        object6 = ((DownloadBean)object).getPath();
        object4 = ((Navigator)object5).K((String)object4, (String)object6);
        object5 = ((DownloadBean)object).getUrl();
        object3 = ((Navigator)object4).K((String)object3, (String)object5);
        object4 = "extra_proxy_url";
        object2 = ((Navigator)object3).K((String)object4, (String)object2);
        object3 = ((DownloadBean)object).getResourceId();
        object2 = ((Navigator)object2).K(string8, (String)object3);
        object3 = ((DownloadBean)object).getSubjectId();
        object2 = ((Navigator)object2).K("extra_subject_id", (String)object3);
        string8 = ((DownloadBean)object).getName();
        object2 = ((Navigator)object2).K(string7, string8);
        string7 = "extra_post_id";
        string8 = ((DownloadBean)object).getPostId();
        object2 = ((Navigator)object2).K(string7, string8);
        int n13 = ((DownloadBean)object).getStatus();
        if (n13 != n8) {
            n10 = 0;
            string2 = null;
        }
        object2 = ((Navigator)object2).z("extra_completed", n10 != 0);
        n13 = ((DownloadBean)object).isSeries() ? 1 : 0;
        object2 = ((Navigator)object2).z("extra_is_series", n13 != 0);
        string2 = this.$pageFrom;
        object2 = ((Navigator)object2).K(string6, string2);
        n10 = ((DownloadBean)object).getVideoHeight();
        object2 = ((Navigator)object2).F(string5, n10);
        int n14 = ((DownloadBean)object).getVideoWidth();
        object = ((Navigator)object2).F(string4, n14);
        object2 = this.$activity;
        Navigator.x((Navigator)object, (Context)object2, null, n9, null);
        return Unit.a;
    }
}

