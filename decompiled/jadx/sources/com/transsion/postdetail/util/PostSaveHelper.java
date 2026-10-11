package com.transsion.postdetail.util;

import android.app.Application;
import android.content.Context;
import android.os.Environment;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.ninegridview.R$string;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import java.io.File;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.m;
import uh.b;

/* compiled from: source */
public final class PostSaveHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final PostSaveHelper f59033a = new PostSaveHelper();

    /* compiled from: source */
    public static final class a implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f59034a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Image f59035b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f59036c;

        a(Ref.IntRef intRef, Image image, Ref.ObjectRef objectRef) {
            this.f59034a = intRef;
            this.f59035b = image;
            this.f59036c = objectRef;
        }

        /* renamed from: a */
        public boolean onResourceReady(File file, Object obj, Target target, DataSource dataSource, boolean z10) {
            Intrinsics.h(file, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(target, "target");
            Intrinsics.h(dataSource, "dataSource");
            boolean z11 = true;
            this.f59034a.element++;
            PostSaveHelper postSaveHelper = PostSaveHelper.f59033a;
            String url = this.f59035b.getUrl();
            if (this.f59034a.element != ((List) this.f59036c.element).size()) {
                z11 = false;
            }
            postSaveHelper.f(file, url, z11);
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            Intrinsics.h(target, "target");
            b.f35468a.d(R$string.download_failed);
            return false;
        }
    }

    private PostSaveHelper() {
    }

    private final String d(String str) {
        boolean z10;
        if (str == null) {
            return null;
        }
        boolean z11 = false;
        String[] strArr = (String[]) StringsKt.S0(str, new String[]{"[?]"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            String[] strArr2 = (String[]) StringsKt.S0(strArr[0], new String[]{"/"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr2.length == 0) {
                z11 = true;
            }
            if (!z11) {
                return System.currentTimeMillis() + "_" + strArr2[strArr2.length - 1];
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final void f(File file, String str, boolean z10) {
        String d11 = d(str);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        String str2 = File.separator;
        if (new File(externalStoragePublicDirectory, GifImagePreviewActivity.PICTURE_SAVE + str2 + d11).exists()) {
            b.f35468a.d(R$string.has_been_saved);
        } else if (file != null && d11 != null) {
            FileHelper fileHelper = FileHelper.f56571a;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            fileHelper.f(file, a11, d11, GifImagePreviewActivity.PICTURE_SAVE, z10);
        }
    }

    public final void b(PostSubjectItem postSubjectItem) {
        T t11;
        Media media;
        if (!m.f34545a.e()) {
            b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
            return;
        }
        b.f35468a.d(com.transsion.baseui.R$string.post_start_saving);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (postSubjectItem == null || (media = postSubjectItem.getMedia()) == null) {
            t11 = null;
        } else {
            t11 = media.getImage();
        }
        objectRef.element = t11;
        Ref.IntRef intRef = new Ref.IntRef();
        List<Image> list = (List) objectRef.element;
        if (list != null) {
            for (Image image : list) {
                Glide.with((Context) Utils.a()).downloadOnly().load(image.getUrl()).listener(new a(intRef, image, objectRef)).preload();
            }
        }
    }

    public final void c(PostSubjectItem postSubjectItem) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PostSaveHelper$downloadVideo$1(postSubjectItem, (Continuation<? super PostSaveHelper$downloadVideo$1>) null), 3, (Object) null);
    }

    public final void e(PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        Media media;
        Media media2;
        Media media3;
        String str3 = null;
        if (postSubjectItem == null || (media3 = postSubjectItem.getMedia()) == null) {
            str = null;
        } else {
            str = media3.getMediaType();
        }
        if (Intrinsics.c(str, MediaType.VIDEO.getValue())) {
            c(postSubjectItem);
            return;
        }
        if (postSubjectItem == null || (media2 = postSubjectItem.getMedia()) == null) {
            str2 = null;
        } else {
            str2 = media2.getMediaType();
        }
        if (!Intrinsics.c(str2, MediaType.IMAGE.getValue())) {
            if (!(postSubjectItem == null || (media = postSubjectItem.getMedia()) == null)) {
                str3 = media.getMediaType();
            }
            if (!Intrinsics.c(str3, MediaType.IMAGE_SINGLE.getValue())) {
                return;
            }
        }
        b(postSubjectItem);
    }
}
