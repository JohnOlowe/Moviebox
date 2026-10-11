.class final LX/2071;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/media/MediaPlayer$OnPreparedListener;


# instance fields
.field private final video:Landroid/widget/VideoView;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x1b

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/widget/VideoView;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2071;->video:Landroid/widget/VideoView;

    return-void
.end method

.method public static native ssns(Ljava/lang/Object;)Landroid/widget/VideoView;
.end method


# virtual methods
.method public native onPrepared(Landroid/media/MediaPlayer;)V
.end method
