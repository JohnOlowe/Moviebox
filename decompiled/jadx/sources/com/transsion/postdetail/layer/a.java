package com.transsion.postdetail.layer;

import android.view.View;
import ao.e;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.videofloat.bean.FloatActionType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import lg.a;
import vo.d;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f57782a = "LayerManager";

    /* renamed from: b  reason: collision with root package name */
    private final List f57783b = new ArrayList();

    /* renamed from: com.transsion.postdetail.layer.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public /* synthetic */ class C0695a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f57784a;

        /* JADX WARNING: Can't wrap try/catch for region: R(102:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|(2:99|100)|101|103) */
        /* JADX WARNING: Can't wrap try/catch for region: R(103:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|103) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0082 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x008c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0096 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00a0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00aa */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00be */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00c8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00d2 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x00dc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00e6 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00fa */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0104 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x010e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x0118 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x0122 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x0136 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0140 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x014a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0154 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x015e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x0168 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x0172 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:77:0x017c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:79:0x0186 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:81:0x0190 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:83:0x019a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:85:0x01a4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:87:0x01ae */
        /* JADX WARNING: Missing exception handler attribute for start block: B:89:0x01b8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:91:0x01c2 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:93:0x01cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:95:0x01d6 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:97:0x01e0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:99:0x01ea */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.postdetail.layer.listener.LayerFlag[] r0 = com.transsion.postdetail.layer.listener.LayerFlag.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SET_PLAYER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SET_PARAMS     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SET_MANAGER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.INIT_PLAY     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.RENDER_FIRST_FRAME     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.COMPLETION     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.VIDEO_SIZE_CHANGED     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.LOADING_BEGIN     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.LOADING_END     // Catch:{ NoSuchFieldError -> 0x005a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.VIDEO_START     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.VIDEO_PAUSE     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.PROGRESS     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.PLAY_ERROR     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.LOOPING_START     // Catch:{ NoSuchFieldError -> 0x008c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008c }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008c }
            L_0x008c:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.PLAYER_RESET     // Catch:{ NoSuchFieldError -> 0x0096 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0096 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0096 }
            L_0x0096:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.INIT_VIEW     // Catch:{ NoSuchFieldError -> 0x00a0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a0 }
            L_0x00a0:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.INIT_VIEW_TYPE     // Catch:{ NoSuchFieldError -> 0x00aa }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00aa }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00aa }
            L_0x00aa:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.INIT_DATA     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.ADD_SURFACE     // Catch:{ NoSuchFieldError -> 0x00be }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00be }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00be }
            L_0x00be:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SCREEN_ORIENTATION_CHANGED     // Catch:{ NoSuchFieldError -> 0x00c8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c8 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c8 }
            L_0x00c8:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.LOCAL_UI_CHANGED     // Catch:{ NoSuchFieldError -> 0x00d2 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d2 }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d2 }
            L_0x00d2:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.LAYER_EVENT     // Catch:{ NoSuchFieldError -> 0x00dc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00dc }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00dc }
            L_0x00dc:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.UPDATE_DATA     // Catch:{ NoSuchFieldError -> 0x00e6 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e6 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e6 }
            L_0x00e6:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.UPDATE_DOWNLOAD_DATA     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.UPDATE_TITLE     // Catch:{ NoSuchFieldError -> 0x00fa }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fa }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fa }
            L_0x00fa:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.BACK_PRESSED     // Catch:{ NoSuchFieldError -> 0x0104 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0104 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0104 }
            L_0x0104:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.FRAGMENT_RESUME     // Catch:{ NoSuchFieldError -> 0x010e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x010e }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x010e }
            L_0x010e:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.FRAGMENT_PAUSE     // Catch:{ NoSuchFieldError -> 0x0118 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0118 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0118 }
            L_0x0118:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.FRAGMENT_STOP     // Catch:{ NoSuchFieldError -> 0x0122 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0122 }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0122 }
            L_0x0122:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.RELEASE_PLAYER     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.FRAGMENT_DESTROY     // Catch:{ NoSuchFieldError -> 0x0136 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0136 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0136 }
            L_0x0136:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.BOTTOM_CONTROL     // Catch:{ NoSuchFieldError -> 0x0140 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0140 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0140 }
            L_0x0140:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SUBTITLE_CONTROL     // Catch:{ NoSuchFieldError -> 0x014a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x014a }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x014a }
            L_0x014a:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.DOWNLOAD_PROGRESS     // Catch:{ NoSuchFieldError -> 0x0154 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0154 }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0154 }
            L_0x0154:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.DOWNLOAD_SPEED     // Catch:{ NoSuchFieldError -> 0x015e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015e }
                r2 = 35
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015e }
            L_0x015e:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.DOWNLOAD_CALLBACK     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r2 = 36
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SHOW_TOAST     // Catch:{ NoSuchFieldError -> 0x0172 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0172 }
                r2 = 37
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0172 }
            L_0x0172:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.REMOVE_TOAST     // Catch:{ NoSuchFieldError -> 0x017c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x017c }
                r2 = 38
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x017c }
            L_0x017c:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.NETWORK_CHANGE     // Catch:{ NoSuchFieldError -> 0x0186 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0186 }
                r2 = 39
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0186 }
            L_0x0186:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.PLAYER_TIMEOUT_TIPS     // Catch:{ NoSuchFieldError -> 0x0190 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0190 }
                r2 = 40
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0190 }
            L_0x0190:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.REQUEST_FORYOU     // Catch:{ NoSuchFieldError -> 0x019a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x019a }
                r2 = 41
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x019a }
            L_0x019a:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SERIES_INIT     // Catch:{ NoSuchFieldError -> 0x01a4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a4 }
                r2 = 42
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01a4 }
            L_0x01a4:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SERIES_EVENT     // Catch:{ NoSuchFieldError -> 0x01ae }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ae }
                r2 = 43
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01ae }
            L_0x01ae:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SERIES_PLAY     // Catch:{ NoSuchFieldError -> 0x01b8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b8 }
                r2 = 44
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01b8 }
            L_0x01b8:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SERIES_LOCAL2NET     // Catch:{ NoSuchFieldError -> 0x01c2 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01c2 }
                r2 = 45
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01c2 }
            L_0x01c2:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.UPDATE_SPEED     // Catch:{ NoSuchFieldError -> 0x01cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01cc }
                r2 = 46
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01cc }
            L_0x01cc:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.UPDATE_ROTATION     // Catch:{ NoSuchFieldError -> 0x01d6 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01d6 }
                r2 = 47
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01d6 }
            L_0x01d6:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.SHOW_FLOAT_2_WINDOW     // Catch:{ NoSuchFieldError -> 0x01e0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01e0 }
                r2 = 48
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01e0 }
            L_0x01e0:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.INTO_PIP     // Catch:{ NoSuchFieldError -> 0x01ea }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ea }
                r2 = 49
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01ea }
            L_0x01ea:
                com.transsion.postdetail.layer.listener.LayerFlag r1 = com.transsion.postdetail.layer.listener.LayerFlag.PLAYER_FOREGROUND     // Catch:{ NoSuchFieldError -> 0x01f4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01f4 }
                r2 = 50
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01f4 }
            L_0x01f4:
                f57784a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.layer.a.C0695a.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class b implements vo.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f57785a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LayerFlag f57786b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object[] f57787c;

        b(a aVar, LayerFlag layerFlag, Object[] objArr) {
            this.f57785a = aVar;
            this.f57786b = layerFlag;
            this.f57787c = objArr;
        }

        public boolean a(Object obj) {
            Intrinsics.h(obj, "data");
            return obj instanceof BaseLayer;
        }

        /* renamed from: c */
        public void b(BaseLayer baseLayer) {
            Intrinsics.h(baseLayer, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            a aVar = this.f57785a;
            LayerFlag layerFlag = this.f57786b;
            Object[] objArr = this.f57787c;
            aVar.i(baseLayer, layerFlag, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* compiled from: source */
    public static final class c implements vo.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f57788a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LayerFlag f57789b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object[] f57790c;

        c(a aVar, LayerFlag layerFlag, Object[] objArr) {
            this.f57788a = aVar;
            this.f57789b = layerFlag;
            this.f57790c = objArr;
        }

        public boolean a(Object obj) {
            Intrinsics.h(obj, "data");
            return obj instanceof f;
        }

        /* renamed from: c */
        public void b(f fVar) {
            Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            a aVar = this.f57788a;
            LayerFlag layerFlag = this.f57789b;
            Object[] objArr = this.f57790c;
            aVar.k(fVar, layerFlag, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* compiled from: source */
    public static final class d implements vo.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f57791a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LayerFlag f57792b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object[] f57793c;

        d(a aVar, LayerFlag layerFlag, Object[] objArr) {
            this.f57791a = aVar;
            this.f57792b = layerFlag;
            this.f57793c = objArr;
        }

        public boolean a(Object obj) {
            Intrinsics.h(obj, "data");
            return obj instanceof vo.d;
        }

        /* renamed from: c */
        public void b(vo.d dVar) {
            Intrinsics.h(dVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            a aVar = this.f57791a;
            LayerFlag layerFlag = this.f57792b;
            Object[] objArr = this.f57793c;
            aVar.j(dVar, layerFlag, Arrays.copyOf(objArr, objArr.length));
        }
    }

    private final void f(vo.a aVar) {
        if (!this.f57783b.isEmpty()) {
            ArrayList<BaseLayer> arrayList = new ArrayList<>();
            for (Object next : this.f57783b) {
                if (aVar.a((BaseLayer) next)) {
                    arrayList.add(next);
                }
            }
            for (BaseLayer b11 : arrayList) {
                try {
                    aVar.b(b11);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void i(BaseLayer baseLayer, LayerFlag layerFlag, Object... objArr) {
        int i11 = C0695a.f57784a[layerFlag.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3 && objArr.length == 1) {
                    a aVar = objArr[0];
                    Intrinsics.f(aVar, "null cannot be cast to non-null type com.transsion.postdetail.layer.LayerManager");
                    baseLayer.L(aVar);
                }
            } else if (objArr.length == 2) {
                String str = objArr[0];
                Intrinsics.f(str, "null cannot be cast to non-null type kotlin.String");
                PostSubjectItem postSubjectItem = objArr[1];
                Intrinsics.f(postSubjectItem, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.PostSubjectItem");
                baseLayer.N(str, postSubjectItem);
            }
        } else if (objArr.length == 2) {
            g gVar = objArr[0];
            Intrinsics.f(gVar, "null cannot be cast to non-null type com.transsion.player.orplayer.ORPlayer");
            ORPlayerView oRPlayerView = objArr[1];
            Intrinsics.f(oRPlayerView, "null cannot be cast to non-null type com.transsion.player.ui.ORPlayerView");
            baseLayer.M(gVar, oRPlayerView);
        }
    }

    /* access modifiers changed from: private */
    public final void j(vo.d dVar, LayerFlag layerFlag, Object... objArr) {
        Object X2;
        Object X3;
        Object X4;
        switch (C0695a.f57784a[layerFlag.ordinal()]) {
            case 16:
                if (objArr.length == 2) {
                    View view = objArr[0];
                    Intrinsics.f(view, "null cannot be cast to non-null type android.view.View");
                    Boolean bool = objArr[1];
                    Intrinsics.f(bool, "null cannot be cast to non-null type kotlin.Boolean");
                    dVar.y(view, bool.booleanValue());
                    return;
                }
                return;
            case 17:
                if (objArr.length == 2) {
                    View view2 = objArr[0];
                    Intrinsics.f(view2, "null cannot be cast to non-null type android.view.View");
                    LocalUiType localUiType = objArr[1];
                    Intrinsics.f(localUiType, "null cannot be cast to non-null type com.transsion.postdetail.layer.local.LocalUiType");
                    dVar.r(view2, localUiType);
                    return;
                }
                return;
            case 18:
                if (objArr.length == 5) {
                    String str = objArr[0];
                    Intrinsics.f(str, "null cannot be cast to non-null type kotlin.String");
                    String str2 = objArr[1];
                    Intrinsics.f(str2, "null cannot be cast to non-null type kotlin.String");
                    String str3 = objArr[2];
                    Intrinsics.f(str3, "null cannot be cast to non-null type kotlin.String");
                    Boolean bool2 = objArr[3];
                    Intrinsics.f(bool2, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean booleanValue = bool2.booleanValue();
                    Boolean bool3 = objArr[4];
                    Intrinsics.f(bool3, "null cannot be cast to non-null type kotlin.Boolean");
                    dVar.p(str, str2, str3, booleanValue, bool3.booleanValue());
                    return;
                }
                return;
            case 19:
                if (objArr.length == 2) {
                    Integer num = objArr[0];
                    Intrinsics.f(num, "null cannot be cast to non-null type kotlin.Int");
                    int intValue = num.intValue();
                    Integer num2 = objArr[1];
                    Intrinsics.f(num2, "null cannot be cast to non-null type kotlin.Int");
                    dVar.q(intValue, num2.intValue());
                    return;
                }
                return;
            case 20:
                if (objArr.length == 1) {
                    LocalUiType localUiType2 = objArr[0];
                    Intrinsics.f(localUiType2, "null cannot be cast to non-null type com.transsion.postdetail.layer.local.LocalUiType");
                    dVar.m(localUiType2);
                    return;
                }
                return;
            case 21:
                if (objArr.length == 1) {
                    LocalUiType localUiType3 = objArr[0];
                    Intrinsics.f(localUiType3, "null cannot be cast to non-null type com.transsion.postdetail.layer.local.LocalUiType");
                    dVar.a(localUiType3);
                    return;
                }
                return;
            case 22:
                if (objArr.length == 1) {
                    vo.b bVar = objArr[0];
                    Intrinsics.f(bVar, "null cannot be cast to non-null type com.transsion.postdetail.layer.listener.LayerEvent");
                    dVar.D(bVar);
                    return;
                }
                return;
            case 23:
                if (objArr.length == 1) {
                    PostSubjectItem postSubjectItem = objArr[0];
                    Intrinsics.f(postSubjectItem, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.PostSubjectItem");
                    dVar.w(postSubjectItem);
                    return;
                }
                return;
            case 24:
                if (objArr.length == 3) {
                    DownloadBean downloadBean = objArr[0];
                    Intrinsics.f(downloadBean, "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean");
                    String str4 = objArr[1];
                    Intrinsics.f(str4, "null cannot be cast to non-null type kotlin.String");
                    Boolean bool4 = objArr[2];
                    Intrinsics.f(bool4, "null cannot be cast to non-null type kotlin.Boolean");
                    dVar.k(downloadBean, str4, bool4.booleanValue());
                    return;
                }
                return;
            case 25:
                if (objArr.length == 1) {
                    String str5 = objArr[0];
                    Intrinsics.f(str5, "null cannot be cast to non-null type kotlin.String");
                    dVar.updateTitle(str5);
                    return;
                }
                return;
            case 26:
                if (dVar.isVisible()) {
                    dVar.onBackPressed();
                    return;
                }
                return;
            case 27:
                if (dVar.isVisible()) {
                    dVar.onViewResume();
                    return;
                }
                return;
            case 28:
                if (dVar.isVisible()) {
                    dVar.onViewPause();
                    return;
                }
                return;
            case NOTIFICATION_REDIRECT_VALUE:
                if (dVar.isVisible()) {
                    dVar.n();
                    return;
                }
                return;
            case 30:
                if (dVar.isVisible()) {
                    dVar.z();
                    return;
                }
                return;
            case TEMPLATE_HTML_SIZE_VALUE:
                dVar.c();
                return;
            case 32:
                if (objArr.length == 2) {
                    Boolean bool5 = objArr[0];
                    Intrinsics.f(bool5, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean booleanValue2 = bool5.booleanValue();
                    Boolean bool6 = objArr[1];
                    Intrinsics.f(bool6, "null cannot be cast to non-null type kotlin.Boolean");
                    dVar.b(booleanValue2, bool6.booleanValue());
                    return;
                }
                return;
            case 33:
                if (objArr.length == 1) {
                    VideoSubtitleControl videoSubtitleControl = objArr[0];
                    Intrinsics.f(videoSubtitleControl, "null cannot be cast to non-null type com.transsion.subtitle.VideoSubtitleControl");
                    dVar.A(videoSubtitleControl);
                    return;
                }
                return;
            case 34:
                if (objArr.length == 1) {
                    Object obj = objArr[0];
                    Intrinsics.f(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Int, kotlin.Int>");
                    dVar.l(TypeIntrinsics.d(obj));
                    return;
                }
                return;
            case 35:
                if (objArr.length == 1) {
                    String str6 = objArr[0];
                    Intrinsics.f(str6, "null cannot be cast to non-null type kotlin.String");
                    dVar.x(str6);
                    return;
                }
                return;
            case 36:
                if (objArr.length == 1) {
                    DownloadBean downloadBean2 = objArr[0];
                    Intrinsics.f(downloadBean2, "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean");
                    dVar.E(downloadBean2);
                    return;
                }
                return;
            case 37:
                if (objArr.length == 1) {
                    String str7 = objArr[0];
                    Intrinsics.f(str7, "null cannot be cast to non-null type kotlin.String");
                    d.a.l(dVar, str7, 0, 2, (Object) null);
                    return;
                } else if (objArr.length == 2) {
                    String str8 = objArr[0];
                    Intrinsics.f(str8, "null cannot be cast to non-null type kotlin.String");
                    Long l11 = objArr[1];
                    Intrinsics.f(l11, "null cannot be cast to non-null type kotlin.Long");
                    dVar.i(str8, l11.longValue());
                    return;
                } else {
                    return;
                }
            case 38:
                dVar.s();
                return;
            case 39:
                if (objArr.length == 1) {
                    Boolean bool7 = objArr[0];
                    Intrinsics.f(bool7, "null cannot be cast to non-null type kotlin.Boolean");
                    dVar.v(bool7.booleanValue());
                    return;
                }
                return;
            case 40:
                dVar.g();
                return;
            case 41:
                if (objArr.length == 2) {
                    Boolean bool8 = objArr[0];
                    Intrinsics.f(bool8, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean booleanValue3 = bool8.booleanValue();
                    String str9 = objArr[1];
                    Intrinsics.f(str9, "null cannot be cast to non-null type kotlin.String");
                    dVar.f(booleanValue3, str9);
                    return;
                }
                return;
            case 42:
                if (objArr.length == 2) {
                    String str10 = objArr[0];
                    Intrinsics.f(str10, "null cannot be cast to non-null type kotlin.String");
                    String str11 = objArr[1];
                    Intrinsics.f(str11, "null cannot be cast to non-null type kotlin.String");
                    dVar.h(str10, str11);
                    return;
                }
                return;
            case 43:
                if (objArr.length == 1) {
                    vo.c cVar = objArr[0];
                    Intrinsics.f(cVar, "null cannot be cast to non-null type com.transsion.postdetail.layer.listener.SeriesEvent");
                    dVar.C(cVar);
                    return;
                }
                return;
            case 44:
                if (dVar.isVisible() && objArr.length == 2) {
                    String str12 = objArr[0];
                    Intrinsics.f(str12, "null cannot be cast to non-null type kotlin.String");
                    String str13 = objArr[1];
                    Intrinsics.f(str13, "null cannot be cast to non-null type kotlin.String");
                    dVar.u(str12, str13);
                    return;
                }
                return;
            case 45:
                dVar.d();
                return;
            case 46:
                Object X5 = ArraysKt.X(objArr);
                if (X5 != null && (X5 instanceof Float)) {
                    dVar.o(((Number) X5).floatValue());
                    return;
                }
                return;
            case 47:
                Object X6 = ArraysKt.X(objArr);
                if (X6 != null && (X6 instanceof Integer)) {
                    dVar.B(((Number) X6).intValue());
                    return;
                }
                return;
            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                if (dVar.isVisible() && (X2 = ArraysKt.X(objArr)) != null && (X2 instanceof FloatActionType)) {
                    dVar.e((FloatActionType) X2);
                    return;
                }
                return;
            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                if (dVar.isVisible() && (X3 = ArraysKt.X(objArr)) != null && (X3 instanceof Boolean)) {
                    dVar.t(((Boolean) X3).booleanValue());
                    return;
                }
                return;
            case 50:
                if (dVar.isVisible() && (X4 = ArraysKt.X(objArr)) != null && (X4 instanceof Boolean)) {
                    dVar.j(((Boolean) X4).booleanValue());
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: private */
    public final void k(f fVar, LayerFlag layerFlag, Object... objArr) {
        switch (C0695a.f57784a[layerFlag.ordinal()]) {
            case 4:
                fVar.initPlayer();
                return;
            case 5:
                fVar.onRenderFirstFrame();
                return;
            case 6:
                f.a.f(fVar, (e) null, 1, (Object) null);
                return;
            case 7:
                if (objArr.length == 2) {
                    Integer num = objArr[0];
                    Intrinsics.f(num, "null cannot be cast to non-null type kotlin.Int");
                    int intValue = num.intValue();
                    Integer num2 = objArr[1];
                    Intrinsics.f(num2, "null cannot be cast to non-null type kotlin.Int");
                    fVar.onVideoSizeChanged(intValue, num2.intValue());
                    return;
                }
                return;
            case 8:
                f.a.j(fVar, (e) null, 1, (Object) null);
                return;
            case 9:
                f.a.l(fVar, (e) null, 1, (Object) null);
                return;
            case 10:
                f.a.J(fVar, (e) null, 1, (Object) null);
                return;
            case 11:
                f.a.G(fVar, (e) null, 1, (Object) null);
                return;
            case 12:
                if (objArr.length == 1) {
                    Long l11 = objArr[0];
                    Intrinsics.f(l11, "null cannot be cast to non-null type kotlin.Long");
                    f.a.z(fVar, l11.longValue(), (e) null, 2, (Object) null);
                    return;
                }
                return;
            case 13:
                if (objArr.length == 1) {
                    PlayError playError = objArr[0];
                    Intrinsics.f(playError, "null cannot be cast to non-null type com.transsion.player.orplayer.PlayError");
                    f.a.r(fVar, playError, (e) null, 2, (Object) null);
                    return;
                }
                return;
            case 14:
                fVar.onLoopingStart();
                return;
            case 15:
                fVar.onPlayerReset();
                return;
            default:
                return;
        }
    }

    public final void d(BaseLayer baseLayer) {
        Intrinsics.h(baseLayer, "layer");
        if (this.f57783b.contains(baseLayer)) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f57782a;
            a.C0299a.f(aVar, str, baseLayer + " is already add", false, 4, (Object) null);
            return;
        }
        this.f57783b.add(baseLayer);
    }

    public final void e(LayerFlag layerFlag, Object... objArr) {
        Intrinsics.h(layerFlag, "flag");
        Intrinsics.h(objArr, "params");
        f(new b(this, layerFlag, objArr));
    }

    public final void g(LayerFlag layerFlag, Object... objArr) {
        Intrinsics.h(layerFlag, "flag");
        Intrinsics.h(objArr, "params");
        f(new c(this, layerFlag, objArr));
    }

    public final void h(LayerFlag layerFlag, Object... objArr) {
        Intrinsics.h(layerFlag, "flag");
        Intrinsics.h(objArr, "params");
        f(new d(this, layerFlag, objArr));
    }
}
