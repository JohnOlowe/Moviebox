/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search;

import ak.k;
import ak.t;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.style.ImageSpan;
import androidx.fragment.app.FragmentActivity;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.R$drawable;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import kotlin.jvm.internal.Intrinsics;

public abstract class f {
    public static final ImageSpan a(Context context, int n8) {
        Object object = "context";
        Intrinsics.h(context, (String)object);
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 29;
        if (n9 >= n10) {
            n10 = 2;
            object = new ImageSpan(context, n8, n10);
        } else {
            n10 = 1;
            object = new ImageSpan(context, n8, n10);
        }
        return object;
    }

    public static final ImageSpan b(Context context) {
        ImageSpan imageSpan;
        String string2 = "context";
        Intrinsics.h(context, string2);
        int n8 = R$drawable.ic_search_result_split;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 29;
        if (n9 >= n10) {
            n10 = 2;
            imageSpan = new ImageSpan(context, n8, n10);
        } else {
            n10 = 1;
            imageSpan = new ImageSpan(context, n8, n10);
        }
        return imageSpan;
    }

    public static final void c(Subject object, String object2) {
        Object object3 = "playModule";
        Intrinsics.h(object2, (String)object3);
        if (object == null) {
            return;
        }
        boolean bl = ((Subject)object).isJumpBrowser();
        if (bl) {
            if ((object = ((Subject)object).getPlayUrl()) != null && (object = ((PlayUrl)object).getPlayUrl()) != null) {
                k.i((String)object);
            }
        } else {
            bl = ((Subject)object).isJumpWebview();
            boolean bl2 = true;
            if (bl) {
                if ((object = ((Subject)object).getPlayUrl()) != null && (object = ((PlayUrl)object).getPlayUrl()) != null) {
                    object2 = null;
                    k.h((String)object, null, bl2 ? 1 : 0, null);
                }
            } else {
                int n8;
                object3 = TheRouter.c("/movie/detail");
                Object object4 = ((Subject)object).getSubjectType();
                if (object4 != null) {
                    n8 = (Integer)object4;
                } else {
                    object4 = SubjectType.MOVIE;
                    n8 = ((SubjectType)((Object)object4)).getValue();
                }
                object3 = ((Navigator)object3).F("subject_type", n8);
                String string2 = ((Subject)object).getSubjectId();
                object3 = ((Navigator)object3).K("id", string2);
                object4 = "module_name";
                object2 = ((Navigator)object3).K((String)object4, (String)object2);
                n8 = ((Subject)object).getSeason();
                object2 = ((Navigator)object2).F("season", n8).z("autoPlay", bl2);
                object3 = "ops";
                object = ((Subject)object).getOps();
                object = ((Navigator)object2).K((String)object3, (String)object);
                k.p((Navigator)object);
            }
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public static final String d(Subject subject, String string2, Context context, String string3) {
        void var20_29;
        int n8;
        int n9;
        int n10;
        int n11;
        Object object;
        Subject subject2 = subject;
        Object object2 = context;
        Object object3 = string3;
        String string4 = string2;
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(context, "context");
        Object object4 = "playModule";
        Intrinsics.h(string3, (String)object4);
        String string5 = "download_subject";
        if (subject != null) {
            object4 = subject.getSubjectType();
            object = SubjectType.SHORT_TV;
            n11 = ((SubjectType)((Object)object)).getValue();
            if (object4 != null && (n10 = ((Integer)object4).intValue()) == n11) {
                object3 = DownloadManagerApi.j.a();
                object4 = context;
                object4 = (FragmentActivity)context;
                object = subject.getOps();
                int n12 = 384;
                boolean bl = false;
                String string6 = "download_subject";
                object2 = string2;
                string4 = "";
                String string7 = string6;
                boolean bl2 = true;
                Object var18_24 = null;
                DownloadManagerApi.e0((DownloadManagerApi)object3, (FragmentActivity)object4, string2, string4, (String)object, string6, bl2, subject, null, null, n12, null);
                return string5;
            }
        }
        object4 = t.a;
        n10 = ((t)object4).b();
        String string8 = "play_subject";
        if (n10 != 0) {
            f.c(subject2, (String)object3);
            return string8;
        }
        object3 = DownloadManagerApi.j;
        DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object3).a();
        n10 = 0;
        object4 = null;
        if (subject2 != null) {
            object = subject.getSubjectId();
            Object object5 = object;
        } else {
            Object var20_28 = null;
        }
        Object object6 = subject2 != null && (object = subject.getResourceDetector()) != null ? (object = ((ResourceDetectors)object).getResourceId()) : null;
        n11 = 0;
        object = null;
        int n13 = subject2 != null && (n9 = subject.isSeries()) == (n8 = 1) ? n8 : 0;
        int n14 = 8;
        n11 = DownloadManagerApi.x0(downloadManagerApi, (String)var20_29, (String)object6, n13 != 0, false, n14, null) ? 1 : 0;
        if (n11 != 0) {
            if (subject2 == null) return string8;
            object4 = subject.getSubjectId();
            if (object4 == null) return string8;
            object3 = ((DownloadManagerApi$a)object3).a();
            n9 = 8;
            n8 = 0;
            Object var15_18 = null;
            n11 = 0;
            object = null;
            object2 = context;
            string4 = string2;
            DownloadManagerApi.z0((DownloadManagerApi)object3, (String)object4, context, string2, null, n9, null);
            return string8;
        }
        object3 = ((DownloadManagerApi$a)object3).a();
        object2 = (FragmentActivity)object2;
        if (subject2 != null) {
            object4 = subject.getOps();
        }
        Object object7 = object4;
        if (subject2 == null || (object4 = subject.getResourceDetector()) == null || (object4 = ((ResourceDetectors)object4).getResourceLink()) == null) {
            object4 = "";
        }
        Object object8 = object4;
        int n15 = 960;
        n11 = 0;
        object = null;
        downloadManagerApi = null;
        object4 = object2;
        object2 = subject;
        string4 = string2;
        subject2 = null;
        string8 = null;
        boolean bl = false;
        DownloadManagerApi.M((DownloadManagerApi)object3, (FragmentActivity)object4, subject, string2, null, (String)object7, (String)object8, null, null, null, false, n15, null);
        return string5;
    }

    /*
     * WARNING - void declaration
     */
    public static final boolean e(Resources object) {
        void var2_5;
        String string2 = "resources";
        Intrinsics.h(object, string2);
        object = ((Resources)object).getConfiguration();
        int bl = ((Configuration)object).screenLayout & 0xF;
        int n8 = 3;
        if (bl >= n8) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            object = null;
        }
        return (boolean)var2_5;
    }
}

