/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.dialog.LocalFileErrorDialog;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import com.transsnet.downloader.util.y;
import com.transsnet.downloader.util.z;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import nh.m;
import uh.b;
import uh.b$a;

final class LocalVideoNotExistUtil$showErrorDialog$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $contextI;
    final /* synthetic */ boolean $isSeries;
    final /* synthetic */ String $path;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ boolean $seriesCollection;
    final /* synthetic */ List $seriesCollectionList;
    final /* synthetic */ int $seriesPosition;
    int label;

    LocalVideoNotExistUtil$showErrorDialog$1(Context context, boolean bl, String string2, List list2, String string3, boolean bl2, int n8, Continuation continuation) {
        this.$contextI = context;
        this.$seriesCollection = bl;
        this.$resourceId = string2;
        this.$seriesCollectionList = list2;
        this.$path = string3;
        this.$isSeries = bl2;
        this.$seriesPosition = n8;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(boolean bl, Context context, String string2, List list2, String string3, boolean bl2, int n8, int n9) {
        return LocalVideoNotExistUtil$showErrorDialog$1.g(bl, context, string2, list2, string3, bl2, n8, n9);
    }

    public static /* synthetic */ Unit d(String string2, String string3, boolean bl, int n8, String string4) {
        return LocalVideoNotExistUtil$showErrorDialog$1.h(string2, string3, bl, n8, string4);
    }

    private static final Unit g(boolean bl, Context object, String string2, List list2, String string3, boolean bl2, int n8, int n9) {
        Iterator iterator = object;
        Object object2 = string2;
        Object object3 = list2;
        int n10 = n9;
        int n11 = 1;
        if (n9 != n11) {
            int n12 = 2;
            if (n9 == n12) {
                if (bl) {
                    if (list2 != null) {
                        boolean bl3;
                        iterator = list2;
                        iterator = ((Iterable)list2).iterator();
                        while (bl3 = iterator.hasNext()) {
                            object2 = (DownloadBean)iterator.next();
                            int n13 = ((DownloadBean)object2).getStatus();
                            if (n13 >= (n10 = 10)) continue;
                            object3 = LocalVideoNotExistUtil.a;
                            String string4 = ((DownloadBean)object2).getResourceId();
                            if (string4 == null) {
                                string4 = ((DownloadBean)object2).getUrl();
                            }
                            String string5 = ((DownloadBean)object2).getPath();
                            int n14 = -1;
                            object2 = ((DownloadBean)object2).getSubjectId();
                            boolean bl4 = false;
                            Object var20_29 = null;
                            object = string4;
                            string2 = string5;
                            list2 = null;
                            LocalVideoNotExistUtil.f((LocalVideoNotExistUtil)object3, string4, string5, false, n14, (String)object2);
                        }
                    }
                } else {
                    iterator = LocalVideoNotExistUtil.a;
                    int n15 = 16;
                    boolean bl5 = false;
                    boolean bl6 = false;
                    Object var22_35 = null;
                    object3 = string3;
                    n10 = bl2 ? 1 : 0;
                    n11 = n8;
                    LocalVideoNotExistUtil.n(iterator, string2, string3, bl2, n8, null, n15, null);
                }
            }
        } else {
            Object object4 = m.a;
            n10 = ((m)object4).e() ? 1 : 0;
            if (n10 == 0) {
                iterator = b.a;
                int n16 = R$string.no_network_toast;
                ((b$a)((Object)iterator)).d(n16);
                return Unit.a;
            }
            if (bl) {
                object4 = a.a;
                int n17 = 4;
                boolean bl7 = false;
                String string6 = "LocalVideoNotExistUtil";
                String string7 = "\u5408\u96c6\u5217\u8868, \u5c55\u793a\u8def\u5f84\u9009\u62e9\u5f39\u7a97";
                boolean bl8 = false;
                Object var20_30 = null;
                a$a.f((a$a)object4, string6, string7, false, n17, null);
                object4 = LocalVideoNotExistUtil.a;
                LocalVideoNotExistUtil.i((LocalVideoNotExistUtil)object4, (Context)object, string2, list2);
            } else {
                Object object5 = a.a;
                int n18 = 4;
                String string8 = "LocalVideoNotExistUtil";
                String string9 = "\u5355\u8d44\u6e90, \u5c55\u793a\u8def\u5f84\u9009\u62e9\u5f39\u7a97";
                boolean bl9 = false;
                a$a.f((a$a)object5, string8, string9, false, n18, null);
                object3 = LocalVideoNotExistUtil.a;
                object5 = string3;
                boolean bl10 = bl2;
                int n19 = n8;
                object4 = new z(string2, string3, bl2, n8);
                n11 = 0;
                object5 = null;
                LocalVideoNotExistUtil.e((LocalVideoNotExistUtil)object3, (Context)object, string2, null, (Function1)object4);
            }
        }
        return Unit.a;
    }

    private static final Unit h(String string2, String string3, boolean bl, int n8, String object) {
        object = a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("\u5355\u8d44\u6e90, \u672c\u5730\u6e90\u6587\u4ef6\u4e0d\u5b58\u5728\uff0c\u5f00\u59cb\u91cd\u65b0\u4e0b\u8f7d, resourceId = ");
        charSequence.append(string2);
        charSequence.append("\uff0cpath =");
        charSequence.append(string3);
        charSequence = charSequence.toString();
        ((a$a)object).i("long_video_play", (String)charSequence, true);
        LocalVideoNotExistUtil.g(LocalVideoNotExistUtil.a, string2, string3, bl, n8);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$contextI;
        boolean bl = this.$seriesCollection;
        String string2 = this.$resourceId;
        List list2 = this.$seriesCollectionList;
        String string3 = this.$path;
        boolean bl2 = this.$isSeries;
        int n8 = this.$seriesPosition;
        object = new LocalVideoNotExistUtil$showErrorDialog$1(context, bl, string2, list2, string3, bl2, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoNotExistUtil$showErrorDialog$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoNotExistUtil$showErrorDialog$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = new LocalFileErrorDialog();
            Context context = this.$contextI;
            boolean bl = this.$seriesCollection;
            String string2 = this.$resourceId;
            List list2 = this.$seriesCollectionList;
            String string3 = this.$path;
            boolean bl2 = this.$isSeries;
            int n9 = this.$seriesPosition;
            y y8 = new y(bl, context, string2, list2, string3, bl2, n9);
            ((LocalFileErrorDialog)object).v0(y8);
            ((BaseDialog)object).k0(context, "LocalFileErrorDialog");
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

