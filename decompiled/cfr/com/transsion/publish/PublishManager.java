/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.util.networkinfo.NetworkType;
import com.transsion.compressor.image.a;
import com.transsion.publish.NetworkReceiver;
import com.transsion.publish.PublishManager$a;
import com.transsion.publish.PublishManager$b;
import com.transsion.publish.PublishManager$c;
import com.transsion.publish.PublishManager$d;
import com.transsion.publish.PublishManager$e;
import com.transsion.publish.PublishManager$f;
import com.transsion.publish.api.bean.MediaAudioEntity;
import com.transsion.publish.api.bean.MediaCoverEntity;
import com.transsion.publish.api.bean.MediaImageEntity;
import com.transsion.publish.api.bean.MediaVideoEntity;
import com.transsion.publish.api.bean.RequestPostEntity;
import com.transsion.publish.api.bean.RequestPostMediaEntity;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.bean.PublishValue;
import com.transsion.publish.d;
import com.transsion.publish.e;
import com.transsion.publish.f;
import com.transsion.publish.g;
import com.transsion.publish.h;
import com.transsion.publish.i;
import com.transsion.publish.net.PostResuleEntity;
import com.transsion.publish.p;
import com.transsion.upload.bean.TstTokenEntity;
import com.transsion.upload.bean.UploadFileType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import cw.c;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kp.b;
import lg.a$a;
import mp.h$a;
import mp.h$b;

public final class PublishManager {
    public static final PublishManager$a Companion;
    private static final Lazy INSTANCE$delegate;
    public static final String TAG = "TNPublish";
    private final int INTERVALTIME;
    private long NETWORK_MONITOR;
    private volatile boolean cancelIng;
    private final List compressorList;
    private final int coverProgress;
    private volatile boolean createIng;
    private int currentProgress;
    private Handler handler;
    private final int imageProgress;
    private long lastRefreshTime;
    private Runnable netRunnable;
    private NetworkReceiver netWorkReceiver;
    private RequestPostEntity postEntity;
    private final int postProgress;
    private final Lazy publishModel$delegate;
    private ConcurrentHashMap publishQueue;
    private int publishType;
    private String tempBucket;
    private TstTokenEntity tstToken;
    private volatile boolean uploadFail;
    private volatile boolean uploadRetry;
    private int uploadType;
    private volatile boolean uploading;

    static {
        Object object;
        Companion = object = new PublishManager$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        g g9 = new g();
        INSTANCE$delegate = LazyKt.a((LazyThreadSafetyMode)((Object)object), g9);
    }

    private PublishManager() {
        int n8;
        Object object = new ConcurrentHashMap();
        this.publishQueue = object;
        this.tempBucket = "";
        this.postProgress = n8 = 10;
        this.coverProgress = n8;
        this.imageProgress = 90;
        this.INTERVALTIME = 2000;
        this.NETWORK_MONITOR = 3600000L;
        Looper looper = Looper.getMainLooper();
        this.handler = object = new Handler(looper);
        object = new d();
        this.publishModel$delegate = object = LazyKt.b((Function0)object);
        object = new ArrayList();
        this.compressorList = object;
        this.netRunnable = object = new e(this);
        this.setNetMonitor();
    }

    private static final PublishManager INSTANCE_delegate$lambda$27() {
        PublishManager publishManager = new PublishManager();
        return publishManager;
    }

    public static /* synthetic */ void a(PublishManager publishManager) {
        PublishManager.netRunnable$lambda$14(publishManager);
    }

    public static final /* synthetic */ void access$check(PublishManager publishManager, MediaImageEntity mediaImageEntity, int n8) {
        publishManager.check(mediaImageEntity, n8);
    }

    public static final /* synthetic */ void access$disposeVideo(PublishManager publishManager, List list2, boolean bl) {
        publishManager.disposeVideo(list2, bl);
    }

    public static final /* synthetic */ void access$failureCallback(PublishManager publishManager, String string2, String string3, boolean bl) {
        publishManager.failureCallback(string2, string3, bl);
    }

    public static final /* synthetic */ boolean access$getCancelIng$p(PublishManager publishManager) {
        return publishManager.cancelIng;
    }

    public static final /* synthetic */ String access$getClassTag(PublishManager publishManager) {
        return publishManager.getClassTag();
    }

    public static final /* synthetic */ Lazy access$getINSTANCE$delegate$cp() {
        return INSTANCE$delegate;
    }

    public static final /* synthetic */ ConcurrentHashMap access$getPublishQueue$p(PublishManager publishManager) {
        return publishManager.publishQueue;
    }

    public static final /* synthetic */ boolean access$isUploadSucceed(PublishManager publishManager, String string2) {
        return publishManager.isUploadSucceed(string2);
    }

    public static final /* synthetic */ void access$setTempBucket$p(PublishManager publishManager, String string2) {
        publishManager.tempBucket = string2;
    }

    public static final /* synthetic */ void access$successCallback(PublishManager publishManager, Object object) {
        publishManager.successCallback(object);
    }

    public static final /* synthetic */ cw.a access$uploadCallback(PublishManager publishManager) {
        return publishManager.uploadCallback();
    }

    public static final /* synthetic */ void access$uploadFail(PublishManager publishManager) {
        publishManager.uploadFail();
    }

    public static final /* synthetic */ void access$uploadProgress(PublishManager publishManager, String string2, long l8, long l9) {
        publishManager.uploadProgress(string2, l8, l9);
    }

    public static final /* synthetic */ void access$uploadSuccess(PublishManager publishManager) {
        publishManager.uploadSuccess();
    }

    private final void asyn(Runnable runnable2) {
        p.b.a().d(runnable2);
    }

