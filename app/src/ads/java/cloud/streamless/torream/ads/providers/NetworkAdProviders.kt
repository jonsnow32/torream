package cloud.streamless.torream.ads.providers

/** Providers backed by proprietary ad SDKs. The `src/noads` version returns none. */
fun networkAdProviders(): List<AdProvider> = listOf(
  AdMobProvider(),
  UnityAdProvider(),
  VungleProvider(),
)
