package com.transsion.ugcvideodetail.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.miniapp.utils.toast.ToastStrategy;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.pager.PagerLayoutManager;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baseui.util.m;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.R$drawable;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoSettingDialog;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import qv.r;
import sv.j;
import sv.k;
import sv.l;
import sv.o;
import sv.p;
import sv.q;
import tv.a;
import tv.e;
import tv.g;
import tv.h;
import tv.i;
import tv.n;

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\fB\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JI\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001cH\u0014¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\u001c¢\u0006\u0004\b%\u0010#J\r\u0010&\u001a\u00020\u001c¢\u0006\u0004\b&\u0010#J\r\u0010'\u001a\u00020\u001c¢\u0006\u0004\b'\u0010#J\r\u0010(\u001a\u00020\u001c¢\u0006\u0004\b(\u0010#J+\u0010.\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010-\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b.\u0010/J!\u00104\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\r\u00107\u001a\u000206¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\b¢\u0006\u0004\b:\u0010!J\u0019\u0010<\u001a\u00020\u001c2\b\u0010;\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u001c¢\u0006\u0004\b>\u0010#J\u000f\u0010?\u001a\u00020\u001cH\u0016¢\u0006\u0004\b?\u0010#J\r\u0010@\u001a\u00020\u001c¢\u0006\u0004\b@\u0010#J\r\u0010A\u001a\u00020\u001c¢\u0006\u0004\bA\u0010#J\r\u0010B\u001a\u00020\u001c¢\u0006\u0004\bB\u0010#J\u0015\u0010D\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u001cH\u0016¢\u0006\u0004\bF\u0010#J\u001f\u0010I\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020\b2\u0006\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u001cH\u0016¢\u0006\u0004\bK\u0010#J\u0019\u0010N\u001a\u00020\u001c2\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bN\u0010OJ\u0019\u0010P\u001a\u00020\u001c2\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bP\u0010OJ\u0019\u0010Q\u001a\u00020\u001c2\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bQ\u0010OJ!\u0010S\u001a\u00020\u001c2\u0006\u0010R\u001a\u0002062\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bS\u0010TJ\u0019\u0010U\u001a\u00020\u001c2\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bU\u0010OJ\u0019\u0010V\u001a\u00020\u001c2\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bV\u0010OJ!\u0010Y\u001a\u00020\u001c2\u0006\u0010X\u001a\u00020W2\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u001cH\u0016¢\u0006\u0004\b[\u0010#J\u0019\u0010\\\u001a\u00020\u001c2\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\b\\\u0010OJ\r\u0010]\u001a\u00020\u001c¢\u0006\u0004\b]\u0010#J\u000f\u0010^\u001a\u00020\u001cH\u0002¢\u0006\u0004\b^\u0010#J\u0017\u0010_\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010c\u001a\u00020\u001c2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\be\u0010!J\u0017\u0010g\u001a\u00020\u001c2\u0006\u0010f\u001a\u00020\u0010H\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u001c2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bi\u0010dJ\u0017\u0010j\u001a\u00020\u001c2\u0006\u0010R\u001a\u000206H\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\u001c2\u0006\u0010l\u001a\u000206H\u0002¢\u0006\u0004\bm\u0010kJ\u0017\u0010n\u001a\u00020\u001c2\u0006\u0010f\u001a\u00020\u0010H\u0002¢\u0006\u0004\bn\u0010hJ#\u0010q\u001a\u00020\u001c2\b\u0010o\u001a\u0004\u0018\u00010\b2\b\u0010p\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\u001cH\u0002¢\u0006\u0004\bs\u0010#J\u0017\u0010u\u001a\u00020\u001c2\u0006\u0010t\u001a\u00020\bH\u0002¢\u0006\u0004\bu\u0010!J\u000f\u0010v\u001a\u00020\u001cH\u0002¢\u0006\u0004\bv\u0010#J\u000f\u0010w\u001a\u00020\u001cH\u0002¢\u0006\u0004\bw\u0010#J\u0017\u0010x\u001a\u00020\u001c2\u0006\u0010f\u001a\u00020\u0010H\u0002¢\u0006\u0004\bx\u0010hR\u0014\u0010{\u001a\u00020\u00168\u0002XD¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010\u001a\u00020|8\u0002X\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bp\u0010\u0001R\u0017\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010zR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010zR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010zR\u001a\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R!\u0010£\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R!\u0010¨\u0001\u001a\u00030¤\u00018BX\u0002¢\u0006\u0010\n\u0006\b¥\u0001\u0010 \u0001\u001a\u0006\b¦\u0001\u0010§\u0001R!\u0010­\u0001\u001a\u00030©\u00018BX\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010 \u0001\u001a\u0006\b«\u0001\u0010¬\u0001R!\u0010²\u0001\u001a\u00030®\u00018BX\u0002¢\u0006\u0010\n\u0006\b¯\u0001\u0010 \u0001\u001a\u0006\b°\u0001\u0010±\u0001R!\u0010·\u0001\u001a\u00030³\u00018BX\u0002¢\u0006\u0010\n\u0006\b´\u0001\u0010 \u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R!\u0010¼\u0001\u001a\u00030¸\u00018BX\u0002¢\u0006\u0010\n\u0006\b¹\u0001\u0010 \u0001\u001a\u0006\bº\u0001\u0010»\u0001R\u0017\u0010¿\u0001\u001a\u00020\b8\u0002X\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010Á\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b;\u0010À\u0001R\u0018\u0010Â\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bo\u0010À\u0001R\u0019\u0010Ä\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010À\u0001R\u0017\u0010Æ\u0001\u001a\u00020\b8\u0002XD¢\u0006\b\n\u0006\bÅ\u0001\u0010¾\u0001R\u0017\u0010È\u0001\u001a\u00020\b8\u0002XD¢\u0006\b\n\u0006\bÇ\u0001\u0010¾\u0001R\u0017\u0010Ê\u0001\u001a\u00020\b8\u0002XD¢\u0006\b\n\u0006\bÉ\u0001\u0010¾\u0001R\u0019\u0010Ì\u0001\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bË\u0001\u0010¾\u0001R\u0018\u0010Í\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bc\u0010À\u0001R\u0018\u0010Î\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b^\u0010À\u0001R\u0019\u0010Ð\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010À\u0001R\u0019\u0010Ó\u0001\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0018\u0010Ô\u0001\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bu\u0010Ò\u0001R\u0018\u0010Õ\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bv\u0010À\u0001R#\u0010Ù\u0001\u001a\u0005\u0018\u00010Ö\u00018BX\u0002¢\u0006\u0010\n\u0006\b¾\u0001\u0010 \u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R\u0019\u0010Ú\u0001\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010¾\u0001R-\u0010ß\u0001\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010Ü\u00010Û\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0018\u0010à\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bw\u0010À\u0001R\u0018\u0010á\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bs\u0010À\u0001R\u0019\u0010ã\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010À\u0001R\u0018\u0010ç\u0001\u001a\u00030ä\u00018\u0002X\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0019\u0010é\u0001\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Ò\u0001R\u0019\u0010ë\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bê\u0001\u0010À\u0001¨\u0006ì\u0001"}, d2 = {"Lcom/transsion/ugcvideodetail/widget/UGCImmVideoItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/transsion/player/orplayer/f;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "adapterPosition", "Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment;", "fragment", "", "trackId", "previousTrackId", "previousPageVideoId", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "data", "", "setData", "(Ljava/lang/Integer;Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;)V", "status", "setDownloadStatus", "(I)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "onPagePause", "onPageResume", "onPageStop", "onPageDestroy", "Lcom/transsion/player/orplayer/g;", "orPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "item", "onPageSelected", "(Lcom/transsion/player/orplayer/g;Lcom/transsion/player/ui/ORPlayerView;Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;)V", "Landroid/view/View;", "view", "Lcom/transsion/moviedetailapi/bean/FirstFrame;", "firstImage", "addVideoView", "(Landroid/view/View;Lcom/transsion/moviedetailapi/bean/FirstFrame;)V", "", "getProgress", "()J", "position", "onPageRelease", "v", "onClick", "(Landroid/view/View;)V", "onNetConnect", "onPlayerReset", "reset", "app2Background", "videoStartPrepare", "url", "setVideoUrl", "(Ljava/lang/String;)V", "onSetDataSource", "width", "height", "onVideoSizeChanged", "(II)V", "onRenderFirstFrame", "Lao/e;", "mediaSource", "onPrepare", "(Lao/e;)V", "onVideoStart", "onVideoPause", "progress", "onProgress", "(JLao/e;)V", "onLoadingBegin", "onLoadingEnd", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onLoopingStart", "onCompletion", "onItemViewMediaItemTransition", "D", "setContent", "(Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;)V", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "video", "C", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "V", "show", "setDownloadLoadingIconVisibility", "(Z)V", "setupHashTags", "W", "(J)V", "max", "X", "setLoading", "w", "h", "Y", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "M", "resolution", "G", "H", "L", "setControlVisible", "a", "Ljava/lang/String;", "TAG", "Lqv/r;", "b", "Lqv/r;", "viewBinding", "c", "Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment;", "Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "d", "Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "detailViewModel", "Lcom/transsion/ugcvideodetail/hepler/subtitle/a;", "e", "Lcom/transsion/ugcvideodetail/hepler/subtitle/a;", "subtitleViewModel", "Lcom/transsnet/downloader/ugc/viewmodel/UGCDownloadViewModel;", "f", "Lcom/transsnet/downloader/ugc/viewmodel/UGCDownloadViewModel;", "downloadViewModel", "Lcom/transsion/ugcvideodetail/hepler/a;", "g", "Lcom/transsion/ugcvideodetail/hepler/a;", "dotLayer", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "i", "j", "k", "l", "Lcom/transsion/player/orplayer/g;", "m", "Lcom/transsion/player/ui/ORPlayerView;", "Lcom/tn/lib/pager/PagerLayoutManager;", "n", "Lcom/tn/lib/pager/PagerLayoutManager;", "pagerLayoutManager", "Ltv/i;", "o", "Lkotlin/Lazy;", "getReportDelegate", "()Ltv/i;", "reportDelegate", "Ltv/e;", "p", "getDownloadDelegate", "()Ltv/e;", "downloadDelegate", "Ltv/h;", "q", "getPlayerDelegate", "()Ltv/h;", "playerDelegate", "Ltv/a;", "r", "getActionDelegate", "()Ltv/a;", "actionDelegate", "Ltv/n;", "s", "getSubtitleDelegate", "()Ltv/n;", "subtitleDelegate", "Ltv/g;", "t", "getGestureDelegate", "()Ltv/g;", "gestureDelegate", "u", "I", "screenWidth", "Z", "isClickPause", "isPageHide", "x", "isDownloadImmediately", "y", "DOWNLOAD_STATUS_DOWNLOAD_NONE", "z", "DOWNLOAD_STATUS_DOWNLOADING", "A", "DOWNLOAD_STATUS_DOWNLOAD_COMPLETE", "B", "singleDownloadImmediatelyStatus", "isSearchShow", "isEpLayoutShow", "E", "isHashTagShow", "F", "J", "totalDuration", "playProgress", "isSubscriptionInitiatedByThisView", "Lcom/transsnet/loginapi/ILoginApi;", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "curStatus", "Landroidx/lifecycle/c0;", "Lkotlin/Pair;", "K", "Landroidx/lifecycle/c0;", "subscriptObserver", "isLoading", "isFirstFrame", "N", "isPrepare", "Ljava/lang/Runnable;", "O", "Ljava/lang/Runnable;", "delayToastNetErrRunnable", "P", "lastShowNetWorkErrToastTime", "Q", "isBarHide", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCImmVideoItemView extends ConstraintLayout implements com.transsion.player.orplayer.f, View.OnClickListener {
    private final int A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean E;
    private long F;
    private long G;
    /* access modifiers changed from: private */
    public boolean H;
    private final Lazy I;
    private int J;
    private final c0 K;
    /* access modifiers changed from: private */
    public boolean L;
    private boolean M;
    private boolean N;
    private final Runnable O;
    private long P;
    private boolean Q;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f68624a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final r f68625b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public UGCImmVideoDetailFragment f68626c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public UGCImmVideoDetailViewModel f68627d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public com.transsion.ugcvideodetail.hepler.subtitle.a f68628e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public UGCDownloadViewModel f68629f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public com.transsion.ugcvideodetail.hepler.a f68630g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public UGCImmVideo f68631h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public String f68632i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f68633j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f68634k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public com.transsion.player.orplayer.g f68635l;

    /* renamed from: m  reason: collision with root package name */
    private ORPlayerView f68636m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public PagerLayoutManager f68637n;

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f68638o;

    /* renamed from: p  reason: collision with root package name */
    private final Lazy f68639p;

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f68640q;

    /* renamed from: r  reason: collision with root package name */
    private final Lazy f68641r;

    /* renamed from: s  reason: collision with root package name */
    private final Lazy f68642s;

    /* renamed from: t  reason: collision with root package name */
    private final Lazy f68643t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public final int f68644u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f68645v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f68646w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public boolean f68647x;

    /* renamed from: y  reason: collision with root package name */
    private final int f68648y;

    /* renamed from: z  reason: collision with root package name */
    private final int f68649z;

    /* compiled from: source */
    public static final class a implements a.b {

        /* renamed from: a  reason: collision with root package name */
        private final r f68650a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoItemView f68651b;

        a(UGCImmVideoItemView uGCImmVideoItemView) {
            this.f68651b = uGCImmVideoItemView;
            this.f68650a = uGCImmVideoItemView.f68625b;
        }

        public r a() {
            return this.f68650a;
        }

        public UGCImmVideoDetailViewModel b() {
            return this.f68651b.f68627d;
        }

        public UGCImmVideoDetailFragment c() {
            return this.f68651b.f68626c;
        }

        public String d() {
            return this.f68651b.f68632i;
        }

        public String e() {
            return this.f68651b.f68634k;
        }

        public String f() {
            return this.f68651b.f68633j;
        }

        public boolean g() {
            return this.f68651b.f68647x;
        }

        public UGCImmVideo getData() {
            return this.f68651b.f68631h;
        }

        public ILoginApi h() {
            return this.f68651b.getLoginApi();
        }

        public void i(boolean z10) {
            this.f68651b.H = z10;
        }
    }

    /* compiled from: source */
    public static final class b implements e.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoItemView f68652a;

        b(UGCImmVideoItemView uGCImmVideoItemView) {
            this.f68652a = uGCImmVideoItemView;
        }

        public void a(boolean z10) {
            this.f68652a.setDownloadLoadingIconVisibility(z10);
        }

        public UGCImmVideoDetailViewModel b() {
            return this.f68652a.f68627d;
        }

        public UGCImmVideoDetailFragment c() {
            return this.f68652a.f68626c;
        }

        public String d() {
            return this.f68652a.f68632i;
        }

        public String e() {
            return this.f68652a.f68633j;
        }

        public UGCDownloadViewModel f() {
            return this.f68652a.f68629f;
        }

        public String g() {
            return this.f68652a.f68634k;
        }

        public UGCImmVideo getData() {
            return this.f68652a.f68631h;
        }
    }

    /* compiled from: source */
    public static final class c implements g.a {

        /* renamed from: a  reason: collision with root package name */
        private final r f68653a;

        /* renamed from: b  reason: collision with root package name */
        private final int f68654b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoItemView f68655c;

        c(UGCImmVideoItemView uGCImmVideoItemView) {
            this.f68655c = uGCImmVideoItemView;
            this.f68653a = uGCImmVideoItemView.f68625b;
            this.f68654b = uGCImmVideoItemView.f68644u;
        }

        public r a() {
            return this.f68653a;
        }

        public UGCImmVideoDetailViewModel b() {
            return this.f68655c.f68627d;
        }

        public PagerLayoutManager c() {
            return this.f68655c.f68637n;
        }

        public void d() {
            this.f68655c.M();
        }

        public void e(boolean z10) {
            this.f68655c.setControlVisible(z10);
        }

        public void f(long j11) {
            this.f68655c.W(j11);
        }

        public void g() {
            this.f68655c.H();
        }

        public UGCImmVideo getData() {
            return this.f68655c.f68631h;
        }

        public String getLogTag() {
            return this.f68655c.f68624a;
        }

        public com.transsion.player.orplayer.g getOrPlayer() {
            return this.f68655c.f68635l;
        }

        public void h(boolean z10) {
            this.f68655c.f68645v = z10;
            UGCImmVideoDetailFragment access$getFragment$p = this.f68655c.f68626c;
            if (access$getFragment$p != null) {
                access$getFragment$p.b1(z10);
            }
        }

        public int i() {
            return this.f68654b;
        }

        public boolean isLoading() {
            return this.f68655c.L;
        }
    }

    /* compiled from: source */
    public static final class d implements h.a {

        /* renamed from: a  reason: collision with root package name */
        private final r f68656a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoItemView f68657b;

        d(UGCImmVideoItemView uGCImmVideoItemView) {
            this.f68657b = uGCImmVideoItemView;
            this.f68656a = uGCImmVideoItemView.f68625b;
        }

        public r a() {
            return this.f68656a;
        }

        public UGCImmVideoDetailViewModel b() {
            return this.f68657b.f68627d;
        }

        public void c(boolean z10) {
            this.f68657b.setKeepScreenOn(z10);
        }

        public void d() {
            UGCImmVideoDetailFragment access$getFragment$p = this.f68657b.f68626c;
            if (access$getFragment$p != null) {
                access$getFragment$p.hideLoading();
            }
        }

        public n e() {
            return this.f68657b.getSubtitleDelegate();
        }

        public com.transsion.ugcvideodetail.hepler.a f() {
            return this.f68657b.f68630g;
        }

        public UGCImmVideo getData() {
            return this.f68657b.f68631h;
        }

        public String getLogTag() {
            return this.f68657b.f68624a;
        }

        public com.transsion.player.orplayer.g getOrPlayer() {
            return this.f68657b.f68635l;
        }

        public void showLoading() {
            UGCImmVideoDetailFragment access$getFragment$p = this.f68657b.f68626c;
            if (access$getFragment$p != null) {
                access$getFragment$p.startLoading();
            }
        }
    }

    /* compiled from: source */
    public static final class e implements i.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoItemView f68658a;

        e(UGCImmVideoItemView uGCImmVideoItemView) {
            this.f68658a = uGCImmVideoItemView;
        }

        public String d() {
            return this.f68658a.f68632i;
        }

        public String e() {
            return this.f68658a.f68634k;
        }

        public String f() {
            return this.f68658a.f68633j;
        }
    }

    /* compiled from: source */
    public static final class f implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoItemView f68659a;

        f(UGCImmVideoItemView uGCImmVideoItemView) {
            this.f68659a = uGCImmVideoItemView;
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z10) {
            Intrinsics.h(drawable, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(dataSource, "dataSource");
            a.C0299a.f(lg.a.f27369a, this.f68659a.f68624a, "onResourceReady ", false, 4, (Object) null);
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            Intrinsics.h(target, "target");
            a.C0299a.f(lg.a.f27369a, this.f68659a.f68624a, "onLoadFailed ", false, 4, (Object) null);
            return false;
        }
    }

    /* compiled from: source */
    public static final class g implements n.a {

        /* renamed from: a  reason: collision with root package name */
        private final r f68660a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoItemView f68661b;

        g(UGCImmVideoItemView uGCImmVideoItemView) {
            this.f68661b = uGCImmVideoItemView;
            this.f68660a = uGCImmVideoItemView.f68625b;
        }

        public r a() {
            return this.f68660a;
        }

        public com.transsion.ugcvideodetail.hepler.subtitle.a b() {
            return this.f68661b.f68628e;
        }

        public UGCImmVideoDetailFragment c() {
            return this.f68661b.f68626c;
        }

        public UGCImmVideo getData() {
            return this.f68661b.f68631h;
        }

        public String getLogTag() {
            return this.f68661b.f68624a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCImmVideoItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f68624a = "UGCImmVideoItemView";
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        this.f68632i = uuid;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f68638o = LazyKt.a(lazyThreadSafetyMode, new sv.n(this));
        this.f68639p = LazyKt.a(lazyThreadSafetyMode, new o(this));
        this.f68640q = LazyKt.a(lazyThreadSafetyMode, new p(this));
        this.f68641r = LazyKt.a(lazyThreadSafetyMode, new q(this));
        this.f68642s = LazyKt.a(lazyThreadSafetyMode, new sv.b(this));
        this.f68643t = LazyKt.a(lazyThreadSafetyMode, new sv.c(this));
        this.f68644u = y.e();
        this.f68648y = 1;
        this.f68649z = 2;
        this.A = 3;
        this.B = 1;
        this.I = LazyKt.b(new sv.d());
        View.inflate(getContext(), R$layout.view_ugc_imm_video_detail_item, this);
        r a11 = r.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f68625b = a11;
        a11.D.setOnClickListener(this);
        a11.C.setOnClickListener(this);
        a11.f76954z.setOnClickListener(this);
        a11.f76943o.setOnClickListener(this);
        a11.f76939k.setOnClickListener(this);
        a11.f76945q.setOnClickListener(this);
        a11.H.setOnClickListener(this);
        a11.f76944p.setOnClickListener(this);
        a11.f76946r.setOnClickListener(this);
        a11.f76947s.setOnClickListener(this);
        FrameLayout frameLayout = a11.J;
        Intrinsics.g(frameLayout, "vTopStatus");
        jg.c.e(frameLayout);
        getGestureDelegate().i();
        D();
        this.J = -1;
        this.K = new sv.e(this);
        this.O = new sv.f(this);
    }

    /* access modifiers changed from: private */
    public static final tv.e A(UGCImmVideoItemView uGCImmVideoItemView) {
        return new tv.e(new b(uGCImmVideoItemView));
    }

    /* access modifiers changed from: private */
    public static final tv.g B(UGCImmVideoItemView uGCImmVideoItemView) {
        return new tv.g(new c(uGCImmVideoItemView), uGCImmVideoItemView.getReportDelegate());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0034, code lost:
        if (r4 <= 1) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        if (r4.intValue() != 1) goto L_0x0007;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void C(com.transsion.ugcvideodetail.api.bean.UGCVideo r4) {
        /*
            r3 = this;
            boolean r0 = r4.isCollection()
            r1 = 0
            if (r0 == 0) goto L_0x0009
        L_0x0007:
            r2 = r1
            goto L_0x0036
        L_0x0009:
            java.lang.Integer r0 = r4.getDownloadStyle()
            r2 = 1
            if (r0 == 0) goto L_0x001e
            java.lang.Integer r4 = r4.getDownloadStyle()
            if (r4 != 0) goto L_0x0017
            goto L_0x0007
        L_0x0017:
            int r4 = r4.intValue()
            if (r4 != r2) goto L_0x0007
            goto L_0x0036
        L_0x001e:
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r4 = r3.f68631h
            if (r4 == 0) goto L_0x0033
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r4 = r4.getPlayInfo()
            if (r4 == 0) goto L_0x0033
            java.util.List r4 = r4.getResources()
            if (r4 == 0) goto L_0x0033
            int r4 = r4.size()
            goto L_0x0034
        L_0x0033:
            r4 = r1
        L_0x0034:
            if (r4 > r2) goto L_0x0007
        L_0x0036:
            r3.f68647x = r2
            if (r2 == 0) goto L_0x0046
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r4 = r3.f68631h
            if (r4 == 0) goto L_0x0042
            int r1 = r4.getDownloadStatus()
        L_0x0042:
            r3.V(r1)
            goto L_0x0052
        L_0x0046:
            r3.setDownloadLoadingIconVisibility(r1)
            qv.r r4 = r3.f68625b
            androidx.appcompat.widget.AppCompatImageView r4 = r4.f76939k
            int r0 = com.transsion.ugcvideodetail.R$drawable.ugc_imm_video_ic_download
            r4.setImageResource(r0)
        L_0x0052:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.widget.UGCImmVideoItemView.C(com.transsion.ugcvideodetail.api.bean.UGCVideo):void");
    }

    private final void D() {
        if (Build.VERSION.SDK_INT >= 30) {
            post(new sv.g(this));
        }
    }

    /* JADX WARNING: type inference failed for: r8v2, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r8v4, types: [android.view.ViewGroup$LayoutParams] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0031, code lost:
        if (com.blankj.utilcode.util.d.a() > 1) goto L_0x0035;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void E(com.transsion.ugcvideodetail.widget.UGCImmVideoItemView r8) {
        /*
            android.content.Context r0 = r8.getContext()
            java.lang.String r1 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.Intrinsics.f(r0, r1)
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L_0x0104
            android.view.View r1 = r0.getDecorView()
            android.view.WindowInsets r1 = r1.getRootWindowInsets()
            if (r1 == 0) goto L_0x0104
            int r2 = android.view.WindowInsets.Type.tappableElement()
            android.graphics.Insets r1 = r1.getInsets(r2)
            if (r1 == 0) goto L_0x0104
            boolean r0 = com.blankj.utilcode.util.d.e(r0)
            r2 = 0
            if (r0 == 0) goto L_0x0034
            int r0 = com.blankj.utilcode.util.d.a()
            r3 = 1
            if (r0 <= r3) goto L_0x0034
            goto L_0x0035
        L_0x0034:
            r3 = r2
        L_0x0035:
            r0 = 1103101952(0x41c00000, float:24.0)
            int r0 = com.blankj.utilcode.util.a0.a(r0)
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 35
            if (r4 < r5) goto L_0x0051
            r4 = 1101004800(0x41a00000, float:20.0)
            int r4 = com.blankj.utilcode.util.a0.a(r4)
            int r5 = r1.top
            int r5 = kotlin.ranges.RangesKt.f(r0, r5)
            int r4 = r4 + r5
            goto L_0x0059
        L_0x0051:
            int r4 = r1.top
            int r4 = kotlin.ranges.RangesKt.f(r0, r4)
        L_0x0059:
            java.lang.String r5 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            java.lang.String r6 = "progressUgcImmGuideline"
            r7 = 0
            if (r3 != 0) goto L_0x00b5
            int r1 = r1.top
            if (r1 <= 0) goto L_0x00b5
            qv.r r0 = r8.f68625b
            android.widget.Space r0 = r0.f76951w
            kotlin.jvm.internal.Intrinsics.g(r0, r6)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto L_0x00af
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            android.view.ViewGroup$LayoutParams r3 = r8.getLayoutParams()
            boolean r5 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L_0x0080
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            goto L_0x0081
        L_0x0080:
            r3 = r7
        L_0x0081:
            if (r3 == 0) goto L_0x0086
            int r3 = r3.leftMargin
            goto L_0x0087
        L_0x0086:
            r3 = r2
        L_0x0087:
            android.view.ViewGroup$LayoutParams r5 = r8.getLayoutParams()
            boolean r6 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L_0x0092
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            goto L_0x0093
        L_0x0092:
            r5 = r7
        L_0x0093:
            if (r5 == 0) goto L_0x0098
            int r5 = r5.topMargin
            goto L_0x0099
        L_0x0098:
            r5 = r2
        L_0x0099:
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            boolean r6 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L_0x00a4
            r7 = r8
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
        L_0x00a4:
            if (r7 == 0) goto L_0x00a8
            int r2 = r7.rightMargin
        L_0x00a8:
            r1.setMargins(r3, r5, r2, r4)
            r0.setLayoutParams(r1)
            goto L_0x0104
        L_0x00af:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            r8.<init>(r5)
            throw r8
        L_0x00b5:
            qv.r r1 = r8.f68625b
            android.widget.Space r1 = r1.f76951w
            kotlin.jvm.internal.Intrinsics.g(r1, r6)
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
            if (r3 == 0) goto L_0x00fe
            androidx.constraintlayout.widget.ConstraintLayout$b r3 = (androidx.constraintlayout.widget.ConstraintLayout.b) r3
            android.view.ViewGroup$LayoutParams r4 = r8.getLayoutParams()
            boolean r5 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L_0x00cf
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            goto L_0x00d0
        L_0x00cf:
            r4 = r7
        L_0x00d0:
            if (r4 == 0) goto L_0x00d5
            int r4 = r4.leftMargin
            goto L_0x00d6
        L_0x00d5:
            r4 = r2
        L_0x00d6:
            android.view.ViewGroup$LayoutParams r5 = r8.getLayoutParams()
            boolean r6 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L_0x00e1
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            goto L_0x00e2
        L_0x00e1:
            r5 = r7
        L_0x00e2:
            if (r5 == 0) goto L_0x00e7
            int r5 = r5.topMargin
            goto L_0x00e8
        L_0x00e7:
            r5 = r2
        L_0x00e8:
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            boolean r6 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L_0x00f3
            r7 = r8
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
        L_0x00f3:
            if (r7 == 0) goto L_0x00f7
            int r2 = r7.rightMargin
        L_0x00f7:
            r3.setMargins(r4, r5, r2, r0)
            r1.setLayoutParams(r3)
            goto L_0x0104
        L_0x00fe:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            r8.<init>(r5)
            throw r8
        L_0x0104:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.widget.UGCImmVideoItemView.E(com.transsion.ugcvideodetail.widget.UGCImmVideoItemView):void");
    }

    /* access modifiers changed from: private */
    public static final ILoginApi F() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void G(int i11) {
        UGCVideoPlayInfo playInfo;
        Integer num;
        Object obj;
        int i12;
        lo.f fVar;
        long j11;
        UGCVideo ugcVideo;
        Map a11;
        UGCVideo ugcVideo2;
        UGCImmVideo uGCImmVideo = this.f68631h;
        if (uGCImmVideo != null && (playInfo = uGCImmVideo.getPlayInfo()) != null) {
            Iterator it = playInfo.getResources().iterator();
            while (true) {
                num = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(((UGCVideoPlayStream) obj).getResolutions(), String.valueOf(i11))) {
                    break;
                }
            }
            UGCVideoPlayStream uGCVideoPlayStream = (UGCVideoPlayStream) obj;
            if (uGCVideoPlayStream != null) {
                String url = uGCVideoPlayStream.getUrl();
                String url2 = uGCVideoPlayStream.getUrl();
                UGCImmVideo uGCImmVideo2 = this.f68631h;
                boolean z10 = false;
                if (uGCImmVideo2 == null || (ugcVideo2 = uGCImmVideo2.getUgcVideo()) == null) {
                    i12 = 0;
                } else {
                    i12 = ugcVideo2.videoUGCPosition();
                }
                ao.e eVar = new ao.e(url, url2, i12, (PlayMimeType) null, (MediaItem) null, 24, (DefaultConstructorMarker) null);
                com.transsion.player.orplayer.g gVar = this.f68635l;
                if (gVar instanceof lo.f) {
                    fVar = (lo.f) gVar;
                } else {
                    fVar = null;
                }
                if (!(fVar == null || (a11 = fVar.a()) == null)) {
                    z10 = a11.containsKey(eVar.e());
                }
                a.C0299a aVar = lg.a.f27369a;
                String str = this.f68624a;
                UGCImmVideo uGCImmVideo3 = this.f68631h;
                if (!(uGCImmVideo3 == null || (ugcVideo = uGCImmVideo3.getUgcVideo()) == null)) {
                    num = Integer.valueOf(ugcVideo.videoUGCPosition());
                }
                a.C0299a.f(aVar, str, "resolution play, resolution:" + i11 + ", EP:" + num + ", inList:" + z10 + ", url:" + uGCVideoPlayStream.getUrl(), false, 4, (Object) null);
                com.transsion.player.orplayer.g gVar2 = this.f68635l;
                if (gVar2 != null) {
                    j11 = gVar2.getCurrentPosition();
                } else {
                    j11 = 0;
                }
                if (!z10) {
                    com.transsion.player.orplayer.g gVar3 = this.f68635l;
                    if (gVar3 != null) {
                        gVar3.addDataSource(eVar);
                    }
                    com.transsion.player.orplayer.g gVar4 = this.f68635l;
                    if (gVar4 != null) {
                        gVar4.prepare();
                    }
                }
                com.transsion.player.orplayer.g gVar5 = this.f68635l;
                if (gVar5 != null) {
                    String e11 = eVar.e();
                    if (e11 == null) {
                        e11 = "";
                    }
                    gVar5.seekTo(e11, j11);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void H() {
        getPlayerDelegate().e();
    }

    /* access modifiers changed from: private */
    public static final h I(UGCImmVideoItemView uGCImmVideoItemView) {
        return new h(new d(uGCImmVideoItemView));
    }

    /* access modifiers changed from: private */
    public static final i J(UGCImmVideoItemView uGCImmVideoItemView) {
        return new i(new e(uGCImmVideoItemView));
    }

    /* access modifiers changed from: private */
    public static final void K(UGCVideo uGCVideo, UGCImmVideoItemView uGCImmVideoItemView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        UGCVideoHashTag uGCVideoHashTag;
        Boolean bool;
        String str;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        List<UGCVideoHashTag> filteredHashTags = uGCVideo.getFilteredHashTags();
        if (filteredHashTags != null) {
            uGCVideoHashTag = (UGCVideoHashTag) CollectionsKt.l0(filteredHashTags, i11);
        } else {
            uGCVideoHashTag = null;
        }
        i reportDelegate = uGCImmVideoItemView.getReportDelegate();
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = uGCImmVideoItemView.f68627d;
        if (uGCImmVideoDetailViewModel != null) {
            bool = Boolean.valueOf(uGCImmVideoDetailViewModel.Y0());
        } else {
            bool = null;
        }
        if (uGCVideoHashTag != null) {
            str = uGCVideoHashTag.getTag();
        } else {
            str = null;
        }
        reportDelegate.a("hash_tag", uGCVideo, bool, str, Integer.valueOf(i11));
        Navigator.x(TheRouter.c("/home/hashtag").I("titleHashTag", uGCVideoHashTag).K("UGCVideoId", uGCVideo.getUgcVideoId()), uGCImmVideoItemView.getContext(), (bg.c) null, 2, (Object) null);
    }

    private final void L() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.P > ToastStrategy.LONG_DURATION_TIMEOUT) {
            this.P = currentTimeMillis;
            uh.b.f35468a.d(R$string.no_network_toast);
        }
    }

    /* access modifiers changed from: private */
    public final void M() {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment;
        FragmentManager childFragmentManager;
        Object obj;
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment2 = this.f68626c;
        if (uGCImmVideoDetailFragment2 != null && uGCImmVideoDetailFragment2.isAdded() && (uGCImmVideoDetailFragment = this.f68626c) != null && (childFragmentManager = uGCImmVideoDetailFragment.getChildFragmentManager()) != null) {
            try {
                Result.Companion companion = Result.Companion;
                UGCImmVideoSettingDialog a11 = UGCImmVideoSettingDialog.f68163l.a();
                a11.u0(new sv.a(this));
                a11.t0(new sv.i(this));
                a11.v0(new j(this));
                a11.s0(new k(this));
                a11.r0(new l(this));
                a11.show(childFragmentManager, "UGCImmVideoSettingDialog");
                obj = Result.m1constructorimpl(a11);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit N(UGCImmVideoItemView uGCImmVideoItemView, float f11) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = uGCImmVideoItemView.f68627d;
        if (uGCImmVideoDetailViewModel != null) {
            uGCImmVideoDetailViewModel.e1(f11);
        }
        com.transsion.player.orplayer.g gVar = uGCImmVideoItemView.f68635l;
        if (gVar != null) {
            gVar.setSpeed(f11);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = uGCImmVideoItemView.f68624a;
        a.C0299a.f(aVar, str, "setSpeed speed:" + f11, false, 4, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit O(UGCImmVideoItemView uGCImmVideoItemView, int i11) {
        a.C0299a aVar = lg.a.f27369a;
        String str = uGCImmVideoItemView.f68624a;
        a.C0299a.f(aVar, str, "resolution change:" + i11, false, 4, (Object) null);
        uGCImmVideoItemView.G(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit P(UGCImmVideoItemView uGCImmVideoItemView, eu.a aVar) {
        Intrinsics.h(aVar, "subtitle");
        a.C0299a aVar2 = lg.a.f27369a;
        String str = uGCImmVideoItemView.f68624a;
        a.C0299a.f(aVar2, str, "subtitle change:" + aVar, false, 4, (Object) null);
        uGCImmVideoItemView.getSubtitleDelegate().o(aVar);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Q(UGCImmVideoItemView uGCImmVideoItemView) {
        uGCImmVideoItemView.Q = true;
        uGCImmVideoItemView.post(new sv.h(uGCImmVideoItemView));
        uGCImmVideoItemView.setControlVisible(false);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void R(UGCImmVideoItemView uGCImmVideoItemView) {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = uGCImmVideoItemView.f68626c;
        if (uGCImmVideoDetailFragment != null) {
            ImmersionBar.with((Fragment) uGCImmVideoDetailFragment).hideBar(BarHide.FLAG_HIDE_BAR).init();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit S(UGCImmVideoItemView uGCImmVideoItemView, boolean z10) {
        com.transsion.player.orplayer.g gVar = uGCImmVideoItemView.f68635l;
        if (gVar != null) {
            gVar.setLooping(!z10);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = uGCImmVideoItemView.f68624a;
        a.C0299a.f(aVar, str, "autoplay change:" + z10, false, 4, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void T(UGCImmVideoItemView uGCImmVideoItemView, Pair pair) {
        String str;
        int i11;
        UGCVideo ugcVideo;
        UGCVideoCreator creator;
        String uid;
        UGCVideo ugcVideo2;
        UGCVideoCreator creator2;
        UGCVideo ugcVideo3;
        UGCVideoCreator creator3;
        String str2 = null;
        if (pair != null) {
            str = (String) pair.getFirst();
        } else {
            str = null;
        }
        UGCImmVideo uGCImmVideo = uGCImmVideoItemView.f68631h;
        if (!(uGCImmVideo == null || (ugcVideo3 = uGCImmVideo.getUgcVideo()) == null || (creator3 = ugcVideo3.getCreator()) == null)) {
            str2 = creator3.getUid();
        }
        if (Intrinsics.c(str, str2)) {
            boolean z10 = uGCImmVideoItemView.H;
            if (z10) {
                uGCImmVideoItemView.H = false;
                ProgressBar progressBar = uGCImmVideoItemView.f68625b.f76949u;
                Intrinsics.g(progressBar, "pbUgcImmSubscribeLoading");
                jg.c.g(progressBar);
            }
            if (pair != null) {
                if (((Boolean) pair.getSecond()).booleanValue()) {
                    AppCompatImageView appCompatImageView = uGCImmVideoItemView.f68625b.f76944p;
                    Intrinsics.g(appCompatImageView, "ivUgcImmSubscribe");
                    jg.c.g(appCompatImageView);
                }
                UGCImmVideo uGCImmVideo2 = uGCImmVideoItemView.f68631h;
                if (!(uGCImmVideo2 == null || (ugcVideo2 = uGCImmVideo2.getUgcVideo()) == null || (creator2 = ugcVideo2.getCreator()) == null)) {
                    creator2.setHasSubscribe((Boolean) pair.getSecond());
                }
                if (z10) {
                    if (((Boolean) pair.getSecond()).booleanValue()) {
                        i11 = com.transsion.baseui.R$string.ugc_video_detail_followed;
                    } else {
                        i11 = com.transsion.baseui.R$string.ugc_video_detail_unfollowed;
                    }
                    m.c(i11);
                    UGCImmVideo uGCImmVideo3 = uGCImmVideoItemView.f68631h;
                    if (uGCImmVideo3 != null && (ugcVideo = uGCImmVideo3.getUgcVideo()) != null && (creator = ugcVideo.getCreator()) != null && (uid = creator.getUid()) != null) {
                        ov.d dVar = new ov.d(uid, ((Boolean) pair.getSecond()).booleanValue());
                        String name = ov.d.class.getName();
                        Intrinsics.g(name, "getName(...)");
                        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, dVar, 0);
                    }
                }
            } else if (z10) {
                AppCompatImageView appCompatImageView2 = uGCImmVideoItemView.f68625b.f76944p;
                Intrinsics.g(appCompatImageView2, "ivUgcImmSubscribe");
                jg.c.k(appCompatImageView2);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final n U(UGCImmVideoItemView uGCImmVideoItemView) {
        return new n(new g(uGCImmVideoItemView));
    }

    private final void V(int i11) {
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
                this.B = this.f68649z;
                setDownloadLoadingIconVisibility(true);
                return;
            case 5:
                this.B = this.A;
                setDownloadLoadingIconVisibility(false);
                this.f68625b.f76939k.setImageResource(R$drawable.ugc_imm_video_ic_downloaded);
                return;
            default:
                this.B = this.f68648y;
                setDownloadLoadingIconVisibility(false);
                this.f68625b.f76939k.setImageResource(R$drawable.ugc_imm_video_ic_download);
                return;
        }
    }

    /* access modifiers changed from: private */
    public final void W(long j11) {
        getPlayerDelegate().g(j11);
    }

    private final void X(long j11) {
        getPlayerDelegate().h(j11);
    }

    private final void Y(Integer num, Integer num2) {
        int i11;
        if (num != null && num2 != null && num.intValue() != 0) {
            int i12 = this.f68644u;
            if (num.intValue() > num2.intValue()) {
                i11 = (int) (((float) y.c()) * 0.14f);
            } else {
                i11 = 0;
            }
            FrameLayout frameLayout = this.f68625b.f76932d;
            Intrinsics.g(frameLayout, "flUgcImmContainer");
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                int intValue = (num2.intValue() * this.f68644u) / num.intValue();
                if (!(i12 == bVar.width && intValue == bVar.height)) {
                    bVar.width = i12;
                    bVar.height = intValue;
                    a.C0299a aVar = lg.a.f27369a;
                    String str = this.f68624a;
                    a.C0299a.v(aVar, str, "=====> updateSurface, w:" + i12 + ", h:" + intValue, false, 4, (Object) null);
                }
                bVar.bottomMargin = i11;
                frameLayout.setLayoutParams(bVar);
                AppCompatImageView appCompatImageView = this.f68625b.f76938j;
                Intrinsics.g(appCompatImageView, "ivUgcImmCover");
                ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
                if (layoutParams2 != null) {
                    ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                    bVar2.bottomMargin = i11;
                    appCompatImageView.setLayoutParams(bVar2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    private final tv.a getActionDelegate() {
        return (tv.a) this.f68641r.getValue();
    }

    private final tv.e getDownloadDelegate() {
        return (tv.e) this.f68639p.getValue();
    }

    private final tv.g getGestureDelegate() {
        return (tv.g) this.f68643t.getValue();
    }

    /* access modifiers changed from: private */
    public final ILoginApi getLoginApi() {
        return (ILoginApi) this.I.getValue();
    }

    private final h getPlayerDelegate() {
        return (h) this.f68640q.getValue();
    }

    private final i getReportDelegate() {
        return (i) this.f68638o.getValue();
    }

    /* access modifiers changed from: private */
    public final n getSubtitleDelegate() {
        return (n) this.f68642s.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0297  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x02be  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x02c3  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02c6  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x02de A[Catch:{ all -> 0x02e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02e6 A[Catch:{ all -> 0x02e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x02e9 A[Catch:{ all -> 0x02e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x031a A[Catch:{ all -> 0x02e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0383  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x0388  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0265  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void setContent(com.transsion.ugcvideodetail.api.bean.UGCImmVideo r19) {
        /*
            r18 = this;
            r1 = r18
            r0 = 2
            r2 = 0
            r3 = 1
            com.transsion.ugcvideodetail.api.bean.UGCVideo r4 = r19.getUgcVideo()
            if (r4 != 0) goto L_0x000c
            return
        L_0x000c:
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r5 = r4.getCreator()
            java.lang.String r6 = ""
            if (r5 == 0) goto L_0x004b
            ej.f$a r7 = ej.f.f61182a
            android.content.Context r8 = r18.getContext()
            java.lang.String r9 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r8, r9)
            ej.f$b r7 = r7.m(r8)
            java.lang.String r8 = r5.getAvatar()
            if (r8 != 0) goto L_0x002a
            r8 = r6
        L_0x002a:
            ej.f$b r7 = r7.g(r8)
            int r8 = com.transsion.wrapperad.R$color.white_20
            ej.f$b r7 = r7.i(r8)
            qv.r r8 = r1.f68625b
            com.google.android.material.imageview.ShapeableImageView r8 = r8.f76945q
            java.lang.String r9 = "ivUgcImmUserCover"
            kotlin.jvm.internal.Intrinsics.g(r8, r9)
            r7.d(r8)
            qv.r r7 = r1.f68625b
            androidx.appcompat.widget.AppCompatTextView r7 = r7.H
            java.lang.String r5 = r5.getNickname()
            r7.setText(r5)
        L_0x004b:
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r5 = r1.f68627d
            r7 = 0
            if (r5 == 0) goto L_0x0083
            boolean r5 = r5.Y0()
            if (r5 != r3) goto L_0x0083
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r5 = r1.f68627d
            if (r5 == 0) goto L_0x0067
            androidx.lifecycle.LiveData r5 = r5.I0()
            if (r5 == 0) goto L_0x0067
            java.lang.Object r5 = r5.f()
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r5 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r5
            goto L_0x0068
        L_0x0067:
            r5 = r7
        L_0x0068:
            if (r5 == 0) goto L_0x0081
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = r5.getUgcVideo()
            if (r5 == 0) goto L_0x0081
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r5 = r5.getCreator()
            if (r5 == 0) goto L_0x0081
            java.lang.Boolean r5 = r5.getHasSubscribe()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r8)
            goto L_0x0093
        L_0x0081:
            r5 = r2
            goto L_0x0093
        L_0x0083:
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r5 = r4.getCreator()
            if (r5 == 0) goto L_0x0081
            java.lang.Boolean r5 = r5.getHasSubscribe()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r8)
        L_0x0093:
            qv.r r8 = r1.f68625b
            androidx.appcompat.widget.AppCompatImageView r8 = r8.f76944p
            java.lang.String r9 = "ivUgcImmSubscribe"
            kotlin.jvm.internal.Intrinsics.g(r8, r9)
            r9 = 8
            if (r5 != 0) goto L_0x00a2
            r10 = r2
            goto L_0x00a3
        L_0x00a2:
            r10 = r9
        L_0x00a3:
            r8.setVisibility(r10)
            qv.r r8 = r1.f68625b
            androidx.appcompat.widget.AppCompatTextView r8 = r8.H
            int r10 = r1.f68644u
            if (r5 == 0) goto L_0x00b5
            r5 = 118(0x76, float:1.65E-43)
        L_0x00b0:
            int r5 = dk.a.b(r5)
            goto L_0x00b8
        L_0x00b5:
            r5 = 142(0x8e, float:1.99E-43)
            goto L_0x00b0
        L_0x00b8:
            int r10 = r10 - r5
            r8.setMaxWidth(r10)
            java.lang.String r5 = r4.getDescription()
            java.lang.String r8 = "nsUgcImmPostDes"
            if (r5 == 0) goto L_0x0116
            int r5 = r5.length()
            if (r5 != 0) goto L_0x00cb
            goto L_0x0116
        L_0x00cb:
            qv.r r5 = r1.f68625b
            com.transsion.ugcvideodetail.widget.expand.UGCImmExpandView r5 = r5.f76931c
            java.lang.String r10 = r4.getDescription()
            r5.setText(r10)
            int r5 = r4.videoUGCPosition()
            if (r5 <= 0) goto L_0x0100
            kotlin.jvm.internal.StringCompanionObject r5 = kotlin.jvm.internal.StringCompanionObject.f74635a
            int r5 = r4.videoUGCPosition()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r10 = r4.getDescription()
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r2] = r5
            r11[r3] = r10
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r11, r0)
            java.lang.String r10 = "EP%s | %s"
            java.lang.String r5 = java.lang.String.format(r10, r5)
            java.lang.String r10 = "format(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r10)
            goto L_0x0104
        L_0x0100:
            java.lang.String r5 = r4.getDescription()
        L_0x0104:
            qv.r r10 = r1.f68625b
            com.transsion.ugcvideodetail.widget.expand.UGCImmExpandView r10 = r10.f76931c
            r10.l(r5)
            qv.r r5 = r1.f68625b
            com.transsion.baseui.widget.NestedScrollableHost r5 = r5.f76948t
            kotlin.jvm.internal.Intrinsics.g(r5, r8)
            jg.c.k(r5)
            goto L_0x0120
        L_0x0116:
            qv.r r5 = r1.f68625b
            com.transsion.baseui.widget.NestedScrollableHost r5 = r5.f76948t
            kotlin.jvm.internal.Intrinsics.g(r5, r8)
            jg.c.g(r5)
        L_0x0120:
            qv.r r5 = r1.f68625b
            androidx.recyclerview.widget.RecyclerView r5 = r5.f76952x
            androidx.recyclerview.widget.LinearLayoutManager r8 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r10 = r5.getContext()
            r8.<init>(r10, r2, r2)
            r5.setLayoutManager(r8)
            qv.r r8 = r1.f68625b
            androidx.recyclerview.widget.RecyclerView r8 = r8.f76952x
            int r8 = r8.getItemDecorationCount()
            if (r8 != 0) goto L_0x014c
            ig.c r8 = new ig.c
            r10 = 12
            int r10 = dk.a.b(r10)
            int r9 = dk.a.b(r9)
            r8.<init>(r10, r9)
            r5.addItemDecoration(r8)
        L_0x014c:
            r1.setupHashTags(r4)
            com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo r5 = r4.getInteractiveInfo()
            if (r5 == 0) goto L_0x01d2
            qv.r r8 = r1.f68625b
            androidx.appcompat.widget.AppCompatTextView r8 = r8.D
            java.lang.String r9 = r5.getLikeNum()
            java.lang.String r10 = "0"
            if (r9 != 0) goto L_0x0162
            r9 = r10
        L_0x0162:
            java.lang.Long r9 = kotlin.text.StringsKt.x(r9)
            r11 = 0
            if (r9 == 0) goto L_0x016f
            long r13 = r9.longValue()
            goto L_0x0170
        L_0x016f:
            r13 = r11
        L_0x0170:
            java.lang.String r9 = com.transsion.baseui.util.j.a(r13)
            r8.setText(r9)
            qv.r r8 = r1.f68625b
            androidx.appcompat.widget.AppCompatTextView r8 = r8.D
            java.lang.Boolean r9 = r5.getHasLike()
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r9, r13)
            r8.setSelected(r9)
            qv.r r8 = r1.f68625b
            androidx.appcompat.widget.AppCompatTextView r8 = r8.C
            java.lang.String r9 = r5.getFavoriteNum()
            if (r9 != 0) goto L_0x0193
            r9 = r10
        L_0x0193:
            java.lang.Long r9 = kotlin.text.StringsKt.x(r9)
            if (r9 == 0) goto L_0x019e
            long r14 = r9.longValue()
            goto L_0x019f
        L_0x019e:
            r14 = r11
        L_0x019f:
            java.lang.String r9 = com.transsion.baseui.util.j.a(r14)
            r8.setText(r9)
            qv.r r8 = r1.f68625b
            androidx.appcompat.widget.AppCompatTextView r8 = r8.C
            java.lang.Boolean r9 = r5.getHasFavorite()
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r9, r13)
            r8.setSelected(r9)
            qv.r r8 = r1.f68625b
            androidx.appcompat.widget.AppCompatTextView r8 = r8.f76954z
            java.lang.String r5 = r5.getCommentNum()
            if (r5 != 0) goto L_0x01c0
            goto L_0x01c1
        L_0x01c0:
            r10 = r5
        L_0x01c1:
            java.lang.Long r5 = kotlin.text.StringsKt.x(r10)
            if (r5 == 0) goto L_0x01cb
            long r11 = r5.longValue()
        L_0x01cb:
            java.lang.String r5 = com.transsion.baseui.util.j.a(r11)
            r8.setText(r5)
        L_0x01d2:
            boolean r5 = r4.isCollection()
            java.lang.String r8 = " "
            java.lang.String r9 = "layoutUgcImmTvEpisode"
            if (r5 == 0) goto L_0x0248
            r1.D = r3
            qv.r r5 = r1.f68625b
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f76946r
            kotlin.jvm.internal.Intrinsics.g(r5, r9)
            jg.c.k(r5)
            qv.r r5 = r1.f68625b
            androidx.appcompat.widget.AppCompatTextView r5 = r5.B
            boolean r9 = r4.isShortTv()
            if (r9 == 0) goto L_0x0208
            android.content.Context r6 = r18.getContext()
            int r9 = com.transsion.ugcvideodetail.R$string.ugc_video_detail_short_tv_prefix
            java.lang.String r10 = r4.getTitle()
            if (r10 != 0) goto L_0x01ff
            r10 = r8
        L_0x01ff:
            java.lang.Object[] r11 = new java.lang.Object[r3]
            r11[r2] = r10
            java.lang.String r6 = r6.getString(r9, r11)
            goto L_0x0210
        L_0x0208:
            java.lang.String r9 = r4.getTitle()
            if (r9 != 0) goto L_0x020f
            goto L_0x0210
        L_0x020f:
            r6 = r9
        L_0x0210:
            r5.setText(r6)
            int r5 = r4.videoUGCPosition()
            if (r5 <= 0) goto L_0x0231
            qv.r r6 = r1.f68625b
            androidx.appcompat.widget.AppCompatTextView r6 = r6.A
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "/EP"
            r9.append(r10)
            r9.append(r5)
            java.lang.String r5 = r9.toString()
            r6.setText(r5)
        L_0x0231:
            qv.r r5 = r1.f68625b
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f76941m
            java.lang.String r6 = "ivUgcImmEpTitleIc"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            r6 = 16
            int r6 = dk.a.b(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            com.transsion.ugcvideodetail.api.UGCVideoTypeKt.h(r5, r4, r6)
            goto L_0x0254
        L_0x0248:
            r1.D = r2
            qv.r r5 = r1.f68625b
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f76946r
            kotlin.jvm.internal.Intrinsics.g(r5, r9)
            jg.c.g(r5)
        L_0x0254:
            java.util.List r5 = r4.getSearchWord()
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.String r6 = "layoutUgcImmTvSearch"
            if (r5 == 0) goto L_0x0297
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x0265
            goto L_0x0297
        L_0x0265:
            r1.C = r3
            qv.r r5 = r1.f68625b
            android.widget.FrameLayout r5 = r5.f76947s
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            jg.c.k(r5)
            qv.r r5 = r1.f68625b
            android.widget.TextView r5 = r5.G
            android.content.Context r6 = r18.getContext()
            int r9 = com.transsion.ugcvideodetail.R$string.ugc_video_detail_search_prefix
            java.util.List r10 = r4.getSearchWord()
            if (r10 == 0) goto L_0x028b
            java.lang.Object r10 = kotlin.collections.CollectionsKt.k0(r10)
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L_0x028a
            goto L_0x028b
        L_0x028a:
            r8 = r10
        L_0x028b:
            java.lang.Object[] r10 = new java.lang.Object[r3]
            r10[r2] = r8
            java.lang.String r6 = r6.getString(r9, r10)
            r5.setText(r6)
            goto L_0x02a3
        L_0x0297:
            r1.C = r2
            qv.r r5 = r1.f68625b
            android.widget.FrameLayout r5 = r5.f76947s
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            jg.c.g(r5)
        L_0x02a3:
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r5 = r19.getPlayInfo()
            if (r5 == 0) goto L_0x02b8
            com.transsion.moviedetailapi.bean.FirstFrame r5 = r5.getFirstImage()
            if (r5 == 0) goto L_0x02b8
            java.lang.String r5 = r5.getUrl()
            if (r5 != 0) goto L_0x02b6
            goto L_0x02b8
        L_0x02b6:
            r9 = r5
            goto L_0x02d2
        L_0x02b8:
            com.transsion.moviedetailapi.bean.Cover r5 = r4.getCoverVertical()
            if (r5 == 0) goto L_0x02c3
            java.lang.String r5 = r5.getUrl()
            goto L_0x02c4
        L_0x02c3:
            r5 = r7
        L_0x02c4:
            if (r5 != 0) goto L_0x02b6
            com.transsion.moviedetailapi.bean.Cover r5 = r4.getCover()
            if (r5 == 0) goto L_0x02d1
            java.lang.String r5 = r5.getUrl()
            goto L_0x02b6
        L_0x02d1:
            r9 = r7
        L_0x02d2:
            int r5 = r1.f68644u
            int r10 = r5 / 2
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x02e3 }
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r0 = r19.getPlayInfo()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x02e6
            com.transsion.moviedetailapi.bean.FirstFrame r0 = r0.getFirstImage()     // Catch:{ all -> 0x02e3 }
            goto L_0x02e7
        L_0x02e3:
            r0 = move-exception
            goto L_0x0372
        L_0x02e6:
            r0 = r7
        L_0x02e7:
            if (r0 == 0) goto L_0x031a
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r0 = r19.getPlayInfo()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x0300
            com.transsion.moviedetailapi.bean.FirstFrame r0 = r0.getFirstImage()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x0300
            java.lang.Integer r0 = r0.getHeight()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x0300
            int r0 = r0.intValue()     // Catch:{ all -> 0x02e3 }
            goto L_0x0301
        L_0x0300:
            r0 = r2
        L_0x0301:
            int r0 = r0 * r10
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r5 = r19.getPlayInfo()     // Catch:{ all -> 0x02e3 }
            if (r5 == 0) goto L_0x0318
            com.transsion.moviedetailapi.bean.FirstFrame r5 = r5.getFirstImage()     // Catch:{ all -> 0x02e3 }
            if (r5 == 0) goto L_0x0318
            java.lang.Integer r5 = r5.getWidth()     // Catch:{ all -> 0x02e3 }
            if (r5 == 0) goto L_0x0318
            int r3 = r5.intValue()     // Catch:{ all -> 0x02e3 }
        L_0x0318:
            int r0 = r0 / r3
            goto L_0x0369
        L_0x031a:
            com.transsion.moviedetailapi.bean.Cover r0 = r4.getCoverVertical()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x0345
            com.transsion.moviedetailapi.bean.Cover r0 = r4.getCoverVertical()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x0331
            java.lang.Integer r0 = r0.getHeight()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x0331
            int r0 = r0.intValue()     // Catch:{ all -> 0x02e3 }
            goto L_0x0332
        L_0x0331:
            r0 = r2
        L_0x0332:
            int r0 = r0 * r10
            com.transsion.moviedetailapi.bean.Cover r5 = r4.getCoverVertical()     // Catch:{ all -> 0x02e3 }
            if (r5 == 0) goto L_0x0343
            java.lang.Integer r5 = r5.getWidth()     // Catch:{ all -> 0x02e3 }
            if (r5 == 0) goto L_0x0343
            int r3 = r5.intValue()     // Catch:{ all -> 0x02e3 }
        L_0x0343:
            int r0 = r0 / r3
            goto L_0x0369
        L_0x0345:
            com.transsion.moviedetailapi.bean.Cover r0 = r4.getCover()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x0356
            java.lang.Integer r0 = r0.getHeight()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x0356
            int r0 = r0.intValue()     // Catch:{ all -> 0x02e3 }
            goto L_0x0357
        L_0x0356:
            r0 = r2
        L_0x0357:
            int r0 = r0 * r10
            com.transsion.moviedetailapi.bean.Cover r5 = r4.getCover()     // Catch:{ all -> 0x02e3 }
            if (r5 == 0) goto L_0x0368
            java.lang.Integer r5 = r5.getWidth()     // Catch:{ all -> 0x02e3 }
            if (r5 == 0) goto L_0x0368
            int r3 = r5.intValue()     // Catch:{ all -> 0x02e3 }
        L_0x0368:
            int r0 = r0 / r3
        L_0x0369:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x02e3 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x02e3 }
            goto L_0x037c
        L_0x0372:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x037c:
            boolean r3 = kotlin.Result.m7isFailureimpl(r0)
            if (r3 == 0) goto L_0x0383
            goto L_0x0384
        L_0x0383:
            r7 = r0
        L_0x0384:
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto L_0x038c
            int r2 = r7.intValue()
        L_0x038c:
            r11 = r2
            if (r9 == 0) goto L_0x03d6
            as.b$a r8 = as.b.f64415a
            r16 = 120(0x78, float:1.68E-43)
            r17 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            java.lang.String r0 = as.b.a.e(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            qv.r r2 = r1.f68625b
            androidx.appcompat.widget.AppCompatImageView r2 = r2.f76938j
            java.lang.Object r2 = r2.getTag()
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r0, r2)
            if (r2 == 0) goto L_0x03ac
            return
        L_0x03ac:
            com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment r2 = r1.f68626c
            if (r2 == 0) goto L_0x03d6
            androidx.fragment.app.FragmentActivity r2 = r2.getActivity()
            if (r2 != 0) goto L_0x03b7
            goto L_0x03d6
        L_0x03b7:
            qv.r r3 = r1.f68625b
            androidx.appcompat.widget.AppCompatImageView r3 = r3.f76938j
            r3.setTag(r0)
            com.bumptech.glide.RequestManager r2 = com.bumptech.glide.Glide.with((androidx.fragment.app.FragmentActivity) r2)
            com.bumptech.glide.RequestBuilder r0 = r2.load((java.lang.String) r0)
            com.transsion.ugcvideodetail.widget.UGCImmVideoItemView$f r2 = new com.transsion.ugcvideodetail.widget.UGCImmVideoItemView$f
            r2.<init>(r1)
            com.bumptech.glide.RequestBuilder r0 = r0.addListener(r2)
            qv.r r2 = r1.f68625b
            androidx.appcompat.widget.AppCompatImageView r2 = r2.f76938j
            r0.into((android.widget.ImageView) r2)
        L_0x03d6:
            r1.C(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.widget.UGCImmVideoItemView.setContent(com.transsion.ugcvideodetail.api.bean.UGCImmVideo):void");
    }

    /* access modifiers changed from: private */
    public final void setControlVisible(boolean z10) {
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        AppCompatImageView L0;
        int i14;
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment;
        int i15 = 0;
        if (z10 && this.Q && (uGCImmVideoDetailFragment = this.f68626c) != null) {
            this.Q = false;
            ImmersionBar.with((Fragment) uGCImmVideoDetailFragment).hideBar(BarHide.FLAG_SHOW_BAR).init();
        }
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment2 = this.f68626c;
        if (!(uGCImmVideoDetailFragment2 == null || (L0 = uGCImmVideoDetailFragment2.L0()) == null)) {
            if (z10) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            L0.setVisibility(i14);
        }
        Group group = this.f68625b.f76937i;
        Intrinsics.g(group, "groupUgcImmControl");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        group.setVisibility(i11);
        FrameLayout frameLayout = this.f68625b.f76947s;
        Intrinsics.g(frameLayout, "layoutUgcImmTvSearch");
        boolean z13 = true;
        if (!z10 || !this.C) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        frameLayout.setVisibility(i12);
        ConstraintLayout constraintLayout = this.f68625b.f76946r;
        Intrinsics.g(constraintLayout, "layoutUgcImmTvEpisode");
        if (!z10 || !this.D) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            i13 = 0;
        } else {
            i13 = 8;
        }
        constraintLayout.setVisibility(i13);
        RecyclerView recyclerView = this.f68625b.f76952x;
        Intrinsics.g(recyclerView, "rvUgcImmTags");
        if (!z10 || !this.E) {
            z13 = false;
        }
        if (!z13) {
            i15 = 8;
        }
        recyclerView.setVisibility(i15);
    }

    public static /* synthetic */ void setData$default(UGCImmVideoItemView uGCImmVideoItemView, Integer num, UGCImmVideoDetailFragment uGCImmVideoDetailFragment, String str, String str2, String str3, UGCImmVideo uGCImmVideo, int i11, Object obj) {
        String str4;
        String str5;
        if ((i11 & 8) != 0) {
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i11 & 16) != 0) {
            str5 = null;
        } else {
            str5 = str3;
        }
        uGCImmVideoItemView.setData(num, uGCImmVideoDetailFragment, str, str4, str5, uGCImmVideo);
    }

    /* access modifiers changed from: private */
    public final void setDownloadLoadingIconVisibility(boolean z10) {
        if (z10) {
            AppCompatImageView appCompatImageView = this.f68625b.f76939k;
            Intrinsics.g(appCompatImageView, "ivUgcImmDownload");
            jg.c.h(appCompatImageView);
            UGCImmRingLoadingView uGCImmRingLoadingView = this.f68625b.K;
            Intrinsics.g(uGCImmRingLoadingView, "vUgcImmDownloadLoading");
            jg.c.k(uGCImmRingLoadingView);
            return;
        }
        AppCompatImageView appCompatImageView2 = this.f68625b.f76939k;
        Intrinsics.g(appCompatImageView2, "ivUgcImmDownload");
        jg.c.k(appCompatImageView2);
        UGCImmRingLoadingView uGCImmRingLoadingView2 = this.f68625b.K;
        Intrinsics.g(uGCImmRingLoadingView2, "vUgcImmDownloadLoading");
        jg.c.g(uGCImmRingLoadingView2);
    }

    private final void setLoading(boolean z10) {
        this.L = z10;
        getPlayerDelegate().f(z10);
    }

    private final void setupHashTags(UGCVideo uGCVideo) {
        Collection filteredHashTags = uGCVideo.getFilteredHashTags();
        if (filteredHashTags == null || filteredHashTags.isEmpty()) {
            this.E = false;
            RecyclerView recyclerView = this.f68625b.f76952x;
            Intrinsics.g(recyclerView, "rvUgcImmTags");
            jg.c.g(recyclerView);
            return;
        }
        this.E = true;
        RecyclerView recyclerView2 = this.f68625b.f76952x;
        Intrinsics.g(recyclerView2, "rvUgcImmTags");
        jg.c.k(recyclerView2);
        List<UGCVideoHashTag> filteredHashTags2 = uGCVideo.getFilteredHashTags();
        Intrinsics.e(filteredHashTags2);
        com.transsion.ugcvideodetail.adapter.i iVar = new com.transsion.ugcvideodetail.adapter.i(filteredHashTags2, true);
        this.f68625b.f76952x.setAdapter(iVar);
        iVar.w1(new sv.m(uGCVideo, this));
    }

    /* access modifiers changed from: private */
    public static final tv.a y(UGCImmVideoItemView uGCImmVideoItemView) {
        return new tv.a(new a(uGCImmVideoItemView), uGCImmVideoItemView.getReportDelegate(), uGCImmVideoItemView.getDownloadDelegate());
    }

    /* access modifiers changed from: private */
    public static final void z(UGCImmVideoItemView uGCImmVideoItemView) {
        uGCImmVideoItemView.L();
    }

    public final void addVideoView(View view, FirstFrame firstFrame) {
        ViewParent viewParent;
        ViewParent viewParent2;
        ORPlayerView oRPlayerView = this.f68636m;
        ViewGroup viewGroup = null;
        if (oRPlayerView != null) {
            viewParent = oRPlayerView.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent != null) {
            ORPlayerView oRPlayerView2 = this.f68636m;
            if (oRPlayerView2 != null) {
                viewParent2 = oRPlayerView2.getParent();
            } else {
                viewParent2 = null;
            }
            if (viewParent2 instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewParent2;
            }
            if (viewGroup != null) {
                viewGroup.removeView(this.f68636m);
            }
        }
        this.f68625b.f76932d.addView(view, new FrameLayout.LayoutParams(-1, -1));
        if (firstFrame != null) {
            Y(firstFrame.getWidth(), firstFrame.getHeight());
        }
    }

    public final void app2Background() {
        boolean z10;
        UGCImmVideo uGCImmVideo = this.f68631h;
        if (uGCImmVideo != null) {
            z10 = uGCImmVideo.isFree();
        } else {
            z10 = false;
        }
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.c(z10, true);
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final long getProgress() {
        return this.f68625b.f76953y.getProgress();
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        u viewLifecycleOwner;
        LiveData R;
        super.onAttachedToWindow();
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this.f68626c;
        if (!(uGCImmVideoDetailFragment == null || (viewLifecycleOwner = uGCImmVideoDetailFragment.getViewLifecycleOwner()) == null)) {
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.f68627d;
            if (!(uGCImmVideoDetailViewModel == null || (R = uGCImmVideoDetailViewModel.R()) == null)) {
                R.j(viewLifecycleOwner, this.K);
            }
            getDownloadDelegate().j(viewLifecycleOwner);
        }
        getSubtitleDelegate().e();
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onClick(View view) {
        getActionDelegate().a(view);
    }

    public void onCompletion(ao.e eVar) {
        a.C0299a.r(lg.a.f27369a, this.f68624a, new String[]{"onCompletion， play next"}, false, 4, (Object) null);
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.g();
        }
        W(0);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        u viewLifecycleOwner;
        LiveData R;
        super.onDetachedFromWindow();
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.f68627d;
        if (!(uGCImmVideoDetailViewModel == null || (R = uGCImmVideoDetailViewModel.R()) == null)) {
            R.o(this.K);
        }
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this.f68626c;
        if (!(uGCImmVideoDetailFragment == null || (viewLifecycleOwner = uGCImmVideoDetailFragment.getViewLifecycleOwner()) == null)) {
            getDownloadDelegate().k(viewLifecycleOwner);
        }
        getSubtitleDelegate().g();
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public final void onItemViewMediaItemTransition() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f68624a;
        long maxProgress = this.f68625b.f76953y.getMaxProgress();
        a.C0299a.f(aVar, str, "onMediaItemTransition: " + maxProgress + "  : " + this, false, 4, (Object) null);
        com.transsion.ugcvideodetail.hepler.a aVar2 = this.f68630g;
        if (aVar2 != null) {
            aVar2.g();
        }
        reset();
    }

    public void onLoadingBegin(ao.e eVar) {
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.h();
        }
        setLoading(true);
    }

    public void onLoadingEnd(ao.e eVar) {
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.i();
        }
        setLoading(false);
        removeCallbacks(this.O);
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        a.C0299a.r(lg.a.f27369a, this.f68624a, new String[]{"onLoopingStart"}, false, 4, (Object) null);
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.j();
        }
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public final void onNetConnect() {
        a.C0299a.f(lg.a.f27369a, "ORSubtitle_v", "onNetConnect, 网络恢复，检测字幕", false, 4, (Object) null);
        getSubtitleDelegate().f();
    }

    public final void onPageDestroy() {
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.p();
        }
        com.transsion.player.orplayer.g gVar = this.f68635l;
        if (gVar != null) {
            gVar.removePlayerListener(this);
        }
    }

    public final void onPagePause() {
        com.transsion.player.orplayer.g gVar;
        this.f68646w = true;
        a.C0299a.f(lg.a.f27369a, this.f68624a, "player- onPause", false, 4, (Object) null);
        if (!ox.c.f76208a.c(this.f68635l) && (gVar = this.f68635l) != null) {
            gVar.pause();
        }
    }

    public final void onPageRelease(int i11) {
        onPlayerReset();
    }

    public final void onPageResume() {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment;
        this.f68646w = false;
        if (!this.f68645v && (uGCImmVideoDetailFragment = this.f68626c) != null && uGCImmVideoDetailFragment.isVisible()) {
            a.C0299a.f(lg.a.f27369a, this.f68624a, "ON_RESUME", false, 4, (Object) null);
            H();
        }
    }

    public final void onPageSelected(com.transsion.player.orplayer.g gVar, ORPlayerView oRPlayerView, UGCImmVideo uGCImmVideo) {
        FirstFrame firstFrame;
        UGCVideoPlayInfo uGCVideoPlayInfo;
        String str;
        String str2;
        String url;
        b0 M0;
        String str3;
        UGCVideoPlayInfo playInfo;
        b0 B2;
        String str4;
        UGCVideo ugcVideo;
        UGCVideoBelongToCollection belongToCollection;
        b0 D2;
        String str5;
        UGCVideo ugcVideo2;
        b0 L0;
        this.f68635l = gVar;
        this.f68636m = oRPlayerView;
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.t(gVar);
        }
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.f68627d;
        if (!(uGCImmVideoDetailViewModel == null || (L0 = uGCImmVideoDetailViewModel.L0()) == null)) {
            L0.q(this.f68631h);
        }
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel2 = this.f68627d;
        String str6 = null;
        if (!(uGCImmVideoDetailViewModel2 == null || (D2 = uGCImmVideoDetailViewModel2.D()) == null)) {
            UGCImmVideo uGCImmVideo2 = this.f68631h;
            if (uGCImmVideo2 == null || (ugcVideo2 = uGCImmVideo2.getUgcVideo()) == null) {
                str5 = null;
            } else {
                str5 = ugcVideo2.getUgcVideoId();
            }
            D2.q(str5);
        }
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel3 = this.f68627d;
        if (!(uGCImmVideoDetailViewModel3 == null || (B2 = uGCImmVideoDetailViewModel3.B()) == null)) {
            UGCImmVideo uGCImmVideo3 = this.f68631h;
            if (uGCImmVideo3 == null || (ugcVideo = uGCImmVideo3.getUgcVideo()) == null || (belongToCollection = ugcVideo.getBelongToCollection()) == null) {
                str4 = null;
            } else {
                str4 = belongToCollection.getCollectionId();
            }
            B2.q(str4);
        }
        if (gVar != null) {
            gVar.addPlayerListener(this);
        }
        if (uGCImmVideo == null || (playInfo = uGCImmVideo.getPlayInfo()) == null) {
            firstFrame = null;
        } else {
            firstFrame = playInfo.getFirstImage();
        }
        if (oRPlayerView != null) {
            addVideoView(oRPlayerView, firstFrame);
            a.C0299a.f(lg.a.f27369a, this.f68624a, "addView-----", false, 4, (Object) null);
        }
        pv.a aVar2 = pv.a.f76216a;
        if (uGCImmVideo != null) {
            uGCVideoPlayInfo = uGCImmVideo.getPlayInfo();
        } else {
            uGCVideoPlayInfo = null;
        }
        UGCVideoPlayStream a11 = aVar2.a(uGCVideoPlayInfo);
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel4 = this.f68627d;
        if (!(uGCImmVideoDetailViewModel4 == null || (M0 = uGCImmVideoDetailViewModel4.M0()) == null)) {
            if (a11 != null) {
                str3 = a11.getResolutions();
            } else {
                str3 = null;
            }
            M0.q(str3);
        }
        a.C0299a aVar3 = lg.a.f27369a;
        String str7 = this.f68624a;
        if (a11 != null) {
            str = a11.getUrl();
        } else {
            str = null;
        }
        if (a11 != null) {
            str2 = a11.getDuration();
        } else {
            str2 = null;
        }
        if (a11 != null) {
            str6 = a11.getResolutions();
        }
        a.C0299a.f(aVar3, str7, "play url=" + str + " , duration: " + str2 + ", resolutions:" + str6, false, 4, (Object) null);
        getSubtitleDelegate().i(a11);
        videoStartPrepare();
        if (!(a11 == null || (url = a11.getUrl()) == null)) {
            if (gVar != null) {
                gVar.seekTo(url, 0);
            }
            setVideoUrl(url);
        }
        if (gVar != null) {
            gVar.play();
        }
    }

    public final void onPageStop() {
        long j11 = 0;
        if (this.F == 0) {
            com.transsion.player.orplayer.g gVar = this.f68635l;
            if (gVar != null) {
                j11 = gVar.getDuration();
            }
            this.F = j11;
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f68624a;
        long j12 = this.F;
        long j13 = this.G;
        a.C0299a.f(aVar, str, "onPageStop: totalDuration:" + j12 + ",playProgress:" + j13, false, 4, (Object) null);
        getPlayerDelegate().a(this.F, this.G);
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        String str;
        Integer errorCode;
        Intrinsics.h(playError, "errorInfo");
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.k(playError);
        }
        a.C0299a aVar2 = lg.a.f27369a;
        String str2 = this.f68624a;
        Integer errorCode2 = playError.getErrorCode();
        String errorMessage = playError.getErrorMessage();
        if (eVar != null) {
            str = eVar.k();
        } else {
            str = null;
        }
        aVar2.i("i_media", str2 + " --> IPlayerListener --> onPlayError()  errorCode:" + errorCode2 + " errorMessage:" + errorMessage + " url:" + str + " --> 短播放失败了", true);
        setLoading(false);
        Integer errorCode3 = playError.getErrorCode();
        if ((errorCode3 != null && errorCode3.intValue() == 2001) || ((errorCode = playError.getErrorCode()) != null && errorCode.intValue() == 2002)) {
            L();
        }
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e eVar) {
        f.a.s(this, tnPlayerType, eVar);
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        boolean z10;
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, this.f68624a, "player- onPlayerReset data: " + this.f68631h, false, 4, (Object) null);
        getSubtitleDelegate().n();
        setKeepScreenOn(false);
        this.f68645v = false;
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this.f68626c;
        if (uGCImmVideoDetailFragment != null) {
            uGCImmVideoDetailFragment.b1(false);
        }
        this.M = false;
        this.N = false;
        UGCImmVideo uGCImmVideo = this.f68631h;
        if (uGCImmVideo != null) {
            z10 = uGCImmVideo.isFree();
        } else {
            z10 = false;
        }
        com.transsion.ugcvideodetail.hepler.a aVar2 = this.f68630g;
        if (aVar2 != null) {
            aVar2.c(z10, false);
        }
        if (z10 && (uGCImmVideoDetailViewModel = this.f68627d) != null) {
            uGCImmVideoDetailViewModel.f1(this.f68631h, this.G, this.F);
        }
        AppCompatImageView appCompatImageView = this.f68625b.f76938j;
        Intrinsics.g(appCompatImageView, "ivUgcImmCover");
        jg.c.k(appCompatImageView);
        a.C0299a.f(aVar, this.f68624a, "onPlayerReset   visible  " + this, false, 4, (Object) null);
        AppCompatImageView appCompatImageView2 = this.f68625b.f76942n;
        Intrinsics.g(appCompatImageView2, "ivUgcImmPlayStatus");
        jg.c.g(appCompatImageView2);
        com.transsion.player.orplayer.g gVar = this.f68635l;
        if (gVar != null) {
            gVar.removePlayerListener(this);
        }
        this.f68635l = null;
        this.f68636m = null;
        this.f68637n = null;
        W(0);
        X(100);
    }

    public void onPrepare(ao.e eVar) {
        long j11;
        b0 H2;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean;
        String str;
        com.transsion.player.orplayer.g gVar;
        b0 H3;
        UGCVideo ugcVideo;
        if (!this.N) {
            this.N = true;
            com.transsion.player.orplayer.g gVar2 = this.f68635l;
            if (gVar2 != null) {
                j11 = gVar2.getDuration();
            } else {
                j11 = 0;
            }
            this.F = j11;
            X(j11);
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.f68627d;
            if (!(uGCImmVideoDetailViewModel == null || (H2 = uGCImmVideoDetailViewModel.H()) == null || (uGCVideoDetailPlayBean = (UGCVideoDetailPlayBean) H2.f()) == null)) {
                String ugcVideoId = uGCVideoDetailPlayBean.getUgcVideoId();
                UGCImmVideo uGCImmVideo = this.f68631h;
                if (uGCImmVideo == null || (ugcVideo = uGCImmVideo.getUgcVideo()) == null) {
                    str = null;
                } else {
                    str = ugcVideo.getUgcVideoId();
                }
                if (Intrinsics.c(ugcVideoId, str)) {
                    long progress = uGCVideoDetailPlayBean.getProgress();
                    a.C0299a.f(lg.a.f27369a, this.f68624a, "player- onPrepare, duration = " + this.f68625b.f76953y.getProgress() + ", progress = " + progress + "  duration = " + j11, false, 4, (Object) null);
                    UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel2 = this.f68627d;
                    if (!(uGCImmVideoDetailViewModel2 == null || (H3 = uGCImmVideoDetailViewModel2.H()) == null)) {
                        H3.q((Object) null);
                    }
                    if (progress > 0 && Math.abs(j11 - progress) > 2000 && (gVar = this.f68635l) != null) {
                        gVar.seekTo(progress);
                    }
                }
            }
            setKeepScreenOn(true);
        }
    }

    public void onProgress(long j11, ao.e eVar) {
        this.G = j11;
        getPlayerDelegate().b(j11, getGestureDelegate().k());
    }

    public void onRenderFirstFrame() {
        boolean z10;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f68624a;
        AppCompatImageView appCompatImageView = this.f68625b.f76938j;
        Intrinsics.g(appCompatImageView, "ivUgcImmCover");
        if (appCompatImageView.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.C0299a.f(aVar, str, "player-onRenderFirstFrame   viewBinding.ivCover.isVisible:" + z10 + " ", false, 4, (Object) null);
        if (!this.M) {
            this.M = true;
            com.transsion.ugcvideodetail.hepler.a aVar2 = this.f68630g;
            if (aVar2 != null) {
                aVar2.m();
            }
        }
        setLoading(false);
        AppCompatImageView appCompatImageView2 = this.f68625b.f76938j;
        Intrinsics.g(appCompatImageView2, "ivUgcImmCover");
        jg.c.g(appCompatImageView2);
    }

    public void onSetDataSource() {
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.f();
        }
        com.transsion.ugcvideodetail.hepler.a aVar2 = this.f68630g;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (getGestureDelegate().m(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
    }

    public void onTracksChange(mo.c cVar) {
        f.a.D(this, cVar);
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
    }

    public void onVideoPause(ao.e eVar) {
        a.C0299a.f(lg.a.f27369a, this.f68624a, "player- onVideoPause", false, 4, (Object) null);
        getPlayerDelegate().c();
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
        Y(Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public void onVideoStart(ao.e eVar) {
        a.C0299a.f(lg.a.f27369a, this.f68624a, "player- onVideoStart", false, 4, (Object) null);
        onPrepare(eVar);
        getPlayerDelegate().d();
    }

    public final void reset() {
        boolean z10;
        a.C0299a.f(lg.a.f27369a, this.f68624a, "playNewMedia data: " + this.f68631h, false, 4, (Object) null);
        setKeepScreenOn(false);
        this.f68645v = false;
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this.f68626c;
        if (uGCImmVideoDetailFragment != null) {
            uGCImmVideoDetailFragment.b1(false);
        }
        this.M = false;
        UGCImmVideo uGCImmVideo = this.f68631h;
        if (uGCImmVideo != null) {
            z10 = uGCImmVideo.isFree();
        } else {
            z10 = false;
        }
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.c(z10, false);
        }
        AppCompatImageView appCompatImageView = this.f68625b.f76942n;
        Intrinsics.g(appCompatImageView, "ivUgcImmPlayStatus");
        jg.c.g(appCompatImageView);
        W(0);
        X(100);
    }

    public final void setData(Integer num, UGCImmVideoDetailFragment uGCImmVideoDetailFragment, String str, String str2, String str3, UGCImmVideo uGCImmVideo) {
        String str4;
        FragmentActivity activity;
        Intrinsics.h(str, "trackId");
        Intrinsics.h(uGCImmVideo, "data");
        a.C0299a aVar = lg.a.f27369a;
        String str5 = this.f68624a;
        a.C0299a.f(aVar, str5, "--------------------------setData position:" + num, false, 4, (Object) null);
        this.f68631h = uGCImmVideo;
        this.f68632i = str;
        this.f68633j = str2;
        this.f68634k = str3;
        this.f68626c = uGCImmVideoDetailFragment;
        this.H = false;
        if (uGCImmVideoDetailFragment != null) {
            str4 = uGCImmVideoDetailFragment.F0();
        } else {
            str4 = null;
        }
        com.transsion.ugcvideodetail.hepler.a aVar2 = new com.transsion.ugcvideodetail.hepler.a("/ugc_video/immersive_detail", str4);
        this.f68630g = aVar2;
        aVar2.s(uGCImmVideo.getUgcVideo());
        com.transsion.ugcvideodetail.hepler.a aVar3 = this.f68630g;
        if (aVar3 != null) {
            aVar3.r(num);
        }
        if (!(uGCImmVideoDetailFragment == null || (activity = uGCImmVideoDetailFragment.getActivity()) == null)) {
            this.f68627d = (UGCImmVideoDetailViewModel) new v0((y0) activity).a(UGCImmVideoDetailViewModel.class);
            this.f68628e = (com.transsion.ugcvideodetail.hepler.subtitle.a) new v0((y0) activity).a(com.transsion.ugcvideodetail.hepler.subtitle.a.class);
            this.f68629f = (UGCDownloadViewModel) new v0((y0) activity).a(UGCDownloadViewModel.class);
        }
        setContent(uGCImmVideo);
    }

    public final void setDownloadStatus(int i11) {
        if (this.f68647x && i11 != this.J) {
            this.J = i11;
            UGCImmVideo uGCImmVideo = this.f68631h;
            if (uGCImmVideo != null) {
                uGCImmVideo.setDownloadStatus(i11);
            }
            V(i11);
        }
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public final void setVideoUrl(String str) {
        Intrinsics.h(str, "url");
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.u(str);
        }
    }

    public final void videoStartPrepare() {
        this.M = false;
        com.transsion.ugcvideodetail.hepler.a aVar = this.f68630g;
        if (aVar != null) {
            aVar.f();
        }
        com.transsion.ugcvideodetail.hepler.a aVar2 = this.f68630g;
        if (aVar2 != null) {
            aVar2.a();
        }
        setLoading(true);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCImmVideoItemView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCImmVideoItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
