package com.transsion.shorttv_pugc.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.integration.event.EventConstants;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.push.PushConstants;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager;
import com.transsion.shorttv_pugc.base.widget.TnTextView;
import com.transsion.shorttv_pugc.base.widget.e;
import com.transsion.shorttv_pugc.base.widget.expand.ExpandView;
import com.transsion.shorttv_pugc.base.widget.k;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv_pugc.bean.Video;
import com.transsion.shorttv_pugc.ui.adapter.p;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.utils.j;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import et.b;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import lg.a;
import ms.j0;
import nh.m;
import st.h;

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B!\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000fB\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0013JU\u0010!\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\"J-\u0010'\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b'\u0010(J-\u0010)\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b)\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00112\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010E\u001a\u00020\u00112\u0006\u0010C\u001a\u00020B2\u0006\u0010?\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0011H\u0016¢\u0006\u0004\bG\u0010\u0013J\r\u0010H\u001a\u00020\u0011¢\u0006\u0004\bH\u0010\u0013J\u000f\u0010I\u001a\u00020\u0011H\u0016¢\u0006\u0004\bI\u0010\u0013J\u0015\u0010K\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u001c¢\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001a\u00020\u00112\u0006\u0010M\u001a\u00020\u001c¢\u0006\u0004\bN\u0010LJ\u000f\u0010O\u001a\u00020\u0011H\u0016¢\u0006\u0004\bO\u0010\u0013J\u000f\u0010P\u001a\u00020\u0011H\u0016¢\u0006\u0004\bP\u0010\u0013J\u0019\u0010S\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bS\u0010TJ\u0019\u0010U\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bU\u0010TJ\u0019\u0010V\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bV\u0010TJ!\u0010Y\u001a\u00020\u00112\u0006\u0010X\u001a\u00020W2\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bY\u0010ZJ\u0019\u0010[\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\b[\u0010TJ\u0019\u0010\\\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\b\\\u0010TJ!\u0010_\u001a\u00020\u00112\u0006\u0010^\u001a\u00020]2\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0011H\u0016¢\u0006\u0004\ba\u0010\u0013J\u0019\u0010b\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bb\u0010TJ\u0019\u0010e\u001a\u00020\u00112\b\u0010d\u001a\u0004\u0018\u00010cH\u0016¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\u0011¢\u0006\u0004\bg\u0010\u0013J\u000f\u0010h\u001a\u00020WH\u0016¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020\u0011¢\u0006\u0004\bj\u0010\u0013J\u000f\u0010k\u001a\u00020\u0011H\u0016¢\u0006\u0004\bk\u0010\u0013J\u000f\u0010l\u001a\u00020\u0011H\u0016¢\u0006\u0004\bl\u0010\u0013J\u001f\u0010o\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\u000b2\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00112\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bq\u0010rJ#\u0010w\u001a\u00020\u00112\n\u0010u\u001a\u00060sj\u0002`t2\u0006\u0010v\u001a\u00020mH\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\u0011H\u0002¢\u0006\u0004\by\u0010\u0013J\u000f\u0010z\u001a\u00020\u0011H\u0002¢\u0006\u0004\bz\u0010\u0013J\u000f\u0010{\u001a\u00020\u0011H\u0002¢\u0006\u0004\b{\u0010\u0013J\u000f\u0010|\u001a\u00020\u0011H\u0002¢\u0006\u0004\b|\u0010\u0013J\u001b\u0010~\u001a\u00020\u00112\n\b\u0002\u0010}\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\b~\u0010J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u001b\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0019\u0010\u0001\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0001\u0010\u000fJ(\u0010\u0001\u001a\u00020\u00112\t\u0010\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0001\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0006\b\u0001\u0010\u0001J$\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020\u001c2\u0007\u0010\u0001\u001a\u00020\u0015H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u001b\u0010\u0001\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0005\b\u0001\u00101J\u001a\u0010\u0001\u001a\u00020\u00112\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u001b\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020WH\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u001b\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\"\u0010\u0001\u001a\u00020\u00112\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u0001H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J$\u0010d\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%2\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001H\u0002¢\u0006\u0005\bd\u0010¢\u0001J\u0011\u0010£\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b£\u0001\u0010\u0013R\u0017\u0010¦\u0001\u001a\u00020\u001c8\u0002XD¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0017\u0010©\u0001\u001a\u00020\u000b8\u0002X\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010­\u0001\u001a\u00030ª\u00018\u0002X\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001b\u0010°\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bu\u0010±\u0001R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010¥\u0001R\u001a\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001a\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001a\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001c\u0010Ã\u0001\u001a\u0005\u0018\u00010À\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0019\u0010Å\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010\u0001R\u0019\u0010Ç\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010\u0001R\u0019\u0010É\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u0001R\u0019\u0010Ì\u0001\u001a\u00020W8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0017\u0010Î\u0001\u001a\u00020\u000b8\u0002X\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010¨\u0001R\u0017\u0010Ð\u0001\u001a\u00020\u000b8\u0002X\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010¨\u0001R\u0017\u0010Ò\u0001\u001a\u00020\u000b8\u0002X\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010¨\u0001R\u0017\u0010Ô\u0001\u001a\u00020\u000b8\u0002X\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010¨\u0001R\u0017\u0010J\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bd\u0010¥\u0001R\u001b\u0010Ö\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010Õ\u0001R\u001c\u0010Ú\u0001\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001e\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0Û\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R \u0010à\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001a0Û\u00018\u0002X\u0004¢\u0006\b\n\u0006\bß\u0001\u0010Ý\u0001R \u0010â\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001a0Û\u00018\u0002X\u0004¢\u0006\b\n\u0006\bá\u0001\u0010Ý\u0001R \u0010ã\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001a0Û\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010Ý\u0001R \u0010ä\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0Û\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010Ý\u0001R\u0019\u0010å\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010æ\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u0001R\u001d\u0010ë\u0001\u001a\b0ç\u0001j\u0003`è\u00018\u0002X\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0019\u0010ì\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010ð\u0001\u001a\u00030í\u00018\u0002X\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u001d\u0010ñ\u0001\u001a\b0ç\u0001j\u0003`è\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010ê\u0001R\u001c\u0010ô\u0001\u001a\u0005\u0018\u00010ò\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bË\u0001\u0010ó\u0001¨\u0006õ\u0001"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/widget/ShortTvVideoItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/transsion/player/orplayer/f;", "Landroid/view/View$OnClickListener;", "Landroidx/lifecycle/r;", "Lcom/transsion/shorttv_pugc/ui/widget/a;", "Lcom/transsion/subtitle_download/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "item", "Lcom/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment;", "fragment", "position", "", "videoLoadMore", "", "basePostId", "baseItemType", "isPayloads", "fromTrending", "setData", "(Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;Lcom/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;ZZ)V", "Lcom/transsion/player/orplayer/g;", "orPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "onPageSelected", "(Lcom/transsion/player/orplayer/g;Lcom/transsion/player/ui/ORPlayerView;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;)V", "updateShortTvInfo", "onPageRelease", "(I)V", "width", "height", "onVideoSizeChanged", "(II)V", "updateLockState", "(Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;)V", "Lcom/transsion/shorttv_pugc/base/pager/PagerLayoutManager;", "pagerLayoutManager", "setPagerLayoutManager", "(Lcom/transsion/shorttv_pugc/base/pager/PagerLayoutManager;)V", "Landroid/widget/FrameLayout;", "getPlayerContainer", "()Landroid/widget/FrameLayout;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "getViewModel", "(Landroidx/fragment/app/FragmentActivity;)Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/lifecycle/u;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "onStateChanged", "(Landroidx/lifecycle/u;Landroidx/lifecycle/Lifecycle$Event;)V", "onPlayerReset", "reset", "app2Background", "pageFrom", "videoStartPrepare", "(Ljava/lang/String;)V", "url", "setVideoUrl", "onSetDataSource", "onRenderFirstFrame", "Lao/e;", "mediaSource", "onVideoStart", "(Lao/e;)V", "onPrepare", "onVideoPause", "", "progress", "onProgress", "(JLao/e;)V", "onLoadingBegin", "onLoadingEnd", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onLoopingStart", "onCompletion", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "showEpisodeListDialog", "getProgress", "()J", "onNetConnect", "onGetDubsInfo", "onAudioTrackChange", "Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;", "stDownloadTable", "onDownloading", "(ILcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "onComplete", "(Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "dbBean", "onFail", "(Ljava/lang/Exception;Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "a0", "c0", "b0", "f0", "count", "g0", "(Ljava/lang/Long;)V", "C", "Z", "show", "W", "(Z)V", "D", "w", "h", "h0", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "ep", "ugcVideo", "T", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;)V", "i0", "d0", "(J)V", "max", "e0", "O", "U", "R", "X", "setLoading", "Lkotlin/Function0;", "block", "S", "(Lkotlin/jvm/functions/Function0;)V", "P", "G", "B", "Y", "Lcom/transsion/shorttv_pugc/bean/Video;", "video", "(Lcom/transsion/player/ui/ORPlayerView;Lcom/transsion/shorttv_pugc/bean/Video;)V", "E", "a", "Ljava/lang/String;", "TAG", "b", "I", "screenWidth", "Lms/j0;", "c", "Lms/j0;", "viewBinding", "d", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "data", "Lcom/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment;", "f", "Ljava/lang/Boolean;", "g", "Ljava/lang/Integer;", "i", "Lcom/transsion/player/orplayer/g;", "j", "Lcom/transsion/player/ui/ORPlayerView;", "k", "Lcom/transsion/shorttv_pugc/base/pager/PagerLayoutManager;", "Landroid/view/GestureDetector;", "l", "Landroid/view/GestureDetector;", "gestureDetector", "Lut/c;", "m", "Lut/c;", "dotLayer", "n", "isClickPause", "o", "isHorizontalDragging", "p", "isPageHide", "q", "J", "currentSaveProgress", "r", "resImgLargeWidth", "s", "resImgLargeHeight", "t", "resImgSmallWidth", "u", "resImgSmallHeight", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "mShortTvViewModel", "Lxt/a;", "x", "Lxt/a;", "mShortTvSubViewModel", "Landroidx/lifecycle/c0;", "y", "Landroidx/lifecycle/c0;", "observer", "z", "favoriteObserver", "A", "likeObserver", "followObserver", "shareObserver", "isFirstFrame", "isPrepare", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "F", "Ljava/lang/Runnable;", "delayToastNetErrRunnable", "isLoading", "Landroid/os/Handler;", "H", "Landroid/os/Handler;", "autoHideRightMenuHandle", "autoHideRightMenuRunnable", "Lcom/transsion/shorttv_pugc/ui/adapter/p;", "Lcom/transsion/shorttv_pugc/ui/adapter/p;", "tagAdapter", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvVideoItemView extends ConstraintLayout implements f, View.OnClickListener, r, a, com.transsion.subtitle_download.a {
    private final c0 A;
    private final c0 B;
    private final c0 C;
    private boolean D;
    private boolean E;
    private final Runnable F;
    private boolean G;
    private final Handler H;
    private final Runnable I;
    private p J;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f66551a;

    /* renamed from: b  reason: collision with root package name */
    private final int f66552b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final j0 f66553c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ShorttvModel.UGCVideo f66554d;

    /* renamed from: e  reason: collision with root package name */
    private ShortTvDetailListFragment f66555e;

    /* renamed from: f  reason: collision with root package name */
    private Boolean f66556f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f66557g;

    /* renamed from: h  reason: collision with root package name */
    private String f66558h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public g f66559i;

    /* renamed from: j  reason: collision with root package name */
    private ORPlayerView f66560j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public PagerLayoutManager f66561k;

    /* renamed from: l  reason: collision with root package name */
    private GestureDetector f66562l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public ut.c f66563m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f66564n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f66565o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f66566p;

    /* renamed from: q  reason: collision with root package name */
    private long f66567q;

    /* renamed from: r  reason: collision with root package name */
    private final int f66568r;

    /* renamed from: s  reason: collision with root package name */
    private final int f66569s;

    /* renamed from: t  reason: collision with root package name */
    private final int f66570t;

    /* renamed from: u  reason: collision with root package name */
    private final int f66571u;

    /* renamed from: v  reason: collision with root package name */
    private String f66572v;

    /* renamed from: w  reason: collision with root package name */
    private ShortTvViewModel f66573w;

    /* renamed from: x  reason: collision with root package name */
    private xt.a f66574x;

    /* renamed from: y  reason: collision with root package name */
    private final c0 f66575y;

    /* renamed from: z  reason: collision with root package name */
    private final c0 f66576z;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f66577a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                androidx.lifecycle.Lifecycle$Event[] r0 = androidx.lifecycle.Lifecycle.Event.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_PAUSE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_RESUME     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_STOP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_START     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f66577a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView.a.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f66578a;

        b(ShortTvVideoItemView shortTvVideoItemView) {
            this.f66578a = shortTvVideoItemView;
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            this.f66578a.O();
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* compiled from: source */
    public static final class d implements ExpandView.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f66585a;

        d(ShortTvVideoItemView shortTvVideoItemView) {
            this.f66585a = shortTvVideoItemView;
        }

        public void a(ExpandView expandView) {
            this.f66585a.Y();
        }

        public void b(ExpandView expandView) {
            this.f66585a.w();
        }
    }

    /* compiled from: source */
    public static final class e implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f66586a;

        e(ShortTvVideoItemView shortTvVideoItemView) {
            this.f66586a = shortTvVideoItemView;
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z10) {
            Intrinsics.h(drawable, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(dataSource, "dataSource");
            a.C0299a aVar = lg.a.f27369a;
            String access$getTAG$p = this.f66586a.f66551a;
            ShortTvVideoItemView shortTvVideoItemView = this.f66586a;
            a.C0299a.f(aVar, access$getTAG$p, "onResourceReady  " + shortTvVideoItemView, false, 4, (Object) null);
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            Intrinsics.h(target, "target");
            a.C0299a aVar = lg.a.f27369a;
            String access$getTAG$p = this.f66586a.f66551a;
            ShortTvVideoItemView shortTvVideoItemView = this.f66586a;
            a.C0299a.f(aVar, access$getTAG$p, "onLoadFailed  " + shortTvVideoItemView, false, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvVideoItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f66551a = "ShortTvVideoItemView";
        this.f66552b = y.e();
        this.f66572v = "";
        View.inflate(getContext(), R$layout.short_tv_layout_play_detail, this);
        j0 a11 = j0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f66553c = a11;
        a11.f75829y.setText("");
        a11.f75827w.setPadding(0, com.blankj.utilcode.util.d.c(), 0, 0);
        a11.f75812h.setOnClickListener(this);
        a11.f75830z.setOnClickListener(this);
        a11.f75829y.setOnClickListener(this);
        a11.f75816l.setOnClickListener(this);
        a11.f75815k.setOnClickListener(this);
        a11.f75814j.setOnClickListener(this);
        a11.f75817m.setOnClickListener(this);
        a11.B.setOnClickListener(this);
        a11.C.setOnClickListener(this);
        a11.f75818n.setOnClickListener(this);
        this.f66568r = a0.a(48.0f);
        this.f66569s = a0.a(64.0f);
        this.f66570t = a0.a(24.0f);
        this.f66571u = a0.a(32.0f);
        D(context);
        this.f66575y = new v(this);
        this.f66576z = new a0(this);
        this.A = new b0(this);
        this.B = new c0(this);
        this.C = new d0(this);
        this.F = new e0(this);
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        this.H = new Handler(myLooper);
        this.I = new f0(this);
    }

    /* access modifiers changed from: private */
    public static final void A(ShortTvVideoItemView shortTvVideoItemView, Boolean bool) {
        shortTvVideoItemView.b0();
    }

    private final void B() {
        this.H.removeCallbacks(this.I);
        ShortTvViewModel shortTvViewModel = this.f66573w;
        if (shortTvViewModel != null) {
            shortTvViewModel.q0(false);
        }
    }

    private final void C() {
        Activity activity;
        View decorView;
        Activity activity2;
        WindowInsetsController a11;
        Window window = null;
        if (Build.VERSION.SDK_INT >= 30) {
            Context context = getContext();
            if (context instanceof Activity) {
                activity2 = (Activity) context;
            } else {
                activity2 = null;
            }
            if (activity2 != null) {
                window = activity2.getWindow();
            }
            if (window != null && (a11 = window.getInsetsController()) != null) {
                a11.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                a11.setSystemBarsBehavior(2);
                return;
            }
            return;
        }
        Context context2 = getContext();
        if (context2 instanceof Activity) {
            activity = (Activity) context2;
        } else {
            activity = null;
        }
        if (activity != null) {
            window = activity.getWindow();
        }
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(5894);
        }
    }

    private final void D(Context context) {
        this.f66562l = new GestureDetector(context, new b(this));
        G();
    }

    private final void E() {
        List<ShorttvModel.UGCVideoHasTag> hashTags;
        ShorttvModel.UGCVideo uGCVideo = this.f66554d;
        if (!(uGCVideo == null || (hashTags = uGCVideo.getHashTags()) == null)) {
            p pVar = new p(0, 1, (DefaultConstructorMarker) null);
            pVar.n1(hashTags);
            pVar.w1(new y(pVar, hashTags, this));
            this.J = pVar;
        }
        RecyclerView recyclerView = this.f66553c.f75824t;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new k(8.0f, 0.0f, 0.0f, 6, (DefaultConstructorMarker) null));
        recyclerView.setAdapter(this.J);
    }

    /* access modifiers changed from: private */
    public static final void F(p pVar, List list, ShortTvVideoItemView shortTvVideoItemView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        ShorttvModel.UGCVideoHasTag uGCVideoHasTag = (ShorttvModel.UGCVideoHasTag) pVar.getData().get(i11);
        String str = null;
        Navigator.x(TheRouter.c("/home/hashtag").K("hashtag", ShortTvExtKt.o(list, uGCVideoHasTag)), pVar.getContext(), (bg.c) null, 2, (Object) null);
        ut.a aVar = ut.a.f77326a;
        ShortTvViewModel shortTvViewModel = shortTvVideoItemView.f66573w;
        if (shortTvViewModel != null) {
            str = shortTvViewModel.I();
        }
        aVar.c(uGCVideoHasTag, i11, str);
    }

    private final void G() {
        new com.transsion.shorttv_pugc.base.widget.e(getContext(), this.f66553c.I).r(new c(this));
        this.f66553c.f75825u.setOnTouchListener(new z());
    }

    /* access modifiers changed from: private */
    public static final boolean H(View view, MotionEvent motionEvent) {
        return true;
    }

    /* access modifiers changed from: private */
    public static final void I(ShortTvVideoItemView shortTvVideoItemView, Boolean bool) {
        shortTvVideoItemView.c0();
    }

    /* access modifiers changed from: private */
    public static final void J(ShortTvVideoItemView shortTvVideoItemView, boolean z10) {
        shortTvVideoItemView.W(z10);
    }

    /* access modifiers changed from: private */
    public static final Unit K(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvViewModel shortTvViewModel = shortTvVideoItemView.f66573w;
        if (shortTvViewModel != null) {
            shortTvViewModel.o(shortTvVideoItemView.f66554d);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit L(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvViewModel shortTvViewModel = shortTvVideoItemView.f66573w;
        if (shortTvViewModel != null) {
            shortTvViewModel.V(shortTvVideoItemView.f66554d);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M(ShortTvVideoItemView shortTvVideoItemView) {
        ShorttvModel.UGCVideo uGCVideo = shortTvVideoItemView.f66554d;
        ShortTvViewModel shortTvViewModel = shortTvVideoItemView.f66573w;
        if (shortTvViewModel != null) {
            shortTvViewModel.n(uGCVideo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit N(ShortTvVideoItemView shortTvVideoItemView) {
        ShorttvModel.UGCVideoCreator creator;
        ShorttvModel.UGCVideo uGCVideo = shortTvVideoItemView.f66554d;
        if (!(uGCVideo == null || (creator = uGCVideo.getCreator()) == null)) {
            Navigator.x(TheRouter.c("/profile/user_profile").K("userId", creator.getUid()), shortTvVideoItemView.getContext(), (bg.c) null, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void O() {
        if (this.G) {
            FrameLayout frameLayout = this.f66553c.f75819o;
            Intrinsics.g(frameLayout, "layoutTvEpisode");
            if (frameLayout.getVisibility() == 0) {
                B();
            } else {
                Y();
            }
        } else {
            g gVar = this.f66559i;
            if (gVar == null || !gVar.isPlaying()) {
                FrameLayout frameLayout2 = this.f66553c.f75819o;
                Intrinsics.g(frameLayout2, "layoutTvEpisode");
                if (frameLayout2.getVisibility() != 0) {
                    Y();
                }
                ut.c cVar = this.f66563m;
                if (cVar != null) {
                    cVar.c();
                }
                R();
                this.f66564n = false;
                ShortTvDetailListFragment shortTvDetailListFragment = this.f66555e;
                if (shortTvDetailListFragment != null) {
                    shortTvDetailListFragment.P0(false);
                    return;
                }
                return;
            }
            FrameLayout frameLayout3 = this.f66553c.f75819o;
            Intrinsics.g(frameLayout3, "layoutTvEpisode");
            if (frameLayout3.getVisibility() == 0) {
                this.f66564n = true;
                ShortTvDetailListFragment shortTvDetailListFragment2 = this.f66555e;
                if (shortTvDetailListFragment2 != null) {
                    shortTvDetailListFragment2.P0(true);
                }
                ut.c cVar2 = this.f66563m;
                if (cVar2 != null) {
                    cVar2.b();
                }
                g gVar2 = this.f66559i;
                if (gVar2 != null) {
                    gVar2.pause();
                }
                Y();
                return;
            }
            Y();
            w();
        }
    }

    private final void P() {
        ShortTvViewModel shortTvViewModel;
        h P;
        String str;
        if (this.f66554d != null && (shortTvViewModel = this.f66573w) != null && (P = shortTvViewModel.P()) != null) {
            ShortTvDetailListFragment shortTvDetailListFragment = this.f66555e;
            ShorttvModel.UGCVideo uGCVideo = this.f66554d;
            Intrinsics.e(uGCVideo);
            String ugcVideoId = uGCVideo.getUgcVideoId();
            ShorttvModel.UGCVideo uGCVideo2 = this.f66554d;
            Intrinsics.e(uGCVideo2);
            String title = uGCVideo2.getTitle();
            ShortTvDetailListFragment shortTvDetailListFragment2 = this.f66555e;
            if (shortTvDetailListFragment2 == null || (str = shortTvDetailListFragment2.getPageName()) == null) {
                str = "";
            }
            P.a(shortTvDetailListFragment, ugcVideoId, title, str);
        }
    }

    /* access modifiers changed from: private */
    public static final void Q(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.R();
    }

    private final void R() {
        String str;
        g gVar;
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f66551a;
        ShorttvModel.UGCVideo uGCVideo = this.f66554d;
        g gVar2 = this.f66559i;
        a.C0299a.f(aVar, str2, "playVideo   data:" + uGCVideo + "  orPlayer:" + gVar2 + " ------- " + this, false, 4, (Object) null);
        ShorttvModel.UGCVideo uGCVideo2 = this.f66554d;
        if (uGCVideo2 != null && this.f66559i != null) {
            if (uGCVideo2 != null) {
                str = uGCVideo2.getPlayUrl();
            } else {
                str = null;
            }
            if (str != null) {
                g gVar3 = this.f66559i;
                if (!(gVar3 == null || !gVar3.isComplete() || (gVar = this.f66559i) == null)) {
                    gVar.seekTo(0);
                }
                g gVar4 = this.f66559i;
                if (gVar4 != null) {
                    gVar4.play();
                }
                ShortTvViewModel shortTvViewModel = this.f66573w;
                if (shortTvViewModel != null) {
                    shortTvViewModel.X();
                }
                a.C0299a.f(aVar, this.f66551a, "player- startplay", false, 4, (Object) null);
            }
        }
    }

    private final void S(Function0 function0) {
        if (m.f34545a.e()) {
            function0.invoke();
        } else {
            X();
        }
    }

    private final void T(String str, ShorttvModel.UGCVideo uGCVideo) {
        String str2;
        String format;
        String description;
        ExpandView expandView = this.f66553c.f75807c;
        expandView.setExpandListener(new d(this));
        if (uGCVideo == null || (description = uGCVideo.getDescription()) == null || description.length() <= 0) {
            str2 = uGCVideo.getDescription();
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = uGCVideo.getDescription();
        }
        if (str2 == null || str2.length() == 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            format = String.format("EP%s", Arrays.copyOf(new Object[]{str}, 1));
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.f74635a;
            format = String.format("EP%s | %s", Arrays.copyOf(new Object[]{str, str2}, 2));
        }
        Intrinsics.g(format, "format(...)");
        expandView.l(format);
    }

    private final void U() {
        boolean z10;
        LiveData S;
        Boolean bool;
        ShortTvViewModel shortTvViewModel = this.f66573w;
        if (shortTvViewModel == null || (S = shortTvViewModel.S()) == null || (bool = (Boolean) S.f()) == null) {
            z10 = true;
        } else {
            z10 = bool.booleanValue();
        }
        W(z10);
    }

    /* access modifiers changed from: private */
    public static final void V(ShortTvVideoItemView shortTvVideoItemView, String str) {
        shortTvVideoItemView.f0();
    }

    private final void W(boolean z10) {
        String str;
        boolean z11;
        ShorttvModel.UGCVideo uGCVideo;
        ShorttvModel.UGCVideoCreator creator;
        ShorttvModel.UGCVideoCreator creator2;
        if (z10) {
            Z();
            ShorttvModel.UGCVideo uGCVideo2 = this.f66554d;
            if (uGCVideo2 == null || (creator2 = uGCVideo2.getCreator()) == null) {
                str = null;
            } else {
                str = creator2.getAvatar();
            }
            if (str != null) {
                Group group = this.f66553c.f75810f;
                Intrinsics.g(group, "groupContent");
                ct.b.d(group);
                AppCompatImageView appCompatImageView = this.f66553c.f75818n;
                ShorttvModel.UGCVideo uGCVideo3 = this.f66554d;
                int i11 = 0;
                if (uGCVideo3 == null || (creator = uGCVideo3.getCreator()) == null) {
                    z11 = false;
                } else {
                    z11 = Intrinsics.c(creator.getHasSubscribe(), Boolean.FALSE);
                }
                if (!z11) {
                    i11 = 8;
                }
                appCompatImageView.setVisibility(i11);
                if (!this.f66553c.f75807c.isSetTitleSuccess() && (uGCVideo = this.f66554d) != null) {
                    T(String.valueOf(uGCVideo.getEp()), uGCVideo);
                    return;
                }
                return;
            }
            Group group2 = this.f66553c.f75810f;
            Intrinsics.g(group2, "groupContent");
            ct.b.c(group2);
            FrameLayout frameLayout = this.f66553c.f75819o;
            Intrinsics.g(frameLayout, "layoutTvEpisode");
            ct.b.d(frameLayout);
            return;
        }
        C();
        Group group3 = this.f66553c.f75810f;
        Intrinsics.g(group3, "groupContent");
        ct.b.c(group3);
        AppCompatImageView appCompatImageView2 = this.f66553c.f75818n;
        Intrinsics.g(appCompatImageView2, "ivSubscribe");
        ct.b.c(appCompatImageView2);
    }

    private final void X() {
        ShortTvDetailListFragment shortTvDetailListFragment = this.f66555e;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.S0();
        }
    }

    /* access modifiers changed from: private */
    public final void Y() {
        this.H.removeCallbacks(this.I);
        ShortTvViewModel shortTvViewModel = this.f66573w;
        if (shortTvViewModel != null) {
            shortTvViewModel.q0(true);
        }
    }

    private final void Z() {
        Activity activity;
        View decorView;
        Activity activity2;
        WindowInsetsController a11;
        Window window = null;
        if (Build.VERSION.SDK_INT >= 30) {
            Context context = getContext();
            if (context instanceof Activity) {
                activity2 = (Activity) context;
            } else {
                activity2 = null;
            }
            if (activity2 != null) {
                window = activity2.getWindow();
            }
            if (window != null && (a11 = window.getInsetsController()) != null) {
                a11.show(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                return;
            }
            return;
        }
        Context context2 = getContext();
        if (context2 instanceof Activity) {
            activity = (Activity) context2;
        } else {
            activity = null;
        }
        if (activity != null) {
            window = activity.getWindow();
        }
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(1792);
        }
    }

    private final void a0() {
        long j11;
        boolean z10;
        ShorttvModel.UGCVideoInteractiveInfo interactiveInfo;
        Boolean hasFavorite;
        ShorttvModel.UGCVideoInteractiveInfo interactiveInfo2;
        String favoriteNum;
        ShorttvModel.UGCVideo uGCVideo = this.f66554d;
        if (uGCVideo == null || (interactiveInfo2 = uGCVideo.getInteractiveInfo()) == null || (favoriteNum = interactiveInfo2.getFavoriteNum()) == null) {
            j11 = 0;
        } else {
            j11 = Long.parseLong(favoriteNum);
        }
        this.f66553c.f75830z.setText(ShortTvExtKt.t(ht.e.a(j11)));
        AppCompatTextView appCompatTextView = this.f66553c.f75830z;
        ShorttvModel.UGCVideo uGCVideo2 = this.f66554d;
        if (uGCVideo2 == null || (interactiveInfo = uGCVideo2.getInteractiveInfo()) == null || (hasFavorite = interactiveInfo.getHasFavorite()) == null) {
            z10 = false;
        } else {
            z10 = hasFavorite.booleanValue();
        }
        appCompatTextView.setSelected(z10);
    }

    private final void b0() {
        boolean z10;
        ShorttvModel.UGCVideoCreator creator;
        ShorttvModel.UGCVideo uGCVideo = this.f66554d;
        if (uGCVideo == null || (creator = uGCVideo.getCreator()) == null) {
            z10 = false;
        } else {
            z10 = Intrinsics.c(creator.getHasSubscribe(), Boolean.TRUE);
        }
        j0 j0Var = this.f66553c;
        AppCompatImageView appCompatImageView = j0Var.f75818n;
        if (!z10) {
            Group group = j0Var.f75810f;
            Intrinsics.g(group, "groupContent");
            if (group.getVisibility() == 0) {
                Intrinsics.e(appCompatImageView);
                ct.b.d(appCompatImageView);
                return;
            }
        }
        Intrinsics.e(appCompatImageView);
        ct.b.b(appCompatImageView);
    }

    private final void c0() {
        long j11;
        boolean z10;
        ShorttvModel.UGCVideoInteractiveInfo interactiveInfo;
        Boolean hasLike;
        ShorttvModel.UGCVideoInteractiveInfo interactiveInfo2;
        String likeNum;
        ShorttvModel.UGCVideo uGCVideo = this.f66554d;
        if (uGCVideo == null || (interactiveInfo2 = uGCVideo.getInteractiveInfo()) == null || (likeNum = interactiveInfo2.getLikeNum()) == null) {
            j11 = 0;
        } else {
            j11 = Long.parseLong(likeNum);
        }
        this.f66553c.B.setText(ShortTvExtKt.t(ht.e.a(j11)));
        AppCompatTextView appCompatTextView = this.f66553c.B;
        ShorttvModel.UGCVideo uGCVideo2 = this.f66554d;
        if (uGCVideo2 == null || (interactiveInfo = uGCVideo2.getInteractiveInfo()) == null || (hasLike = interactiveInfo.getHasLike()) == null) {
            z10 = false;
        } else {
            z10 = hasLike.booleanValue();
        }
        appCompatTextView.setSelected(z10);
    }

    /* access modifiers changed from: private */
    public final void d0(long j11) {
        int i11 = (int) j11;
        this.f66553c.f75825u.setProgress(i11);
        this.f66553c.f75822r.setProgress(i11);
        TextView textView = this.f66553c.D;
        String a11 = j.a(i11);
        String a12 = j.a(this.f66553c.f75822r.getMax());
        textView.setText(a11 + " / " + a12);
    }

    private final void e0(long j11) {
        int i11 = (int) j11;
        this.f66553c.f75825u.setMax(i11);
        this.f66553c.f75822r.setMax(i11);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f66551a;
        a.C0299a.f(aVar, str, "updateProgressMax: " + j11 + "  : " + this, false, 4, (Object) null);
    }

    private final void f0() {
        long j11;
        ShorttvModel.UGCVideoInteractiveInfo interactiveInfo;
        String shareNum;
        ShorttvModel.UGCVideo uGCVideo = this.f66554d;
        if (uGCVideo == null || (interactiveInfo = uGCVideo.getInteractiveInfo()) == null || (shareNum = interactiveInfo.getShareNum()) == null) {
            j11 = 0;
        } else {
            j11 = Long.parseLong(shareNum);
        }
        ht.e.a(j11);
    }

    private final void g0(Long l11) {
        long j11;
        ShorttvModel.UGCVideoInteractiveInfo interactiveInfo;
        String shareNum;
        if (l11 == null || l11.toString() == null) {
            ShorttvModel.UGCVideo uGCVideo = this.f66554d;
            if (uGCVideo == null || (interactiveInfo = uGCVideo.getInteractiveInfo()) == null || (shareNum = interactiveInfo.getShareNum()) == null) {
                j11 = 0;
            } else {
                j11 = Long.parseLong(shareNum);
            }
            ht.e.a(j11);
        }
    }

    private final void h0(Integer num, Integer num2) {
        if (num != null && num2 != null && num.intValue() != 0) {
            FrameLayout frameLayout = this.f66553c.f75808d;
            Intrinsics.g(frameLayout, "flContainer");
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.width = y.e();
                bVar.height = (num2.intValue() * bVar.width) / num.intValue();
                frameLayout.setLayoutParams(bVar);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    private final void i0(ShorttvModel.UGCVideo uGCVideo) {
        Cover cover;
        String url;
        ShortTvDetailListFragment shortTvDetailListFragment;
        FragmentActivity activity;
        d0(0);
        if (uGCVideo != null) {
            int videoUGCPosition = uGCVideo.videoUGCPosition();
            TnTextView tnTextView = this.f66553c.G;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String format = String.format("EP%s", Arrays.copyOf(new Object[]{ShortTvExtKt.n(Integer.valueOf(videoUGCPosition))}, 1));
            Intrinsics.g(format, "format(...)");
            tnTextView.setText(format);
        }
        if (uGCVideo == null || (cover = uGCVideo.getCover()) == null || (url = cover.getUrl()) == null) {
            this.f66553c.f75813i.setImageDrawable((Drawable) null);
            return;
        }
        b.a aVar = et.b.f72960a;
        int i11 = this.f66552b;
        String e11 = b.a.e(aVar, url, i11, i11, false, false, false, 0, 120, (Object) null);
        if (!Intrinsics.c(e11, this.f66553c.f75813i.getTag()) && (shortTvDetailListFragment = this.f66555e) != null && (activity = shortTvDetailListFragment.getActivity()) != null) {
            a.C0299a aVar2 = lg.a.f27369a;
            String str = this.f66551a;
            a.C0299a.f(aVar2, str, "into  " + this, false, 4, (Object) null);
            this.f66553c.f75813i.setTag(e11);
            Glide.with(activity).load(e11).addListener(new e(this)).into((ImageView) this.f66553c.f75813i);
        }
    }

    private final void setLoading(boolean z10) {
        this.G = z10;
        if (z10) {
            ShortTvDetailListFragment shortTvDetailListFragment = this.f66555e;
            Intrinsics.f(shortTvDetailListFragment, "null cannot be cast to non-null type com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment");
            shortTvDetailListFragment.startLoading();
            return;
        }
        ShortTvDetailListFragment shortTvDetailListFragment2 = this.f66555e;
        Intrinsics.f(shortTvDetailListFragment2, "null cannot be cast to non-null type com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment");
        shortTvDetailListFragment2.hideLoading();
    }

    private final void v(ORPlayerView oRPlayerView, Video video) {
        ViewParent parent = oRPlayerView.getParent();
        if (!Intrinsics.c(parent, this.f66553c.f75808d)) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(oRPlayerView);
            }
            this.f66553c.f75808d.addView(oRPlayerView, new FrameLayout.LayoutParams(-1, -1));
        }
        if (video != null) {
            h0(video.getWidth(), video.getHeight());
        }
    }

    /* access modifiers changed from: private */
    public final void w() {
        FrameLayout frameLayout = this.f66553c.f75819o;
        Intrinsics.g(frameLayout, "layoutTvEpisode");
        if (frameLayout.getVisibility() == 0) {
            this.H.removeCallbacks(this.I);
            this.H.postDelayed(this.I, 3000);
        }
    }

    /* access modifiers changed from: private */
    public static final void x(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.B();
    }

    /* access modifiers changed from: private */
    public static final void y(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.X();
    }

    /* access modifiers changed from: private */
    public static final void z(ShortTvVideoItemView shortTvVideoItemView, Boolean bool) {
        shortTvVideoItemView.a0();
    }

    public void app2Background() {
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            cVar.d(true);
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public FrameLayout getPlayerContainer() {
        FrameLayout frameLayout = this.f66553c.f75808d;
        Intrinsics.g(frameLayout, "flContainer");
        return frameLayout;
    }

    public long getProgress() {
        return (long) this.f66553c.f75825u.getProgress();
    }

    public ShortTvViewModel getViewModel(FragmentActivity fragmentActivity) {
        Intrinsics.h(fragmentActivity, "activity");
        return (ShortTvViewModel) new v0((y0) fragmentActivity).a(ShortTvViewModel.class);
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
        LiveData J2;
        LiveData B2;
        LiveData E2;
        LiveData y10;
        LiveData S;
        super.onAttachedToWindow();
        ShortTvDetailListFragment shortTvDetailListFragment = this.f66555e;
        if (shortTvDetailListFragment != null && (viewLifecycleOwner = shortTvDetailListFragment.getViewLifecycleOwner()) != null) {
            ShortTvViewModel shortTvViewModel = this.f66573w;
            if (!(shortTvViewModel == null || (S = shortTvViewModel.S()) == null)) {
                S.j(viewLifecycleOwner, this.f66575y);
            }
            ShortTvViewModel shortTvViewModel2 = this.f66573w;
            if (!(shortTvViewModel2 == null || (y10 = shortTvViewModel2.y()) == null)) {
                y10.j(viewLifecycleOwner, this.f66576z);
            }
            ShortTvViewModel shortTvViewModel3 = this.f66573w;
            if (!(shortTvViewModel3 == null || (E2 = shortTvViewModel3.E()) == null)) {
                E2.j(viewLifecycleOwner, this.A);
            }
            ShortTvViewModel shortTvViewModel4 = this.f66573w;
            if (!(shortTvViewModel4 == null || (B2 = shortTvViewModel4.B()) == null)) {
                B2.j(viewLifecycleOwner, this.B);
            }
            ShortTvViewModel shortTvViewModel5 = this.f66573w;
            if (shortTvViewModel5 != null && (J2 = shortTvViewModel5.J()) != null) {
                J2.j(viewLifecycleOwner, this.C);
            }
        }
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onClick(View view) {
        int i11;
        Integer num;
        ShortTvDetailListFragment shortTvDetailListFragment;
        FragmentActivity activity;
        String r11;
        ShortTvViewModel shortTvViewModel;
        st.c L;
        String str;
        String str2;
        String str3;
        ShorttvModel.UGCVideoCollection belongToCollection;
        long j11;
        ShorttvModel.UGCVideoInteractiveInfo interactiveInfo;
        String shareNum;
        View view2 = view;
        ht.c cVar = ht.c.f73788a;
        if (view2 != null) {
            i11 = view.getId();
        } else {
            i11 = 0;
        }
        if (!cVar.a(i11, 500)) {
            a.C0299a.f(lg.a.f27369a, this.f66551a, "onclick, " + view2, false, 4, (Object) null);
            String str4 = null;
            if (view2 != null) {
                num = Integer.valueOf(view.getId());
            } else {
                num = null;
            }
            int i12 = R$id.iv_subscribe;
            if (num != null && num.intValue() == i12) {
                S(new g0(this));
                ut.a aVar = ut.a.f77326a;
                ShorttvModel.UGCVideo uGCVideo = this.f66554d;
                ShortTvViewModel shortTvViewModel2 = this.f66573w;
                if (shortTvViewModel2 != null) {
                    str4 = shortTvViewModel2.I();
                }
                ut.a.b(aVar, PushConstants.TOPIC_SUBSCRIBE, uGCVideo, (String) null, str4, 4, (Object) null);
                return;
            }
            int i13 = R$id.tv_episode;
            if (num != null && num.intValue() == i13) {
                showEpisodeListDialog();
                return;
            }
            int i14 = R$id.tv_like;
            if (num != null && num.intValue() == i14) {
                S(new h0(this));
                ut.a aVar2 = ut.a.f77326a;
                ShorttvModel.UGCVideo uGCVideo2 = this.f66554d;
                ShortTvViewModel shortTvViewModel3 = this.f66573w;
                if (shortTvViewModel3 != null) {
                    str4 = shortTvViewModel3.I();
                }
                ut.a.b(aVar2, "like", uGCVideo2, (String) null, str4, 4, (Object) null);
                return;
            }
            int i15 = R$id.iv_share;
            if (num != null && num.intValue() == i15) {
                ShortTvViewModel shortTvViewModel4 = this.f66573w;
                if (shortTvViewModel4 != null) {
                    shortTvViewModel4.i0(this.f66554d);
                }
                P();
                ShorttvModel.UGCVideo uGCVideo3 = this.f66554d;
                if (uGCVideo3 == null || (interactiveInfo = uGCVideo3.getInteractiveInfo()) == null || (shareNum = interactiveInfo.getShareNum()) == null) {
                    j11 = 1;
                } else {
                    j11 = Long.parseLong(shareNum);
                }
                g0(Long.valueOf(j11));
                ut.a aVar3 = ut.a.f77326a;
                ShorttvModel.UGCVideo uGCVideo4 = this.f66554d;
                ShortTvViewModel shortTvViewModel5 = this.f66573w;
                if (shortTvViewModel5 != null) {
                    str4 = shortTvViewModel5.I();
                }
                ut.a.b(aVar3, "share", uGCVideo4, (String) null, str4, 4, (Object) null);
                return;
            }
            int i16 = R$id.tv_favorite;
            if (num != null && num.intValue() == i16) {
                S(new i0(this));
                ut.a aVar4 = ut.a.f77326a;
                ShorttvModel.UGCVideo uGCVideo5 = this.f66554d;
                ShortTvViewModel shortTvViewModel6 = this.f66573w;
                if (shortTvViewModel6 != null) {
                    str4 = shortTvViewModel6.I();
                }
                ut.a.b(aVar4, "favorite", uGCVideo5, (String) null, str4, 4, (Object) null);
                return;
            }
            int i17 = R$id.iv_play_status;
            if (num != null && num.intValue() == i17) {
                O();
                return;
            }
            int i18 = R$id.iv_short_cover;
            if (num == null || num.intValue() != i18) {
                int i19 = R$id.tv_name;
                if (num == null || num.intValue() != i19) {
                    int i20 = R$id.iv_download;
                    if (num != null && num.intValue() == i20) {
                        ShortTvViewModel shortTvViewModel7 = this.f66573w;
                        if (!(shortTvViewModel7 == null || (r11 = shortTvViewModel7.r()) == null || (shortTvViewModel = this.f66573w) == null || (L = shortTvViewModel.L()) == null)) {
                            Context context = getContext();
                            Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            FragmentActivity fragmentActivity = (FragmentActivity) context;
                            ShorttvModel.UGCVideo uGCVideo6 = this.f66554d;
                            if (uGCVideo6 == null || (belongToCollection = uGCVideo6.getBelongToCollection()) == null) {
                                str = null;
                            } else {
                                str = belongToCollection.getCollectionName();
                            }
                            ShortTvViewModel shortTvViewModel8 = this.f66573w;
                            if (shortTvViewModel8 != null) {
                                str2 = shortTvViewModel8.I();
                            } else {
                                str2 = null;
                            }
                            ShorttvModel.UGCVideo uGCVideo7 = this.f66554d;
                            if (uGCVideo7 != null) {
                                str3 = uGCVideo7.getSubjectId();
                            } else {
                                str3 = null;
                            }
                            L.a(fragmentActivity, r11, str, "ugc_video", "/ugc_shorts/detail", str2, str3);
                        }
                        ut.a aVar5 = ut.a.f77326a;
                        ShorttvModel.UGCVideo uGCVideo8 = this.f66554d;
                        ShortTvViewModel shortTvViewModel9 = this.f66573w;
                        if (shortTvViewModel9 != null) {
                            str4 = shortTvViewModel9.I();
                        }
                        ut.a.b(aVar5, "saved", uGCVideo8, (String) null, str4, 4, (Object) null);
                        return;
                    }
                    int i21 = R$id.iv_back;
                    if (num != null && num.intValue() == i21 && (shortTvDetailListFragment = this.f66555e) != null && (activity = shortTvDetailListFragment.getActivity()) != null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
            }
            S(new w(this));
            ut.a aVar6 = ut.a.f77326a;
            ShorttvModel.UGCVideo uGCVideo9 = this.f66554d;
            ShortTvViewModel shortTvViewModel10 = this.f66573w;
            if (shortTvViewModel10 != null) {
                str4 = shortTvViewModel10.I();
            }
            ut.a.b(aVar6, "cover", uGCVideo9, (String) null, str4, 4, (Object) null);
        }
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onCompletion(ao.e eVar) {
        a.C0299a.r(lg.a.f27369a, this.f66551a, new String[]{"onCompletion， play next"}, false, 4, (Object) null);
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            f.a.f(cVar, (ao.e) null, 1, (Object) null);
        }
        d0(0);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        LiveData B2;
        LiveData E2;
        LiveData J2;
        LiveData y10;
        LiveData S;
        super.onDetachedFromWindow();
        ShortTvViewModel shortTvViewModel = this.f66573w;
        if (!(shortTvViewModel == null || (S = shortTvViewModel.S()) == null)) {
            S.o(this.f66575y);
        }
        ShortTvViewModel shortTvViewModel2 = this.f66573w;
        if (!(shortTvViewModel2 == null || (y10 = shortTvViewModel2.y()) == null)) {
            y10.o(this.f66576z);
        }
        ShortTvViewModel shortTvViewModel3 = this.f66573w;
        if (!(shortTvViewModel3 == null || (J2 = shortTvViewModel3.J()) == null)) {
            J2.o(this.C);
        }
        ShortTvViewModel shortTvViewModel4 = this.f66573w;
        if (!(shortTvViewModel4 == null || (E2 = shortTvViewModel4.E()) == null)) {
            E2.o(this.A);
        }
        ShortTvViewModel shortTvViewModel5 = this.f66573w;
        if (!(shortTvViewModel5 == null || (B2 = shortTvViewModel5.B()) == null)) {
            B2.o(this.B);
        }
        this.H.removeCallbacksAndMessages((Object) null);
    }

    public void onDownloading(int i11, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception exc, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(exc, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(ao.e eVar) {
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            f.a.j(cVar, (ao.e) null, 1, (Object) null);
        }
        setLoading(true);
    }

    public void onLoadingEnd(ao.e eVar) {
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            f.a.l(cVar, (ao.e) null, 1, (Object) null);
        }
        setLoading(false);
        removeCallbacks(this.F);
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public final void onNetConnect() {
        a.C0299a.f(lg.a.f27369a, "ORSubtitle_v", "onNetConnect, 网络恢复，检测字幕", false, 4, (Object) null);
    }

    public void onPageRelease(int i11) {
        onPlayerReset();
    }

    public void onPageSelected(g gVar, ORPlayerView oRPlayerView, ShorttvModel.UGCVideo uGCVideo) {
        ShortTvViewModel shortTvViewModel;
        this.f66559i = gVar;
        this.f66560j = oRPlayerView;
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            cVar.p(gVar);
        }
        ut.c cVar2 = this.f66563m;
        if (!(cVar2 == null || gVar == null)) {
            gVar.addPlayerListener(cVar2);
        }
        if (!(uGCVideo == null || (shortTvViewModel = this.f66573w) == null)) {
            shortTvViewModel.c0(uGCVideo.getEp());
        }
        updateShortTvInfo(gVar, oRPlayerView, uGCVideo);
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        Integer errorCode;
        Intrinsics.h(playError, "errorInfo");
        ut.c cVar = this.f66563m;
        String str = null;
        if (cVar != null) {
            f.a.r(cVar, playError, (ao.e) null, 2, (Object) null);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f66551a;
        Integer errorCode2 = playError.getErrorCode();
        String errorMessage = playError.getErrorMessage();
        if (eVar != null) {
            str = eVar.k();
        }
        aVar.i("i_media", str2 + " --> IPlayerListener --> onPlayError()  errorCode:" + errorCode2 + " errorMessage:" + errorMessage + " url:" + str + " --> 短播放失败了", true);
        setLoading(false);
        Integer errorCode3 = playError.getErrorCode();
        if ((errorCode3 != null && errorCode3.intValue() == 2001) || ((errorCode = playError.getErrorCode()) != null && errorCode.intValue() == 2002)) {
            X();
        }
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e eVar) {
        f.a.s(this, tnPlayerType, eVar);
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        g gVar;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f66551a;
        ShorttvModel.UGCVideo uGCVideo = this.f66554d;
        a.C0299a.f(aVar, str, "player- onPlayerReset data: " + uGCVideo, false, 4, (Object) null);
        setKeepScreenOn(false);
        this.f66564n = false;
        ShortTvDetailListFragment shortTvDetailListFragment = this.f66555e;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.P0(false);
        }
        this.D = false;
        this.E = false;
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            cVar.e(true, false);
        }
        AppCompatImageView appCompatImageView = this.f66553c.f75813i;
        Intrinsics.g(appCompatImageView, "ivCover");
        ct.b.d(appCompatImageView);
        String str2 = this.f66551a;
        a.C0299a.f(aVar, str2, "onPlayerReset   visible  " + this, false, 4, (Object) null);
        AppCompatImageView appCompatImageView2 = this.f66553c.f75815k;
        Intrinsics.g(appCompatImageView2, "ivPlayStatus");
        ct.b.b(appCompatImageView2);
        g gVar2 = this.f66559i;
        if (gVar2 != null) {
            gVar2.removePlayerListener(this);
        }
        ut.c cVar2 = this.f66563m;
        if (!(cVar2 == null || (gVar = this.f66559i) == null)) {
            gVar.removePlayerListener(cVar2);
        }
        this.f66559i = null;
        this.f66560j = null;
        this.f66561k = null;
        this.f66567q = 0;
        d0(0);
        e0(100);
    }

    public void onPrepare(ao.e eVar) {
        long j11;
        LiveData D2;
        ShortTvInnerPlayBean shortTvInnerPlayBean;
        ShorttvModel.UGCVideo uGCVideo;
        if (!this.E) {
            this.E = true;
            g gVar = this.f66559i;
            if (gVar != null) {
                j11 = gVar.getDuration();
            } else {
                j11 = 0;
            }
            e0(j11);
            ShortTvViewModel shortTvViewModel = this.f66573w;
            if (!(shortTvViewModel == null || (D2 = shortTvViewModel.D()) == null || (shortTvInnerPlayBean = (ShortTvInnerPlayBean) D2.f()) == null || (uGCVideo = this.f66554d) == null || shortTvInnerPlayBean.getPosition() != uGCVideo.getEp())) {
                long progress = shortTvInnerPlayBean.getProgress();
                a.C0299a.f(lg.a.f27369a, this.f66551a, "player- onPrepare, duration = " + this.f66553c.f75825u.getProgress() + ", progress = " + progress + "  this = " + this, false, 4, (Object) null);
                if (progress > 0) {
                    this.f66567q = progress;
                    g gVar2 = this.f66559i;
                    if (gVar2 != null) {
                        gVar2.seekTo(progress);
                    }
                }
                ShortTvViewModel shortTvViewModel2 = this.f66573w;
                if (shortTvViewModel2 != null) {
                    shortTvViewModel2.m();
                }
            }
            setKeepScreenOn(true);
        }
    }

    public void onProgress(long j11, ao.e eVar) {
        g gVar;
        long j12;
        g gVar2;
        if (!this.f66565o) {
            long max = (long) this.f66553c.f75825u.getMax();
            if (max <= 0 || max == 100 || (gVar2 = this.f66559i) == null || max != gVar2.getDuration()) {
                g gVar3 = this.f66559i;
                if (gVar3 != null) {
                    j12 = gVar3.getDuration();
                } else {
                    j12 = 0;
                }
                if (j12 <= 0) {
                    a.C0299a.f(lg.a.f27369a, this.f66551a, "onProgress- duration <= 0, return", false, 4, (Object) null);
                    return;
                }
                e0(j12);
            }
            ut.c cVar = this.f66563m;
            if (cVar != null) {
                f.a.z(cVar, j11, (ao.e) null, 2, (Object) null);
            }
            d0(j11);
            setLoading(false);
            if (j11 > 0) {
                AppCompatImageView appCompatImageView = this.f66553c.f75813i;
                Intrinsics.g(appCompatImageView, "ivCover");
                if (appCompatImageView.getVisibility() == 0 && (gVar = this.f66559i) != null && gVar.isPlaying()) {
                    a.C0299a.f(lg.a.f27369a, this.f66551a, "onProgress-progress>= cover gone", false, 4, (Object) null);
                    AppCompatImageView appCompatImageView2 = this.f66553c.f75813i;
                    Intrinsics.g(appCompatImageView2, "ivCover");
                    ct.b.b(appCompatImageView2);
                }
            }
        }
    }

    public void onRenderFirstFrame() {
        boolean z10;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f66551a;
        AppCompatImageView appCompatImageView = this.f66553c.f75813i;
        Intrinsics.g(appCompatImageView, "ivCover");
        if (appCompatImageView.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.C0299a.f(aVar, str, "player-   viewBinding.ivCover.isVisible:" + z10 + " onRenderFirstFrame" + this, false, 4, (Object) null);
        if (!this.D) {
            this.D = true;
            ut.c cVar = this.f66563m;
            if (cVar != null) {
                cVar.onRenderFirstFrame();
            }
        }
        setLoading(false);
        AppCompatImageView appCompatImageView2 = this.f66553c.f75813i;
        Intrinsics.g(appCompatImageView2, "ivCover");
        ct.b.b(appCompatImageView2);
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.a(this, subtitleDownloadTable);
    }

    public void onStateChanged(u uVar, Lifecycle.Event event) {
        g gVar;
        st.e N;
        ShortTvDetailListFragment shortTvDetailListFragment;
        Lifecycle lifecycle;
        Intrinsics.h(uVar, EventConstants.KEY_SOURCE);
        Intrinsics.h(event, NotificationCompat.CATEGORY_EVENT);
        int i11 = a.f66577a[event.ordinal()];
        if (i11 == 1) {
            this.f66566p = true;
            a.C0299a.f(lg.a.f27369a, this.f66551a, "player- onPause", false, 4, (Object) null);
            ShortTvViewModel shortTvViewModel = this.f66573w;
            if ((shortTvViewModel == null || (N = shortTvViewModel.N()) == null || !N.f(this.f66559i)) && (gVar = this.f66559i) != null) {
                gVar.pause();
            }
        } else if (i11 == 2) {
            this.f66566p = false;
            if (!this.f66564n && (shortTvDetailListFragment = this.f66555e) != null && shortTvDetailListFragment.isVisible()) {
                a.C0299a.f(lg.a.f27369a, this.f66551a, "ON_RESUME", false, 4, (Object) null);
                post(new x(this));
            }
            U();
        } else if (i11 == 5) {
            ShortTvDetailListFragment shortTvDetailListFragment2 = this.f66555e;
            if (!(shortTvDetailListFragment2 == null || (lifecycle = shortTvDetailListFragment2.getLifecycle()) == null)) {
                lifecycle.d(this);
            }
            ut.c cVar = this.f66563m;
            if (cVar != null) {
                cVar.i();
            }
            g gVar2 = this.f66559i;
            if (gVar2 != null) {
                gVar2.removePlayerListener(this);
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
        GestureDetector gestureDetector = this.f66562l;
        if (gestureDetector == null || !gestureDetector.onTouchEvent(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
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

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.b(this, subtitleDownloadTable);
    }

    public void onVideoPause(ao.e eVar) {
        a.C0299a.f(lg.a.f27369a, this.f66551a, "player- onVideoPause", false, 4, (Object) null);
        if (this.f66564n) {
            AppCompatImageView appCompatImageView = this.f66553c.f75815k;
            Intrinsics.g(appCompatImageView, "ivPlayStatus");
            appCompatImageView.setVisibility(0);
        }
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            f.a.G(cVar, (ao.e) null, 1, (Object) null);
        }
        setKeepScreenOn(false);
        Y();
    }

    public void onVideoSizeChanged(int i11, int i12) {
        h0(Integer.valueOf(i11), Integer.valueOf(i12));
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f66551a;
        a.C0299a.f(aVar, str, "onVideoSizeChanged " + this, false, 4, (Object) null);
    }

    public void onVideoStart(ao.e eVar) {
        a.C0299a.f(lg.a.f27369a, this.f66551a, "player- onVideoStart", false, 4, (Object) null);
        onPrepare(eVar);
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            f.a.J(cVar, (ao.e) null, 1, (Object) null);
        }
        AppCompatImageView appCompatImageView = this.f66553c.f75815k;
        Intrinsics.g(appCompatImageView, "ivPlayStatus");
        appCompatImageView.setVisibility(8);
        setLoading(false);
        setKeepScreenOn(true);
        w();
    }

    public final void reset() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f66551a;
        ShorttvModel.UGCVideo uGCVideo = this.f66554d;
        a.C0299a.f(aVar, str, "playNewMedia data: " + uGCVideo, false, 4, (Object) null);
        setKeepScreenOn(false);
        this.f66564n = false;
        ShortTvDetailListFragment shortTvDetailListFragment = this.f66555e;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.P0(false);
        }
        this.D = false;
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            cVar.e(true, false);
        }
        AppCompatImageView appCompatImageView = this.f66553c.f75815k;
        Intrinsics.g(appCompatImageView, "ivPlayStatus");
        ct.b.b(appCompatImageView);
        this.f66567q = 0;
        d0(0);
        e0(100);
    }

    /* JADX WARNING: type inference failed for: r8v3, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r9v11, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setData(com.transsion.shorttv_pugc.ShorttvModel.UGCVideo r31, com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment r32, java.lang.Integer r33, boolean r34, java.lang.String r35, java.lang.String r36, boolean r37, boolean r38) {
        /*
            r30 = this;
            r0 = r30
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r35
            r5 = 0
            r6 = 1
            java.lang.String r7 = "item"
            kotlin.jvm.internal.Intrinsics.h(r1, r7)
            java.lang.String r7 = "fragment"
            kotlin.jvm.internal.Intrinsics.h(r2, r7)
            lg.a$a r8 = lg.a.f27369a
            java.lang.String r9 = r0.f66551a
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection r7 = r31.getBelongToCollection()
            r14 = 0
            if (r7 == 0) goto L_0x0026
            java.lang.Integer r7 = r7.getPosition()
            goto L_0x0027
        L_0x0026:
            r7 = r14
        L_0x0027:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "setData position:"
            r10.append(r11)
            r10.append(r3)
            java.lang.String r11 = "  ep:"
            r10.append(r11)
            r10.append(r7)
            java.lang.String r7 = " item:"
            r10.append(r7)
            r10.append(r1)
            java.lang.String r7 = " "
            r10.append(r7)
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            r12 = 4
            r13 = 0
            r11 = 0
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
            r0.f66554d = r1
            r0.f66555e = r2
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r34)
            r0.f66556f = r7
            r0.f66558h = r4
            r0.f66557g = r3
            ms.j0 r3 = r0.f66553c
            androidx.constraintlayout.widget.Group r3 = r3.f75810f
            int[] r3 = r3.getReferencedIds()
            ms.j0 r7 = r0.f66553c
            androidx.constraintlayout.widget.Group r7 = r7.f75810f
            r7.setReferencedIds(r3)
            androidx.fragment.app.FragmentActivity r3 = r32.getActivity()
            if (r3 == 0) goto L_0x008e
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r7 = r0.getViewModel(r3)
            r0.f66573w = r7
            androidx.lifecycle.v0 r7 = new androidx.lifecycle.v0
            r7.<init>((androidx.lifecycle.y0) r3)
            java.lang.Class<xt.a> r3 = xt.a.class
            androidx.lifecycle.t0 r3 = r7.a(r3)
            xt.a r3 = (xt.a) r3
            r0.f66574x = r3
        L_0x008e:
            androidx.lifecycle.Lifecycle r3 = r32.getLifecycle()
            r3.a(r0)
            if (r37 != 0) goto L_0x00a0
            ut.c r3 = new ut.c
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r7 = r0.f66573w
            r3.<init>(r2, r7)
            r0.f66563m = r3
        L_0x00a0:
            ut.c r3 = r0.f66563m
            if (r3 == 0) goto L_0x00a7
            r3.l(r4)
        L_0x00a7:
            ut.c r3 = r0.f66563m
            if (r3 == 0) goto L_0x00b0
            r4 = r36
            r3.k(r4)
        L_0x00b0:
            ut.c r3 = r0.f66563m
            if (r3 == 0) goto L_0x00bb
            java.lang.String r4 = r32.getPageName()
            r3.r(r4)
        L_0x00bb:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r3 = r0.f66554d
            if (r3 == 0) goto L_0x02bb
            boolean r3 = r3.isDataNotComplete()
            if (r3 != 0) goto L_0x02bb
            ut.c r3 = r0.f66563m
            if (r3 == 0) goto L_0x00ce
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r4 = r0.f66554d
            r3.s(r4)
        L_0x00ce:
            ut.c r3 = r0.f66563m
            java.lang.String r4 = ""
            if (r3 == 0) goto L_0x00e2
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r7 = r0.f66573w
            if (r7 == 0) goto L_0x00de
            java.lang.String r7 = r7.I()
            if (r7 != 0) goto L_0x00df
        L_0x00de:
            r7 = r4
        L_0x00df:
            r3.n(r7)
        L_0x00e2:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r3 = r0.f66554d
            if (r3 == 0) goto L_0x00f1
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection r3 = r3.getBelongToCollection()
            if (r3 == 0) goto L_0x00f1
            java.lang.Integer r3 = r3.getPosition()
            goto L_0x00f2
        L_0x00f1:
            r3 = r14
        L_0x00f2:
            java.lang.String r3 = com.transsion.shorttv_pugc.utils.ShortTvExtKt.n(r3)
            android.text.SpannableStringBuilder r7 = new android.text.SpannableStringBuilder
            r7.<init>()
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 29
            if (r8 < r9) goto L_0x0112
            android.text.style.ImageSpan r9 = new android.text.style.ImageSpan
            android.content.Context r10 = r30.getContext()
            com.transsion.shorttv_pugc.ShorttvModel r11 = com.transsion.shorttv_pugc.ShorttvModel.f65932a
            int r11 = r11.a()
            r12 = 2
            r9.<init>(r10, r11, r12)
            goto L_0x0121
        L_0x0112:
            android.text.style.ImageSpan r9 = new android.text.style.ImageSpan
            android.content.Context r10 = r30.getContext()
            com.transsion.shorttv_pugc.ShorttvModel r11 = com.transsion.shorttv_pugc.ShorttvModel.f65932a
            int r11 = r11.a()
            r9.<init>(r10, r11, r6)
        L_0x0121:
            r10 = 33
            r7.setSpan(r9, r5, r5, r10)
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r9 = r0.f66554d
            if (r9 == 0) goto L_0x012f
            java.lang.String r9 = r9.getTitle()
            goto L_0x0130
        L_0x012f:
            r9 = r14
        L_0x0130:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r10 = r0.f66554d
            if (r10 == 0) goto L_0x013d
            int r10 = r10.videoUGCPosition()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            goto L_0x013e
        L_0x013d:
            r10 = r14
        L_0x013e:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "ShortTV • "
            r11.append(r12)
            r11.append(r9)
            java.lang.String r9 = " / EP"
            r11.append(r9)
            r11.append(r10)
            java.lang.String r9 = r11.toString()
            r7.append(r9)
            ms.j0 r9 = r0.f66553c
            androidx.appcompat.widget.AppCompatTextView r9 = r9.f75829y
            r9.setText(r7)
            r9.setText(r7)
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r7 = r0.f66554d
            if (r7 == 0) goto L_0x01b1
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCreator r7 = r7.getCreator()
            if (r7 == 0) goto L_0x01b1
            androidx.fragment.app.FragmentActivity r16 = r32.getActivity()
            if (r16 != 0) goto L_0x0175
            goto L_0x01b1
        L_0x0175:
            et.b$a r15 = et.b.f72960a
            ms.j0 r2 = r0.f66553c
            com.google.android.material.imageview.ShapeableImageView r2 = r2.f75817m
            java.lang.String r9 = "ivShortCover"
            kotlin.jvm.internal.Intrinsics.g(r2, r9)
            java.lang.String r9 = r7.getAvatar()
            if (r9 != 0) goto L_0x0189
            r18 = r4
            goto L_0x018b
        L_0x0189:
            r18 = r9
        L_0x018b:
            r28 = 4088(0xff8, float:5.729E-42)
            r29 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r17 = r2
            et.b.a.n(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            ms.j0 r2 = r0.f66553c
            androidx.appcompat.widget.AppCompatTextView r2 = r2.C
            java.lang.String r4 = r7.getNickname()
            r2.setText(r4)
        L_0x01b1:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r2 = r0.f66554d
            kotlin.jvm.internal.Intrinsics.e(r2)
            r0.T(r3, r2)
            r2 = 30
            if (r8 < r2) goto L_0x02a8
            android.content.Context r2 = r30.getContext()
            java.lang.String r3 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.Intrinsics.f(r2, r3)
            android.app.Activity r2 = (android.app.Activity) r2
            android.view.Window r2 = r2.getWindow()
            if (r2 == 0) goto L_0x02a8
            android.view.View r3 = r2.getDecorView()
            android.view.WindowInsets r3 = r3.getRootWindowInsets()
            if (r3 == 0) goto L_0x02a8
            int r4 = android.view.WindowInsets.Type.tappableElement()
            android.graphics.Insets r3 = r3.getInsets(r4)
            if (r3 == 0) goto L_0x02a8
            boolean r2 = com.blankj.utilcode.util.d.e(r2)
            if (r2 == 0) goto L_0x01ef
            int r2 = com.blankj.utilcode.util.d.a()
            if (r2 <= r6) goto L_0x01ef
            goto L_0x01f0
        L_0x01ef:
            r6 = r5
        L_0x01f0:
            r2 = 1098907648(0x41800000, float:16.0)
            int r2 = com.blankj.utilcode.util.i.e(r2)
            java.lang.String r4 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            java.lang.String r7 = "progressGuideline"
            if (r6 != 0) goto L_0x0259
            int r6 = r3.top
            if (r6 <= 0) goto L_0x0259
            ms.j0 r6 = r0.f66553c
            android.widget.Space r6 = r6.f75823s
            kotlin.jvm.internal.Intrinsics.g(r6, r7)
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            if (r7 == 0) goto L_0x0253
            androidx.constraintlayout.widget.ConstraintLayout$b r7 = (androidx.constraintlayout.widget.ConstraintLayout.b) r7
            android.view.ViewGroup$LayoutParams r4 = r30.getLayoutParams()
            boolean r8 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L_0x021c
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            goto L_0x021d
        L_0x021c:
            r4 = r14
        L_0x021d:
            if (r4 == 0) goto L_0x0222
            int r4 = r4.leftMargin
            goto L_0x0223
        L_0x0222:
            r4 = r5
        L_0x0223:
            android.view.ViewGroup$LayoutParams r8 = r30.getLayoutParams()
            boolean r9 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r9 == 0) goto L_0x022e
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            goto L_0x022f
        L_0x022e:
            r8 = r14
        L_0x022f:
            if (r8 == 0) goto L_0x0234
            int r8 = r8.topMargin
            goto L_0x0235
        L_0x0234:
            r8 = r5
        L_0x0235:
            android.view.ViewGroup$LayoutParams r9 = r30.getLayoutParams()
            boolean r10 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L_0x0240
            r14 = r9
            android.view.ViewGroup$MarginLayoutParams r14 = (android.view.ViewGroup.MarginLayoutParams) r14
        L_0x0240:
            if (r14 == 0) goto L_0x0244
            int r5 = r14.rightMargin
        L_0x0244:
            int r3 = r3.top
            int r2 = kotlin.ranges.RangesKt.f(r2, r3)
            r7.setMargins(r4, r8, r5, r2)
            r6.setLayoutParams(r7)
            goto L_0x02a8
        L_0x0253:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            r1.<init>(r4)
            throw r1
        L_0x0259:
            ms.j0 r3 = r0.f66553c
            android.widget.Space r3 = r3.f75823s
            kotlin.jvm.internal.Intrinsics.g(r3, r7)
            android.view.ViewGroup$LayoutParams r6 = r3.getLayoutParams()
            if (r6 == 0) goto L_0x02a2
            androidx.constraintlayout.widget.ConstraintLayout$b r6 = (androidx.constraintlayout.widget.ConstraintLayout.b) r6
            android.view.ViewGroup$LayoutParams r4 = r30.getLayoutParams()
            boolean r7 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r7 == 0) goto L_0x0273
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            goto L_0x0274
        L_0x0273:
            r4 = r14
        L_0x0274:
            if (r4 == 0) goto L_0x0279
            int r4 = r4.leftMargin
            goto L_0x027a
        L_0x0279:
            r4 = r5
        L_0x027a:
            android.view.ViewGroup$LayoutParams r7 = r30.getLayoutParams()
            boolean r8 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L_0x0285
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            goto L_0x0286
        L_0x0285:
            r7 = r14
        L_0x0286:
            if (r7 == 0) goto L_0x028b
            int r7 = r7.topMargin
            goto L_0x028c
        L_0x028b:
            r7 = r5
        L_0x028c:
            android.view.ViewGroup$LayoutParams r8 = r30.getLayoutParams()
            boolean r9 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r9 == 0) goto L_0x0297
            r14 = r8
            android.view.ViewGroup$MarginLayoutParams r14 = (android.view.ViewGroup.MarginLayoutParams) r14
        L_0x0297:
            if (r14 == 0) goto L_0x029b
            int r5 = r14.rightMargin
        L_0x029b:
            r6.setMargins(r4, r7, r5, r2)
            r3.setLayoutParams(r6)
            goto L_0x02a8
        L_0x02a2:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            r1.<init>(r4)
            throw r1
        L_0x02a8:
            r30.i0(r31)
            r30.f0()
            r30.b0()
            r30.c0()
            r30.a0()
            r30.E()
            goto L_0x02e3
        L_0x02bb:
            int r1 = r31.videoUGCPosition()
            ms.j0 r2 = r0.f66553c
            com.transsion.shorttv_pugc.base.widget.TnTextView r2 = r2.G
            kotlin.jvm.internal.StringCompanionObject r3 = kotlin.jvm.internal.StringCompanionObject.f74635a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r1 = com.transsion.shorttv_pugc.utils.ShortTvExtKt.n(r1)
            java.lang.Object[] r3 = new java.lang.Object[r6]
            r3[r5] = r1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r3, r6)
            java.lang.String r3 = "EP%s"
            java.lang.String r1 = java.lang.String.format(r3, r1)
            java.lang.String r3 = "format(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r3)
            r2.setText(r1)
        L_0x02e3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView.setData(com.transsion.shorttv_pugc.ShorttvModel$UGCVideo, com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment, java.lang.Integer, boolean, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public void setPagerLayoutManager(PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(pagerLayoutManager, "pagerLayoutManager");
        this.f66561k = pagerLayoutManager;
    }

    public final void setVideoUrl(String str) {
        Intrinsics.h(str, "url");
    }

    public final void showEpisodeListDialog() {
        ShortTvDetailListFragment shortTvDetailListFragment = this.f66555e;
        Intrinsics.f(shortTvDetailListFragment, "null cannot be cast to non-null type com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment");
        shortTvDetailListFragment.Q0();
    }

    public void updateShortTvInfo(g gVar, ORPlayerView oRPlayerView, ShorttvModel.UGCVideo uGCVideo) {
        String str;
        String str2;
        a.C0299a aVar = lg.a.f27369a;
        String str3 = this.f66551a;
        Integer num = this.f66557g;
        ShorttvModel.UGCVideo uGCVideo2 = this.f66554d;
        if (uGCVideo2 != null) {
            str = uGCVideo2.getUgcVideoId();
        } else {
            str = null;
        }
        aVar.u(str3, "updateShortTvInfo:" + num + " ugcVideoId:" + str, true);
        if (uGCVideo != null) {
            str2 = uGCVideo.getPlayUrl();
        } else {
            str2 = null;
        }
        if (str2 == null) {
            aVar.c(this.f66551a, "onPageSelect position:" + this.f66557g + " item is null ", true);
            if (gVar != null) {
                gVar.pause();
                return;
            }
            return;
        }
        if (gVar != null) {
            gVar.setPlayerListener(this);
        }
        if (oRPlayerView != null) {
            v(oRPlayerView, (Video) null);
            a.C0299a.f(aVar, this.f66551a, "addView-----", false, 4, (Object) null);
        }
        videoStartPrepare(this.f66572v);
        String playUrl = uGCVideo.getPlayUrl();
        if (playUrl != null) {
            a.C0299a.r(aVar, this.f66551a, new String[]{"------seekTo url=" + playUrl + " "}, false, 4, (Object) null);
            if (gVar != null) {
                gVar.seekTo(playUrl, 0);
            }
            setVideoUrl(playUrl);
        }
        if (gVar != null) {
            gVar.play();
        }
    }

    public final void videoStartPrepare(String str) {
        Integer num;
        Intrinsics.h(str, "pageFrom");
        this.D = false;
        this.f66572v = str;
        ut.c cVar = this.f66563m;
        if (cVar != null) {
            cVar.q(str);
        }
        ut.c cVar2 = this.f66563m;
        if (cVar2 != null) {
            cVar2.o("immersive_play");
        }
        ut.c cVar3 = this.f66563m;
        if (cVar3 != null) {
            ShorttvModel.UGCVideo uGCVideo = this.f66554d;
            if (uGCVideo != null) {
                num = Integer.valueOf(uGCVideo.getEp());
            } else {
                num = null;
            }
            cVar3.m(String.valueOf(num));
        }
        ut.c cVar4 = this.f66563m;
        if (cVar4 != null) {
            cVar4.g();
        }
        ut.c cVar5 = this.f66563m;
        if (cVar5 != null) {
            cVar5.a();
        }
        setLoading(true);
        ShortTvViewModel shortTvViewModel = this.f66573w;
        if (shortTvViewModel != null) {
            shortTvViewModel.X();
        }
    }

    /* compiled from: source */
    public static final class c implements e.a {

        /* renamed from: a  reason: collision with root package name */
        private int f66579a;

        /* renamed from: b  reason: collision with root package name */
        private int f66580b;

        /* renamed from: c  reason: collision with root package name */
        private int f66581c;

        /* renamed from: d  reason: collision with root package name */
        private String f66582d = "";

        /* renamed from: e  reason: collision with root package name */
        private int f66583e = a0.a(1.5f);

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f66584f;

        c(ShortTvVideoItemView shortTvVideoItemView) {
            this.f66584f = shortTvVideoItemView;
        }

        public void b(float f11, float f12) {
            int i11 = 0;
            if (!this.f66584f.f66565o) {
                PagerLayoutManager access$getPagerLayoutManager$p = this.f66584f.f66561k;
                if (access$getPagerLayoutManager$p != null) {
                    access$getPagerLayoutManager$p.W(false);
                }
                this.f66579a = this.f66584f.f66553c.f75822r.getProgress();
                AppCompatSeekBar appCompatSeekBar = this.f66584f.f66553c.f75825u;
                Intrinsics.g(appCompatSeekBar, "seekBar");
                ct.b.d(appCompatSeekBar);
                ProgressBar progressBar = this.f66584f.f66553c.f75822r;
                Intrinsics.g(progressBar, "progressBar");
                ct.b.b(progressBar);
                this.f66581c = this.f66584f.f66553c.f75822r.getWidth();
                int max = this.f66584f.f66553c.f75822r.getMax();
                this.f66580b = max;
                this.f66582d = j.a(max);
            }
            this.f66584f.f66565o = true;
            float f13 = f12 - f11;
            int i12 = this.f66580b;
            int i13 = (int) (((float) this.f66579a) + ((f13 * ((float) i12)) / ((float) this.f66581c)));
            if (i13 >= 0) {
                if (i13 > i12) {
                    i11 = i12;
                } else {
                    i11 = i13;
                }
            }
            this.f66584f.d0((long) i11);
        }

        public void e() {
            String str;
            g access$getOrPlayer$p;
            PagerLayoutManager access$getPagerLayoutManager$p = this.f66584f.f66561k;
            if (access$getPagerLayoutManager$p != null) {
                access$getPagerLayoutManager$p.W(true);
            }
            if (this.f66584f.f66565o) {
                this.f66584f.f66565o = false;
                AppCompatSeekBar appCompatSeekBar = this.f66584f.f66553c.f75825u;
                Intrinsics.g(appCompatSeekBar, "seekBar");
                ct.b.b(appCompatSeekBar);
                ProgressBar progressBar = this.f66584f.f66553c.f75822r;
                Intrinsics.g(progressBar, "progressBar");
                ct.b.d(progressBar);
                long progress = (long) this.f66584f.f66553c.f75822r.getProgress();
                ShorttvModel.UGCVideo access$getData$p = this.f66584f.f66554d;
                if (access$getData$p != null) {
                    str = access$getData$p.getPlayUrl();
                } else {
                    str = null;
                }
                if (str != null) {
                    g access$getOrPlayer$p2 = this.f66584f.f66559i;
                    if (access$getOrPlayer$p2 != null) {
                        access$getOrPlayer$p2.seekTo(progress);
                    }
                    g access$getOrPlayer$p3 = this.f66584f.f66559i;
                    if (!(access$getOrPlayer$p3 == null || access$getOrPlayer$p3.isPlaying() || (access$getOrPlayer$p = this.f66584f.f66559i) == null)) {
                        access$getOrPlayer$p.play();
                    }
                    ut.c access$getDotLayer$p = this.f66584f.f66563m;
                    if (access$getDotLayer$p != null) {
                        access$getDotLayer$p.h();
                        return;
                    }
                    return;
                }
                a.C0299a.f(lg.a.f27369a, this.f66584f.f66551a, "数据还没有拉下来，不进行seek", false, 4, (Object) null);
            }
        }

        public void onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
        }

        public void onLongPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
        }

        public void a() {
        }

        public void c(float f11, float f12) {
        }

        public void d(float f11, float f12) {
        }
    }

    public void onAudioTrackChange() {
    }

    public void onGetDubsInfo() {
    }

    public void onLoopingStart() {
    }

    public void onSetDataSource() {
    }

    public void updateLockState(ShorttvModel.UGCVideo uGCVideo) {
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvVideoItemView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvVideoItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
