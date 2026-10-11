/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.content.Context;
import android.os.Environment;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.RequestListener;
import com.transsion.baseui.R$string;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.postdetail.util.PostSaveHelper$a;
import com.transsion.postdetail.util.PostSaveHelper$downloadVideo$1;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import nh.m;
import uh.b;
import uh.b$a;

public final class PostSaveHelper {
    public static final PostSaveHelper a;

    static {
        PostSaveHelper postSaveHelper;
        a = postSaveHelper = new PostSaveHelper();
    }

    private PostSaveHelper() {
    }

    public static final /* synthetic */ void a(PostSaveHelper postSaveHelper, File file, String string2, boolean bl) {
        postSaveHelper.f(file, string2, bl);
    }

    private final String d(String object) {
        if (object == null) {
            return null;
        }
        String[] stringArray = new String[]{"[?]"};
        int n8 = 6;
        String string2 = null;
        String[] stringArray2 = null;
        Object object2 = object;
        object = StringsKt.S0((CharSequence)object, stringArray, false, 0, n8, null);
        int n9 = 0;
        object2 = new String[]{};
        object = object.toArray((T[])object2);
        int n10 = ((String[])object).length;
        int n11 = 1;
        if (n10 == 0) {
            n10 = n11;
        } else {
            n10 = 0;
            object2 = null;
        }
        if (n10 == 0) {
            string2 = object[0];
            stringArray2 = new String[]{"/"};
            int n12 = 6;
            n8 = 0;
            object = StringsKt.S0(string2, stringArray2, false, 0, n12, null);
            object2 = new String[0];
            n10 = ((Object)(object = object.toArray((T[])object2))).length;
            if (n10 == 0) {
                n9 = n11;
            }
            if (n9 == 0) {
                long l8 = System.currentTimeMillis();
                n10 = ((Object)object).length - n11;
                object = object[n10];
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(l8);
                ((StringBuilder)object2).append("_");
                ((StringBuilder)object2).append((String)object);
                return ((StringBuilder)object2).toString();
            }
        }
        return null;
    }

    private final void f(File object, String object2, boolean bl) {
        String string2 = this.d((String)object2);
        object2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        Object object3 = File.separator;
        Object object4 = new StringBuilder();
        String string3 = "oneroom";
        ((StringBuilder)object4).append(string3);
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(string2);
        object3 = ((StringBuilder)object4).toString();
        Object object5 = new File((File)object2, (String)object3);
        boolean n8 = ((File)object5).exists();
        if (n8) {
            object = b.a;
            int n9 = com.transsion.ninegridview.R$string.has_been_saved;
            ((b$a)object).d(n9);
            return;
        }
        if (object != null && string2 != null) {
            object5 = FileHelper.a;
            object4 = Utils.a();
            object2 = "getApp(...)";
            Intrinsics.g(object4, (String)object2);
            string3 = "oneroom";
            object3 = object;
            ((FileHelper)object5).f((File)object, (Context)object4, string2, string3, bl);
        }
    }

    public final void b(PostSubjectItem list2) {
        Object object = m.a;
        boolean n8 = ((m)object).e();
        if (!n8) {
            list2 = b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)((Object)list2)).d(n9);
            return;
        }
        object = b.a;
        int n10 = R$string.post_start_saving;
        ((b$a)object).d(n10);
        object = new Ref$ObjectRef();
        list2 = list2 != null && (list2 = ((PostSubjectItem)((Object)list2)).getMedia()) != null ? ((Media)((Object)list2)).getImage() : null;
        ((Ref$ObjectRef)object).element = list2;
        list2 = new Ref$IntRef();
        Object object2 = (List)((Ref$ObjectRef)object).element;
        if (object2 != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            while (bl = object2.hasNext()) {
                Object object3 = (Image)object2.next();
                RequestBuilder requestBuilder = Glide.with(Utils.a()).downloadOnly();
                Object object4 = ((Image)object3).getUrl();
                requestBuilder = requestBuilder.load((String)object4);
                object4 = new PostSaveHelper$a((Ref$IntRef)((Object)list2), (Image)object3, (Ref$ObjectRef)object);
                object3 = requestBuilder.listener((RequestListener)object4);
                ((RequestBuilder)object3).preload();
            }
        }
    }

    public final void c(PostSubjectItem postSubjectItem) {
        n0 n02 = o0.a(y0.b());
        PostSaveHelper$downloadVideo$1 postSaveHelper$downloadVideo$1 = new PostSaveHelper$downloadVideo$1(postSubjectItem, null);
        i.d(n02, null, null, postSaveHelper$downloadVideo$1, 3, null);
    }

    public final void e(PostSubjectItem postSubjectItem) {
        block9: {
            block10: {
                String string2;
                boolean bl;
                Object object;
                String string3;
                boolean bl2;
                block8: {
                    bl2 = false;
                    string3 = null;
                    if (postSubjectItem != null && (object = postSubjectItem.getMedia()) != null) {
                        object = ((Media)object).getMediaType();
                    } else {
                        bl = false;
                        object = null;
                    }
                    string2 = MediaType.VIDEO.getValue();
                    bl = Intrinsics.c(object, string2);
                    if (!bl) break block8;
                    this.c(postSubjectItem);
                    break block9;
                }
                if (postSubjectItem != null && (object = postSubjectItem.getMedia()) != null) {
                    object = ((Media)object).getMediaType();
                } else {
                    bl = false;
                    object = null;
                }
                string2 = MediaType.IMAGE.getValue();
                bl = Intrinsics.c(object, string2);
                if (bl) break block10;
                if (postSubjectItem != null && (object = postSubjectItem.getMedia()) != null) {
                    string3 = ((Media)object).getMediaType();
                }
                if (!(bl2 = Intrinsics.c(string3, object = MediaType.IMAGE_SINGLE.getValue()))) break block9;
            }
            this.b(postSubjectItem);
        }
    }
}

