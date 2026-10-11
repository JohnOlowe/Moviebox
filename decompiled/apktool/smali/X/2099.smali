.class public final LX/2099;
.super Ljava/lang/Object;


# static fields
.field private static app:Landroid/app/Application;

.field private static callbacksRegistered:Z

.field private static featureMask:I

.field private static generation:J

.field private static handler:Landroid/os/Handler;

.field private static lastActivityId:I

.field private static latest:Ljava/lang/ref/WeakReference;

.field private static ownerActivityId:I

.field private static pending:Z

.field private static prefs:Landroid/content/SharedPreferences;

.field private static retryCount:I

.field private static runnable:Ljava/lang/Runnable;

.field private static final short:[S


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x64

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x131

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2099;->short:[S

    const/16 v0, 0xfe

    sput v0, LX/2099;->featureMask:I

    return-void

    :array_0
    .array-data 2
        0x38as
        0x388s
        0x383s
        0x388s
        0x39fs
        0x38cs
        0x399s
        0x384s
        0x382s
        0x383s
        0x3d0s
        0xb2es
        0xb22s
        0xb72s
        0xb67s
        0xb6cs
        0xb66s
        0xb6bs
        0xb6cs
        0xb65s
        0xb3fs
        0x8b5s
        0x8b9s
        0x8ebs
        0x8fcs
        0x8eds
        0x8ebs
        0x8e0s
        0x8a4s
        0x4b8s
        0x4b4s
        0x4fbs
        0x4e3s
        0x4fas
        0x4f1s
        0x4e6s
        0x4a9s
        0xbfds
        0xbf1s
        0xbb7s
        0xbbds
        0xbb0s
        0xbb6s
        0xba2s
        0xbecs
        0x18cs
        0x18es
        0x19fs
        0x186s
        0x184s
        0x18fs
        0x19bs
        0x188s
        0x1b4s
        0x18fs
        0x182s
        0x198s
        0x19bs
        0x18as
        0x19fs
        0x188s
        0x183s
        0x1b4s
        0x183s
        0x18es
        0x18as
        0x187s
        0x19fs
        0x183s
        0x875s
        0x87fs
        0x862s
        0x81fs
        0x876s
        0x85bs
        0x841s
        0x842s
        0x853s
        0x846s
        0x851s
        0x85as
        0x857s
        0x840s
        0xa5es
        0xa72s
        0xa7ds
        0xa72s
        0xa74s
        0xa76s
        0xa61s
        0xa33s
        0xa7as
        0xa7ds
        0xa7as
        0xa67s
        0xa33s
        0xa75s
        0xa72s
        0xa7as
        0xa7fs
        0xa76s
        0xa77s
        0x7e4s
        0x7e9s
        0x7f3s
        0x7f0s
        0x7e1s
        0x7f4s
        0x7e3s
        0x7e8s
        0x7e5s
        0x7f2s
        0x7dfs
        0x7e6s
        0x7e1s
        0x7e9s
        0x7ecs
        0x7f5s
        0x7f2s
        0x7e5s
        0x7f3s
        0x860s
        0x86ds
        0x877s
        0x874s
        0x865s
        0x870s
        0x867s
        0x86cs
        0x861s
        0x876s
        0x85bs
        0x862s
        0x865s
        0x86ds
        0x868s
        0x871s
        0x876s
        0x861s
        0x877s
        0x2a9s
        0x2abs
        0x2a0s
        0x2b1s
        0x2a8s
        0x2a1s
        0x29bs
        0x2abs
        0x2afs
        0x29bs
        0x6c5s
        0x6c7s
        0x6ccs
        0x6dds
        0x6c4s
        0x6cds
        0x6f7s
        0x6ces
        0x6c9s
        0x6c1s
        0x6c4s
        0x6f7s
        0x547s
        0x54ds
        0x550s
        0x52ds
        0x544s
        0x569s
        0x573s
        0x570s
        0x561s
        0x574s
        0x563s
        0x568s
        0x565s
        0x572s
        0x478s
        0x45cs
        0x44cs
        0x45cs
        0x44cs
        0x409s
        0x45cs
        0x459s
        0x44ds
        0x448s
        0x45ds
        0x44cs
        0x44ds
        0x409s
        0x45es
        0x440s
        0x45ds
        0x441s
        0x409s
        0x445s
        0x448s
        0x45ds
        0x44cs
        0x45as
        0x45ds
        0x409s
        0x468s
        0x44as
        0x45ds
        0x440s
        0x45fs
        0x440s
        0x45ds
        0x450s
        0x7bds
        0x7b7s
        0x7aas
        0x7d7s
        0x7bes
        0x793s
        0x789s
        0x78as
        0x79bs
        0x78es
        0x799s
        0x792s
        0x79fs
        0x788s
        0xb47s
        0xb63s
        0xb73s
        0xb63s
        0xb73s
        0xb72s
        0xb36s
        0xb72s
        0xb7fs
        0xb65s
        0xb66s
        0xb77s
        0xb62s
        0xb75s
        0xb7es
        0xb36s
        0xb75s
        0xb79s
        0xb7bs
        0xb66s
        0xb7as
        0xb73s
        0xb62s
        0xb73s
        0xb72s
        0x394s
        0x39es
        0x383s
        0x3fes
        0x397s
        0x3bas
        0x3a0s
        0x3a3s
        0x3b2s
        0x3a7s
        0x3b0s
        0x3bbs
        0x3b6s
        0x3a1s
        0x186s
        0x1a2s
        0x1b2s
        0x1a2s
        0x1b2s
        0x1b3s
        0x1f7s
        0x1b3s
        0x1bes
        0x1a4s
        0x1a7s
        0x1b6s
        0x1a3s
        0x1b4s
        0x1bfs
        0x1f7s
        0x1b1s
        0x1b6s
        0x1bes
        0x1bbs
        0x1b2s
        0x1b3s
        0x8eas
        0x8e0s
        0x8fds
        0x88ds
        0x8e9s
        0x8c4s
        0x8ccs
        0x8cas
        0x8c3s
        0x8c2s
        0x8des
        0x8d9s
        0x8c4s
        0x8ces
        0x8des
        0x961s
        0x94es
        0x94ds
        0x951s
        0x947s
    .end array-data
.end method

.method public constructor <init>()V
    .locals 51

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static native cocc(Ljava/lang/Object;)V
.end method

.method public static native cocs()Landroid/os/Handler;
.end method

.method public static native csss()I
.end method

.method public static native getDiagnostics()Ljava/lang/String;
.end method

.method public static native getOwnerActivityId()I
.end method

.method private static synchronized native init(Landroid/app/Activity;)V
.end method

.method public static native invalidateAll()V
.end method

.method public static native isFeatureEnabled(I)Z
.end method

.method public static native nocc()J
.end method

.method public static native noon()Ljava/lang/ref/WeakReference;
.end method

.method public static native nsso()Z
.end method

.method public static native ocss()I
.end method

.method public static native ooco()V
.end method

.method public static native oscn()I
.end method

.method public static native osno()Z
.end method

.method private static native recordDispatcherFailure()V
.end method

.method public static native recordModule(IZ)V
.end method

.method public static native releaseOwner()V
.end method

.method public static synchronized native request(Landroid/app/Activity;)V
.end method

.method public static synchronized native runQueued()V
.end method

.method public static native setFeatureEnabled(IZ)V
.end method

.method public static native showDebugDashboard(Landroid/app/Activity;)V
.end method

.method public static native snnc()Ljava/lang/Runnable;
.end method

.method public static native socn()I
.end method

.method public static native sons()[S
.end method

.method public static native sooo()Landroid/content/SharedPreferences;
.end method

.method public static synchronized native updateActivity(Landroid/app/Activity;)V
.end method
