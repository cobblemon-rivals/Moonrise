package ca.spottedleaf.moonrise.mixin.chunk_system;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.FullChunkStatus;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.entity.ChunkEntities;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.EntityLookup;
import net.minecraft.world.level.entity.EntityPersistentStorage;
import net.minecraft.world.level.entity.EntitySection;
import net.minecraft.world.level.entity.EntitySectionStorage;
import net.minecraft.world.level.entity.LevelCallback;
import net.minecraft.world.level.entity.LevelEntityGetter;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import net.minecraft.world.level.entity.Visibility;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import java.io.Writer;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * ServerLevel keeps its (unused) vanilla entity manager instead of nulling it, because other mods' mixins dereference
 * it (Architectury's ServerLevel#addEntity hook). Its state is dropped and every method throws, so any use of it still
 * fails loudly. Backport of upstream's Architectury compatibility fix (#148).
 */
@Mixin(PersistentEntitySectionManager.class)
abstract class PersistentEntitySectionManagerMixin<T extends EntityAccess> {

    @Mutable @Shadow @Final Set<UUID> knownUuids;
    @Mutable @Shadow @Final LevelCallback<T> callbacks;
    @Mutable @Shadow @Final private EntityPersistentStorage<T> permanentStorage;
    @Mutable @Shadow @Final private EntityLookup<T> visibleEntityStorage;
    @Mutable @Shadow @Final EntitySectionStorage<T> sectionStorage;
    @Mutable @Shadow @Final private LevelEntityGetter<T> entityGetter;
    @Mutable @Shadow @Final private Long2ObjectMap<Visibility> chunkVisibility;
    @Mutable @Shadow @Final private Long2ObjectMap<?> chunkLoadStatuses;
    @Mutable @Shadow @Final private LongSet chunksToUnload;
    @Mutable @Shadow @Final private Queue<ChunkEntities<T>> loadingInbox;

    @Inject(
        method = "<init>",
        at = @At("RETURN")
    )
    private void destroyFields(final CallbackInfo ci) {
        this.knownUuids = null;
        this.callbacks = null;
        this.permanentStorage = null;
        this.visibleEntityStorage = null;
        this.sectionStorage = null;
        this.entityGetter = null;
        this.chunkVisibility = null;
        this.chunkLoadStatuses = null;
        this.chunksToUnload = null;
        this.loadingInbox = null;
    }

    @Inject(method = "removeSectionIfEmpty", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void removeSectionIfEmpty(final long sectionKey, final EntitySection<T> section, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "addEntityUuid", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void addEntityUuid(final T entity, final CallbackInfoReturnable<Boolean> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "addNewEntity", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void addNewEntity(final T entity, final CallbackInfoReturnable<Boolean> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "addEntity", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void addEntity(final T entity, final boolean worldGenSpawned, final CallbackInfoReturnable<Boolean> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "getEffectiveStatus", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private static <T extends EntityAccess> void getEffectiveStatus(final T entity, final Visibility visibility,
                                                                    final CallbackInfoReturnable<Visibility> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "addLegacyChunkEntities", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void addLegacyChunkEntities(final Stream<T> entities, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "addWorldGenChunkEntities", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void addWorldGenChunkEntities(final Stream<T> entities, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "startTicking", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void startTicking(final T entity, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "stopTicking", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void stopTicking(final T entity, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "startTracking", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void startTracking(final T entity, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "stopTracking", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void stopTracking(final T entity, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(
        method = "updateChunkStatus(Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/server/level/FullChunkStatus;)V",
        at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY
    )
    private void updateChunkStatus(final ChunkPos chunkPos, final FullChunkStatus status, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(
        method = "updateChunkStatus(Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/entity/Visibility;)V",
        at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY
    )
    private void updateChunkStatus(final ChunkPos chunkPos, final Visibility visibility, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "ensureChunkQueuedForLoad", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void ensureChunkQueuedForLoad(final long chunkPos, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "storeChunkSections", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void storeChunkSections(final long chunkPos, final Consumer<T> action, final CallbackInfoReturnable<Boolean> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "requestChunkLoad", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void requestChunkLoad(final long chunkPos, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "processChunkUnload", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void processChunkUnload(final long chunkPos, final CallbackInfoReturnable<Boolean> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "unloadEntity", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void unloadEntity(final EntityAccess entity, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "processUnloads", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void processUnloads(final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "processPendingLoads", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void processPendingLoads(final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "tick", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void tick(final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "getAllChunksToSave", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void getAllChunksToSave(final CallbackInfoReturnable<LongSet> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "autoSave", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void autoSave(final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "saveAll", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void saveAll(final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "close", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void close(final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "isLoaded", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void isLoaded(final UUID uuid, final CallbackInfoReturnable<Boolean> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "getEntityGetter", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void getEntityGetter(final CallbackInfoReturnable<LevelEntityGetter<T>> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "canPositionTick(Lnet/minecraft/core/BlockPos;)Z", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void canPositionTick(final BlockPos pos, final CallbackInfoReturnable<Boolean> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "canPositionTick(Lnet/minecraft/world/level/ChunkPos;)Z", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void canPositionTick(final ChunkPos pos, final CallbackInfoReturnable<Boolean> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "areEntitiesLoaded", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void areEntitiesLoaded(final long chunkPos, final CallbackInfoReturnable<Boolean> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "dumpSections", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void dumpSections(final Writer writer, final CallbackInfo ci) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "gatherStats", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void gatherStats(final CallbackInfoReturnable<String> cir) {
        throw new UnsupportedOperationException();
    }

    @Inject(method = "count", at = @At("HEAD"), order = InjectionInfo.InjectorOrder.EARLY)
    private void count(final CallbackInfoReturnable<Integer> cir) {
        throw new UnsupportedOperationException();
    }
}
