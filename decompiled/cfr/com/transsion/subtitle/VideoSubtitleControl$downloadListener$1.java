/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.VideoSubtitleControl$downloadListener$1$onComplete$1;
import com.transsion.subtitle.VideoSubtitleControl$downloadListener$1$onSaveDownload$1;
import com.transsion.subtitle.f;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.a$a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class VideoSubtitleControl$downloadListener$1
implements a {
    final /* synthetic */ VideoSubtitleControl a;

    VideoSubtitleControl$downloadListener$1(VideoSubtitleControl videoSubtitleControl) {
        this.a = videoSubtitleControl;
    }

    public static /* synthetic */ void a(SubtitleDownloadTable subtitleDownloadTable, VideoSubtitleControl videoSubtitleControl) {
        VideoSubtitleControl$downloadListener$1.f(subtitleDownloadTable, videoSubtitleControl);
    }

    public static final /* synthetic */ void b(VideoSubtitleControl$downloadListener$1 videoSubtitleControl$downloadListener$1, eu.a a9) {
        videoSubtitleControl$downloadListener$1.e(a9);
    }

    public static final /* synthetic */ void c(VideoSubtitleControl$downloadListener$1 videoSubtitleControl$downloadListener$1) {
        videoSubtitleControl$downloadListener$1.g();
    }

    public static final /* synthetic */ void d(VideoSubtitleControl$downloadListener$1 videoSubtitleControl$downloadListener$1, eu.a a9) {
        videoSubtitleControl$downloadListener$1.h(a9);
    }

    /*
     * Unable to fully structure code
     */
    private final void e(eu.a var1_1) {
        var2_2 = ((Iterable)VideoSubtitleControl.p(this.a)).iterator();
        var3_3 = false;
        var4_4 = null;
        var5_5 = false;
        var6_6 = null;
        var7_7 = false;
        var8_8 = null;
        while (true) {
            var9_9 = var2_2.hasNext();
            var10_10 = "1st";
            var11_11 = "2nd";
            var12_12 = true;
            if (!var9_9) break;
            var13_13 = (eu.a)var2_2.next();
            var14_14 = var13_13.a();
            var15_15 = TextUtils.equals((CharSequence)var14_14, (CharSequence)var10_10);
            if (var15_15) {
                var5_5 = var12_12;
            }
            if (!(var9_9 = TextUtils.equals((CharSequence)(var13_13 = var13_13.a()), var11_11))) continue;
            var7_7 = var12_12;
        }
        if (!var5_5) {
            var2_2 = com.transsion.subtitle.a.a;
            var4_4 = this.a.getClass().getSimpleName();
            var6_6 = new StringBuilder();
            var6_6.append(var4_4);
            var6_6.append(" --> subtitleSelectFromSearch() --> \u4e00\u4e2a\u90fd\u6ca1\u6709 --> \u76f4\u63a5\u6dfb\u52a0\u5230\u7b2c\u4e00\u4e2a");
            var4_4 = var6_6.toString();
            var2_2.a(var4_4);
            VideoSubtitleControl.q(this.a).clear();
            var2_2 = VideoSubtitleControl.u(this.a);
            var4_4 = "top";
            var2_2 = (SimpleSubtitleView)var2_2.get(var4_4);
            var3_3 = var12_12;
        } else {
            var2_2 = "bottom";
            if (!var7_7) {
                var6_6 = com.transsion.subtitle.a.a;
                var8_8 = this.a.getClass().getSimpleName();
                var13_13 = new StringBuilder();
                var13_13.append((String)var8_8);
                var13_13.append(" --> subtitleSelectFromSearch() --> \u6ca1\u6709\u7b2c\u4e8c\u4e2a --> \u76f4\u63a5\u6dfb\u52a0\u5230\u7b2c\u4e8c\u4e2a");
                var8_8 = var13_13.toString();
                var6_6.a((String)var8_8);
                var6_6 = VideoSubtitleControl.u(this.a);
                var2_2 = (SimpleSubtitleView)var6_6.get(var2_2);
lbl51:
                // 2 sources

                while (true) {
                    var10_10 = var11_11;
                    break;
                }
            } else {
                var10_10 = "";
                if (var7_7) {
                    var6_6 = VideoSubtitleControl.p(this.a);
                    var8_8 = this.a;
                    var6_6 = var6_6.iterator();
                    while (var9_9 = var6_6.hasNext()) {
                        var13_13 = (eu.a)var6_6.next();
                        var16_16 = var13_13.f();
                        if (!var16_16 || !(var16_16 = TextUtils.equals((CharSequence)(var14_14 = var13_13.a()), var11_11))) continue;
                        var13_13.l(false);
                        var13_13.g((String)var10_10);
                        var14_14 = VideoSubtitleControl.q((VideoSubtitleControl)var8_8);
                        var14_14.remove(var13_13);
                    }
                    var6_6 = com.transsion.subtitle.a.a;
                    var8_8 = this.a.getClass().getSimpleName();
                    var13_13 = new StringBuilder();
                    var13_13.append((String)var8_8);
                    var13_13.append(" --> subtitleSelectFromSearch() --> \u6709\u7b2c\u4e8c\u4e2a --> \u66ff\u6362");
                    var8_8 = var13_13.toString();
                    var6_6.a((String)var8_8);
                    var6_6 = VideoSubtitleControl.u(this.a);
                    var2_2 = (SimpleSubtitleView)var6_6.get(var2_2);
                    ** continue;
                }
                var2_2 = null;
            }
        }
        var1_1.l(var12_12);
        var1_1.g((String)var10_10);
        VideoSubtitleControl.q(this.a).add(var1_1);
        var6_6 = VideoSubtitleControl.p(this.a);
        var8_8 = this.a;
        var6_6 = var6_6.iterator();
        while (var9_9 = var6_6.hasNext()) {
            var13_13 = (eu.a)var6_6.next();
            var10_10 = var13_13.b().getId();
            var15_15 = TextUtils.equals((CharSequence)var10_10, var11_11 = var1_1.b().getId());
            if (!var15_15) continue;
            var13_13.l(var12_12);
            var10_10 = var13_13.b();
            var17_17 = var1_1.b().getStatus();
            var10_10.setStatus(var17_17);
            var10_10 = var1_1.a();
            var13_13.g((String)var10_10);
            var13_13 = com.transsion.subtitle.a.a;
            var10_10 = var8_8.getClass().getSimpleName();
            var11_11 = new StringBuilder();
            var11_11.append((String)var10_10);
            var11_11.append(" --> handleSetImmediately() --> \u53cc\u8bed\u5b57\u5e55\u6a21\u5f0f --> \u5217\u8868\u5b57\u5e55\u4e0b\u8f7d\u5904\u7406 -- \u4e0b\u8f7d\u72b6\u6001\u5904\u7406");
            var10_10 = var11_11.toString();
            var13_13.a((String)var10_10);
        }
        VideoSubtitleControl.E(this.a, var1_1, (SimpleSubtitleView)var2_2, var3_3);
    }

    private static final void f(SubtitleDownloadTable object, VideoSubtitleControl object2) {
        boolean n8 = ((SubtitleDownloadTable)object).isSetImmediately();
        if (n8) {
            Object object3 = VideoSubtitleControl.j((VideoSubtitleControl)object2);
            if (object3 != null) {
                object3 = ((DownloadBean)object3).getResourceId();
            } else {
                boolean bl = false;
                object3 = null;
            }
            object = ((SubtitleDownloadTable)object).getResourceId();
            boolean bl = TextUtils.equals((CharSequence)object3, (CharSequence)object);
            if (bl && (object = VideoSubtitleControl.n((VideoSubtitleControl)object2)) != null) {
                object2 = Utils.a();
                int n9 = R$string.subtitle_download_failed;
                object2 = ((Context)object2).getString(n9);
                object.invoke(object2);
            }
        }
    }

    private final void g() {
        boolean bl;
        String string2;
        Iterator iterator = ((Iterable)VideoSubtitleControl.q(this.a)).iterator();
        String string3 = string2 = "";
        String string4 = string2;
        while (bl = iterator.hasNext()) {
            String string5;
            eu.a a9 = (eu.a)iterator.next();
            String string6 = a9.a();
            boolean bl2 = TextUtils.equals(string6, string5 = "1st");
            if (bl2) {
                string3 = a9.b().getLan();
                if (string3 != null) continue;
                string3 = string2;
                continue;
            }
            string6 = a9.a();
            bl2 = TextUtils.equals(string6, string5 = "2nd");
            if (!bl2 || (string4 = a9.b().getLan()) != null) continue;
            string4 = string2;
        }
        VideoSubtitleControl.s(this.a).invoke(string3, string4);
    }

    private final void h(eu.a a9) {
        int n8;
        Object object = VideoSubtitleControl.p(this.a);
        Object object2 = this.a;
        object = object.iterator();
        while (true) {
            String string2;
            boolean bl = object.hasNext();
            n8 = 1;
            if (!bl) break;
            Object object3 = (eu.a)object.next();
            ((eu.a)object3).l(false);
            CharSequence charSequence = ((eu.a)object3).b().getId();
            boolean bl2 = TextUtils.equals(charSequence, string2 = a9.b().getId());
            if (!bl2) continue;
            ((eu.a)object3).l(n8 != 0);
            object3 = ((eu.a)object3).b();
            n8 = 5;
            ((SubtitleDownloadTable)object3).setStatus(n8);
            object3 = com.transsion.subtitle.a.a;
            String string3 = object2.getClass().getSimpleName();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string3);
            ((StringBuilder)charSequence).append(" --> handleSetImmediately() --> \u5355\u5b57\u5e55\u6a21\u5f0f --> \u5982\u679c\u662f\u5355\u8bed\u5b57\u5e55\u4ec5\u9700\u8981\u5c06\u4e4b\u524d\u8bbe\u7f6e\u7684\u5168\u90e8\u7f6e\u7a7a \u5f53\u524d\u8bbe\u7f6e\u9009\u4e2d");
            string3 = ((StringBuilder)charSequence).toString();
            ((com.transsion.subtitle.a)object3).a(string3);
        }
        VideoSubtitleControl.q(this.a).clear();
        VideoSubtitleControl.q(this.a).add(a9);
        object = this.a;
        object2 = (SimpleSubtitleView)VideoSubtitleControl.u((VideoSubtitleControl)object).get("top");
        VideoSubtitleControl.E((VideoSubtitleControl)object, a9, (SimpleSubtitleView)object2, n8 != 0);
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        n0 n02 = VideoSubtitleControl.k(this.a);
        VideoSubtitleControl videoSubtitleControl = this.a;
        VideoSubtitleControl$downloadListener$1$onComplete$1 videoSubtitleControl$downloadListener$1$onComplete$1 = new VideoSubtitleControl$downloadListener$1$onComplete$1(subtitleDownloadTable, videoSubtitleControl, this, null);
        i.d(n02, null, null, videoSubtitleControl$downloadListener$1$onComplete$1, 3, null);
    }

    public void onDownloading(int n8, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception object, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(object, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        object = VideoSubtitleControl.e(this.a);
        VideoSubtitleControl videoSubtitleControl = this.a;
        f f9 = new f(subtitleDownloadTable, videoSubtitleControl);
        ((Activity)object).runOnUiThread(f9);
    }

    public void onSaveDownload(SubtitleDownloadTable object) {
        Intrinsics.h(object, "bean");
        Object object2 = ((SubtitleDownloadTable)object).getResourceId();
        Object object3 = VideoSubtitleControl.j(this.a);
        object3 = object3 != null ? ((DownloadBean)object3).getSubtitleResId() : null;
        boolean bl = Intrinsics.c(object2, object3);
        if (!bl) {
            object = com.transsion.subtitle.a.a;
            object2 = this.a.getClass().getSimpleName();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" --> -------- onSaveDownload\uff0c\u4e0d\u662f\u5f53\u524d\u89c6\u9891\uff0c\u4e0d\u505a\u5904\u7406");
            object2 = ((StringBuilder)object3).toString();
            ((com.transsion.subtitle.a)object).a((String)object2);
            return;
        }
        n0 n02 = VideoSubtitleControl.k(this.a);
        object2 = this.a;
        VideoSubtitleControl$downloadListener$1$onSaveDownload$1 videoSubtitleControl$downloadListener$1$onSaveDownload$1 = new VideoSubtitleControl$downloadListener$1$onSaveDownload$1((VideoSubtitleControl)object2, (SubtitleDownloadTable)object, null);
        i.d(n02, null, null, videoSubtitleControl$downloadListener$1$onSaveDownload$1, 3, null);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        a$a.b(this, subtitleDownloadTable);
    }
}

