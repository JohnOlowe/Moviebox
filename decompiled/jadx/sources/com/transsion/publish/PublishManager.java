package com.transsion.publish;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.tn.lib.util.networkinfo.NetworkType;
import com.transsion.publish.api.bean.MediaAudioEntity;
import com.transsion.publish.api.bean.MediaCoverEntity;
import com.transsion.publish.api.bean.MediaImageEntity;
import com.transsion.publish.api.bean.MediaVideoEntity;
import com.transsion.publish.api.bean.RequestPostEntity;
import com.transsion.publish.api.bean.RequestPostMediaEntity;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.bean.PublishValue;
import com.transsion.publish.net.PostResuleEntity;
import com.transsion.upload.bean.TstTokenEntity;
import com.transsion.upload.bean.UploadFileType;
import com.transsion.upload.bean.UploadTstTokenStorageType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hj.i;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import mp.h;

@SourceDebugExtension
@Keep
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001B\t\b\u0012¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J'\u0010\u0018\u001a\u00020\u000b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00192\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u001bJ!\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u000b2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00192\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u001bJ'\u0010%\u001a\u00020\u000b2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00192\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u001bJ\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010-J\u000f\u00100\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u0010-J\u000f\u00102\u001a\u00020\u000bH\u0002¢\u0006\u0004\b2\u0010\u0003J\u000f\u00103\u001a\u00020\u000bH\u0002¢\u0006\u0004\b3\u0010\u0003J\u0017\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000bH\u0002¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u0010\u0003J'\u0010=\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>J'\u0010?\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:H\u0002¢\u0006\u0004\b?\u0010>J/\u0010A\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010@\u001a\u00020\u0014H\u0002¢\u0006\u0004\bA\u0010BJ\u001f\u00104\u001a\u00020\u00142\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:H\u0002¢\u0006\u0004\b4\u0010CJ\u0017\u0010E\u001a\u00020\t2\u0006\u0010D\u001a\u00020\u0014H\u0002¢\u0006\u0004\bE\u0010FJ'\u0010G\u001a\u00020\t2\u0006\u00109\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:H\u0003¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u000bH\u0002¢\u0006\u0004\bI\u0010\u0003J\u000f\u0010J\u001a\u00020\u000bH\u0002¢\u0006\u0004\bJ\u0010\u0003J\u000f\u0010K\u001a\u00020\u000bH\u0002¢\u0006\u0004\bK\u0010\u0003J\u000f\u0010L\u001a\u00020\u000bH\u0002¢\u0006\u0004\bL\u0010\u0003J\u0017\u0010N\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000eH\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010N\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bN\u0010PJ\u0017\u0010Q\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000eH\u0002¢\u0006\u0004\bQ\u0010OJ\u0019\u0010S\u001a\u00020\t2\b\u0010R\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bS\u0010+J+\u0010V\u001a\u00020\u000b2\b\u0010T\u001a\u0004\u0018\u00010\u00042\b\u0010U\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bV\u0010WJ\u0019\u0010Y\u001a\u00020\u000b2\b\u0010X\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010[\u001a\u00020\u000b2\b\u0010X\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b[\u0010ZJ+\u0010^\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020\u00142\b\b\u0002\u00104\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\u0004H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020`H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020\u0004H\u0002¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bf\u0010\u0003J\u001d\u0010i\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020\u000e2\u0006\u0010h\u001a\u00020\u0014¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020\t¢\u0006\u0004\bk\u0010-J\r\u0010l\u001a\u00020\t¢\u0006\u0004\bl\u0010-J\r\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\n\u0010\u0003J\r\u0010m\u001a\u00020\u000b¢\u0006\u0004\bm\u0010\u0003J\r\u0010n\u001a\u00020\u000b¢\u0006\u0004\bn\u0010\u0003J\r\u0010o\u001a\u00020\u000b¢\u0006\u0004\bo\u0010\u0003J\u0017\u0010r\u001a\u00020\u000b2\b\u0010q\u001a\u0004\u0018\u00010p¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020\u0004¢\u0006\u0004\bt\u0010\u0006R\"\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020v0u8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010yR\u0016\u0010h\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010zR\u0016\u0010{\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010zR\u0016\u0010|\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010~\u001a\u00020\u00148\u0002XD¢\u0006\u0006\n\u0004\b~\u0010zR\u0014\u0010\u001a\u00020\u00148\u0002XD¢\u0006\u0006\n\u0004\b\u0010zR\u0016\u0010\u0001\u001a\u00020\u00148\u0002XD¢\u0006\u0007\n\u0005\b\u0001\u0010zR\u0016\u0010\u0001\u001a\u00020\u00148\u0002XD¢\u0006\u0007\n\u0005\b\u0001\u0010zR\u0019\u0010\u0001\u001a\u00020:8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020:8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0017\u0010k\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bk\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0017\u00103\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b3\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010zR!\u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001d\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u00198\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020`8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/publish/PublishManager;", "", "<init>", "()V", "", "getClassTag", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "", "retry", "", "startPost", "(Landroid/content/Context;Z)V", "Lcom/transsion/publish/api/bean/RequestPostEntity;", "postEntity", "disposePost", "(Landroid/content/Context;Lcom/transsion/publish/api/bean/RequestPostEntity;Z)V", "Lcom/transsion/publish/api/bean/MediaImageEntity;", "it", "", "size", "check", "(Lcom/transsion/publish/api/bean/MediaImageEntity;I)V", "disposeImage", "", "images", "(Ljava/util/List;Z)V", "Lcom/transsion/publish/api/bean/MediaCoverEntity;", "cover", "disposeCover", "(Lcom/transsion/publish/api/bean/MediaCoverEntity;Z)V", "Lcom/transsion/publish/api/bean/MediaVideoEntity;", "videos", "disposeVideo", "Lcom/transsion/publish/api/bean/MediaAudioEntity;", "audios", "disposeAudio", "Lcw/a;", "uploadCallback", "()Lcw/a;", "key", "isUploadSucceed", "(Ljava/lang/String;)Z", "checkImageNext", "()Z", "checkImageUploadState", "isInterceptProgress", "setLastRefreshTime", "isCompleteAll", "uploadSuccess", "uploadFail", "progress", "uploadIng", "(I)V", "uploadSucceed", "netWorkMonitor", "uploadKey", "", "currentSize", "totalSize", "uploadProgress", "(Ljava/lang/String;JJ)V", "disposeImageProgress", "mediaType", "disposeAudioVideoProgress", "(Ljava/lang/String;JJI)V", "(JJ)I", "value", "isComplete", "(I)Z", "checkUploadState", "(Ljava/lang/String;JJ)Z", "imageSourceReplace", "videoSourceReplace", "audioSourceReplace", "coverSourceReplace", "requestPost", "create", "(Lcom/transsion/publish/api/bean/RequestPostEntity;)V", "(Lcom/transsion/publish/api/bean/RequestPostEntity;Z)V", "filterExceptionData", "url", "isExceptionData", "code", "message", "failureCallback", "(Ljava/lang/String;Ljava/lang/String;Z)V", "data", "successCallback", "(Ljava/lang/Object;)V", "postSucceed", "state", "postId", "postUploadState", "(IILjava/lang/String;)V", "Ljava/lang/Runnable;", "runnable", "asyn", "(Ljava/lang/Runnable;)V", "syncPost", "(Ljava/lang/String;)V", "setNetMonitor", "requestPostEntity", "publishType", "publish", "(Lcom/transsion/publish/api/bean/RequestPostEntity;I)V", "uploading", "isFail", "cancel", "reset", "onDisconnected", "Lcom/tn/lib/util/networkinfo/NetworkType;", "networkType", "onConnected", "(Lcom/tn/lib/util/networkinfo/NetworkType;)V", "getPageName", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/transsion/publish/bean/PublishValue;", "publishQueue", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/transsion/publish/api/bean/RequestPostEntity;", "I", "uploadType", "tempBucket", "Ljava/lang/String;", "postProgress", "coverProgress", "imageProgress", "INTERVALTIME", "lastRefreshTime", "J", "NETWORK_MONITOR", "Lcom/transsion/publish/NetworkReceiver;", "netWorkReceiver", "Lcom/transsion/publish/NetworkReceiver;", "Z", "cancelIng", "uploadRetry", "createIng", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "currentProgress", "Lkp/b;", "publishModel$delegate", "Lkotlin/Lazy;", "getPublishModel", "()Lkp/b;", "publishModel", "Lcom/transsion/upload/bean/TstTokenEntity;", "tstToken", "Lcom/transsion/upload/bean/TstTokenEntity;", "compressorList", "Ljava/util/List;", "netRunnable", "Ljava/lang/Runnable;", "Companion", "a", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PublishManager {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static final Lazy<PublishManager> INSTANCE$delegate = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new g());
    public static final String TAG = "TNPublish";
    private final int INTERVALTIME = 2000;
    private long NETWORK_MONITOR = 3600000;
    /* access modifiers changed from: private */
    public volatile boolean cancelIng;
    private final List<MediaImageEntity> compressorList = new ArrayList();
    private final int coverProgress = 10;
    private volatile boolean createIng;
    private int currentProgress;
    private Handler handler = new Handler(Looper.getMainLooper());
    private final int imageProgress = 90;
    private long lastRefreshTime;
    private Runnable netRunnable = new e(this);
    private NetworkReceiver netWorkReceiver;
    private RequestPostEntity postEntity;
    private final int postProgress = 10;
    private final Lazy publishModel$delegate = LazyKt.b(new d());
    /* access modifiers changed from: private */
    public ConcurrentHashMap<String, PublishValue> publishQueue = new ConcurrentHashMap<>();
    private int publishType;
    /* access modifiers changed from: private */
    public String tempBucket = "";
    private TstTokenEntity tstToken;
    private volatile boolean uploadFail;
    private volatile boolean uploadRetry;
    private int uploadType;
    private volatile boolean uploading;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PublishManager a() {
            return (PublishManager) PublishManager.INSTANCE$delegate.getValue();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ PublishManager f59177d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f59178e;

        b(PublishManager publishManager, boolean z10) {
            this.f59177d = publishManager;
            this.f59178e = z10;
        }

        public void a(String str, String str2) {
            this.f59177d.failureCallback(str, str2, this.f59178e);
        }

        /* renamed from: e */
        public void c(PostResuleEntity postResuleEntity) {
            this.f59177d.successCallback(postResuleEntity);
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ PublishManager f59179d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f59180e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ RequestPostEntity f59181f;

        c(PublishManager publishManager, boolean z10, RequestPostEntity requestPostEntity) {
            this.f59179d = publishManager;
            this.f59180e = z10;
            this.f59181f = requestPostEntity;
        }

        public void a(String str, String str2) {
            this.f59179d.failureCallback(str, str2, this.f59180e);
        }

        /* renamed from: e */
        public void c(PostResuleEntity postResuleEntity) {
            if (postResuleEntity != null) {
                postResuleEntity.setScore(this.f59181f.getScore());
            }
            this.f59179d.successCallback(postResuleEntity);
        }
    }

    /* compiled from: source */
    public static final class d implements com.transsion.compressor.image.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MediaImageEntity f59182a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PublishManager f59183b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f59184c;

        d(MediaImageEntity mediaImageEntity, PublishManager publishManager, List list) {
            this.f59182a = mediaImageEntity;
            this.f59183b = publishManager;
            this.f59184c = list;
        }

        public void a(String str) {
            Intrinsics.h(str, "path");
        }

        public void b(File file, int[] iArr, long j11) {
            Intrinsics.h(file, OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE);
            Intrinsics.h(iArr, "ints");
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, PublishManager.TAG, "TranCompressor success...file " + file, false, 4, (Object) null);
            MediaImageEntity mediaImageEntity = this.f59182a;
            String absolutePath = file.getAbsolutePath();
            Intrinsics.g(absolutePath, "getAbsolutePath(...)");
            mediaImageEntity.setUrl(absolutePath);
            this.f59182a.setWidth(Integer.valueOf(iArr[0]));
            this.f59182a.setHeight(Integer.valueOf(iArr[1]));
            this.f59182a.setSize(Long.valueOf(j11));
            this.f59183b.check(this.f59182a, this.f59184c.size());
        }

        public void onError(Throwable th2) {
            this.f59183b.check(this.f59182a, this.f59184c.size());
        }
    }

    /* compiled from: source */
    public static final class e implements h.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PublishManager f59185a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f59186b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f59187c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ RequestPostEntity f59188d;

        e(PublishManager publishManager, Ref.ObjectRef objectRef, boolean z10, RequestPostEntity requestPostEntity) {
            this.f59185a = publishManager;
            this.f59186b = objectRef;
            this.f59187c = z10;
            this.f59188d = requestPostEntity;
        }

        public void a(String str) {
            MediaCoverEntity mediaCoverEntity;
            Intrinsics.h(str, "path");
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (!this.f59185a.publishQueue.contains(str)) {
                        if (this.f59185a.isUploadSucceed(str)) {
                            this.f59185a.disposeVideo(((RequestPostMediaEntity) this.f59186b.element).getVideo(), this.f59187c);
                            return;
                        }
                        RequestPostMediaEntity media = this.f59188d.getMedia();
                        if (media != null) {
                            mediaCoverEntity = media.getCover();
                        } else {
                            mediaCoverEntity = null;
                        }
                        if (mediaCoverEntity == null) {
                            mediaCoverEntity = new MediaCoverEntity();
                            RequestPostMediaEntity media2 = this.f59188d.getMedia();
                            if (media2 != null) {
                                media2.setCover(mediaCoverEntity);
                            }
                        }
                        mediaCoverEntity.setUrl(str);
                        int[] d11 = ImageUtils.d(str);
                        mediaCoverEntity.setSize((long) (d11[0] * d11[1]));
                        mediaCoverEntity.setWidth(d11[0]);
                        mediaCoverEntity.setHeight(d11[1]);
                        this.f59185a.publishQueue.put(str, new PublishValue(1));
                        cw.c.f72861a.f(str, UploadFileType.OBJECT_NAME_IMAGE, true, this.f59185a.uploadCallback());
                        this.f59185a.disposeVideo(((RequestPostMediaEntity) this.f59186b.element).getVideo(), this.f59187c);
                        return;
                    }
                }
                this.f59185a.disposeVideo(((RequestPostMediaEntity) this.f59186b.element).getVideo(), this.f59187c);
            } catch (Exception e11) {
                a.C0299a aVar = lg.a.f27369a;
                String message = e11.getMessage();
                a.C0299a.f(aVar, PublishManager.TAG, "onFirstFrame ext:" + message, false, 4, (Object) null);
            }
        }
    }

    /* compiled from: source */
    public static final class f implements cw.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PublishManager f59189a;

        f(PublishManager publishManager) {
            this.f59189a = publishManager;
        }

        public void a(String str, long j11, long j12) {
            Intrinsics.h(str, "localFilePath");
            if (!this.f59189a.cancelIng) {
                this.f59189a.uploadProgress(str, j11, j12);
                PublishValue publishValue = (PublishValue) this.f59189a.publishQueue.get(str);
                if (publishValue != null) {
                    publishValue.setState(3);
                }
            }
        }

        public void b(String str, String str2, String str3) {
            Intrinsics.h(str, "localFilePath");
            Intrinsics.h(str2, "url");
            Intrinsics.h(str3, "bucket");
            if (!this.f59189a.cancelIng) {
                PublishValue publishValue = (PublishValue) this.f59189a.publishQueue.get(str);
                if (publishValue != null) {
                    publishValue.setUploadUrl(str2);
                }
                PublishValue publishValue2 = (PublishValue) this.f59189a.publishQueue.get(str);
                if (publishValue2 != null) {
                    publishValue2.setState(1);
                }
                if (!TextUtils.isEmpty(str3)) {
                    this.f59189a.tempBucket = str3;
                }
                ew.a aVar = ew.a.f72997a;
                String access$getClassTag = this.f59189a.getClassTag();
                aVar.a(access$getClassTag + " --> bucket = " + str3);
                this.f59189a.uploadSuccess();
            }
        }

        public void c(String str, String str2, String str3, UploadTstTokenStorageType uploadTstTokenStorageType) {
            if (!this.f59189a.cancelIng) {
                PublishValue publishValue = (PublishValue) this.f59189a.publishQueue.get(str);
                if (publishValue != null) {
                    publishValue.setState(2);
                }
                this.f59189a.uploadFail();
            }
        }
    }

    private PublishManager() {
        setNetMonitor();
    }

    /* access modifiers changed from: private */
    public static final PublishManager INSTANCE_delegate$lambda$27() {
        return new PublishManager();
    }

    private final void asyn(Runnable runnable) {
        p.f59346b.a().d(runnable);
    }

    private final void audioSourceReplace() {
        List<MediaAudioEntity> list;
        String str;
        RequestPostMediaEntity media;
        RequestPostEntity requestPostEntity = this.postEntity;
        if (requestPostEntity == null || (media = requestPostEntity.getMedia()) == null) {
            list = null;
        } else {
            list = media.getAudio();
        }
        if (list != null) {
            for (MediaAudioEntity mediaAudioEntity : list) {
                PublishValue publishValue = this.publishQueue.get(mediaAudioEntity.getUrl());
                if (publishValue != null) {
                    str = publishValue.getUploadUrl();
                } else {
                    str = null;
                }
                mediaAudioEntity.setUrl(String.valueOf(str));
            }
        }
        coverSourceReplace();
        RequestPostEntity requestPostEntity2 = this.postEntity;
        if (requestPostEntity2 != null) {
            create(requestPostEntity2);
        }
    }

    /* access modifiers changed from: private */
    public final void check(MediaImageEntity mediaImageEntity, int i11) {
        this.compressorList.add(mediaImageEntity);
        if (this.compressorList.size() == i11) {
            disposeImage();
        }
    }

    private final boolean checkImageNext() {
        List<MediaImageEntity> list;
        RequestPostMediaEntity media;
        RequestPostEntity requestPostEntity = this.postEntity;
        if (requestPostEntity == null || (media = requestPostEntity.getMedia()) == null) {
            list = null;
        } else {
            list = media.getImage();
        }
        if (1 != this.uploadType || list == null) {
            return false;
        }
        return true;
    }

    private final boolean checkImageUploadState() {
        List<MediaImageEntity> list;
        RequestPostMediaEntity media;
        RequestPostEntity requestPostEntity = this.postEntity;
        if (requestPostEntity == null || (media = requestPostEntity.getMedia()) == null) {
            list = null;
        } else {
            list = media.getImage();
        }
        if (1 != this.uploadType || list == null) {
            return true;
        }
        return isCompleteAll();
    }

    @Deprecated
    private final boolean checkUploadState(String str, long j11, long j12) {
        return false;
    }

    private static final void checkUploadState$lambda$17(PublishManager publishManager, String str) {
        PublishValue publishValue = publishManager.publishQueue.get(str);
        if (publishValue != null) {
            publishValue.getState();
        }
    }

    private final void coverSourceReplace() {
        String str;
        RequestPostMediaEntity media;
        MediaCoverEntity cover;
        RequestPostMediaEntity media2;
        MediaCoverEntity cover2;
        RequestPostEntity requestPostEntity = this.postEntity;
        String str2 = null;
        if (requestPostEntity == null || (media2 = requestPostEntity.getMedia()) == null || (cover2 = media2.getCover()) == null) {
            str = null;
        } else {
            str = cover2.getUrl();
        }
        RequestPostEntity requestPostEntity2 = this.postEntity;
        if (requestPostEntity2 != null && (media = requestPostEntity2.getMedia()) != null && (cover = media.getCover()) != null) {
            PublishValue publishValue = this.publishQueue.get(str);
            if (publishValue != null) {
                str2 = publishValue.getUploadUrl();
            }
            cover.setUrl(str2);
        }
    }

    private final void create(RequestPostEntity requestPostEntity) {
        create(requestPostEntity, false);
    }

    private final void disposeAudio(List<MediaAudioEntity> list, boolean z10) {
        if (list != null) {
            for (MediaAudioEntity mediaAudioEntity : list) {
                if (!isUploadSucceed(mediaAudioEntity.getUrl())) {
                    this.publishQueue.put(mediaAudioEntity.getUrl(), new PublishValue(2));
                    cw.c.f72861a.f(mediaAudioEntity.getUrl(), UploadFileType.OBJECT_NAME_AUDIO, true, uploadCallback());
                }
            }
        }
    }

    private final void disposeAudioVideoProgress(String str, long j11, long j12, int i11) {
        Integer num;
        int progress = progress(j11, j12);
        PublishValue publishValue = this.publishQueue.get(str);
        if (publishValue != null) {
            num = Integer.valueOf(publishValue.getFileType());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == i11) {
            int i12 = progress - this.postProgress;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, TAG, "uploadProgress progress: " + progress + " " + str, false, 4, (Object) null);
            for (Map.Entry next : this.publishQueue.entrySet()) {
                if (!Intrinsics.c(next.getKey(), str) && ((PublishValue) next.getValue()).getFileType() != i11 && ((PublishValue) next.getValue()).getState() == 1) {
                    i12 += this.coverProgress;
                }
            }
            if (i12 <= 0) {
                i12 = 0;
            }
            uploadIng(i12);
        }
    }

    private final void disposeCover(MediaCoverEntity mediaCoverEntity, boolean z10) {
        String str;
        String url;
        if (mediaCoverEntity != null) {
            str = mediaCoverEntity.getUrl();
        } else {
            str = null;
        }
        if (!isUploadSucceed(str) && mediaCoverEntity != null && (url = mediaCoverEntity.getUrl()) != null) {
            this.publishQueue.put(url, new PublishValue(1));
            cw.c.f72861a.f(url, UploadFileType.OBJECT_NAME_IMAGE, true, uploadCallback());
        }
    }

    private final void disposeImage() {
        this.publishQueue.clear();
        int i11 = 0;
        for (Object next : this.compressorList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            MediaImageEntity mediaImageEntity = (MediaImageEntity) next;
            this.publishQueue.put(mediaImageEntity.getUrl(), new PublishValue(1));
            cw.c.f72861a.f(mediaImageEntity.getUrl(), UploadFileType.OBJECT_NAME_IMAGE, true, uploadCallback());
            i11 = i12;
        }
    }

    /* access modifiers changed from: private */
    public static final boolean disposeImage$lambda$9$lambda$8(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intrinsics.e(str);
        Locale locale = Locale.getDefault();
        Intrinsics.g(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        if (!StringsKt.G(lowerCase, ".gif", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    private final void disposeImageProgress(String str, long j11, long j12) {
        Integer num;
        ConcurrentHashMap<String, PublishValue> concurrentHashMap = this.publishQueue;
        if (concurrentHashMap == null || !concurrentHashMap.isEmpty()) {
            ConcurrentHashMap<String, PublishValue> concurrentHashMap2 = this.publishQueue;
            if (concurrentHashMap2 != null) {
                num = Integer.valueOf(concurrentHashMap2.size());
            } else {
                num = null;
            }
            int i11 = 0;
            if (num != null && num.intValue() == 1) {
                if (isInterceptProgress()) {
                    checkUploadState(str, j11, j12);
                    return;
                }
                int progress = progress(j11, j12);
                int i12 = progress - this.postProgress;
                if (i12 >= 0) {
                    i11 = i12;
                }
                uploadIng(i11);
                a.C0299a.f(lg.a.f27369a, TAG, "single uploadProgress progress " + progress + " imageProgress:" + i11 + " " + str, false, 4, (Object) null);
            } else if (isInterceptProgress()) {
                checkUploadState(str, j11, j12);
            } else {
                int i13 = this.imageProgress;
                Intrinsics.e(num);
                int intValue = i13 / num.intValue();
                int i14 = 0;
                for (Map.Entry<String, PublishValue> value : this.publishQueue.entrySet()) {
                    if (((PublishValue) value.getValue()).getState() == 1) {
                        i14 += intValue;
                    }
                }
                int i15 = i14 - this.postProgress;
                if (i15 > 0) {
                    i11 = i15;
                }
                uploadIng(i14);
                a.C0299a.f(lg.a.f27369a, TAG, "uploadProgress imageProgress:" + i11 + " " + str, false, 4, (Object) null);
                setLastRefreshTime();
            }
        } else {
            a.C0299a.f(lg.a.f27369a, TAG, "disposeImageProgress isNullOrEmpty", false, 4, (Object) null);
        }
    }

    /* JADX WARNING: type inference failed for: r3v6, types: [java.util.List] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void disposePost(android.content.Context r8, com.transsion.publish.api.bean.RequestPostEntity r9, boolean r10) {
        /*
            r7 = this;
            lg.a$a r0 = lg.a.f27369a
            boolean r1 = r7.uploading
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "uploading="
            r2.append(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "TNPublish"
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            ew.a r0 = ew.a.f72997a
            java.lang.String r1 = r7.getClassTag()
            int r2 = r7.publishType
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = " --> publish() --> publishType = "
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = " --> postEntity = "
            r3.append(r1)
            r3.append(r9)
            java.lang.String r1 = r3.toString()
            r0.b(r1)
            r0 = 1
            r7.uploading = r0
            r5 = 4
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            postUploadState$default(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            com.transsion.publish.api.bean.RequestPostMediaEntity r2 = r9.getMedia()
            r1.element = r2
            r3 = 0
            if (r2 == 0) goto L_0x0063
            java.util.List r2 = r2.getImage()
            goto L_0x0064
        L_0x0063:
            r2 = r3
        L_0x0064:
            if (r2 == 0) goto L_0x008a
            T r2 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r2 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r2
            if (r2 == 0) goto L_0x008a
            java.util.List r2 = r2.getImage()
            if (r2 == 0) goto L_0x008a
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ r0
            if (r2 != r0) goto L_0x008a
            r7.uploadType = r0
            T r8 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r8 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r8
            java.util.List r8 = r8.getImage()
            r7.disposeImage(r8, r10)
            goto L_0x0121
        L_0x008a:
            T r2 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r2 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r2
            if (r2 == 0) goto L_0x0095
            java.util.List r2 = r2.getVideo()
            goto L_0x0096
        L_0x0095:
            r2 = r3
        L_0x0096:
            r4 = 0
            if (r2 == 0) goto L_0x00d0
            T r2 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r2 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r2
            java.util.List r2 = r2.getVideo()
            if (r2 == 0) goto L_0x00d0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ r0
            if (r2 != r0) goto L_0x00d0
            r0 = 4
            r7.uploadType = r0
            T r0 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r0 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r0
            java.util.List r0 = r0.getVideo()
            if (r0 == 0) goto L_0x00c5
            java.lang.Object r0 = r0.get(r4)
            com.transsion.publish.api.bean.MediaVideoEntity r0 = (com.transsion.publish.api.bean.MediaVideoEntity) r0
            if (r0 == 0) goto L_0x00c5
            java.lang.String r3 = r0.getUrl()
        L_0x00c5:
            mp.h$a r0 = mp.h.f62794a
            com.transsion.publish.PublishManager$e r2 = new com.transsion.publish.PublishManager$e
            r2.<init>(r7, r1, r10, r9)
            r0.a(r8, r3, r2)
            goto L_0x0121
        L_0x00d0:
            T r8 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r8 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r8
            if (r8 == 0) goto L_0x00da
            java.util.List r3 = r8.getAudio()
        L_0x00da:
            if (r3 == 0) goto L_0x0115
            T r8 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r8 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r8
            if (r8 == 0) goto L_0x0115
            java.util.List r8 = r8.getAudio()
            if (r8 == 0) goto L_0x0115
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            r8 = r8 ^ r0
            if (r8 != r0) goto L_0x0115
            r8 = 2
            r7.uploadType = r8
            T r8 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r8 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r8
            java.util.List r8 = r8.getAudio()
            r7.disposeAudio(r8, r10)
            T r8 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r8 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r8
            com.transsion.publish.api.bean.MediaCoverEntity r8 = r8.getCover()
            if (r8 == 0) goto L_0x0121
            T r8 = r1.element
            com.transsion.publish.api.bean.RequestPostMediaEntity r8 = (com.transsion.publish.api.bean.RequestPostMediaEntity) r8
            com.transsion.publish.api.bean.MediaCoverEntity r8 = r8.getCover()
            r7.disposeCover(r8, r10)
            goto L_0x0121
        L_0x0115:
            com.transsion.publish.api.bean.RequestPostMediaEntity r8 = r9.getMedia()
            if (r8 == 0) goto L_0x011e
            r8.setMediaType(r4)
        L_0x011e:
            r7.create(r9, r10)
        L_0x0121:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.PublishManager.disposePost(android.content.Context, com.transsion.publish.api.bean.RequestPostEntity, boolean):void");
    }

    /* access modifiers changed from: private */
    public final void disposeVideo(List<MediaVideoEntity> list, boolean z10) {
        if (list != null) {
            for (MediaVideoEntity mediaVideoEntity : list) {
                if (!isUploadSucceed(mediaVideoEntity.getUrl())) {
                    this.publishQueue.put(mediaVideoEntity.getUrl(), new PublishValue(4));
                    cw.c.f72861a.f(mediaVideoEntity.getUrl(), UploadFileType.OBJECT_NAME_VIDEO, true, uploadCallback());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void failureCallback(String str, String str2, boolean z10) {
        String str3;
        String str4;
        HashMap hashMap = new HashMap();
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        hashMap.put("error_code", str3);
        RequestPostEntity requestPostEntity = this.postEntity;
        if (requestPostEntity != null) {
            str4 = requestPostEntity.getSubjectId();
        } else {
            str4 = null;
        }
        hashMap.put("subject_id", String.valueOf(str4));
        i.f61672a.p(getPageName(), hashMap);
        this.createIng = false;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, TAG, "Upload onFailure... code:" + str + "msg:" + str2, false, 4, (Object) null);
        boolean z11 = this.uploadFail;
        boolean z12 = this.uploadRetry;
        a.C0299a.f(aVar, TAG, "Upload onFailure... retry:" + z10 + ",uploadFail:" + z11 + ",uploadRetry:" + z12, false, 4, (Object) null);
        if (z10 || this.uploadRetry) {
            reset();
        } else {
            uploadFail();
        }
    }

    private final void filterExceptionData(RequestPostEntity requestPostEntity) {
        Iterator<MediaImageEntity> it;
        List<MediaVideoEntity> video;
        List<MediaImageEntity> image;
        RequestPostMediaEntity media = requestPostEntity.getMedia();
        Iterator<MediaVideoEntity> it2 = null;
        if (media == null || (image = media.getImage()) == null) {
            it = null;
        } else {
            it = image.iterator();
        }
        while (it != null && it.hasNext()) {
            if (isExceptionData(it.next().getUrl())) {
                it.remove();
            }
        }
        RequestPostMediaEntity media2 = requestPostEntity.getMedia();
        if (!(media2 == null || (video = media2.getVideo()) == null)) {
            it2 = video.iterator();
        }
        while (it2 != null && it2.hasNext()) {
            if (isExceptionData(it2.next().getUrl())) {
                it2.remove();
            }
        }
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = PublishManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static final PublishManager getINSTANCE() {
        return Companion.a();
    }

    private final kp.b getPublishModel() {
        return (kp.b) this.publishModel$delegate.getValue();
    }

    private final void imageSourceReplace() {
        List<MediaImageEntity> list;
        String str;
        RequestPostMediaEntity media;
        RequestPostEntity requestPostEntity = this.postEntity;
        if (requestPostEntity == null || (media = requestPostEntity.getMedia()) == null) {
            list = null;
        } else {
            list = media.getImage();
        }
        if (list != null) {
            for (MediaImageEntity mediaImageEntity : list) {
                PublishValue publishValue = this.publishQueue.get(mediaImageEntity.getUrl());
                if (publishValue != null) {
                    str = publishValue.getUploadUrl();
                } else {
                    str = null;
                }
                mediaImageEntity.setUrl(String.valueOf(str));
            }
        }
        RequestPostEntity requestPostEntity2 = this.postEntity;
        if (requestPostEntity2 != null) {
            create(requestPostEntity2);
        }
    }

    private final boolean isComplete(int i11) {
        if (i11 != 1) {
            return false;
        }
        return true;
    }

    private final boolean isCompleteAll() {
        boolean z10 = true;
        for (Map.Entry next : this.publishQueue.entrySet()) {
            ew.a aVar = ew.a.f72997a;
            String classTag = getClassTag();
            Object key = next.getKey();
            int state = ((PublishValue) next.getValue()).getState();
            int size = this.publishQueue.size();
            aVar.a(classTag + " --> check state:" + key + ",state:" + state + "size=" + size);
            z10 = isComplete(((PublishValue) next.getValue()).getState());
            if (!z10) {
                break;
            }
        }
        return z10;
    }

    private final boolean isExceptionData(String str) {
        if (str == null || str.length() == 0 || StringsKt.c0(str, "/data/user", false, 2, (Object) null) || StringsKt.c0(str, "/storage/emulated", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    private final boolean isInterceptProgress() {
        if (this.lastRefreshTime == 0 || System.currentTimeMillis() - this.lastRefreshTime >= ((long) this.INTERVALTIME)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean isUploadSucceed(String str) {
        PublishValue publishValue;
        if (!TextUtils.isEmpty(str) && this.publishQueue.get(str) != null && (publishValue = this.publishQueue.get(str)) != null && publishValue.getState() == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void netRunnable$lambda$14(PublishManager publishManager) {
        if (!publishManager.uploading) {
            publishManager.reset();
            postUploadState$default(publishManager, 4, 0, (String) null, 6, (Object) null);
        }
    }

    private final void netWorkMonitor() {
        this.handler.postDelayed(this.netRunnable, this.NETWORK_MONITOR);
    }

    private final void postSucceed(Object obj) {
        Integer num;
        RequestPostMediaEntity media;
        if (obj == null) {
            a.C0299a.f(lg.a.f27369a, TAG, "postSucceed data null", false, 4, (Object) null);
            postUploadState(1, 100, "");
            syncPost("");
        } else if (obj instanceof PostResuleEntity) {
            PostResuleEntity postResuleEntity = (PostResuleEntity) obj;
            String postId = postResuleEntity.getPostId();
            a.C0299a.f(lg.a.f27369a, TAG, "postSucceed data postid:" + postId, false, 4, (Object) null);
            syncPost(postId);
            postUploadState(1, 100, postId);
            HashMap hashMap = new HashMap();
            hashMap.put("post_id", postId);
            RequestPostEntity requestPostEntity = this.postEntity;
            String str = null;
            if (requestPostEntity == null || (media = requestPostEntity.getMedia()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(media.getMediaType());
            }
            hashMap.put("post_media_type", String.valueOf(num));
            RequestPostEntity requestPostEntity2 = this.postEntity;
            if (requestPostEntity2 != null) {
                str = requestPostEntity2.getSubjectId();
            }
            hashMap.put("subject_id", String.valueOf(str));
            hashMap.put("post_score", postResuleEntity.getScore());
            i.f61672a.p(getPageName(), hashMap);
        } else {
            postUploadState(1, 100, "");
            syncPost("");
        }
        reset();
    }

    private final void postUploadState(int i11, int i12, String str) {
        PublishResult publishResult = new PublishResult();
        publishResult.setProgress(i12);
        publishResult.setState(i11);
        publishResult.setPostId(str);
        publishResult.setSource(this.publishType);
        String name = PublishResult.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, publishResult, 0);
    }

    static /* synthetic */ void postUploadState$default(PublishManager publishManager, int i11, int i12, String str, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        if ((i13 & 4) != 0) {
            str = "";
        }
        publishManager.postUploadState(i11, i12, str);
    }

    private final int progress(long j11, long j12) {
        return 100 - ((int) (((j12 - j11) * ((long) 100)) / j12));
    }

    /* access modifiers changed from: private */
    public static final kp.b publishModel_delegate$lambda$0() {
        return new kp.b();
    }

    private final void setLastRefreshTime() {
        this.lastRefreshTime = System.currentTimeMillis();
    }

    private final void setNetMonitor() {
        try {
            if (this.netWorkReceiver == null) {
                this.netWorkReceiver = new NetworkReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                intentFilter.addAction("android.net.wifi.STATE_CHANGE");
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                if (Build.VERSION.SDK_INT >= 33) {
                    Application a11 = Utils.a();
                    if (a11 != null) {
                        Intent unused = a11.registerReceiver(this.netWorkReceiver, intentFilter, 2);
                        return;
                    }
                    return;
                }
                Application a12 = Utils.a();
                if (a12 != null) {
                    a12.registerReceiver(this.netWorkReceiver, intentFilter);
                }
            }
        } catch (Exception e11) {
            a.C0299a aVar = lg.a.f27369a;
            String message = e11.getMessage();
            a.C0299a.f(aVar, TAG, "setNetMonitor ext:" + message, false, 4, (Object) null);
        }
    }

    private final void startPost(Context context, boolean z10) {
        asyn(new i(this, context, z10));
    }

    /* access modifiers changed from: private */
    public static final void startPost$lambda$3(PublishManager publishManager, Context context, boolean z10) {
        try {
            RequestPostEntity requestPostEntity = publishManager.postEntity;
            if (requestPostEntity != null) {
                publishManager.disposePost(context, requestPostEntity, z10);
            }
        } catch (Exception e11) {
            a.C0299a aVar = lg.a.f27369a;
            String message = e11.getMessage();
            a.C0299a.f(aVar, TAG, "startPost ext:" + message, false, 4, (Object) null);
            publishManager.uploadFail();
        }
    }

    /* access modifiers changed from: private */
    public final void successCallback(Object obj) {
        this.createIng = false;
        a.C0299a.f(lg.a.f27369a, TAG, "Upload onSuccess...", false, 4, (Object) null);
        try {
            uploadIng(100);
            postSucceed(obj);
        } catch (Exception e11) {
            a.C0299a aVar = lg.a.f27369a;
            String message = e11.getMessage();
            a.C0299a.f(aVar, TAG, "onSuccess ext:" + message, false, 4, (Object) null);
            postSucceed(obj);
        }
        pk.a.f62950a.a(Utils.a()).i();
    }

    private final void syncPost(String str) {
        asyn(new h(str, this));
    }

    /* access modifiers changed from: private */
    public static final void syncPost$lambda$26(String str, PublishManager publishManager) {
        String str2;
        ty.b a11 = ty.b.f77254a.a();
        RequestPostEntity requestPostEntity = publishManager.postEntity;
        if (requestPostEntity != null) {
            str2 = requestPostEntity.getGroupId();
        } else {
            str2 = null;
        }
        a11.h(str, str2, publishManager.publishType);
    }

    /* access modifiers changed from: private */
    public final cw.a uploadCallback() {
        return new f(this);
    }

    /* access modifiers changed from: private */
    public final void uploadFail() {
        a.C0299a.f(lg.a.f27369a, TAG, "uploadFail", false, 4, (Object) null);
        this.uploadFail = true;
        postUploadState$default(this, 2, 0, (String) null, 6, (Object) null);
    }

    private final void uploadIng(int i11) {
        postUploadState$default(this, 3, i11, (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void uploadProgress(String str, long j11, long j12) {
        int i11 = this.uploadType;
        if (i11 == 1) {
            disposeImageProgress(str, j11, j12);
        } else if (i11 != 2) {
            if (i11 == 4) {
                if (!isInterceptProgress()) {
                    checkUploadState(str, j11, j12);
                    disposeAudioVideoProgress(str, j11, j12, 4);
                    setLastRefreshTime();
                    return;
                }
                checkUploadState(str, j11, j12);
            }
        } else if (!isInterceptProgress()) {
            checkUploadState(str, j11, j12);
            disposeAudioVideoProgress(str, j11, j12, 2);
            setLastRefreshTime();
        } else {
            checkUploadState(str, j11, j12);
        }
    }

    private final void uploadSucceed() {
        postUploadState$default(this, 1, 0, (String) null, 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void uploadSuccess() {
        boolean isCompleteAll = isCompleteAll();
        if (!isCompleteAll) {
            a.C0299a.f(lg.a.f27369a, TAG, "Upload unfinished...", false, 4, (Object) null);
            return;
        }
        int i11 = this.uploadType;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 4 && isCompleteAll) {
                    videoSourceReplace();
                }
            } else if (isCompleteAll) {
                audioSourceReplace();
            }
        } else if (isCompleteAll) {
            imageSourceReplace();
        }
    }

    private final void videoSourceReplace() {
        List<MediaVideoEntity> list;
        MediaCoverEntity mediaCoverEntity;
        RequestPostMediaEntity media;
        String str;
        RequestPostMediaEntity media2;
        a.C0299a.f(lg.a.f27369a, TAG, "videoSourceReplace", false, 4, (Object) null);
        RequestPostEntity requestPostEntity = this.postEntity;
        if (requestPostEntity == null || (media2 = requestPostEntity.getMedia()) == null) {
            list = null;
        } else {
            list = media2.getVideo();
        }
        if (list != null) {
            for (MediaVideoEntity mediaVideoEntity : list) {
                PublishValue publishValue = this.publishQueue.get(mediaVideoEntity.getUrl());
                if (publishValue != null) {
                    str = publishValue.getUploadUrl();
                } else {
                    str = null;
                }
                mediaVideoEntity.setUrl(String.valueOf(str));
            }
        }
        for (Map.Entry<String, PublishValue> value : this.publishQueue.entrySet()) {
            String uploadUrl = ((PublishValue) value.getValue()).getUploadUrl();
            if (StringsKt.c0(uploadUrl, ".jpg", false, 2, (Object) null) || StringsKt.c0(uploadUrl, ".png", false, 2, (Object) null) || StringsKt.c0(uploadUrl, ".webp", false, 2, (Object) null) || StringsKt.c0(uploadUrl, ".gif", false, 2, (Object) null)) {
                RequestPostEntity requestPostEntity2 = this.postEntity;
                if (requestPostEntity2 == null || (media = requestPostEntity2.getMedia()) == null) {
                    mediaCoverEntity = null;
                } else {
                    mediaCoverEntity = media.getCover();
                }
                if (mediaCoverEntity != null) {
                    mediaCoverEntity.setUrl(uploadUrl);
                }
            }
        }
        RequestPostEntity requestPostEntity3 = this.postEntity;
        if (requestPostEntity3 != null) {
            create(requestPostEntity3);
        }
    }

    public final void cancel() {
        this.cancelIng = true;
        cw.c.f72861a.b();
        reset();
        postUploadState$default(this, 4, 0, (String) null, 6, (Object) null);
    }

    public final String getPageName() {
        if (this.publishType == 2) {
            return "create_post";
        }
        return "create_review";
    }

    public final boolean isFail() {
        return this.uploadFail;
    }

    public final void onConnected(NetworkType networkType) {
        String str;
        a.C0299a aVar = lg.a.f27369a;
        if (networkType != null) {
            str = networkType.name();
        } else {
            str = null;
        }
        a.C0299a.f(aVar, TAG, "onConnected:" + str, false, 4, (Object) null);
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
        }
        Handler handler3 = this.handler;
        if (handler3 != null) {
            handler3.removeCallbacks(this.netRunnable);
        }
        a.C0299a.f(aVar, TAG, "uploadFail=" + this.uploadFail, false, 4, (Object) null);
        if (this.uploadFail) {
            this.uploading = false;
            a.C0299a.f(aVar, TAG, "uploading=" + this.uploading, false, 4, (Object) null);
            retry();
        }
    }

    public final void onDisconnected() {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, TAG, "onDisconnected", false, 4, (Object) null);
        if (this.uploading) {
            netWorkMonitor();
            uploadFail();
            this.uploadFail = true;
            boolean z10 = this.uploadFail;
            a.C0299a.f(aVar, TAG, "uploadFail=" + z10, false, 4, (Object) null);
        }
    }

    public final void publish(RequestPostEntity requestPostEntity, int i11) {
        Intrinsics.h(requestPostEntity, "requestPostEntity");
        this.postEntity = requestPostEntity;
        this.publishType = i11;
        Application a11 = Utils.a();
        if (a11 != null) {
            startPost(a11, false);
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
        a.C0299a.f(lg.a.f27369a, TAG, "reset", false, 4, (Object) null);
    }

    public final void retry() {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, TAG, "retry", false, 4, (Object) null);
        if (this.uploading) {
            a.C0299a.f(aVar, TAG, "Upload in progress", false, 4, (Object) null);
            return;
        }
        this.uploading = true;
        this.uploadFail = false;
        boolean z10 = this.uploading;
        boolean z11 = this.uploadFail;
        a.C0299a.f(aVar, TAG, "retry uploading=" + z10 + " uploadFail=" + z11, false, 4, (Object) null);
        boolean isCompleteAll = isCompleteAll();
        this.uploadRetry = true;
        if (isCompleteAll) {
            RequestPostEntity requestPostEntity = this.postEntity;
            if (requestPostEntity != null) {
                create(requestPostEntity, true);
                return;
            }
            return;
        }
        Application a11 = Utils.a();
        if (a11 != null) {
            startPost(a11, false);
        }
    }

    public final boolean uploading() {
        return this.uploading;
    }

    private final void create(RequestPostEntity requestPostEntity, boolean z10) {
        if (!TextUtils.isEmpty(this.tempBucket)) {
            RequestPostMediaEntity media = requestPostEntity.getMedia();
            if (media != null) {
                media.setTempBucket(this.tempBucket);
            }
        } else {
            RequestPostMediaEntity media2 = requestPostEntity.getMedia();
            if (media2 != null) {
                media2.setTempBucket("tempBucket");
            }
        }
        filterExceptionData(requestPostEntity);
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, TAG, "Upload create...", false, 4, (Object) null);
        if (this.createIng) {
            a.C0299a.f(aVar, TAG, "Repeated requests", false, 4, (Object) null);
            return;
        }
        this.createIng = true;
        int i11 = this.publishType;
        if (i11 == 2) {
            a.C0299a.f(aVar, TAG, "Upload create... type_post_publish", false, 4, (Object) null);
            getPublishModel().e(requestPostEntity).f(sg.d.f27513a.c()).subscribe(new b(this, z10));
        } else if (i11 == 1) {
            a.C0299a.f(aVar, TAG, "Upload create... type_star_publish", false, 4, (Object) null);
            getPublishModel().f(requestPostEntity).f(sg.d.f27513a.c()).subscribe(new c(this, z10, requestPostEntity));
        }
    }

    private final void disposeImage(List<MediaImageEntity> list, boolean z10) {
        this.compressorList.clear();
        if (list != null) {
            int i11 = 0;
            for (Object next : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                MediaImageEntity mediaImageEntity = (MediaImageEntity) next;
                pk.a.f62950a.a(Utils.a()).l(mediaImageEntity.getUrl()).j(new f()).m(new d(mediaImageEntity, this, list)).k();
                i11 = i12;
            }
        }
    }
}