    private final void audioSourceReplace() {
        Object object = this.postEntity;
        object = object != null && (object = ((RequestPostEntity)object).getMedia()) != null ? ((RequestPostMediaEntity)object).getAudio() : null;
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                MediaAudioEntity mediaAudioEntity = (MediaAudioEntity)object.next();
                Object object2 = this.publishQueue;
                String string2 = mediaAudioEntity.getUrl();
                object2 = (object2 = (PublishValue)((ConcurrentHashMap)object2).get(string2)) != null ? ((PublishValue)object2).getUploadUrl() : null;
                object2 = String.valueOf(object2);
                mediaAudioEntity.setUrl((String)object2);
            }
        }
        this.coverSourceReplace();
        object = this.postEntity;
        if (object != null) {
            this.create((RequestPostEntity)object);
        }
    }

    public static /* synthetic */ void b(PublishManager publishManager, Context context, boolean bl) {
        PublishManager.startPost$lambda$3(publishManager, context, bl);
    }

    public static /* synthetic */ PublishManager c() {
        return PublishManager.INSTANCE_delegate$lambda$27();
    }

    private final void check(MediaImageEntity object, int n8) {
        List list2 = this.compressorList;
        list2.add(object);
        object = this.compressorList;
        int n9 = object.size();
        if (n9 == n8) {
            this.disposeImage();
        }
    }

    private final boolean checkImageNext() {
        Object object = this.postEntity;
        object = object != null && (object = ((RequestPostEntity)object).getMedia()) != null ? ((RequestPostMediaEntity)object).getImage() : null;
        int n8 = 1;
        int n9 = this.uploadType;
        if (n8 == n9 && object != null) {
            return n8 != 0;
        }
        return false;
    }

    private final boolean checkImageUploadState() {
        Object object = this.postEntity;
        object = object != null && (object = ((RequestPostEntity)object).getMedia()) != null ? ((RequestPostMediaEntity)object).getImage() : null;
        int n8 = 1;
        int n9 = this.uploadType;
        if (n8 == n9 && object != null) {
            return this.isCompleteAll();
        }
        return n8 != 0;
    }

    private final boolean checkUploadState(String string2, long l8, long l9) {
        return false;
    }

    private static final void checkUploadState$lambda$17(PublishManager object, String string2) {
        object = (PublishValue)((PublishManager)object).publishQueue.get(string2);
        if (object != null) {
            ((PublishValue)object).getState();
        }
    }

    private final void coverSourceReplace() {
        Object object = this.postEntity;
        String string2 = null;
        object = object != null && (object = ((RequestPostEntity)object).getMedia()) != null && (object = ((RequestPostMediaEntity)object).getCover()) != null ? ((MediaCoverEntity)object).getUrl() : null;
        Serializable serializable = this.postEntity;
        if (serializable != null && (serializable = ((RequestPostEntity)serializable).getMedia()) != null && (serializable = ((RequestPostMediaEntity)serializable).getCover()) != null) {
            ConcurrentHashMap concurrentHashMap = this.publishQueue;
            if ((object = (PublishValue)concurrentHashMap.get(object)) != null) {
                string2 = ((PublishValue)object).getUploadUrl();
            }
            ((MediaCoverEntity)serializable).setUrl(string2);
        }
    }

    private final void create(RequestPostEntity requestPostEntity) {
        this.create(requestPostEntity, false);
    }

    private final void create(RequestPostEntity object, boolean bl) {
        Object object2;
        Object object3 = this.tempBucket;
        boolean bl2 = TextUtils.isEmpty((CharSequence)object3);
        if (!bl2) {
            object3 = ((RequestPostEntity)object).getMedia();
            if (object3 != null) {
                object2 = this.tempBucket;
                ((RequestPostMediaEntity)object3).setTempBucket((String)object2);
            }
        } else {
            object3 = ((RequestPostEntity)object).getMedia();
            if (object3 != null) {
                object2 = "tempBucket";
                ((RequestPostMediaEntity)object3).setTempBucket((String)object2);
            }
        }
        this.filterExceptionData((RequestPostEntity)object);
        object3 = lg.a.a;
        int n8 = 4;
        String string2 = TAG;
        String string3 = "Upload create...";
        a$a.f((a$a)object3, string2, string3, false, n8, null);
        int n9 = this.createIng;
        if (n9 != 0) {
            a$a.f((a$a)object3, TAG, "Repeated requests", false, 4, null);
            return;
        }
        this.createIng = n9 = 1;
        int n10 = this.publishType;
        int n11 = 2;
        if (n10 == n11) {
            n8 = 4;
            string2 = TAG;
            string3 = "Upload create... type_post_publish";
            a$a.f((a$a)object3, string2, string3, false, n8, null);
            object = this.getPublishModel().e((RequestPostEntity)object);
            object3 = sg.d.a.c();
            object = ((j)object).f((n)object3);
            object3 = new PublishManager$b(this, bl);
            ((j)object).subscribe((o)object3);
        } else if (n10 == n9) {
            n8 = 4;
            string2 = TAG;
            string3 = "Upload create... type_star_publish";
            a$a.f((a$a)object3, string2, string3, false, n8, null);
            object3 = this.getPublishModel().f((RequestPostEntity)object);
            object2 = sg.d.a.c();
            object3 = ((j)object3).f((n)object2);
            object2 = new PublishManager$c(this, bl, (RequestPostEntity)object);
            ((j)object3).subscribe((o)object2);
        }
    }

    public static /* synthetic */ b d() {
        return PublishManager.publishModel_delegate$lambda$0();
    }

    private final void disposeAudio(List object, boolean bl) {
        if (object != null) {
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Object object2 = (MediaAudioEntity)object.next();
                Object object3 = ((MediaAudioEntity)object2).getUrl();
                boolean bl2 = this.isUploadSucceed((String)object3);
                if (bl2) continue;
                object3 = this.publishQueue;
                Object object4 = ((MediaAudioEntity)object2).getUrl();
                int n8 = 2;
                PublishValue publishValue = new PublishValue(n8);
                object3.put(object4, publishValue);
                object3 = c.a;
                object2 = ((MediaAudioEntity)object2).getUrl();
                object4 = UploadFileType.OBJECT_NAME_AUDIO;
                boolean bl3 = true;
                cw.a a9 = this.uploadCallback();
                ((c)object3).f((String)object2, (UploadFileType)((Object)object4), bl3, a9);
            }
        }
    }

    private final void disposeAudioVideoProgress(String string2, long l8, long l9, int n8) {
        int n9;
        int n10 = this.progress(l8, l9);
        Serializable serializable = (PublishValue)this.publishQueue.get(string2);
        if (serializable != null) {
            n9 = ((PublishValue)serializable).getFileType();
            serializable = Integer.valueOf(n9);
        } else {
            n9 = 0;
            serializable = null;
        }
        if (serializable != null && (n9 = ((Integer)serializable).intValue()) == n8) {
            int n11;
            n9 = this.postProgress;
            n9 = n10 - n9;
            a$a a$a = lg.a.a;
            Map.Entry entry = new StringBuilder();
            Object object = "uploadProgress progress: ";
            ((StringBuilder)((Object)entry)).append((String)object);
            ((StringBuilder)((Object)entry)).append(n10);
            ((StringBuilder)((Object)entry)).append(" ");
            ((StringBuilder)((Object)entry)).append(string2);
            String string3 = ((StringBuilder)((Object)entry)).toString();
            int n12 = 4;
            String string4 = TAG;
            a$a.f(a$a, string4, string3, false, n12, null);
            Iterator iterator = this.publishQueue.entrySet().iterator();
            while ((n11 = iterator.hasNext()) != 0) {
                entry = iterator.next();
                object = entry.getKey();
                int n13 = Intrinsics.c(object, string2);
                if (n13 != 0 || (n13 = ((PublishValue)(object = (PublishValue)entry.getValue())).getFileType()) == n8 || (n11 = ((PublishValue)((Object)(entry = (PublishValue)entry.getValue()))).getState()) != (n13 = 1)) continue;
                n11 = this.coverProgress;
                n9 += n11;
            }
            if (n9 <= 0) {
                n9 = 0;
                serializable = null;
            }
            this.uploadIng(n9);
        }
    }

    private final void disposeCover(MediaCoverEntity object, boolean bl) {
        Object object2;
        if (object != null) {
            object2 = ((MediaCoverEntity)object).getUrl();
        } else {
            bl = false;
            object2 = null;
        }
        bl = this.isUploadSucceed((String)object2);
        if (bl) {
            return;
        }
        if (object != null && (object = ((MediaCoverEntity)object).getUrl()) != null) {
            object2 = this.publishQueue;
            boolean bl2 = true;
            Object object3 = new PublishValue(bl2 ? 1 : 0);
            object2.put(object, object3);
            object2 = c.a;
            object3 = UploadFileType.OBJECT_NAME_IMAGE;
            cw.a a9 = this.uploadCallback();
            ((c)object2).f((String)object, (UploadFileType)((Object)object3), bl2, a9);
        }
    }

    private final void disposeImage() {
        boolean bl;
        this.publishQueue.clear();
        Iterator iterator = ((Iterable)this.compressorList).iterator();
        int n8 = 0;
        Object object = null;
        while (bl = iterator.hasNext()) {
            Object object2 = iterator.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object2 = (MediaImageEntity)object2;
            object = this.publishQueue;
            Object object3 = ((MediaImageEntity)object2).getUrl();
            boolean bl2 = true;
            Object object4 = new PublishValue(bl2 ? 1 : 0);
            object.put(object3, object4);
            object = c.a;
            object2 = ((MediaImageEntity)object2).getUrl();
            object3 = UploadFileType.OBJECT_NAME_IMAGE;
            object4 = this.uploadCallback();
            ((c)object).f((String)object2, (UploadFileType)((Object)object3), bl2, (cw.a)object4);
            n8 = n9;
        }
    }

    private final void disposeImage(List list2, boolean bl) {
        Object object = this.compressorList;
        object.clear();
        if (list2 != null) {
            boolean bl2;
            object = list2;
            object = ((Iterable)list2).iterator();
            int n8 = 0;
            Object object2 = null;
            while (bl2 = object.hasNext()) {
                Object object3 = object.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object3 = (MediaImageEntity)object3;
                object2 = pk.a.a;
                Object object4 = Utils.a();
                object2 = ((pk.a)object2).a((Context)object4);
                object4 = ((MediaImageEntity)object3).getUrl();
                object2 = ((com.transsion.compressor.image.h$a)object2).l((String)object4);
                object4 = new f();
                object2 = ((com.transsion.compressor.image.h$a)object2).j((a)object4);
                object4 = new PublishManager$d((MediaImageEntity)object3, this, list2);
                object2 = ((com.transsion.compressor.image.h$a)object2).m((com.transsion.compressor.image.e)object4);
                ((com.transsion.compressor.image.h$a)object2).k();
                n8 = n9;
            }
        }
    }

    private static final boolean disposeImage$lambda$9$lambda$8(String string2) {
        int n8 = TextUtils.isEmpty(string2);
        boolean bl = false;
        if (n8 == 0) {
            Intrinsics.e(string2);
            Object object = Locale.getDefault();
            Intrinsics.g(object, "getDefault(...)");
            string2 = string2.toLowerCase((Locale)object);
            object = "toLowerCase(...)";
            Intrinsics.g(string2, (String)object);
            n8 = 2;
            String string3 = ".gif";
            boolean bl2 = StringsKt.G(string2, string3, false, n8, null);
            if (!bl2) {
                bl = true;
            }
        }
        return bl;
    }

    private final void disposeImageProgress(String string2, long l8, long l9) {
        int n8;
        int n9;
        int n10;
        Serializable serializable = this.publishQueue;
        int n11 = 1;
        if (serializable != null && (n10 = serializable.isEmpty()) == n11) {
            a$a.f(lg.a.a, TAG, "disposeImageProgress isNullOrEmpty", false, 4, null);
            return;
        }
        serializable = this.publishQueue;
        if (serializable != null) {
            n10 = ((ConcurrentHashMap)serializable).size();
            serializable = Integer.valueOf(n10);
        } else {
            n10 = 0;
            serializable = null;
        }
        String string3 = " ";
        int n12 = 0;
        if (serializable != null && (n9 = ((Integer)serializable).intValue()) == n11) {
            n10 = this.isInterceptProgress() ? 1 : 0;
            if (n10 != 0) {
                this.checkUploadState(string2, l8, l9);
                return;
            }
            int n13 = this.progress(l8, l9);
            int n14 = this.postProgress;
            if ((n14 = n13 - n14) >= 0) {
                n12 = n14;
            }
            this.uploadIng(n12);
            a$a a$a = lg.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("single uploadProgress progress ");
            stringBuilder.append(n13);
            stringBuilder.append(" imageProgress:");
            stringBuilder.append(n12);
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            String string4 = stringBuilder.toString();
            a$a.f(a$a, TAG, string4, false, 4, null);
            return;
        }
        n9 = this.isInterceptProgress() ? 1 : 0;
        if (n9 != 0) {
            this.checkUploadState(string2, l8, l9);
            return;
        }
        int n15 = this.imageProgress;
        Intrinsics.e(serializable);
        int n16 = (Integer)serializable;
        n15 /= n16;
        Iterator iterator = this.publishQueue.entrySet().iterator();
        int n17 = 0;
        while ((n8 = iterator.hasNext()) != 0) {
            PublishValue publishValue = (PublishValue)iterator.next().getValue();
            n8 = publishValue.getState();
            if (n8 != n11) continue;
            n17 += n15;
        }
        n15 = this.postProgress;
        if ((n15 = n17 - n15) > 0) {
            n12 = n15;
        }
        this.uploadIng(n17);
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("uploadProgress imageProgress:");
        stringBuilder.append(n12);
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        String string5 = stringBuilder.toString();
        a$a.f(a$a, TAG, string5, false, 4, null);
        this.setLastRefreshTime();
    }

    private final void disposePost(Context object, RequestPostEntity requestPostEntity, boolean bl) {
        int n8;
        Object object2 = lg.a.a;
        boolean bl2 = this.uploading;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("uploading=");
        ((StringBuilder)object3).append(bl2);
        object3 = ((StringBuilder)object3).toString();
        a$a.f((a$a)object2, TAG, (String)object3, false, 4, null);
        object2 = ew.a.a;
        Object object4 = this.getClassTag();
        int n9 = this.publishType;
        Object object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object4);
        ((StringBuilder)object5).append(" --> publish() --> publishType = ");
        ((StringBuilder)object5).append(n9);
        ((StringBuilder)object5).append(" --> postEntity = ");
        ((StringBuilder)object5).append(requestPostEntity);
        object4 = ((StringBuilder)object5).toString();
        ((ew.a)object2).b((String)object4);
        this.uploading = n8 = 1;
        int n10 = 4;
        n9 = 0;
        object4 = this;
        PublishManager.postUploadState$default(this, 0, 0, null, n10, null);
        object4 = new Ref$ObjectRef();
        ((Ref$ObjectRef)object4).element = object3 = requestPostEntity.getMedia();
        object5 = null;
        if (object3 != null) {
            object3 = ((RequestPostMediaEntity)object3).getImage();
        } else {
            n9 = 0;
            object3 = null;
        }
        if (object3 != null && (object3 = (RequestPostMediaEntity)((Ref$ObjectRef)object4).element) != null && (object3 = ((RequestPostMediaEntity)object3).getImage()) != null && (n9 = (object3 = (Collection)object3).isEmpty() ^ n8) == n8) {
            this.uploadType = n8;
            object = ((RequestPostMediaEntity)((Ref$ObjectRef)object4).element).getImage();
            this.disposeImage((List)object, bl);
        } else {
            object3 = (RequestPostMediaEntity)((Ref$ObjectRef)object4).element;
            if (object3 != null) {
                object3 = ((RequestPostMediaEntity)object3).getVideo();
            } else {
                n9 = 0;
                object3 = null;
            }
            if (object3 != null && (object3 = ((RequestPostMediaEntity)((Ref$ObjectRef)object4).element).getVideo()) != null && (n9 = (object3 = (Collection)object3).isEmpty() ^ n8) == n8) {
                this.uploadType = n8 = 4;
                object2 = ((RequestPostMediaEntity)((Ref$ObjectRef)object4).element).getVideo();
                if (object2 != null && (object2 = (MediaVideoEntity)object2.get(0)) != null) {
                    object5 = ((MediaVideoEntity)object2).getUrl();
                }
                object2 = mp.h.a;
                object3 = new PublishManager$e(this, (Ref$ObjectRef)object4, bl, requestPostEntity);
                ((h$a)object2).a((Context)object, (String)object5, (h$b)object3);
            } else {
                int n11;
                object = (RequestPostMediaEntity)((Ref$ObjectRef)object4).element;
                if (object != null) {
                    object5 = ((RequestPostMediaEntity)object).getAudio();
                }
                if (object5 != null && (object = (RequestPostMediaEntity)((Ref$ObjectRef)object4).element) != null && (object = ((RequestPostMediaEntity)object).getAudio()) != null && (n11 = (object = (Collection)object).isEmpty() ^ n8) == n8) {
                    this.uploadType = n11 = 2;
                    object = ((RequestPostMediaEntity)((Ref$ObjectRef)object4).element).getAudio();
                    this.disposeAudio((List)object, bl);
                    object = ((RequestPostMediaEntity)((Ref$ObjectRef)object4).element).getCover();
                    if (object != null) {
                        object = ((RequestPostMediaEntity)((Ref$ObjectRef)object4).element).getCover();
                        this.disposeCover((MediaCoverEntity)object, bl);
                    }
                } else {
                    object = requestPostEntity.getMedia();
                    if (object != null) {
                        ((RequestPostMediaEntity)object).setMediaType(0);
                    }
                    this.create(requestPostEntity, bl);
                }
            }
        }
    }

    private final void disposeVideo(List object, boolean bl) {
        if (object != null) {
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Object object2 = (MediaVideoEntity)object.next();
                Object object3 = ((MediaVideoEntity)object2).getUrl();
                boolean bl2 = this.isUploadSucceed((String)object3);
                if (bl2) continue;
                object3 = this.publishQueue;
                Object object4 = ((MediaVideoEntity)object2).getUrl();
                int n8 = 4;
                PublishValue publishValue = new PublishValue(n8);
                object3.put(object4, publishValue);
                object3 = c.a;
                object2 = ((MediaVideoEntity)object2).getUrl();
                object4 = UploadFileType.OBJECT_NAME_VIDEO;
                boolean bl3 = true;
                cw.a a9 = this.uploadCallback();
                ((c)object3).f((String)object2, (UploadFileType)((Object)object4), bl3, a9);
            }
        }
    }

    public static /* synthetic */ boolean e(String string2) {
        return PublishManager.disposeImage$lambda$9$lambda$8(string2);
    }

    public static /* synthetic */ void f(String string2, PublishManager publishManager) {
        PublishManager.syncPost$lambda$26(string2, publishManager);
    }

    private final void failureCallback(String string2, String string3, boolean bl) {
        Object object = new HashMap();
        Object object2 = string2 == null ? "" : string2;
        String string4 = "error_code";
        object.put(string4, object2);
        object2 = this.postEntity;
        object2 = object2 != null ? ((RequestPostEntity)object2).getSubjectId() : null;
        object2 = String.valueOf(object2);
        object.put("subject_id", object2);
        object2 = hj.i.a;
        string4 = this.getPageName();
        ((hj.i)object2).p(string4, (Map)object);
        this.createIng = false;
        object = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("Upload onFailure... code:");
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append("msg:");
        ((StringBuilder)object2).append(string3);
        String string5 = ((StringBuilder)object2).toString();
        int n8 = 4;
        object2 = object;
        a$a.f((a$a)object, TAG, string5, false, n8, null);
        boolean bl2 = this.uploadFail;
        boolean bl3 = this.uploadRetry;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("Upload onFailure... retry:");
        ((StringBuilder)object2).append(bl);
        ((StringBuilder)object2).append(",uploadFail:");
        ((StringBuilder)object2).append(bl2);
        string2 = ",uploadRetry:";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(bl3);
        string5 = ((StringBuilder)object2).toString();
        string4 = TAG;
        object2 = object;
        a$a.f((a$a)object, string4, string5, false, n8, null);
        if (!bl && !(bl2 = this.uploadRetry)) {
            this.uploadFail();
            return;
        }
        this.reset();
    }

    private final void filterExceptionData(RequestPostEntity object) {
        boolean bl;
        boolean bl2;
        Iterator iterator = ((RequestPostEntity)object).getMedia();
        Iterator iterator2 = null;
        iterator = iterator != null && (iterator = ((RequestPostMediaEntity)((Object)iterator)).getImage()) != null ? iterator.iterator() : null;
        while (true) {
            boolean bl3;
            bl2 = true;
            if (iterator == null || (bl3 = iterator.hasNext()) != bl2) break;
            String string2 = ((MediaImageEntity)iterator.next()).getUrl();
            bl2 = this.isExceptionData(string2);
            if (!bl2) continue;
            iterator.remove();
        }
        if ((object = ((RequestPostEntity)object).getMedia()) != null && (object = ((RequestPostMediaEntity)object).getVideo()) != null) {
            iterator2 = object.iterator();
        }
        while (iterator2 != null && (bl = iterator2.hasNext()) == bl2) {
            object = ((MediaVideoEntity)iterator2.next()).getUrl();
            bl = this.isExceptionData((String)object);
            if (!bl) continue;
            iterator2.remove();
        }
    }

    private final String getClassTag() {
        String string2 = PublishManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public static final PublishManager getINSTANCE() {
        return Companion.a();
    }

    private final b getPublishModel() {
        return (b)this.publishModel$delegate.getValue();
    }

    private final void imageSourceReplace() {
        Object object = this.postEntity;
        object = object != null && (object = ((RequestPostEntity)object).getMedia()) != null ? ((RequestPostMediaEntity)object).getImage() : null;
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                MediaImageEntity mediaImageEntity = (MediaImageEntity)object.next();
                Object object2 = this.publishQueue;
                String string2 = mediaImageEntity.getUrl();
                object2 = (object2 = (PublishValue)((ConcurrentHashMap)object2).get(string2)) != null ? ((PublishValue)object2).getUploadUrl() : null;
                object2 = String.valueOf(object2);
                mediaImageEntity.setUrl((String)object2);
            }
        }
        if ((object = this.postEntity) != null) {
            this.create((RequestPostEntity)object);
        }
    }

    private final boolean isComplete(int n8) {
        int n9 = 1;
        if (n8 != n9) {
            return false;
        }
        return n9;
    }

    private final boolean isCompleteAll() {
        boolean bl;
        Iterator iterator = this.publishQueue.entrySet().iterator();
        int n8 = 1;
        while (bl = iterator.hasNext()) {
            Object object = iterator.next();
            ew.a a9 = ew.a.a;
            String string2 = this.getClassTag();
            Object k8 = object.getKey();
            PublishValue publishValue = (PublishValue)object.getValue();
            int n9 = publishValue.getState();
            ConcurrentHashMap concurrentHashMap = this.publishQueue;
            int n10 = concurrentHashMap.size();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> check state:");
            stringBuilder.append(k8);
            stringBuilder.append(",state:");
            stringBuilder.append(n9);
            stringBuilder.append("size=");
            stringBuilder.append(n10);
            string2 = stringBuilder.toString();
            a9.a(string2);
            object = (PublishValue)object.getValue();
            n8 = ((PublishValue)object).getState();
            if ((n8 = (int)(this.isComplete(n8) ? 1 : 0)) != 0) continue;
        }
        return n8 != 0;
    }

    private final boolean isExceptionData(String string2) {
        boolean bl;
        block3: {
            block2: {
                boolean bl2;
                int n8;
                if (string2 == null || (n8 = string2.length()) == 0) break block2;
                String string3 = "/data/user";
                bl = false;
                int n9 = 2;
                n8 = StringsKt.c0(string2, string3, false, n9, null) ? 1 : 0;
                if (n8 == 0 && !(bl2 = StringsKt.c0(string2, string3 = "/storage/emulated", false, n9, null))) break block3;
            }
            bl = true;
        }
        return bl;
    }

    private final boolean isInterceptProgress() {
        long l8 = this.lastRefreshTime;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            l8 = System.currentTimeMillis();
            l9 = this.lastRefreshTime;
            int n8 = this.INTERVALTIME;
            long l12 = (l8 -= l9) - (l9 = (long)n8);
            l11 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l11 < 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean isUploadSucceed(String object) {
        int n8;
        int n9 = TextUtils.isEmpty((CharSequence)object);
        if (n9) {
            return false;
        }
        Object object2 = this.publishQueue.get(object);
        if (object2 != null && (object = (PublishValue)(object2 = this.publishQueue).get(object)) != null && (n8 = ((PublishValue)object).getState()) == (n9 = 1)) {
            return n9 != 0;
        }
        return false;
    }

    private static final void netRunnable$lambda$14(PublishManager publishManager) {
        boolean bl = publishManager.uploading;
        if (bl) {
            return;
        }
        publishManager.reset();
        PublishManager.postUploadState$default(publishManager, 4, 0, null, 6, null);
    }

    private final void netWorkMonitor() {
        Handler handler = this.handler;
        Runnable runnable2 = this.netRunnable;
        long l8 = this.NETWORK_MONITOR;
        handler.postDelayed(runnable2, l8);
    }

    private final void postSucceed(Object object) {
        int n8 = 100;
        int n9 = 1;
        String string2 = "";
        if (object == null) {
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string3 = TAG;
            String string4 = "postSucceed data null";
            a$a.f(a$a, string3, string4, false, n10, null);
            this.postUploadState(n9, n8, string2);
            this.syncPost(string2);
        } else {
            boolean bl = object instanceof PostResuleEntity;
            if (bl) {
                object = (PostResuleEntity)object;
                string2 = ((PostResuleEntity)object).getPostId();
                Object object2 = lg.a.a;
                CharSequence charSequence = new StringBuilder();
                charSequence.append("postSucceed data postid:");
                charSequence.append(string2);
                String string5 = charSequence.toString();
                int n11 = 4;
                charSequence = TAG;
                a$a.f((a$a)object2, (String)charSequence, string5, false, n11, null);
                this.syncPost(string2);
                this.postUploadState(n9, n8, string2);
                HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
                hashMap.put("post_id", string2);
                Object object3 = this.postEntity;
                string2 = null;
                if (object3 != null && (object3 = ((RequestPostEntity)object3).getMedia()) != null) {
                    n9 = ((RequestPostMediaEntity)object3).getMediaType();
                    object3 = n9;
                } else {
                    n9 = 0;
                    object3 = null;
                }
                object3 = String.valueOf(object3);
                object2 = "post_media_type";
                hashMap.put(object2, object3);
                object3 = this.postEntity;
                if (object3 != null) {
                    string2 = ((RequestPostEntity)object3).getSubjectId();
                }
                object3 = String.valueOf(string2);
                string2 = "subject_id";
                hashMap.put(string2, object3);
                object = ((PostResuleEntity)object).getScore();
                hashMap.put("post_score", object);
                object = hj.i.a;
                object3 = this.getPageName();
                ((hj.i)object).p((String)object3, hashMap);
            } else {
                this.postUploadState(n9, n8, string2);
                this.syncPost(string2);
            }
        }
        this.reset();
    }

    private final void postUploadState(int n8, int n9, String string2) {
        PublishResult publishResult = new PublishResult();
        publishResult.setProgress(n9);
        publishResult.setState(n8);
        publishResult.setPostId(string2);
        n8 = this.publishType;
        publishResult.setSource(n8);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string3 = PublishResult.class.getName();
        Intrinsics.g(string3, "getName(...)");
        flowEventBus.postEvent(string3, publishResult, 0L);
    }

    static /* synthetic */ void postUploadState$default(PublishManager publishManager, int n8, int n9, String string2, int n10, Object object) {
        int n11 = n10 & 2;
        if (n11 != 0) {
            n9 = 0;
        }
        if ((n10 &= 4) != 0) {
            string2 = "";
        }
        publishManager.postUploadState(n8, n9, string2);
    }

    private final int progress(long l8, long l9) {
        l8 = l9 - l8;
        int n8 = 100;
        long l10 = n8;
        int n9 = (int)(l8 * l10 / l9);
        return n8 - n9;
    }

    private static final b publishModel_delegate$lambda$0() {
        b b9 = new b();
        return b9;
    }

    private final void setLastRefreshTime() {
        long l8;
        this.lastRefreshTime = l8 = System.currentTimeMillis();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void setNetMonitor() {
        Exception exception2;
        block4: {
            Object object;
            Object object2;
            try {
                object2 = this.netWorkReceiver;
                if (object2 != null) {
                    return;
                }
                object2 = new NetworkReceiver();
                this.netWorkReceiver = object2;
                object2 = new IntentFilter();
                object = "android.net.wifi.WIFI_STATE_CHANGED";
                ((IntentFilter)object2).addAction((String)object);
                object = "android.net.wifi.STATE_CHANGE";
                ((IntentFilter)object2).addAction((String)object);
                object = "android.net.conn.CONNECTIVITY_CHANGE";
                ((IntentFilter)object2).addAction((String)object);
                int n8 = Build.VERSION.SDK_INT;
                int n9 = 33;
                if (n8 >= n9) {
                    object = Utils.a();
                    if (object == null) return;
                    NetworkReceiver networkReceiver = this.netWorkReceiver;
                    int n10 = 2;
                    com.transsion.commercialization.pslink.c.a((Application)object, networkReceiver, (IntentFilter)object2, n10);
                    return;
                }
            }
            catch (Exception exception2) {
                break block4;
            }
            object = Utils.a();
            if (object == null) return;
            NetworkReceiver networkReceiver = this.netWorkReceiver;
            ((Context)object).registerReceiver(networkReceiver, (IntentFilter)object2);
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = exception2.getMessage();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("setNetMonitor ext:");
        charSequence.append(string2);
        String string3 = charSequence.toString();
        int n11 = 4;
        charSequence = TAG;
        a$a.f(a$a, (String)charSequence, string3, false, n11, null);
    }

    private final void startPost(Context context, boolean bl) {
        i i8 = new i(this, context, bl);
        this.asyn(i8);
    }

    private static final void startPost$lambda$3(PublishManager publishManager, Context context, boolean bl) {
        block3: {
            Object object = publishManager.postEntity;
            if (object == null) break block3;
            try {
                publishManager.disposePost(context, (RequestPostEntity)object, bl);
            }
            catch (Exception exception) {
                object = lg.a.a;
                String string2 = exception.getMessage();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("startPost ext:");
                stringBuilder.append(string2);
                String string3 = stringBuilder.toString();
                int n8 = 4;
                String string4 = TAG;
                a$a.f((a$a)object, string4, string3, false, n8, null);
                publishManager.uploadFail();
            }
        }
    }

    private final void successCallback(Object object) {
        Object object2 = null;
        this.createIng = false;
        a$a a$a = lg.a.a;
        int n8 = 4;
        CharSequence charSequence = TAG;
        String string2 = "Upload onSuccess...";
        a$a.f(a$a, (String)charSequence, string2, false, n8, null);
        int n9 = 100;
        this.uploadIng(n9);
        try {
            this.postSucceed(object);
        }
        catch (Exception exception) {
            a$a = lg.a.a;
            object2 = exception.getMessage();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("onSuccess ext:");
            ((StringBuilder)charSequence).append((String)object2);
            string2 = ((StringBuilder)charSequence).toString();
            n8 = 4;
            charSequence = TAG;
            a$a.f(a$a, (String)charSequence, string2, false, n8, null);
            this.postSucceed(object);
        }
        object = pk.a.a;
        object2 = Utils.a();
        ((pk.a)object).a((Context)object2).i();
    }

    private final void syncPost(String string2) {
        h h9 = new h(string2, this);
        this.asyn(h9);
    }

    private static final void syncPost$lambda$26(String string2, PublishManager publishManager) {
        ty.b b9 = ty.b.a.a();
        Object object = publishManager.postEntity;
        object = object != null ? ((RequestPostEntity)object).getGroupId() : null;
        int n8 = publishManager.publishType;
        b9.h(string2, (String)object, n8);
    }

    private final cw.a uploadCallback() {
        PublishManager$f publishManager$f = new PublishManager$f(this);
        return publishManager$f;
    }

    private final void uploadFail() {
        a$a.f(lg.a.a, TAG, "uploadFail", false, 4, null);
        this.uploadFail = true;
        PublishManager.postUploadState$default(this, 2, 0, null, 6, null);
    }

    private final void uploadIng(int n8) {
        PublishManager.postUploadState$default(this, 3, n8, null, 4, null);
    }

    private final void uploadProgress(String string2, long l8, long l9) {
        int n8 = this.uploadType;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 != n9) {
                n9 = 4;
                if (n8 == n9) {
                    n8 = this.isInterceptProgress() ? 1 : 0;
                    if (n8 == 0) {
                        this.checkUploadState(string2, l8, l9);
                        int n10 = 4;
                        this.disposeAudioVideoProgress(string2, l8, l9, n10);
                        this.setLastRefreshTime();
                    } else {
                        this.checkUploadState(string2, l8, l9);
                    }
                }
            } else {
                n8 = this.isInterceptProgress() ? 1 : 0;
                if (n8 == 0) {
                    this.checkUploadState(string2, l8, l9);
                    int n11 = 2;
                    this.disposeAudioVideoProgress(string2, l8, l9, n11);
                    this.setLastRefreshTime();
                } else {
                    this.checkUploadState(string2, l8, l9);
                }
            }
        } else {
            this.disposeImageProgress(string2, l8, l9);
        }
    }

    private final void uploadSucceed() {
        PublishManager.postUploadState$default(this, 1, 0, null, 6, null);
    }

    private final void uploadSuccess() {
        boolean bl = this.isCompleteAll();
        if (!bl) {
            a$a.f(lg.a.a, TAG, "Upload unfinished...", false, 4, null);
            return;
        }
        int n8 = this.uploadType;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 != n9) {
                n9 = 4;
                if (n8 == n9 && bl) {
                    this.videoSourceReplace();
                }
            } else if (bl) {
                this.audioSourceReplace();
            }
        } else if (bl) {
            this.imageSourceReplace();
        }
    }

    private final void videoSourceReplace() {
        String string2;
        boolean bl;
        Object object = lg.a.a;
        int n8 = 4;
        int n9 = 0;
        Object object2 = "videoSourceReplace";
        boolean bl2 = false;
        Object object3 = null;
        a$a.f((a$a)object, TAG, (String)object2, false, n8, null);
        object = this.postEntity;
        object = object != null && (object = ((RequestPostEntity)object).getMedia()) != null ? ((RequestPostMediaEntity)object).getVideo() : null;
        if (object != null) {
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                object2 = (MediaVideoEntity)object.next();
                object3 = this.publishQueue;
                string2 = ((MediaVideoEntity)object2).getUrl();
                if ((object3 = (PublishValue)((ConcurrentHashMap)object3).get(string2)) != null) {
                    object3 = ((PublishValue)object3).getUploadUrl();
                } else {
                    bl2 = false;
                    object3 = null;
                }
                object3 = String.valueOf(object3);
                ((MediaVideoEntity)object2).setUrl((String)object3);
            }
        }
        object = this.publishQueue.entrySet().iterator();
        while (bl = object.hasNext()) {
            object2 = ((PublishValue)((Map.Entry)object.next()).getValue()).getUploadUrl();
            object3 = ".jpg";
            n8 = 0;
            string2 = null;
            n9 = 2;
            bl2 = StringsKt.c0((CharSequence)object2, (CharSequence)object3, false, n9, null);
            if (!bl2 && !(bl2 = StringsKt.c0((CharSequence)object2, (CharSequence)(object3 = ".png"), false, n9, null)) && !(bl2 = StringsKt.c0((CharSequence)object2, (CharSequence)(object3 = ".webp"), false, n9, null)) && !(bl2 = StringsKt.c0((CharSequence)object2, (CharSequence)(object3 = ".gif"), false, n9, null))) continue;
            object3 = this.postEntity;
            if (object3 != null && (object3 = ((RequestPostEntity)object3).getMedia()) != null) {
                object3 = ((RequestPostMediaEntity)object3).getCover();
            } else {
                bl2 = false;
                object3 = null;
            }
            if (object3 == null) continue;
            ((MediaCoverEntity)object3).setUrl((String)object2);
        }
        object = this.postEntity;
        if (object != null) {
            this.create((RequestPostEntity)object);
        }
    }

    public final void cancel() {
        this.cancelIng = true;
        c.a.b();
        this.reset();
        PublishManager.postUploadState$default(this, 4, 0, null, 6, null);
    }

    public final String getPageName() {
        int n8 = this.publishType;
        int n9 = 2;
        String string2 = n8 == n9 ? "create_post" : "create_review";
        return string2;
    }

    public final boolean isFail() {
        return this.uploadFail;
    }

    public final void onConnected(NetworkType object) {
        boolean bl;
        a$a a$a = lg.a.a;
        if (object != null) {
            object = ((Enum)object).name();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("onConnected:");
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        String string3 = TAG;
        object2 = a$a;
        a$a.f(a$a, string3, string2, false, n8, null);
        object = this.handler;
        if (object != null) {
            ((Handler)object).removeCallbacksAndMessages(null);
        }
        if ((object = this.handler) != null) {
            object2 = this.netRunnable;
            ((Handler)object).removeCallbacks((Runnable)object2);
        }
        bl = this.uploadFail;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("uploadFail=");
        ((StringBuilder)object2).append(bl);
        string2 = ((StringBuilder)object2).toString();
        n8 = 4;
        string3 = TAG;
        object2 = a$a;
        a$a.f(a$a, string3, string2, false, n8, null);
        bl = this.uploadFail;
        if (bl) {
            object = null;
            bl = this.uploading = false;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("uploading=");
            ((StringBuilder)object2).append(bl);
            string2 = ((StringBuilder)object2).toString();
            n8 = 4;
            string3 = TAG;
            object2 = a$a;
            a$a.f(a$a, string3, string2, false, n8, null);
            this.retry();
        }
    }

    public final void onDisconnected() {
        a$a a$a = lg.a.a;
        int n8 = 4;
        CharSequence charSequence = TAG;
        String string2 = "onDisconnected";
        a$a.f(a$a, (String)charSequence, string2, false, n8, null);
        boolean bl = this.uploading;
        if (bl) {
            this.netWorkMonitor();
            this.uploadFail();
            bl = this.uploadFail = true;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("uploadFail=");
            ((StringBuilder)charSequence).append(bl);
            string2 = ((StringBuilder)charSequence).toString();
            n8 = 4;
            charSequence = TAG;
            a$a.f(a$a, (String)charSequence, string2, false, n8, null);
        }
    }

    public final void publish(RequestPostEntity object, int n8) {
        String string2 = "requestPostEntity";
        Intrinsics.h(object, string2);
        this.postEntity = object;
        this.publishType = n8;
        object = Utils.a();
        if (object != null) {
            n8 = 0;
            this.startPost((Context)object, false);
        }
    }

    public final void reset() {
        this.publishQueue.clear();
        this.postEntity = null;
        this.uploading = false;
        this.cancelIng = false;
        this.uploadFail = false;
        this.uploadRetry = false;
        this.tstToken = null;
        a$a.f(lg.a.a, TAG, "reset", false, 4, null);
    }

    public final void retry() {
        boolean bl;
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = TAG;
        CharSequence charSequence = "retry";
        Object object = a$a;
        a$a.f(a$a, string2, (String)charSequence, false, n8, null);
        boolean bl2 = this.uploading;
        if (bl2) {
            a$a.f(a$a, TAG, "Upload in progress", false, 4, null);
            return;
        }
        this.uploading = bl = true;
        this.uploadFail = false;
        bl2 = this.uploading;
        boolean bl3 = this.uploadFail;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("retry uploading=");
        ((StringBuilder)charSequence).append(bl2);
        ((StringBuilder)charSequence).append(" uploadFail=");
        ((StringBuilder)charSequence).append(bl3);
        charSequence = ((StringBuilder)charSequence).toString();
        n8 = 4;
        string2 = TAG;
        a$a.f(a$a, string2, (String)charSequence, false, n8, null);
        bl2 = this.isCompleteAll();
        this.uploadRetry = bl;
        if (bl2) {
            object = this.postEntity;
            if (object != null) {
                this.create((RequestPostEntity)object, bl);
            }
            return;
        }
        object = Utils.a();
        if (object != null) {
            this.startPost((Context)object, false);
        }
    }

    public final boolean uploading() {
        return this.uploading;
    }
}

