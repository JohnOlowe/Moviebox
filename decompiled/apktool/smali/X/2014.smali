.class public LX/2014;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX/2023;,
        LX/2022;
    }
.end annotation


# static fields
.field private static final GITHUB_JSON_URL:Ljava/lang/String;

.field private static final TAG:Ljava/lang/String;

.field private static currentContextRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private static currentDialogRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Dialog;",
            ">;"
        }
    .end annotation
.end field

.field private static currentOwnerRef:Ljava/lang/ref/WeakReference;

.field private static fetchRetryCount:I

.field private static hasShownThisSession:Z

.field private static latestUpdateData:Lorg/json/JSONObject;

.field private static lifecycleRegistered:Z

.field private static final short:[S


# direct methods
.method static bridge synthetic -$$Nest$smisUpdateNeeded(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 51

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-static {v0, v1, v2}, LX/2014;->ccsn(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method static bridge synthetic -$$Nest$smshowUpdateDialog(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-static {v0, v1}, LX/2014;->cosn(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x57

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x385

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2014;->short:[S

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v27

    const v30, 0x2a2

    const v28, 0x0

    const v29, 0x12

    invoke-static/range {v27 .. v30}, LX/2106;->soco([SIII)Ljava/lang/String;

    move-result-object v27

    move-object/from16 v0, v27

    sput-object v0, LX/2014;->TAG:Ljava/lang/String;

    return-void

    nop

    :array_0
    .array-data 2
        0x2e1s
        0x2d7s
        0x2d1s
        0x2d6s
        0x2cds
        0x2cfs
        0x2f7s
        0x2d2s
        0x2c6s
        0x2c3s
        0x2d6s
        0x2c7s
        0x2e6s
        0x2cbs
        0x2c3s
        0x2ces
        0x2cds
        0x2c5s
        0x86es
        0x87as
        0x80fs
        0x87cs
        0x80bs
        0x80bs
        0x80bs
        0x792s
        0x783s
        0x7f7s
        0x789s
        0x787s
        0x7f7s
        0x7f7s
        0xc47s
        0xc54s
        0xc21s
        0xc56s
        0xc56s
        0xc57s
        0xc22s
        0x952s
        0x941s
        0x949s
        0x940s
        0x946s
        0x943s
        0x949s
        0x8f3s
        0x8e0s
        0x8e4s
        0x8e0s
        0x892s
        0x8e1s
        0x8e4s
        0x38cs
        0x39ds
        0x3eas
        0x39as
        0x3eds
        0x3e9s
        0x3e9s
        0x3f4s
        0x3c2s
        0x3c4s
        0x3c3s
        0x3d8s
        0x3das
        0x3e2s
        0x3c7s
        0x3d3s
        0x3d6s
        0x3c3s
        0x3d2s
        0x3f3s
        0x3des
        0x3d6s
        0x3dbs
        0x3d8s
        0x3d0s
        0xac8s
        0xaffs
        0xaffs
        0xae2s
        0xaffs
        0xaads
        0xaffs
        0xae8s
        0xaebs
        0xaffs
        0xae8s
        0xafes
        0xae5s
        0xae4s
        0xae3s
        0xaeas
        0xaads
        0xae9s
        0xae4s
        0xaecs
        0xae1s
        0xae2s
        0xaeas
        0xaads
        0xae2s
        0xae3s
        0xaads
        0xaf9s
        0xae5s
        0xae8s
        0xae0s
        0xae8s
        0xaads
        0xaees
        0xae5s
        0xaecs
        0xae3s
        0xaeas
        0xae8s
        0xab7s
        0xaads
        0xb37s
        0xb00s
        0xb00s
        0xb1ds
        0xb00s
        0xb52s
        0xb1bs
        0xb1cs
        0xb52s
        0xb1as
        0xb13s
        0xb1cs
        0xb16s
        0xb1es
        0xb17s
        0xb31s
        0xb1ds
        0xb1cs
        0xb14s
        0xb1bs
        0xb15s
        0xb07s
        0xb00s
        0xb13s
        0xb06s
        0xb1bs
        0xb1ds
        0xb1cs
        0xb31s
        0xb1as
        0xb13s
        0xb1cs
        0xb15s
        0xb17s
        0xb16s
        0xb48s
        0xb52s
        0x11bs
        0x114s
        0x11es
        0x108s
        0x115s
        0x113s
        0x11es
        0x154s
        0x113s
        0x114s
        0x10es
        0x11fs
        0x114s
        0x10es
        0x154s
        0x11bs
        0x119s
        0x10es
        0x113s
        0x115s
        0x114s
        0x154s
        0x137s
        0x13bs
        0x133s
        0x134s
        0x5d0s
        0x5dfs
        0x5d5s
        0x5c3s
        0x5des
        0x5d8s
        0x5d5s
        0x59fs
        0x5d8s
        0x5dfs
        0x5c5s
        0x5d4s
        0x5dfs
        0x5c5s
        0x59fs
        0x5d2s
        0x5d0s
        0x5c5s
        0x5d4s
        0x5d6s
        0x5des
        0x5c3s
        0x5c8s
        0x59fs
        0x5f9s
        0x5fes
        0x5fcs
        0x5f4s
        0x1b6s
        0x181s
        0x181s
        0x19cs
        0x181s
        0x1d3s
        0x196s
        0x18bs
        0x19as
        0x187s
        0x19as
        0x19ds
        0x194s
        0x1d3s
        0x192s
        0x183s
        0x183s
        0x1c9s
        0x1d3s
        0x19es
        0x1a8s
        0x1aes
        0x1a9s
        0x1b2s
        0x1b0s
        0x188s
        0x1ads
        0x1b9s
        0x1bcs
        0x1a9s
        0x1b8s
        0x199s
        0x1b4s
        0x1bcs
        0x1b1s
        0x1b2s
        0x1bas
        0x639s
        0x60es
        0x60es
        0x613s
        0x60es
        0x65cs
        0x618s
        0x615s
        0x60fs
        0x611s
        0x615s
        0x60fs
        0x60fs
        0x615s
        0x612s
        0x61bs
        0x65cs
        0x618s
        0x615s
        0x61ds
        0x610s
        0x613s
        0x61bs
        0x65cs
        0x61ds
        0x61as
        0x608s
        0x619s
        0x60es
        0x65cs
        0x618s
        0x613s
        0x60bs
        0x612s
        0x610s
        0x613s
        0x61ds
        0x618s
        0x646s
        0x65cs
        0x396s
        0x3a0s
        0x3a6s
        0x3a1s
        0x3bas
        0x3b8s
        0x380s
        0x3a5s
        0x3b1s
        0x3b4s
        0x3a1s
        0x3b0s
        0x391s
        0x3bcs
        0x3b4s
        0x3b9s
        0x3bas
        0x3b2s
        0x36ds
        0x362s
        0x368s
        0x37es
        0x363s
        0x365s
        0x368s
        0x322s
        0x365s
        0x362s
        0x378s
        0x369s
        0x362s
        0x378s
        0x322s
        0x36ds
        0x36fs
        0x378s
        0x365s
        0x363s
        0x362s
        0x322s
        0x35as
        0x345s
        0x349s
        0x35bs
        0x1a9s
        0x18bs
        0x184s
        0x184s
        0x185s
        0x19es
        0x1cas
        0x185s
        0x19as
        0x18fs
        0x184s
        0x1cas
        0x18es
        0x185s
        0x19ds
        0x184s
        0x186s
        0x185s
        0x18bs
        0x18es
        0x1cas
        0x186s
        0x183s
        0x184s
        0x181s
        0xa30s
        0xa07s
        0xa07s
        0xa1as
        0xa07s
        0xa55s
        0xa1as
        0xa05s
        0xa10s
        0xa1bs
        0xa1cs
        0xa1bs
        0xa12s
        0xa55s
        0xa11s
        0xa1as
        0xa02s
        0xa1bs
        0xa19s
        0xa1as
        0xa14s
        0xa11s
        0xa55s
        0xa19s
        0xa1cs
        0xa1bs
        0xa1es
        0xa4fs
        0xa55s
        0x6eds
        0x6dbs
        0x6dds
        0x6das
        0x6c1s
        0x6c3s
        0x6fbs
        0x6des
        0x6cas
        0x6cfs
        0x6das
        0x6cbs
        0x6eas
        0x6c7s
        0x6cfs
        0x6c2s
        0x6c1s
        0x6c9s
        0xccfs
        0xcf9s
        0xcffs
        0xcf8s
        0xce3s
        0xce1s
        0xcd9s
        0xcfcs
        0xce8s
        0xceds
        0xcf8s
        0xce9s
        0xcc8s
        0xce5s
        0xceds
        0xce0s
        0xce3s
        0xcebs
        0x2c7s
        0x2d9s
        0x2des
        0x2d4s
        0x2dfs
        0x2c7s
        0x505s
        0x560s
        0x560s
        0x560s
        0x560s
        0x560s
        0x560s
        0x9e1s
        0x9f2s
        0x9fas
        0x9f3s
        0x9f5s
        0x9f0s
        0x9fas
        0x418s
        0x425s
        0x438s
        0x420s
        0x429s
        0x8abs
        0x8b0s
        0x8bes
        0x8b1s
        0x8ads
        0x8bcs
        0x8b6s
        0x8acs
        0x8aas
        0x886s
        0x8abs
        0x8bcs
        0x8bes
        0x8acs
        0x8b5s
        0x8b8s
        0x8abs
        0x8f7s
        0x8ads
        0x8ads
        0x8bfs
        0xc52s
        0xc65s
        0xc65s
        0xc78s
        0xc65s
        0xc37s
        0xc7bs
        0xc78s
        0xc76s
        0xc73s
        0xc7es
        0xc79s
        0xc70s
        0xc37s
        0xc74s
        0xc62s
        0xc64s
        0xc63s
        0xc78s
        0xc7as
        0xc37s
        0xc71s
        0xc78s
        0xc79s
        0xc63s
        0xc2ds
        0xc37s
        0x83as
        0x85fs
        0x85fs
        0x85fs
        0x85fs
        0x85fs
        0x85fs
        0x796s
        0x7a7s
        0x7a7s
        0x799s
        0x7b6s
        0x7bas
        0x7b2s
        0x6f5s
        0x690s
        0x690s
        0x690s
        0x690s
        0x690s
        0x690s
        0x855s
        0x830s
        0x830s
        0x830s
        0x830s
        0x830s
        0x830s
        0x259s
        0x27as
        0x272s
        0x236s
        0x240s
        0x273s
        0x264s
        0x265s
        0x27fs
        0x279s
        0x278s
        0x236s
        0x572s
        0x565s
        0x56cs
        0x565s
        0x561s
        0x573s
        0x565s
        0x544s
        0x561s
        0x574s
        0x565s
        0x93es
        0x92fs
        0x958s
        0x928s
        0x95fs
        0x95bs
        0x95bs
        0x8fbs
        0x8eas
        0x89ds
        0x8eds
        0x89as
        0x89es
        0x89es
        0x33cs
        0x302s
        0x316s
        0xcecs
        0xcdes
        0xc37s
        0x2aa7s
        0xaa5s
        0x21fcs
        0x1fes
        0x1fes
        0x2d6s
        0x2b3s
        0x2b3s
        0x2b3s
        0x2b3s
        0x2b3s
        0x2b3s
        0xb66s
        0xb03s
        0xb03s
        0xb03s
        0xb03s
        0xb03s
        0xb03s
        0x4c9s
        0x4d4s
        0x4c5s
        0x4d8s
        0x614s
        0x672s
        0x672s
        0x672s
        0x672s
        0x672s
        0x672s
        0x99ds
        0x998s
        0x98cs
        0x989s
        0x99cs
        0x98ds
        0x9e8s
        0x986s
        0x987s
        0x99fs
        0x1fas
        0x1eds
        0x19fs
        0x1efs
        0x1eas
        0x19fs
        0x19fs
        0x5bcs
        0x5b7s
        0x5afs
        0x5b6s
        0x5b4s
        0x5b7s
        0x5b9s
        0x5bcs
        0x594s
        0x5b1s
        0x5b6s
        0x5b3s
        0x7ccs
        0x7c8s
        0x7c4s
        0x7c2s
        0x7c0s
        0x78bs
        0x7d5s
        0x7cbs
        0x7c2s
        0xcd9s
        0xcees
        0xcees
        0xcf3s
        0xcees
        0xcbcs
        0xcf0s
        0xcf3s
        0xcfds
        0xcf8s
        0xcf5s
        0xcf2s
        0xcfbs
        0xcbcs
        0xcfas
        0xcees
        0xcf3s
        0xcf1s
        0xcbcs
        0xcfds
        0xcefs
        0xcefs
        0xcf9s
        0xce8s
        0xcefs
        0xca6s
        0xcbcs
        0x2a6s
        0x2acs
        0x290s
        0x2bas
        0x2bfs
        0x2abs
        0x2aes
        0x2bbs
        0x2aas
        0xc4es
        0xc58s
        0xc4bs
        0xc5ds
        0xc4bs
        0xc48s
        0xc46s
        0xc4fs
        0x5e8s
        0x5dfs
        0x5dfs
        0x5c2s
        0x5dfs
        0x58ds
        0x5c1s
        0x5c2s
        0x5ccs
        0x5c9s
        0x5c4s
        0x5c3s
        0x5cas
        0x58ds
        0x5cbs
        0x5dfs
        0x5c2s
        0x5c0s
        0x58ds
        0x5c9s
        0x5dfs
        0x5ccs
        0x5das
        0x5ccs
        0x5cfs
        0x5c1s
        0x5c8s
        0x597s
        0x58ds
        0xb74s
        0xb43s
        0xb43s
        0xb5es
        0xb43s
        0xb11s
        0xb44s
        0xb42s
        0xb58s
        0xb5fs
        0xb56s
        0xb11s
        0xb50s
        0xb41s
        0xb41s
        0xb11s
        0xb58s
        0xb52s
        0xb5es
        0xb5fs
        0xb0bs
        0xb11s
        0xb6es
        0xb59s
        0xb59s
        0xb44s
        0xb59s
        0xb0bs
        0xb58s
        0xb43s
        0xb44s
        0xb5cs
        0xb42s
        0xb45s
        0xb4cs
        0xb0bs
        0xb5es
        0xb5bs
        0xb4fs
        0xb4as
        0xb5fs
        0xb4es
        0xb0bs
        0xb4fs
        0xb42s
        0xb4as
        0xb47s
        0xb44s
        0xb4cs
        0xb11s
        0xb0bs
        0x9eds
        0x9e7s
        0x9fas
        0x9d5s
        0x9ecs
        0x9e5s
        0x9f8s
        0x9e9s
        0x9efs
        0x9d5s
        0x9ffs
        0x9fas
        0x9ees
        0x9ebs
        0x9fes
        0x9efs
        0x6dbs
        0x6ces
        0x6c5s
        0x6cfs
        0x6c2s
        0x6c5s
        0x6ccs
        0x2bas
        0x2a3s
        0x2bfs
        0x2bes
        0x5das
        0x5d7s
        0x5c2s
        0x5d3s
        0x5c5s
        0x5c2s
        0x5e0s
        0x5d3s
        0x5c4s
        0x5c5s
        0x5dfs
        0x5d9s
        0x5d8s
        0x5f5s
        0x5d9s
        0x5d2s
        0x5d3s
        0xa72s
        0xa7fs
        0xa6as
        0xa7bs
        0xa6ds
        0xa6as
        0xa48s
        0xa7bs
        0xa6cs
        0xa6ds
        0xa77s
        0xa71s
        0xa70s
        0xa50s
        0xa7fs
        0xa73s
        0xa7bs
        0xbccs
        0xbd9s
        0xbd2s
        0xbd8s
        0xbd5s
        0xbd2s
        0xbdbs
        0xba1s
        0xbb8s
        0xba4s
        0xba5s
        0x9a2s
        0x9a8s
        0x9b5s
        0x99as
        0x9a3s
        0x9aas
        0x9b7s
        0x9a6s
        0x9a0s
        0x99as
        0x9b0s
        0x9b5s
        0x9a1s
        0x9a4s
        0x9b1s
        0x9a0s
        0x58bs
        0x59es
        0x595s
        0x59fs
        0x592s
        0x595s
        0x59cs
        0x696s
        0x68fs
        0x693s
        0x692s
        0x9ebs
        0x9e6s
        0x9f3s
        0x9e2s
        0x9f4s
        0x9f3s
        0x9d1s
        0x9e2s
        0x9f5s
        0x9f4s
        0x9ees
        0x9e8s
        0x9e9s
        0x9c4s
        0x9e8s
        0x9e3s
        0x9e2s
        0x2c4s
        0x2c9s
        0x2dcs
        0x2cds
        0x2dbs
        0x2dcs
        0x2fes
        0x2cds
        0x2das
        0x2dbs
        0x2c1s
        0x2c7s
        0x2c6s
        0x2e6s
        0x2c9s
        0x2c5s
        0x2cds
        0x356s
        0x343s
        0x348s
        0x342s
        0x34fs
        0x348s
        0x341s
        0xc0cs
        0xc15s
        0xc09s
        0xc08s
    .end array-data
.end method

.method public constructor <init>()V
    .locals 51

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static native ccsn(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
.end method

.method public static native declared-synchronized clearFetchedUpdate()V
.end method

.method public static native cncs()Z
.end method

.method public static native cnno()Ljava/lang/ref/WeakReference;
.end method

.method public static native cnos()Z
.end method

.method public static native coco(Ljava/lang/Object;Ljava/lang/Object;IIZ)Landroid/widget/TextView;
.end method

.method public static native cooc()Ljava/lang/ref/WeakReference;
.end method

.method public static native cosn(Ljava/lang/Object;Ljava/lang/Object;)V
.end method

.method private static native createPremiumButtonBackground()Landroid/graphics/drawable/GradientDrawable;
.end method

.method private static native createPremiumDialogBackground()Landroid/graphics/drawable/GradientDrawable;
.end method

.method private static native createTextViewButton(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;
.end method

.method private static native dpToPx(Landroid/content/Context;I)I
.end method

.method private static native getDarkerColor(IF)I
.end method

.method public static native handleConfigurationChanged(Landroid/content/res/Configuration;)V
.end method

.method private static native isUpdateNeeded(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method static synthetic lambda$showUpdateDialog$0()V
    .locals 52

    invoke-static {}, LX/2105;->cnss()I

    move-result v0

    invoke-static {v0}, LX/2104;->ooon(I)V

    const/4 v0, 0x0

    invoke-static {v0}, LX/2105;->ccoo(I)V

    return-void
.end method

.method static synthetic lambda$showUpdateDialog$1()V
    .locals 52

    invoke-static {}, LX/2105;->cnss()I

    move-result v0

    invoke-static {v0}, LX/2104;->ooon(I)V

    const/4 v0, 0x0

    invoke-static {v0}, LX/2105;->ccoo(I)V

    return-void
.end method

.method static synthetic lambda$showUpdateDialog$2(Landroid/app/Dialog;Landroid/content/Context;Landroid/view/View;)V
    .locals 56

    move-object/from16 v7, p2

    move-object/from16 v6, p1

    move-object/from16 v5, p0

    :try_start_0
    invoke-static {v5}, LX/2105;->ncco(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {v5}, LX/2104;->cscs(Ljava/lang/Object;)V

    :cond_0
    invoke-static {}, LX/2014;->cnno()Ljava/lang/ref/WeakReference;

    move-result-object v0

    invoke-static {v0}, LX/2104;->onos(Ljava/lang/Object;)V

    instance-of v0, v6, Landroid/app/Activity;

    const-wide/16 v1, 0xc8

    if-eqz v0, :cond_1

    move-object v0, v6

    check-cast v0, Landroid/app/Activity;

    invoke-static {v0}, LX/2105;->cono(Ljava/lang/Object;)V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, LX/2107;->ncos()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v0, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v3, LX/2015;

    invoke-direct {v3}, LX/2015;-><init>()V

    invoke-static {v0, v3, v1, v2}, LX/2105;->nsoo(Ljava/lang/Object;Ljava/lang/Object;J)Z

    goto :goto_0

    :cond_1
    new-instance v0, Landroid/content/Intent;

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v28

    const v31, 0x17a

    const v29, 0x9c

    const v30, 0x1a

    invoke-static/range {v28 .. v31}, LX/2103;->nono([SIII)Ljava/lang/String;

    move-result-object v28

    move-object/from16 v3, v28

    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v30

    const v33, 0x5b1

    const v31, 0xb6

    const v32, 0x1c

    invoke-static/range {v30 .. v33}, LX/2104;->oson([SIII)Ljava/lang/String;

    move-result-object v30

    move-object/from16 v3, v30

    invoke-static {v0, v3}, LX/2105;->ssso(Ljava/lang/Object;Ljava/lang/Object;)Landroid/content/Intent;

    const v3, 0x10008000

    invoke-static {v0, v3}, LX/2105;->ncso(Ljava/lang/Object;I)Landroid/content/Intent;

    invoke-static {v6, v0}, LX/2104;->snon(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Landroid/os/Handler;

    invoke-static {}, LX/2107;->ncos()Landroid/os/Looper;

    move-result-object v4

    invoke-direct {v3, v4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v4, LX/2016;

    invoke-direct {v4}, LX/2016;-><init>()V

    invoke-static {v3, v4, v1, v2}, LX/2105;->nsoo(Ljava/lang/Object;Ljava/lang/Object;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    goto :goto_1

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v38

    const v41, 0x1f3

    const v39, 0xd2

    const v40, 0x13

    invoke-static/range {v38 .. v41}, LX/2104;->oson([SIII)Ljava/lang/String;

    move-result-object v38

    move-object/from16 v2, v38

    invoke-static {v1, v2}, LX/2104;->cnnc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {v0}, LX/2107;->onco(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LX/2104;->cnnc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {v1}, LX/2107;->snoc(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v13

    const v16, 0x1dd

    const v14, 0xe5

    const v15, 0x12

    invoke-static/range {v13 .. v16}, LX/2103;->nono([SIII)Ljava/lang/String;

    move-result-object v13

    move-object/from16 v2, v13

    invoke-static {}, LX/2105;->cnss()I

    move-result v1

    invoke-static {v1}, LX/2104;->ooon(I)V

    const/4 v1, 0x0

    invoke-static {v1}, LX/2105;->ccoo(I)V

    :goto_1
    return-void
.end method

.method static synthetic lambda$showUpdateDialog$3(Landroid/app/Dialog;)V
    .locals 54

    move-object/from16 v3, p0

    :try_start_0
    invoke-static {v3}, LX/2105;->ncco(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {v3}, LX/2104;->cscs(Ljava/lang/Object;)V

    :cond_0
    invoke-static {}, LX/2014;->cnno()Ljava/lang/ref/WeakReference;

    move-result-object v0

    invoke-static {v0}, LX/2104;->onos(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v29

    const v32, 0x67c

    const v30, 0xf7

    const v31, 0x28

    invoke-static/range {v29 .. v32}, LX/2103;->nono([SIII)Ljava/lang/String;

    move-result-object v29

    move-object/from16 v2, v29

    invoke-static {v1, v2}, LX/2104;->cnnc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {v0}, LX/2107;->onco(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LX/2104;->cnnc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {v1}, LX/2107;->snoc(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v41

    const v44, 0x3d5

    const v42, 0x11f

    const v43, 0x12

    invoke-static/range {v41 .. v44}, LX/2106;->soco([SIII)Ljava/lang/String;

    move-result-object v41

    move-object/from16 v2, v41

    :goto_0
    return-void
.end method

.method static synthetic lambda$showUpdateDialog$4(Ljava/lang/String;Landroid/content/Context;Landroid/app/Dialog;Landroid/view/View;)V
    .locals 56

    move-object/from16 v8, p3

    move-object/from16 v7, p2

    move-object/from16 v6, p1

    move-object/from16 v5, p0

    :try_start_0
    new-instance v0, Landroid/content/Intent;

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v21

    const v24, 0x30c

    const v22, 0x131

    const v23, 0x1a

    invoke-static/range {v21 .. v24}, LX/2105;->nons([SIII)Ljava/lang/String;

    move-result-object v21

    move-object/from16 v1, v21

    invoke-static {v5}, LX/2104;->cooc(Ljava/lang/Object;)Landroid/net/Uri;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-static {v6, v0}, LX/2104;->snon(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    nop

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v44

    const v47, 0x1ea

    const v45, 0x14b

    const v46, 0x19

    invoke-static/range {v44 .. v47}, LX/2103;->nono([SIII)Ljava/lang/String;

    move-result-object v44

    move-object/from16 v1, v44

    const/4 v2, 0x0

    invoke-static {v6, v1, v2}, LX/2104;->ccoc(Ljava/lang/Object;Ljava/lang/Object;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-static {v1}, LX/2103;->noco(Ljava/lang/Object;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v18

    const v21, 0xa75

    const v19, 0x164

    const v20, 0x1d

    invoke-static/range {v18 .. v21}, LX/2104;->oson([SIII)Ljava/lang/String;

    move-result-object v18

    move-object/from16 v2, v18

    invoke-static {v1, v2}, LX/2104;->cnnc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {v0}, LX/2107;->onco(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LX/2104;->cnnc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {v1}, LX/2107;->snoc(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static/range {}, LX/2014;->nsos()[S

    move-result-object v15

    const v18, 0x6ae

    const v16, 0x181

    const v17, 0x12

    invoke-static/range {v15 .. v18}, LX/2104;->oson([SIII)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v2, v15

    :goto_0
    return-void
.end method

.method static synthetic lambda$showUpdateDialog$5(Landroid/content/DialogInterface;)V
    .locals 56

    move-object/from16 v5, p0

    :try_start_0
    invoke-static {}, LX/2014;->cnno()Ljava/lang/ref/WeakReference;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, LX/2104;->cnso(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v5, :cond_0

    invoke-static {v0}, LX/2104;->onos(Ljava/lang/Object;)V

    const/4 v1, 0x0

    sput-object v1, LX/2014;->currentDialogRef:Ljava/lang/ref/WeakReference;

    :cond_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, LX/2107;->ncos()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, LX/2089;

    invoke-direct {v1}, LX/2089;-><init>()V

    const-wide/16 v2, 0x12c

    invoke-static {v0, v1, v2, v3}, LX/2105;->nsoo(Ljava/lang/Object;Ljava/lang/Object;J)Z
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public static native nsos()[S
.end method

.method public static native nsso()Lorg/json/JSONObject;
.end method

.method public static native ocos()Ljava/lang/ref/WeakReference;
.end method

.method public static native declared-synchronized onFetchFinished(Z)V
.end method

.method public static native oocn(Ljava/lang/Object;I)I
.end method

.method public static native oono()Landroid/graphics/drawable/GradientDrawable;
.end method

.method public static native oosc(IF)I
.end method

.method public static native retryLatest()V
.end method

.method public static native declared-synchronized showFetchedUpdate(Landroid/content/Context;Lorg/json/JSONObject;)V
.end method

.method private static native showUpdateDialog(Landroid/content/Context;Lorg/json/JSONObject;)V
.end method

.method public static native sncn()Landroid/graphics/drawable/GradientDrawable;
.end method

.method public static native snsn(Ljava/lang/Object;Ljava/lang/Object;)V
.end method

.method public static native soco()I
.end method

.method public static native sonn()Ljava/lang/String;
.end method

.method public static native declared-synchronized update(Landroid/content/Context;)V
.end method

.method private static native declared-synchronized updateLegacy(Landroid/content/Context;)V
.end method
